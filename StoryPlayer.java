import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.SwingUtilities;
import java.awt.Color;
import java.awt.Font;
import java.io.File;

import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;

public class StoryPlayer {
    // Forces JavaFX engine to stay alive after intro1.mp4 closes
    private static final JFXPanel KEEP_ALIVE = new JFXPanel();
    static {
        Platform.setImplicitExit(false);
    }

    JFrame storyFrame;
    JFXPanel jfxPanel;
    JButton skipBtn;
    MediaPlayer player;
    Runnable nextAction;

    public void playStory(String videoPath, Runnable nextAction) {
        this.nextAction = nextAction;
        File file = new File(videoPath);

        if (!file.exists()) {
            System.out.println("MISSING FILE: " + file.getAbsolutePath());
            finishStory();
            return;
        }

        storyFrame = new JFrame("THE SILENT REALM - Story");
        storyFrame.setSize(1200, 674);
        storyFrame.getContentPane().setBackground(Color.BLACK);
        storyFrame.setResizable(false);
        storyFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        storyFrame.setLocationRelativeTo(null);
        storyFrame.setLayout(null);

        // Scaled skip button for 1200x674 window
        skipBtn = new JButton("SKIP >>");
        skipBtn.setBounds(1020, 595, 145, 42);
        skipBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        skipBtn.setBackground(new Color(30, 30, 30));
        skipBtn.setForeground(Color.WHITE);
        skipBtn.setFocusable(false);
        skipBtn.addActionListener(e -> finishStory());
        storyFrame.add(skipBtn);

        // Scaled video panel to fill the upper area cleanly
        jfxPanel = new JFXPanel();
        jfxPanel.setBounds(0, 0, 1200, 585);
        storyFrame.add(jfxPanel);
        storyFrame.setVisible(true);

                Platform.runLater(() -> {
            startVideo(file, videoPath, false);
        });

    }

    void finishStory() {
        Runnable actionToRun = this.nextAction;
        this.nextAction = null;

        Platform.runLater(() -> {
            if (player != null) {
                player.stop();
                player.dispose();
                player = null;
            }
        });

        if (storyFrame != null) {
            storyFrame.dispose();
            storyFrame = null;
        }

        if (actionToRun != null) {
            actionToRun.run();
        }
    }
        void startVideo(File file, String videoPath, boolean muteFallback) {
        try {
            if (player != null) {
                player.dispose();
            }
            Media media = new Media(file.toURI().toString());
            player = new MediaPlayer(media);
            if (muteFallback) {
                player.setMute(true);
            }

            MediaView view = new MediaView(player);
            view.setFitWidth(1200);
            view.setFitHeight(585);
            view.setPreserveRatio(false);

            media.setOnError(() -> {
                System.out.println("MEDIA ERROR (" + videoPath + "): " + media.getError());
                SwingUtilities.invokeLater(this::finishStory);
            });

            player.setOnError(() -> {
                String err = String.valueOf(player.getError());
                System.out.println("PLAYER ERROR (" + videoPath + "): " + err);
                // If it failed due to missing speakers (DirectSoundCreate), retry silently!
                if (!muteFallback && err.contains("DirectSoundCreate")) {
                    startVideo(file, videoPath, true);
                } else {
                    SwingUtilities.invokeLater(this::finishStory);
                }
            });

            jfxPanel.setScene(new Scene(new StackPane(view)));
            player.setOnEndOfMedia(() -> SwingUtilities.invokeLater(this::finishStory));
            player.play();
        } catch (Exception ex) {
            ex.printStackTrace();
            SwingUtilities.invokeLater(this::finishStory);
        }
    }

}