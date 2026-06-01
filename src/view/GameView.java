package view;

import engineContext.Game;
import cardsHierarchy.Card;
import java.util.Scanner;

public class GameView
{
    private Scanner m_scanner;

    public GameView()
    {
        m_scanner = new Scanner(System.in);
    }

    public void start(Game game)
    {
        System.out.println("Another challenger... It has been ages.");

        while (!game.checkVictory())
        {
            displayMatchState(game);

            // Le jeu attend tes commandes
            promptPlayerAction(game);

            // Une fois que tu as tapé "fin", les cartes attaquent
            game.playRound();

            // --- NOUVEAU : Affichage des combats ---
            System.out.println("\n=== RAPPORT DU TOUR ===");
            for(String log : game.getBattleLogs())
            {
                System.out.println(log);
            }
            game.clearBattleLogs(); // On vide l'historique pour le tour suivant
        }

        System.out.println("\n=== PARTIE TERMINÉE ===");
        if (game.getScore() >= 5) {
            System.out.println("Victoire ! Vous avez vaincu l'adversaire.");
        } else {
            System.out.println("Défaite... Votre âme m'appartient.");
        }
    }

    private void displayMatchState(Game game)
    {
        System.out.println("\n================================================");
        System.out.println("Balance (Score) : " + game.getScore() + " (Objectif : 5 ou -5)");
        System.out.println("------------------------------------------------");
        displaySlots(game);
        System.out.println("------------------------------------------------");

        // Affichage de la main
        System.out.println("Votre main :");
        playersContainers.Hand hand = game.getHumanPlayer().getHand();
        for(int i = 0; i < hand.getSize(); i++) {
            Card c = hand.getCard(i);
            System.out.println("  " + i + ". " + c.getName() + " (PV:" + c.getHp() + ")");
        }
        System.out.println("================================================");
    }

    private void displaySlots(Game game)
    {
        // --- NOUVEAU : Affichage de la file d'attente (Intention du Bot) ---
        System.out.print("FILE BOT : ");
        for (int i = 0; i < 4; i++)
        {
            Card c = game.getBotPlayer().getQueueCardAt(i);
            if (c == null) System.out.print("[ vide ] ");
            else System.out.print("[" + c.getName() + " (ATTENTE)] ");
        }
        System.out.println();

        // Affichage de la ligne active du Bot
        System.out.print("BOT      : ");
        for (int i = 0; i < 4; i++)
        {
            Card c = game.getBotPlayer().getCardAt(i);
            if (c == null) System.out.print("[ vide ] ");
            else System.out.print("[" + c.getName() + " (" + c.getHp() + "PV)] ");
        }
        System.out.println("\n------------------------------------------------");

        // Affichage de la ligne du Joueur
        System.out.print("JOUEUR   : ");
        for (int i = 0; i < 4; i++)
        {
            Card c = game.getHumanPlayer().getCardAt(i);
            if (c == null) System.out.print("[ vide ] ");
            else System.out.print("[" + c.getName() + " (" + c.getHp() + "PV)] ");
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
                // Obligation de piocher avant de finir son tour !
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
                    player.drawCardFromStack();
                    System.out.println("Vous avez pioché une carte !");

                    hasDrawnThisTurn = true; // On verrouille la pioche pour ce tour
                    displayMatchState(game);
                }
            }
            else if (parts[0].equals("placer") && parts.length == 3)
            {
                try
                {
                    int cardIndex = Integer.parseInt(parts[1]);
                    int col = Integer.parseInt(parts[2]);

                    // On regarde le coût de la carte pour savoir si on doit demander des sacrifices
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

                    // On passe les infos au modèle (HumanPlayer) qui va faire les calculs
                    player.playCard(cardIndex, col, sacrifices);

                    System.out.println("Carte placée avec succès !");
                    displayMatchState(game); // On rafraîchit l'écran
                }
                catch (NumberFormatException e)
                {
                    System.out.println("Veuillez entrer des numéros valides. (ex: placer 0 2)");
                }
                catch (Exception e)
                {
                    // Si HumanPlayer lève une erreur de logique, on l'affiche ici
                    System.out.println("Erreur : " + e.getMessage());
                }
            }
        }
    }
}