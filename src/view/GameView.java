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
        System.out.print("BOT    : ");
        for (int i = 0; i < 4; i++) {
            Card c = game.getBotPlayer().getCardAt(i);
            if (c == null) System.out.print("[ vide ] ");
            else System.out.print("[" + c.getName() + " (" + c.getHp() + "PV)] ");
        }
        System.out.println();

        System.out.print("JOUEUR : ");
        for (int i = 0; i < 4; i++) {
            Card c = game.getHumanPlayer().getCardAt(i);
            if (c == null) System.out.print("[ vide ] ");
            else System.out.print("[" + c.getName() + " (" + c.getHp() + "PV)] ");
        }
        System.out.println();
    }

    private void promptPlayerAction(Game game)
    {
        boolean turnEnded = false;
        playersContainers.HumanPlayer player = game.getHumanPlayer();

        while (!turnEnded) {
            System.out.println("\nActions: [fin] [piocher] [placer <num_carte> <colonne 0-3>]");
            System.out.print("> ");
            String input = m_scanner.nextLine().trim().toLowerCase();
            String[] parts = input.split(" ");

            if (parts.length == 0) continue;

            if (parts[0].equals("fin")) {
                turnEnded = true;
            }
            else if (parts[0].equals("piocher")) {
                player.drawCardFromStack();
                System.out.println("Vous avez pioché une carte !");
            }
            else if (parts[0].equals("placer") && parts.length == 3) {
                try {
                    int cardIndex = Integer.parseInt(parts[1]);
                    int col = Integer.parseInt(parts[2]);

                    Card c = player.getHand().getCard(cardIndex);

                    // On vérifie que la carte existe, que la colonne est valide et que la case est vide
                    if (c != null && col >= 0 && col <= 3 && player.getCardAt(col) == null) {
                        player.setCardAt(col, c);
                        player.getHand().removeCard(c);
                        System.out.println(c.getName() + " placé en colonne " + col);
                    } else {
                        System.out.println("Erreur : Case occupée, carte invalide ou colonne hors limite.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Veuillez entrer des numéros valides. (ex: placer 0 2)");
                }
            } else {
                System.out.println("Commande inconnue.");
            }
        }
    }
}