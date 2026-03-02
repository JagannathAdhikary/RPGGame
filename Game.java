import character.*;
import behaviors.weapon.*;
import behaviors.shield.*;

import java.util.Scanner;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;

public class Game {
    static WeaponBehavior[] weapons = {new Sword(), new Axe(), new Bow(), new Dagger(), new Staff()};
    static ShieldBehavior[] shields = {new ShieldBlock(), new MagicBarrier(), new DodgeRoll()};
    static String[] weaponNames = {"Sword", "Axe", "Bow", "Dagger", "Staff"};
    static String[] shieldNames = {"Shield Block", "Magic Barrier", "Dodge Roll"};
    
    static int p1WeaponIndex = 0;
    static int p2WeaponIndex = 0;
    
    static boolean p1Attacking = false;
    static boolean p2Attacking = false;
    
    static boolean p1Defending = false;
    static boolean p2Defending = false;
    static String p1DefenseType = "";
    static String p2DefenseType = "";
    
    static JTextArea gameStatusArea;
    
    static GameCharacter player1;
    static GameCharacter player2;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== RPG BATTLE GAME ===\n");
        
        displayRules();
        
        System.out.println("\nPress Enter to start the game...");
        scanner.nextLine();
        
        // Player 1 setup
        System.out.print("Player 1 - Enter your name: ");
        String p1Name = scanner.nextLine();
        if (p1Name.trim().isEmpty()) p1Name = "Player1";
        System.out.println("Player 1 - Choose your character:");
        System.out.println("1. Knight (Sword)  2. Archer (Bow)  3. Wizard (Staff)");
        System.out.print("Enter choice (1-3): ");
        int p1Choice = scanner.nextInt();
        scanner.nextLine(); // consume newline
        player1 = createCharacter(p1Choice, p1Name);
        p1WeaponIndex = getDefaultWeaponIndex(p1Choice);
        
        // Player 2 setup
        System.out.print("\nPlayer 2 - Enter your name: ");
        String p2Name = scanner.nextLine();
        if (p2Name.trim().isEmpty()) p2Name = "Player2";
        System.out.println("Player 2 - Choose your character:");
        System.out.println("1. Knight (Sword)  2. Archer (Bow)  3. Wizard (Staff)");
        System.out.print("Enter choice (1-3): ");
        int p2Choice = scanner.nextInt();
        player2 = createCharacter(p2Choice, p2Name);
        p2WeaponIndex = getDefaultWeaponIndex(p2Choice);
        
        // Set opponents
        player1.setOpponent(player2);
        player2.setOpponent(player1);
        
        scanner.close();
        
        System.out.println("\n=== BATTLE BEGINS ===");
        System.out.println(">> Keep the game window focused to play!");
        printControls();
        
        // Create game window for real-time input
        JFrame frame = new JFrame("⚔️ RPG BATTLE ARENA ⚔️");
        frame.setSize(750, 550);
        frame.setLocationRelativeTo(null); // Center on screen
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        gameStatusArea = new JTextArea();
        gameStatusArea.setEditable(false);
        gameStatusArea.setFont(new Font("Monospaced", Font.BOLD, 16));
        gameStatusArea.setBackground(new Color(20, 20, 35));
        gameStatusArea.setForeground(new Color(0, 255, 150));
        gameStatusArea.setMargin(new Insets(20, 20, 20, 20));
        frame.add(new JScrollPane(gameStatusArea));
        
