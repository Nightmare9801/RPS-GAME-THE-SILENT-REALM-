import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import javax.swing.JOptionPane;
import java.util.Random;
import java.util.Arrays;
import java.io.File;

public class RPS_life extends StoryPlayer 
{
    JFrame win;
    JLabel bg;
    JButton hd;
    int old[] = new int[2];
    int crnt, bot;

    // Helper method to resize images smoothly to match new component sizes
    ImageIcon scaleIcon(String path, int width, int height) {
        ImageIcon raw = new ImageIcon(path);
        Image scaled = raw.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }

    ImageIcon[] btni = {
        scaleIcon("image1/rockbtn.png", 67, 61),
        scaleIcon("image1/papbtn.png", 67, 61),
        scaleIcon("image1/scibtn.png", 67, 61)
    };

    ImageIcon[] healthBgs = {
        scaleIcon("image1/bg.png", 1200, 674),
        scaleIcon("image1/bg1.png", 1200, 674),
        scaleIcon("image1/bg2.png", 1200, 674)
    };
    ImageIcon homeBgIcon = scaleIcon("image1/home_bg.png", 1200, 674);
    ImageIcon instrucBgIcon = scaleIcon("image1/instruction.png", 1200, 674);

    JButton[] dis1 = new JButton[2];
    double[][] graph = new double[9][3];
    Random rnd = new Random();
    int turn = 1, row = 0, totalMatches = 10, playerScore = 0, botScore = 0;
    JButton startBtn, storyBtn, instrucBtn;
    JButton btn10, btn20, backFromMatchBtn;
    JLabel instrucBox;
    JButton backFromInstrucBtn;
    JButton bt[] = new JButton[3];

    public RPS_life() {
        Arrays.fill(old, 0);
        win = new JFrame();

        // Heading (Scaled to 1200x674)
        hd = new JButton();
        hd.setBounds(400, 46, 400, 55);
        hd.setFont(new Font("SansSerif", Font.BOLD, 16));
        hd.setBackground(new Color(0, 0, 0));
        hd.setForeground(new Color(255, 255, 255));
        hd.setText("THE SILENT REALM");
        hd.setFocusable(false);
        hd.setVisible(false);
        win.add(hd);

        // Window setup
        win.setSize(1200, 674);
        win.setResizable(false);
        win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        win.setTitle("THE SILENT REALM:");
        win.setIconImage((new ImageIcon("image1/ico.png")).getImage());
        win.setLocationRelativeTo(null);
        win.setLayout(null);

        loadingMenu();
        createEntryPanel();
        createInstructionPanel();
        display();
        createbtn();

        setMatchSelectVisible(false);
        setInstructionVisible(false);
        setGameVisible(false);

        // Background (starts with Home Screen artwork)
        bg = new JLabel();
        bg.setIcon(homeBgIcon);
        bg.setBounds(0, 0, 1200, 674);
        bg.setVerticalAlignment(JLabel.TOP);
        bg.setHorizontalAlignment(JLabel.LEFT);
        win.add(bg);
    }

    // Home screen functions
    public void openHome() {
        showHomeScreen();
        win.setVisible(true);
    }

    public void startIntro() {
        win.setVisible(false);
        playStory("image1/vedio/intro1.mp4", () -> {
            showHomeScreen();
            win.setVisible(true);
        });
    }

    public void startwin() {
        playStory("image1/vedio/win1.mp4", () -> {
            win.setVisible(true);
            showGameOver("YOU WON THE MATCH!\nFinal Score - You: " + playerScore + " | ENTITY: " + botScore);
        });
    }

    public void startlose() {
        playStory("image1/vedio/lose.mp4", () -> {
            win.setVisible(true);
            showGameOver("ENTITY WON THE MATCH!\nFinal Score - You: " + playerScore + " | ENTITY: " + botScore);
        });
    }

    void showHomeScreen() {
        setGameVisible(false);
        setMatchSelectVisible(false);
        setInstructionVisible(false);
        hd.setVisible(false);
        bg.setIcon(homeBgIcon);
        setHomeVisible(true);
        win.repaint();
    }

    void setHomeVisible(boolean visible) {
        startBtn.setVisible(visible);
        storyBtn.setVisible(visible);
        instrucBtn.setVisible(visible);
    }

    void setMatchSelectVisible(boolean visible) {
        btn10.setVisible(visible);
        btn20.setVisible(visible);
        backFromMatchBtn.setVisible(visible);
    }

