package view;

import cardsHierarchy.*;
import engineContext.Game;

import java.util.ArrayList;
import java.util.Scanner;

public class GameView
{
    private Scanner m_scanner;

    public GameView()
    {
        m_scanner = new Scanner(System.in);
    }

    public boolean start(Game game)
    {
        while (!game.checkVictory())
        {
            displayMatchState(game);
            promptPlayerAction(game);
            game.playRound();

            System.out.println("\n=== RAPPORT DU TOUR ===");
            for(String log : game.getBattleLogs())
            {
                System.out.println(log);
            }
            game.clearBattleLogs();
        }

        System.out.println("\n=== PARTIE TERMINÉE ===");
        if (game.getScore() >= 5)
        {
            System.out.println("Victoire ! Vous avez remporté ce match.");
            return true;
        }
        else
        {
            System.out.println("Défaite... Votre âme m'appartient.");
            return false;
        }
    }

    public String draftNewCard()
    {
        System.out.println("\n=== RÉCOMPENSE DE MATCH ===");
        System.out.println("Vous pouvez ajouter une nouvelle carte à votre deck pour le match final.");

        String[] pool = {"loup", "grizzly", "hermine", "corbeau", "coyote", "louveteau", "moineau", "punaise"};
        java.util.Random rand = new java.util.Random();

        String choice1 = pool[rand.nextInt(pool.length)];
        String choice2 = pool[rand.nextInt(pool.length)];

        // On s'assure de ne pas proposer deux fois la même carte
        while(choice1.equals(choice2))
        {
            choice2 = pool[rand.nextInt(pool.length)];
        }

        System.out.println("1. " + choice1);
        System.out.println("2. " + choice2);

        while(true)
        {
            System.out.print("Tapez 1 ou 2 pour choisir votre nouvelle carte > ");
            String input = m_scanner.nextLine().trim();
            if(input.equals("1")) return choice1;
            if(input.equals("2")) return choice2;
            System.out.println("Saisie invalide.");
        }
    }

    private void displayMatchState(Game game)
    {
        System.out.println("\n================================================");
        System.out.println("Balance (Score) : " + game.getScore() + " (Objectif : 5 ou -5)");

        System.out.println("Os disponibles  : " + game.getHumanPlayer().getBones());

        System.out.println("------------------------------------------------");
        displaySlots(game);
        System.out.println("------------------------------------------------");

        // Affichage de la main
        System.out.println("Votre main :");
        playersContainers.Hand hand = game.getHumanPlayer().getHand();
        for(int i = 0; i < hand.getSize(); i++)
        {
            Card c = hand.getCard(i);
            System.out.println("  " + i + ". " + c.getName() +
                    " (PV:" + c.getHp() +
                    " | ATT:" + c.getAd() +
                    " | Sang:" + c.getBloodCost() +
                    " | Os:" + c.getBoneCost() + ")");
        }
        System.out.println("================================================");
    }

    private void displaySlots(Game game)
    {
        System.out.print("FILE BOT : ");
        for (int i = 0; i < 4; i++)
        {
            Card c = game.getBotPlayer().getQueueCardAt(i);
            if (c == null) System.out.print("[ vide ] ");
            else System.out.print("[" + c.getName() + " (ATTENTE)] ");
        }
        System.out.println();

        System.out.print("BOT      : ");
        for (int i = 0; i < 4; i++)
        {
            Card c = game.getBotPlayer().getCardAt(i);
            if (c == null) System.out.print("[ vide ] ");
            else System.out.print("[" + c.getName() + " (" + c.getHp() + "PV | " + c.getAd() + "ATT)] ");
        }
        System.out.println("\n------------------------------------------------");

        System.out.print("JOUEUR   : ");
        for (int i = 0; i < 4; i++)
        {
            Card c = game.getHumanPlayer().getCardAt(i);
            if (c == null) System.out.print("[ vide ] ");
            else System.out.print("[" + c.getName() + " (" + c.getHp() + "PV | " + c.getAd() + "ATT)] ");
        }
        System.out.println();
    }