        updateStatus(gameStatusArea);
        
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                char command = Character.toLowerCase(e.getKeyChar());
                handleCommand(command, gameStatusArea);
            }
        });
        
        frame.setVisible(true);
        frame.requestFocus();
    }
    
    static void handleCommand(char command, JTextArea statusArea) {
        switch (command) {
            // Player 1 controls
            case 'q': // P1 Attack
                System.out.println("\n>> Player 1 attacks!");
                p1Attacking = true;
                updateStatus(statusArea);
                new Thread(() -> {
                    try {
                        Thread.sleep(1500); // 1.5 sec delay to allow defense
                        player1.attack();
                        p1Attacking = false;
                        updateStatus(statusArea);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }).start();
                return; // Don't update status again below
            case 'w': // P1 Change weapon
                p1WeaponIndex = (p1WeaponIndex + 1) % 5;
                player1.setWeapon(weapons[p1WeaponIndex]);
                System.out.println(">> Player 1 switched to: " + weaponNames[p1WeaponIndex]);
                break;
            case 'a': // P1 Shield Block
                System.out.println(">> Player 1 uses Shield Block!");
                applyShieldAsync(player1, shields[0], 1, "Shield Block", statusArea);
                break;
            case 's': // P1 Magic Barrier
                System.out.println(">> Player 1 uses Magic Barrier!");
                applyShieldAsync(player1, shields[1], 1, "Magic Barrier", statusArea);
                break;
            case 'd': // P1 Dodge Roll
                System.out.println(">> Player 1 uses Dodge Roll!");
                applyShieldAsync(player1, shields[2], 1, "Dodge Roll", statusArea);
                break;
                
            // Player 2 controls
            case 'p': // P2 Attack
                System.out.println("\n>> Player 2 attacks!");
                p2Attacking = true;
                updateStatus(statusArea);
                new Thread(() -> {
                    try {
                        Thread.sleep(1500); // 1.5 sec delay to allow defense
                        player2.attack();
                        p2Attacking = false;
                        updateStatus(statusArea);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }).start();
                return; // Don't update status again below
            case 'o': // P2 Change weapon
                p2WeaponIndex = (p2WeaponIndex + 1) % 5;
                player2.setWeapon(weapons[p2WeaponIndex]);
                System.out.println(">> Player 2 switched to: " + weaponNames[p2WeaponIndex]);
                break;
            case 'k': // P2 Shield Block
                System.out.println(">> Player 2 uses Shield Block!");
                applyShieldAsync(player2, shields[0], 2, "Shield Block", statusArea);
                break;
            case 'l': // P2 Magic Barrier
                System.out.println(">> Player 2 uses Magic Barrier!");
                applyShieldAsync(player2, shields[1], 2, "Magic Barrier", statusArea);
                break;
            case ';': // P2 Dodge Roll
                System.out.println(">> Player 2 uses Dodge Roll!");
                applyShieldAsync(player2, shields[2], 2, "Dodge Roll", statusArea);
                break;
                
            case 'x': // Exit
                System.out.println("Game Over!");
                System.exit(0);
                return;
                
            case 'h': // Help
                printControls();
                break;
                
            default:
                return; // Don't update status for invalid keys
        }
        updateStatus(statusArea);
    }
    
    static String capturePlayerDisplay(GameCharacter player) {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        System.setOut(new PrintStream(baos));
        player.display();
        System.setOut(originalOut);
        return baos.toString().trim();
    }
    
    static void updateStatus(JTextArea statusArea) {
        String p1Status = capturePlayerDisplay(player1);
        String p2Status = capturePlayerDisplay(player2);
        
        String p1AttackIndicator = p1Attacking ? "⚔️  >>> ATTACKING! <<<  ⚔️" : "";
        String p2AttackIndicator = p2Attacking ? "⚔️  >>> ATTACKING! <<<  ⚔️" : "";
        String p1DefenseIndicator = p1Defending ? "🛡️  <<< DEFENDING: " + p1DefenseType + " >>>  🛡️" : "";
        String p2DefenseIndicator = p2Defending ? "🛡️  <<< DEFENDING: " + p2DefenseType + " >>>  🛡️" : "";
        
        StringBuilder sb = new StringBuilder();
        sb.append("\n");
        sb.append("  ╔════════════════════════════════════════════════════════════════╗\n");
        sb.append("  ║                    ⚔️  RPG BATTLE ARENA  ⚔️                     ║\n");
        sb.append("  ╠════════════════════════════════════════════════════════════════╣\n");
        sb.append("  ║                                                                ║\n");
        sb.append("  ║   PLAYER 1                                                     ║\n");
        sb.append("  ║   ").append(String.format("%-61s", p1Status)).append("║\n");
        sb.append("  ║   Weapon: ").append(String.format("%-53s", weaponNames[p1WeaponIndex])).append("║\n");
        sb.append("  ║   ").append(String.format("%-61s", p1AttackIndicator)).append("║\n");
        sb.append("  ║   ").append(String.format("%-61s", p1DefenseIndicator)).append("║\n");
        sb.append("  ║                                                                ║\n");
        sb.append("  ╠════════════════════════════════════════════════════════════════╣\n");
        sb.append("  ║                                                                ║\n");
        sb.append("  ║   PLAYER 2                                                     ║\n");
        sb.append("  ║   ").append(String.format("%-61s", p2Status)).append("║\n");
        sb.append("  ║   Weapon: ").append(String.format("%-53s", weaponNames[p2WeaponIndex])).append("║\n");
        sb.append("  ║   ").append(String.format("%-61s", p2AttackIndicator)).append("║\n");
        sb.append("  ║   ").append(String.format("%-61s", p2DefenseIndicator)).append("║\n");
        sb.append("  ║                                                                ║\n");
        sb.append("  ╠════════════════════════════════════════════════════════════════╣\n");
        sb.append("  ║  PLAYER 1: [Q] Attack | [W] Weapon | [A][S][D] Defense         ║\n");
        sb.append("  ║  PLAYER 2: [P] Attack | [O] Weapon | [K][L][;] Defense         ║\n");
        sb.append("  ║                     [H] Help  |  [X] Exit                      ║\n");
        sb.append("  ╚════════════════════════════════════════════════════════════════╝\n");
        statusArea.setText(sb.toString());
    }
    
    static String getPlayerStatus(GameCharacter player, String name, int weaponIndex) {
        return name + " | Weapon: " + weaponNames[weaponIndex];
    }
    
    static GameCharacter createCharacter(int choice, String name) {
        switch (choice) {
            case 1: return new Knight(name);
            case 2: return new Archer(name);
            case 3: return new Wizard(name);
            default: 
                System.out.println("Invalid choice, defaulting to Knight");
                return new Knight(name);
        }
    }
    
    static int getDefaultWeaponIndex(int characterChoice) {
        switch (characterChoice) {
            case 1: return 0; // Knight - Sword
            case 2: return 2; // Archer - Bow
            case 3: return 4; // Wizard - Staff
            default: return 0;
        }
    }
    
    static void applyShieldAsync(GameCharacter character, ShieldBehavior shield, int playerNum, String defenseType, JTextArea statusArea) {
        new Thread(() -> {
            try {
                if (playerNum == 1) {
                    p1Defending = true;
                    p1DefenseType = defenseType;
                } else {
                    p2Defending = true;
                    p2DefenseType = defenseType;
                }
                updateStatus(statusArea);
                character.applyShield(shield);
                if (playerNum == 1) {
                    p1Defending = false;
                    p1DefenseType = "";
                } else {
                    p2Defending = false;
                    p2DefenseType = "";
                }
                updateStatus(statusArea);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }
    
    static void displayRules() {
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                       GAME RULES                             ║");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Each player starts with 100% health                      ║");
        System.out.println("║  2. Attack your opponent to reduce their health              ║");
        System.out.println("║  3. When attacked, you have 1.5 seconds to defend!           ║");
        System.out.println("║  4. Defense reduces damage taken:                            ║");
        System.out.println("║     - Shield Block: Reduces damage by 50%                    ║");
        System.out.println("║     - Magic Barrier: Reduces damage by 70%                   ║");
        System.out.println("║     - Dodge Roll: Chance to avoid damage completely          ║");
        System.out.println("║  5. You can switch between 5 weapons during battle           ║");
        System.out.println("║  6. First player to reduce opponent's health to 0 wins!      ║");
        System.out.println("╠══════════════════════════════════════════════════════════════╣");
        System.out.println("║  WEAPONS: Sword, Axe, Bow, Dagger, Staff                     ║");
        System.out.println("║  Each weapon has different damage values                     ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
    }
    
    static void printControls() {
        System.out.println("\n╔════════════════════════════════════════════════╗");
        System.out.println("║              GAME CONTROLS                     ║");
        System.out.println("╠════════════════════════════════════════════════╣");
        System.out.println("║  PLAYER 1          │  PLAYER 2                 ║");
        System.out.println("╠════════════════════╪═══════════════════════════╣");
        System.out.println("║  Q - Attack        │  P - Attack               ║");
        System.out.println("║  W - Change Weapon │  O - Change Weapon        ║");
        System.out.println("║  A - Shield Block  │  K - Shield Block         ║");
        System.out.println("║  S - Magic Barrier │  L - Magic Barrier        ║");
        System.out.println("║  D - Dodge Roll    │  ; - Dodge Roll           ║");
        System.out.println("╠════════════════════════════════════════════════╣");
        System.out.println("║  H - Help    │    X - Exit Game                ║");
        System.out.println("╚════════════════════════════════════════════════╝");
    }
}