    void loadingMenu() {
        Font menuFont = new Font("SansSerif", Font.BOLD, 16);

        // Start button
        startBtn = new JButton("START GAME");
        startBtn.setBounds(467, 380, 266, 50);
        startBtn.setFont(menuFont);
        startBtn.setBackground(new Color(20, 15, 15));
        startBtn.setForeground(new Color(255, 220, 180));
        startBtn.setFocusable(false);
        startBtn.addActionListener(e -> {
            setHomeVisible(false);
            bg.setIcon(healthBgs[0]);
            hd.setText("SELECT MATCHES :");
            hd.setVisible(true);
            setMatchSelectVisible(true);
            win.repaint();
        });
        win.add(startBtn);

        // Story button
        storyBtn = new JButton("PLAY-STORY");
        storyBtn.setBounds(467, 445, 266, 50);
        storyBtn.setFont(menuFont);
        storyBtn.setBackground(new Color(20, 15, 15));
        storyBtn.setForeground(new Color(255, 220, 180));
        storyBtn.setFocusable(false);
        storyBtn.addActionListener(e -> startIntro());
        win.add(storyBtn);

        // Instructions button
        instrucBtn = new JButton("INSTRUCTIONS:");
        instrucBtn.setBounds(467, 510, 266, 50);
        instrucBtn.setFont(menuFont);
        instrucBtn.setBackground(new Color(20, 15, 15));
        instrucBtn.setForeground(new Color(255, 220, 180));
        instrucBtn.setFocusable(false);
        instrucBtn.addActionListener(e -> {
            setHomeVisible(false);
            bg.setIcon(instrucBgIcon);
            hd.setVisible(false);
            setInstructionVisible(true);
            win.repaint();
        });
        win.add(instrucBtn);
    }

    void createEntryPanel() {
        Font matchFont = new Font("SansSerif", Font.BOLD, 16);

        btn10 = new JButton("10 MATCHES");
        btn10.setBounds(307, 245, 240, 86);
        btn10.setFont(matchFont);
        btn10.setBackground(new Color(0, 0, 0));
        btn10.setForeground(new Color(255, 255, 255));
        btn10.setFocusable(false);
        btn10.addActionListener(e -> startGame(10));
        win.add(btn10);

        btn20 = new JButton("20 MATCHES");
        btn20.setBounds(653, 245, 240, 86);
        btn20.setFont(matchFont);
        btn20.setBackground(new Color(0, 0, 0));
        btn20.setForeground(new Color(255, 255, 255));
        btn20.setFocusable(false);
        btn20.addActionListener(e -> startGame(20));
        win.add(btn20);

        backFromMatchBtn = new JButton("<< BACK");
        backFromMatchBtn.setBounds(500, 380, 200, 49);
        backFromMatchBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        backFromMatchBtn.setBackground(new Color(20, 20, 20));
        backFromMatchBtn.setForeground(Color.WHITE);
        backFromMatchBtn.setFocusable(false);
        backFromMatchBtn.addActionListener(e -> showHomeScreen());
        win.add(backFromMatchBtn);
    }

    void setInstructionVisible(boolean visible) {
        backFromInstrucBtn.setVisible(visible);
    }

    void createInstructionPanel() {
        backFromInstrucBtn = new JButton("<< BACK TO HOME");
        backFromInstrucBtn.setBounds(467, 585, 266, 47);
        backFromInstrucBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
        backFromInstrucBtn.setBackground(new Color(20, 15, 15));
        backFromInstrucBtn.setForeground(new Color(255, 220, 180));
        backFromInstrucBtn.setFocusable(false);
        backFromInstrucBtn.addActionListener(e -> showHomeScreen());
        win.add(backFromInstrucBtn);
    }

    void updateHealthBackground() {
        int damageLead = botScore - playerScore;
        int criticalThreshold = Math.max(3, totalMatches / 3);
        if (damageLead >= criticalThreshold) {
            bg.setIcon(healthBgs[2]);
        } else if (damageLead >= 1) {
            bg.setIcon(healthBgs[1]);
        } else {
            bg.setIcon(healthBgs[0]);
        }
    }

    void startGame(int matches) {
        totalMatches = matches;
        turn = 1;
        playerScore = 0;
        botScore = 0;
        Arrays.fill(old, 0);
        for (int r = 0; r < 9; r++) {
            Arrays.fill(graph[r], 0.0);
        }
        dis1[0].setIcon(null);
        dis1[1].setIcon(null);
        setMatchSelectVisible(false);
        setGameVisible(true);
        bg.setIcon(healthBgs[0]);
        hd.setVisible(true);
        hd.setText("ROUND 1/" + totalMatches + " | YOU: 0 ENTITY: 0");
        win.repaint();
    }

