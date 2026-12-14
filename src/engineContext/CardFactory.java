package engineContext;

import cardsHierarchy.Animal;
import cardsHierarchy.Obstacle;
import sigils.*;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

//bro why so many import for xml again
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class CardFactory
{
    //dico for animal and obstacle
    private final Map<String, Animal>   m_animalCatalog;
    private final Map<String, Obstacle> m_obstacleCatalog;

    //now we have 6 registri one for each sigil type, before it was only one
    private final Map<String, AttackSigil>      m_attackSigilRegistry;
    private final Map<String, SacrificeSigil>   m_sacrificeSigilRegistry;
    private final Map<String, DamageDealtSigil> m_damageDealtSigilRegistry;
    private final Map<String, DefenseSigil>     m_defenseSigilRegistry;
    private final Map<String, TurnStartSigil>   m_turnStartSigilRegistry;
    private final Map<String, TurnEndSigil>     m_turnEndSigilRegistry;
    private final Map<String, DamageTakenSigil> m_damageTakenSigilRegistry;

    private boolean m_xmlLoaded;//verfi if xml loaded

    public CardFactory()
    {
        //creat all the dico
        m_animalCatalog   = new HashMap<>();
        m_obstacleCatalog = new HashMap<>();

        //creat all the 6 sigil registri
        m_attackSigilRegistry      = new HashMap<>();
        m_sacrificeSigilRegistry   = new HashMap<>();
        m_damageDealtSigilRegistry = new HashMap<>();
        m_defenseSigilRegistry     = new HashMap<>();
        m_turnStartSigilRegistry   = new HashMap<>();
        m_turnEndSigilRegistry     = new HashMap<>();
        m_damageTakenSigilRegistry = new HashMap<>();


        m_xmlLoaded = false;//not loaded yet

        try
        {
            loadXML();//try to load the xml
            m_xmlLoaded = true;
        }
        catch (Exception e)
        {
            //if xml dont load whe skip and use the alternativ fallback
            m_xmlLoaded = false;
        }
    }

    //
    //charge the xml
    //
    private void loadXML() throws Exception
    {
        InputStream is = getClass().getClassLoader().getResourceAsStream("cardsHierarchy/CardDef.xml");//try to get the xml

        if (is == null)
        {
            throw new RuntimeException("CardDef.xml not located in classpath.");//eror message
        }

        DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document doc = builder.parse(is);
        doc.getDocumentElement().normalize();//clean the xml from space and more

        //obstacle moment
        NodeList obstacles = doc.getElementsByTagName("obstacle");
        for (int i = 0; i < obstacles.getLength(); i++)
        {
            Element el   = (Element) obstacles.item(i);
            String  id   = el.getAttribute("id");
            String  name = getText(el, "name");
            int     hp   = getInt(el, "hp");

            m_obstacleCatalog.put(id, new Obstacle(name, hp));
        }

        //animaul moment
        NodeList animals = doc.getElementsByTagName("animal");
        for (int i = 0; i < animals.getLength(); i++)
        {
            Element el    = (Element) animals.item(i);
            String  id    = el.getAttribute("id");
            String  name  = getText(el, "name");
            int     hp    = getInt(el, "hp");
            int     ad    = getInt(el, "ad");
            int     blood = getInt(el, "blood");
            int     bone  = getInt(el, "bone");

            //build all 6 sigil liste for the animaul
            ArrayList<AttackSigil>      attackSigils      = buildAttackSigils(el);
            ArrayList<SacrificeSigil>   sacrificeSigils   = buildSacrificeSigils(el);
            ArrayList<DamageDealtSigil> damageDealtSigils = buildDamageDealtSigils(el);
            ArrayList<DefenseSigil>     defenseSigils     = buildDefenseSigils(el);
            ArrayList<TurnStartSigil>   turnStartSigils   = buildTurnStartSigils(el);
            ArrayList<TurnEndSigil>     turnEndSigils     = buildTurnEndSigils(el);
            ArrayList<DamageTakenSigil> damageTakenSigils = buildDamageTakenSigils(el);


            m_animalCatalog.put(id, new Animal(name, hp, ad, blood, bone, attackSigils, sacrificeSigils, damageDealtSigils, defenseSigils, turnStartSigils, turnEndSigils, damageTakenSigils));
        }
    }

    //
    //sigil moment, one method for each type now
    //

    private ArrayList<DamageTakenSigil> buildDamageTakenSigils(Element animalElement) throws Exception
    {
        ArrayList<DamageTakenSigil> result = new ArrayList<>();
        NodeList sigilNodes = animalElement.getElementsByTagName("damageTakenSigil");

        for (int i = 0; i < sigilNodes.getLength(); i++)
        {
            String sigilName = sigilNodes.item(i).getTextContent().trim();

            if (!m_damageTakenSigilRegistry.containsKey(sigilName))
            {
                m_damageTakenSigilRegistry.put(sigilName, (DamageTakenSigil) instantiateSigil(sigilName));
            }
            result.add(m_damageTakenSigilRegistry.get(sigilName));
        }
        return result;
    }

    //build the atack sigil liste for a animaul
    private ArrayList<AttackSigil> buildAttackSigils(Element animalElement) throws Exception
    {
        ArrayList<AttackSigil> result = new ArrayList<>();
        NodeList sigilNodes = animalElement.getElementsByTagName("attackSigil");

        for (int i = 0; i < sigilNodes.getLength(); i++)
        {
            String sigilName = sigilNodes.item(i).getTextContent().trim();//reade sigil and clean

            if (!m_attackSigilRegistry.containsKey(sigilName))
            {
                m_attackSigilRegistry.put(sigilName, (AttackSigil) instantiateSigil(sigilName));//if sigil not exist whe creat it
            }

            result.add(m_attackSigilRegistry.get(sigilName));
        }
        return result;
    }

    //build the defens sigil liste for a animaul
    private ArrayList<DefenseSigil> buildDefenseSigils(Element animalElement) throws Exception
    {
        ArrayList<DefenseSigil> result = new ArrayList<>();
        NodeList sigilNodes = animalElement.getElementsByTagName("defenseSigil");

        for (int i = 0; i < sigilNodes.getLength(); i++)
        {
            String sigilName = sigilNodes.item(i).getTextContent().trim();

            if (!m_defenseSigilRegistry.containsKey(sigilName))
            {
                m_defenseSigilRegistry.put(sigilName, (DefenseSigil) instantiateSigil(sigilName));
            }
            result.add(m_defenseSigilRegistry.get(sigilName));
        }
        return result;
    }

    //build the sacrifis sigil liste for a animaul
    private ArrayList<SacrificeSigil> buildSacrificeSigils(Element animalElement) throws Exception
    {
        ArrayList<SacrificeSigil> result = new ArrayList<>();
        NodeList sigilNodes = animalElement.getElementsByTagName("sacrificeSigil");

        for (int i = 0; i < sigilNodes.getLength(); i++)
        {
            String sigilName = sigilNodes.item(i).getTextContent().trim();

            if (!m_sacrificeSigilRegistry.containsKey(sigilName))
            {
                m_sacrificeSigilRegistry.put(sigilName, (SacrificeSigil) instantiateSigil(sigilName));
            }

            result.add(m_sacrificeSigilRegistry.get(sigilName));
        }
        return result;
    }

    //build the damage dealed sigil liste for a animaul
    private ArrayList<DamageDealtSigil> buildDamageDealtSigils(Element animalElement) throws Exception
    {
        ArrayList<DamageDealtSigil> result = new ArrayList<>();
        NodeList sigilNodes = animalElement.getElementsByTagName("damageDealtSigil");

        for (int i = 0; i < sigilNodes.getLength(); i++)
        {
            String sigilName = sigilNodes.item(i).getTextContent().trim();

            if (!m_damageDealtSigilRegistry.containsKey(sigilName))
            {
                m_damageDealtSigilRegistry.put(sigilName, (DamageDealtSigil) instantiateSigil(sigilName));
            }

            result.add(m_damageDealtSigilRegistry.get(sigilName));
        }
        return result;
    }

    //build the turn start sigil liste for a animaul
    private ArrayList<TurnStartSigil> buildTurnStartSigils(Element animalElement) throws Exception
    {
        ArrayList<TurnStartSigil> result = new ArrayList<>();
        NodeList sigilNodes = animalElement.getElementsByTagName("turnStartSigil");

        for (int i = 0; i < sigilNodes.getLength(); i++)
        {
            String sigilName = sigilNodes.item(i).getTextContent().trim();

            if (!m_turnStartSigilRegistry.containsKey(sigilName))
            {
                m_turnStartSigilRegistry.put(sigilName, (TurnStartSigil) instantiateSigil(sigilName));
            }

            result.add(m_turnStartSigilRegistry.get(sigilName));
        }
        return result;
    }

    //build the turn end sigil liste for a animaul
    private ArrayList<TurnEndSigil> buildTurnEndSigils(Element animalElement) throws Exception
    {
        ArrayList<TurnEndSigil> result = new ArrayList<>();
        NodeList sigilNodes = animalElement.getElementsByTagName("turnEndSigil");

        for (int i = 0; i < sigilNodes.getLength(); i++)
        {
            String sigilName = sigilNodes.item(i).getTextContent().trim();

            if (!m_turnEndSigilRegistry.containsKey(sigilName))
            {
                m_turnEndSigilRegistry.put(sigilName, (TurnEndSigil) instantiateSigil(sigilName));
            }

            result.add(m_turnEndSigilRegistry.get(sigilName));
        }
        return result;
    }

    //creat the sigil with class.forname, someone told me to use it :)
    private Object instantiateSigil(String sigilName) throws Exception
    {
        String className = "sigils." + sigilName + "Sigil";//creat the full class name
        Class<?> clazz = Class.forName(className);
        return clazz.getDeclaredConstructor().newInstance();
    }

    //
    //creat the card
    //

    public Animal createAnimal(String id)//i get a string for the name of the card i need to creat
    {
        if (m_xmlLoaded)//true = loaded / false = not loaded
        {
            Animal modele = m_animalCatalog.get(id.toLowerCase());//recherche the id in the dico
            if (modele == null)
            {
                throw new IllegalArgumentException("Animal not know in xml : " + id);
            }
            return new Animal(modele);
        }

        //fallback if no xml bobolo, all sigil liste are emty
        switch (id.toLowerCase())
        {
            case "loup":      return new Animal("Loup",      2, 3, 2, 0, new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
            case "ecureuil":  return new Animal("Ecureuil",  1, 0, 0, 0, new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
            case "hermine":   return new Animal("Hermine",   3, 1, 1, 0, new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
            case "grizzly":   return new Animal("Grizzly",   6, 4, 3, 0, new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
            case "chat":      return new Animal("Chat",      1, 0, 1, 0, new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
            case "coyote":    return new Animal("Coyote",    1, 2, 0, 4, new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
            case "louveteau": return new Animal("Louveteau", 1, 1, 1, 0, new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
            case "punaise":   return new Animal("Punaise",   2, 1, 0, 2, new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
            default:          return null;
        }
    }

    public Obstacle createObstacle(String id)
    {
        if (m_xmlLoaded)
        {
            Obstacle modele = m_obstacleCatalog.get(id.toLowerCase());
            if (modele == null)
            {
                throw new IllegalArgumentException("Obstacle not know in xml : " + id);
            }

            //need copy constructer in obstacle for this to work
            return new Obstacle(modele);
        }

        //fallback cuz no xml
        switch (id.toLowerCase())
        {
            case "rocher": return new Obstacle("Rocher", 5);
            case "sapin":  return new Obstacle("Sapin",  3);
            default:       return null;
        }
    }

    //
    //xml utility, used to not make repetitionne
    //
    private String getText(Element parent, String tag)
    {
        NodeList list = parent.getElementsByTagName(tag);
        if (list.getLength() == 0)
        {
            return "";//tag not found so return emty string
        }
        return list.item(0).getTextContent().trim();
    }

    private int getInt(Element parent, String tag)
    {
        String val = getText(parent, tag);
        if (val.isEmpty())
        {
            return 0;//if emty just return 0
        }
        return Integer.parseInt(val);
    }
}