# RPS-GAME-THE-SILENT-REALM-

A classic Rock-Paper-Scissors desktop game built entirely with core Java Swing components, featuring an adaptive AI opponent powered by a **2nd-Order Markov Chain**.

## Overview

**The Silent Realm** pits you against an intelligent bot that actively learns your habits during a match. Instead of picking moves purely at random, the AI tracks your previous two moves to predict your next choice and counter it in real time.

## Key Features

* **Pure Java GUI:** Built from the ground up using standard `javax.swing` components (`JFrame`, `JButton`, `JLabel`, `JPanel`) with no external UI libraries required.
* **2nd-Order Markov Chain AI:** Analyzes patterns based on the last 2 consecutive moves (`Move[n-2], Move[n-1] -> Move[n]`) to anticipate human tendencies and adapt its strategy as you play.
* **Real-Time Score & Stats:** Instant visual updates for player vs. bot scores, round outcomes, and move history.
* **Lightweight & Portable:** Runs anywhere with a standard Java Runtime Environment (JRE).

## How the 2nd-Order Markov Chain Bot Works

1. **State Tracking:** The bot records your last two moves as a state pair (e.g., `Rock -> Paper`).
2. **Transition Matrix:** Every time you make a third move, the bot increments the frequency count for that specific sequence in a lookup table/matrix.
3. **Prediction & Counter:** When the same two-move sequence appears again, the bot checks which move you statistically favor next and plays the winning counter (e.g., if you usually follow `Rock -> Paper` with `Scissors`, the bot plays `Rock`).
4. **Fallback:** During the opening rounds or when encountering an unseen sequence, the bot falls back to randomized choices until enough behavioral data is gathered.

## Getting Started

### Prerequisites
* Java Development Kit (JDK) 8 or higher

### Running the Game
1. Clone the repository:
   ```bash
   git clone [https://github.com/bluekyro/RPS-GAME-THE-SILENT-REALM-.git](https://github.com/bluekyro/RPS-GAME-THE-SILENT-REALM-.git)
