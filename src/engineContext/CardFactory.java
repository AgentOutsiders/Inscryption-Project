package engineContext;

import cardsHierarchy.Animal;
import cardsHierarchy.Obstacle;
import sigils.*;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class CardFactory
{
    private final Map<String, Animal> m_animalCatalog;
    private final Map<String, Obstacle> m_obstacleCatalog;

    private final Map<String, AttackSigil> m_attackSigilRegistry;
    private final Map<String, SacrificeSigil> m_sacrificeSigilRegistry;
    private final Map<String, DamageDealtSigil> m_damageDealtSigilRegistry;
    private final Map<String, DefenseSigil> m_defenseSigilRegistry;
    private final Map<String, TurnStartSigil> m_turnStartSigilRegistry;
    private final Map<String, TurnEndSigil> m_turnEndSigilRegistry;

    private boolean m_xmlLoaded;

    public CardFactory()
    {
        m_animalCatalog = new HashMap<>();
        m_obstacleCatalog = new HashMap<>();

        m_attackSigilRegistry = new HashMap<>();
        m_sacrificeSigilRegistry = new HashMap<>();
        m_damageDealtSigilRegistry = new HashMap<>();
        m_defenseSigilRegistry = new HashMap<>();
        m_turnStartSigilRegistry = new HashMap<>();
        m_turnEndSigilRegistry = new HashMap<>();


        m_xmlLoaded = false;

        try
        {
            loadXML();
            m_xmlLoaded = true;
        }
        catch (Exception e)
        {
            // Échec du chargement XML.
            m_xmlLoaded = false;
        }
    }

    private void loadXML() throws Exception
    {
        InputStream is = getClass().getClassLoader().getResourceAsStream("cardsHierarchy/CardDef.xml");

        if (is == null)
        {
            throw new RuntimeException("CardDef.xml introuvable dans le classpath.");
        }

        DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document doc = builder.parse(is);
        doc.getDocumentElement().normalize();

        // 1. Chargement des obstacles
        NodeList obstacles = doc.getElementsByTagName("obstacle");
        for (int i = 0; i < obstacles.getLength(); i++)
        {
            Element el = (Element) obstacles.item(i);
            String id = el.getAttribute("id");
            String name = getText(el, "name");
            int hp = getInt(el, "hp");

            m_obstacleCatalog.put(id, new Obstacle(name, hp));
        }

        // 2. Chargement des animaux
        NodeList animals = doc.getElementsByTagName("animal");
        for (int i = 0; i < animals.getLength(); i++)
        {
            Element el = (Element) animals.item(i);
            String id = el.getAttribute("id");
            String name = getText(el, "name");
            int hp = getInt(el, "hp");
            int ad = getInt(el, "ad");
            int blood = getInt(el, "blood");
            int bone = getInt(el, "bone");

            ArrayList<AttackSigil> attackSigils = buildAttackSigils(el);
            ArrayList<SacrificeSigil> sacrificeSigils = buildSacrificeSigils(el);
            ArrayList<DamageDealtSigil> damageDealtSigils = buildDamageDealtSigils(el);
            ArrayList<DefenseSigil> defenseSigils = buildDefenseSigils(el);
            ArrayList<TurnStartSigil> turnStartSigils = buildTurnStartSigils(el);
            ArrayList<TurnEndSigil> turnEndSigils = buildTurnEndSigils(el);


            m_animalCatalog.put(id, new Animal(name, hp, ad, blood, bone, attackSigils, sacrificeSigils, damageDealtSigils, defenseSigils, turnStartSigils, turnEndSigils));
        }
    }

    private ArrayList<AttackSigil> buildAttackSigils(Element animalElement) throws Exception
    {
        ArrayList<AttackSigil> result = new ArrayList<>();
        NodeList sigilNodes = animalElement.getElementsByTagName("attackSigil");

        for (int i = 0; i < sigilNodes.getLength(); i++)
        {
            String sigilName = sigilNodes.item(i).getTextContent().trim();

            if (!m_attackSigilRegistry.containsKey(sigilName))
            {
                m_attackSigilRegistry.put(sigilName, (AttackSigil) instantiateSigil(sigilName));
            }

            result.add(m_attackSigilRegistry.get(sigilName));
        }
        return result;
    }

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

    private Object instantiateSigil(String sigilName) throws Exception
    {
        String className = "sigils." + sigilName + "Sigil";
        Class<?> clazz = Class.forName(className);
        return clazz.getDeclaredConstructor().newInstance();
    }

    public Animal createAnimal(String id)
    {
        if (m_xmlLoaded)
        {
            Animal modele = m_animalCatalog.get(id.toLowerCase());
            if (modele == null)
            {
                throw new IllegalArgumentException("Animal inconnu dans le XML : " + id);
            }
            return new Animal(modele);
        }

        // Si le XML n'a pas pu être chargé
        switch (id.toLowerCase())
        {
            case "loup":      return new Animal("Loup",     2, 3, 2, 0, new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
            case "ecureuil":  return new Animal("Ecureuil", 1, 0, 0, 0, new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
            case "hermine":   return new Animal("Hermine",  3, 1, 1, 0, new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
            case "grizzly":   return new Animal("Grizzly",  6, 4, 3, 0, new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
            case "chat":      return new Animal("Chat",     1, 0, 1, 0, new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
            case "coyote":    return new Animal("Coyote",   1, 2, 0, 4, new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
            case "louveteau": return new Animal("Louveteau",1, 1, 1, 0, new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
            case "punaise":   return new Animal("Punaise",  2, 1, 0, 2, new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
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
                throw new IllegalArgumentException("Obstacle inconnu dans le XML : " + id);
            }

            // ATTENTION : Nécessite un constructeur par copie dans Obstacle !
            return new Obstacle(modele);
        }

        switch (id.toLowerCase())
        {
            case "rocher": return new Obstacle("Rocher", 5);
            case "sapin":  return new Obstacle("Sapin",  3);
            default:       return null;
        }
    }

    // --- UTILITAIRES XML ---

    private String getText(Element parent, String tag)
    {
        NodeList list = parent.getElementsByTagName(tag);
        if (list.getLength() == 0)
        {
            return "";
        }
        return list.item(0).getTextContent().trim();
    }

    private int getInt(Element parent, String tag)
    {
        String val = getText(parent, tag);
        if (val.isEmpty())
        {
            return 0;
        }
        return Integer.parseInt(val);
    }
}