    private void promptPlayerAction(Game game)
    {
        boolean turnEnded = false;

        // Le cadenas de la pioche
        boolean hasDrawnThisTurn = false;

        playersContainers.HumanPlayer player = game.getHumanPlayer();

        while (!turnEnded)
        {
            System.out.println("\nActions: [fin] [piocher] [placer <num_carte> <colonne 0-3>]");
            System.out.print("> ");
            String input = m_scanner.nextLine().trim().toLowerCase();
            String[] parts = input.split(" ");

            if (parts.length == 0) continue;

            if (parts[0].equals("fin"))
            {
                if (!hasDrawnThisTurn)
                {
                    System.out.println("Erreur : Vous devez piocher une carte avant de terminer votre tour !");
                }
                else
                {
                    turnEnded = true;
                }
            }
            else if (parts[0].equals("piocher"))
            {
                // On vérifie le cadenas
                if (hasDrawnThisTurn)
                {
                    System.out.println("Erreur : Vous avez déjà pioché ce tour-ci !");
                }
                else
                {
                    if(player.drawCardFromStack()) {
                        System.out.println("Vous avez pioché une carte !");

                        hasDrawnThisTurn = true;
                        displayMatchState(game);
                    }
                    else
                    {
                        System.out.println("Plus de cartes dans la pioche");
                    }
                }
            }
            else if (parts[0].equals("placer") && parts.length == 3)
            {
                try
                {
                    int cardIndex = Integer.parseInt(parts[1]);
                    int col = Integer.parseInt(parts[2]);

                    Card c = player.getHand().getCard(cardIndex);
                    java.util.ArrayList<Integer> sacrifices = new java.util.ArrayList<>();

                    if (c != null && c.getBloodCost() > 0)
                    {
                        System.out.print("Cette carte coûte " + c.getBloodCost() + " sang. Entrez les colonnes à sacrifier (ex: 0 1) > ");
                        String[] sacInputs = m_scanner.nextLine().trim().split(" ");

                        for (int i = 0; i < c.getBloodCost() && i < sacInputs.length; i++)
                        {
                            sacrifices.add(Integer.parseInt(sacInputs[i]));
                        }
                    }

                    player.playCard(cardIndex, col, sacrifices);

                    System.out.println("Carte placée avec succès !");
                    displayMatchState(game);
                }
                catch (NumberFormatException e)
                {
                    System.out.println("Veuillez entrer des numéros valides. (ex: placer 0 2)");
                }
                catch (Exception e)
                {
                    System.out.println("Erreur : " + e.getMessage());
                }
            }
        }
    }

    public void visitSacrificeStone(ArrayList<Animal> deck)
    {
        System.out.println("\n=== PIERRE DE SACRIFICE ===");
        System.out.println("Transférez les pouvoirs d'une carte à une autre (la première sera détruite).");

        for (int i = 0; i < deck.size(); i++)
        {
            Animal a = deck.get(i);
            System.out.println("  " + i + ". " + a.getName() + " (PV:" + a.getHp() + " | ATT:" + a.getAd() + ")");
        }

        System.out.print("Entrez le numéro de la carte à SACRIFIER (-1 pour passer) > ");
        int sacIndex = -1;
        try { sacIndex = Integer.parseInt(m_scanner.nextLine().trim()); } catch (Exception e) {}

        if (sacIndex < 0 || sacIndex >= deck.size()) return;

        System.out.print("Entrez le numéro de la carte qui RECEVRA les pouvoirs > ");
        int recIndex = -1;
        try { recIndex = Integer.parseInt(m_scanner.nextLine().trim()); } catch (Exception e) {}

        if (recIndex < 0 || recIndex >= deck.size() || recIndex == sacIndex)
        {
            System.out.println("Cible invalide. Rituel annulé.");
            return;
        }

        Animal sacrificed = deck.get(sacIndex);
        Animal receiver = deck.get(recIndex);

        receiver.absorbSigils(sacrificed);
        deck.remove(sacrificed);

        System.out.println("\n[Rituel terminé] -> Votre " + receiver.getName() + " a absorbé les pouvoirs !");
    }
}