    void setGameVisible(boolean visible) {
        dis1[0].setVisible(visible);
        dis1[1].setVisible(visible);
        for (int i = 0; i < 3; i++) {
            bt[i].setVisible(visible);
        }
    }

    void createbtn() {
        // Scaled from {185, 375, 575} on 900px width to 1200px width
        int bc[] = {247, 500, 767};
        for (int i = 0; i < 3; i++) {
            bt[i] = new JButton();
            bt[i].setBounds(bc[i], 368, 200, 184);
            bt[i].setOpaque(false);
            bt[i].setContentAreaFilled(false);
            bt[i].setBorderPainted(false);
            bt[i].setFocusPainted(false);
            final int i1 = i;
            bt[i].addActionListener(e -> {
                crnt = i1;
                dis1[1].setIcon(btni[i1]);
                calculate(i1);
                win.repaint();
            });
            win.add(bt[i]);
        }
    }

    void display() {
        dis1[0] = new JButton();
        dis1[0].setBounds(933, 123, 67, 61);
        dis1[0].setBackground(new Color(10, 10, 10));
        win.add(dis1[0]);

        dis1[1] = new JButton();
        dis1[1].setBounds(120, 257, 67, 61);
dis1[1].setBackground(new Color(10, 10, 10));
win.add(dis1[1]);
}
void showGameOver(String message) {
String options[] = {"RESTART", "HOME", "EXIT"};
int choice = JOptionPane.showOptionDialog(win, message + "\n\nWhat would you like to do?", "RPS-LIFE - GAME OVER", JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);
if (choice == 0)
restartGame();
else if (choice == 1)
showHomeScreen();
else
System.exit(0);
}
void restartGame() {
setGameVisible(false);
bg.setIcon(healthBgs[0]);
hd.setText("SELECT MATCHES :");
hd.setVisible(true);
setMatchSelectVisible(true);
win.setVisible(true);
win.repaint();
}
double win_check() {
if ((crnt == 0 && bot == 1) || crnt == bot) return 1.0;
if ((crnt == 1 && bot == 2) || crnt == bot) return 1.0;
if ((crnt == 2 && bot == 0) || crnt == bot) return 1.0;
return -0.5;
}
void updateScore() {
if (crnt == bot) {
// Tie
} else if ((crnt == 0 && bot == 2) || (crnt == 1 && bot == 0) || (crnt == 2 && bot == 1))
playerScore++;
else
botScore++;
updateHealthBackground();
hd.setText("ROUND " + Math.min(turn, totalMatches) + "/" + totalMatches + " | YOU: " + playerScore + " ENTITY: " + botScore);
}
void checkMatchEnd() {
if (turn > totalMatches) {
if (playerScore > botScore) {
win.setVisible(false);
startwin();
} else if (botScore > playerScore) {
win.setVisible(false);
startlose();
} else {
showGameOver("IT'S A TIE!\nFinal Score - You: " + playerScore + " | ENTITY: " + botScore);
}
}
}
void calculate(int cell) {
if (turn == 1) {
bot = rnd.nextInt(3);
dis1[0].setIcon(btni[bot]);
updateScore();
turn++;
old[0] = cell;
checkMatchEnd();
return;
}
if (turn == 2) {
bot = rnd.nextInt(3);
dis1[0].setIcon(btni[bot]);
updateScore();
turn++;
old[1] = cell;
checkMatchEnd();
return;
}
bot = predict(old);
dis1[0].setIcon(btni[bot]);
store_data(win_check());
updateScore();
old[0] = old[1];
old[1] = crnt;
turn++;
checkMatchEnd();
}
void store_data(double data) {
row = (old[0] * 3) + old[1];
graph[row][bot] += data / turn;
}
int predict(int po[]) {
int currentRow = (po[0] * 3) + po[1];
int p = rnd.nextInt(3);
double max = 0.0;
for (int col = 0; col < 3; col++) {
if (graph[currentRow][col] > max) {
max = graph[currentRow][col];
p = col;
}
}
return p;
}
public static void main(String args[]) {
System.setProperty("java.library.path", new File("javafx-sdk/bin").getAbsolutePath());
RPS_life ob = new RPS_life();
ob.openHome();
}
}