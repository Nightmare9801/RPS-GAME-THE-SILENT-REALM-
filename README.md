RPS-GAME-THE-SILENT-REALM-

A classic Rock-Paper-Scissors desktop game built entirely in core Java Swing, featuring an AI opponent that actually learns how you play using a 2nd-Order Markov Chain.

Overview

Most Rock-Paper-Scissors bots just pick moves at random. The Silent Realm does the opposite—it pays attention to your habits as the match goes on. By watching your last two moves, the AI tries to guess what you're going to throw next and counter it before you even click.

What’s Inside

• Pure Java UI: Built from scratch using standard javax.swing components (JFrame, JButton, JLabel, JPanel), so you don't need any third-party UI libraries to run it.

• Pattern-Learning AI: Uses a 2nd-Order Markov Chain to track sequences of two consecutive moves (Move[n-2], Move[n-1] -> Move[n]) and spot predictable human habits.

• Live Score & Match Tracking: Keeps an instant running tally of wins, losses, round results, and your move history.

• Lightweight & Portable: Runs smoothly on any machine that has a standard Java Runtime Environment (JRE) installed.


How the AI Thinks

1. Watching Your Patterns: The bot keeps track of your last two moves as a pair (for example, Rock -> Paper).
2. Updating the Odds: Every time you make a third move, the bot logs that specific three-move combo in a lookup matrix to remember what you tend to do next.
3. Making the Counter: The next time you play that same two-move combo, the bot checks its notes to see your favorite follow-up and throws the winning counter. (If you usually follow Rock -> Paper with Scissors, it's going to throw Rock.)
4. Opening Rounds: At the start of a game—or if you pull off a combo it hasn't seen yet—the bot plays randomly until it gathers enough data on you.

Getting Started


What You Need

• Java Development Kit (JDK) 8 or higher

How to Run It

1. Clone this repository to your machine:

bash: git clone https://github.com/bluekyro/RPS-GAME-THE-SILENT-REALM-.git
Use code with caution.

2. Navigate into the project folder, compile the Java files, and run the main class.
3. you can also download the full game version from drive: https://drive.google.com/drive/folders/10uFT2ENqFP9cUe0tQ_zwmUWz3MvN-IFx?usp=sharing   ; don't not consider it out of the GNU licence it fall under it ~kyro
