import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Collections;

public class MyOverlay extends JPanel implements Serializable {
    private ArrayList<DataManager> gamesSaved;
    private DataManager dataManager;
    private JPanel lifePanel;
    private JPanel timerPanel;
    private JPanel pointsPanel;
    private JPanel wrapperPanel;
    private final JLabel lifeLabel = new JLabel("Life : ");
    private final JLabel timeLabel = new JLabel("Time : ");
    private final JLabel pointsLabel = new JLabel("Points : ");
    private JLabel lifeCount = new JLabel("3");
    private JLabel timeCount = new JLabel("00:00");
    private JLabel pointsCount = new JLabel("0");

    public MyOverlay(GameWindow gameWindow) {
        setLayout(new BorderLayout());
        JButton exitButton = new JButton("EXIT");

        dataManager = new DataManager(pointsCount.getText(),timeCount.getText(),lifeCount.getText());
        Font pixelFont = null;
        try {
            pixelFont = Font.createFont(Font.TRUETYPE_FONT, new File("Assets/Fonts/thal.ttf"));
            pixelFont = pixelFont.deriveFont(36f);
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
        }
        if (pixelFont != null) {
            lifeLabel.setFont(pixelFont);
            timeLabel.setFont(pixelFont);
            pointsLabel.setFont(pixelFont);
            lifeCount.setFont(pixelFont);
            timeCount.setFont(pixelFont);
            pointsCount.setFont(pixelFont);
            exitButton.setFont(pixelFont.deriveFont(24f));
        }
        exitButton.setBackground(new Color(0xE4BB81));
        exitButton.setForeground(new Color(0x2B1F1C));
        exitButton.setFocusPainted(false);
        exitButton.setBorder(new LineBorder(new Color(0xA86E1D), 2));


        exitButton.addActionListener(e -> {
            GameLogic.freezeAll();
            String playersName = JOptionPane.showInputDialog(null,"What should we call you?","Name caller",JOptionPane.QUESTION_MESSAGE);
            dataManager.setName(playersName);
            try {
                FileInputStream fileInputStream = new FileInputStream("Assets/Data/GameData.ser");
                ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
                gamesSaved = (ArrayList<DataManager>) objectInputStream.readObject();
                objectInputStream.close();
                fileInputStream.close();
            } catch (IOException | ClassNotFoundException e2) {
                gamesSaved = new ArrayList<>();
            }
            FileOutputStream fileOutputStream = null;
            try {
                fileOutputStream = new FileOutputStream("Assets/Data/GameData.ser");
            } catch (FileNotFoundException ex) {
                throw new RuntimeException(ex);
            }
            ObjectOutputStream objectOutputStream = null;
            gamesSaved.add(dataManager);
            Collections.sort(gamesSaved);

            try {
                objectOutputStream = new ObjectOutputStream(fileOutputStream);
                objectOutputStream.writeObject(gamesSaved);
                objectOutputStream.close();
                fileOutputStream.close();
                System.out.println(dataManager);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }

            System.out.println("Object info saved!");

            gameWindow.dispose();
            SwingUtilities.invokeLater(() -> new MenuWindow());
        });

        lifePanel = new JPanel();
        timerPanel = new JPanel();
        pointsPanel = new JPanel();

        lifeLabel.setForeground(new Color(0xB3AFBB));
        timeLabel.setForeground(new Color(0xB3AFBB));
        pointsLabel.setForeground(new Color(0xB3AFBB));
        lifeCount.setForeground(new Color(0xB3AFBB));
        timeCount.setForeground(new Color(0xB3AFBB));
        pointsCount.setForeground(new Color(0xB3AFBB));

        lifePanel.add(exitButton);
        lifePanel.add(lifeLabel);
        lifePanel.add(lifeCount);
        timerPanel.add(timeLabel);
        timerPanel.add(timeCount);
        pointsPanel.add(pointsLabel);
        pointsPanel.add(pointsCount);

        lifePanel.setBackground(new Color(0x100D1B));
        timerPanel.setBackground(new Color(0x100D1B));
        pointsPanel.setBackground(new Color(0x100D1B));

        wrapperPanel = new JPanel(new BorderLayout());

        wrapperPanel.add(lifePanel, BorderLayout.WEST);
        wrapperPanel.add(timerPanel, BorderLayout.CENTER);
        wrapperPanel.add(pointsPanel, BorderLayout.EAST);



        add(wrapperPanel, BorderLayout.NORTH);
    }
    public void setLifeCount(int lifeCount) {
        this.lifeCount.setText(lifeCount+"");
        dataManager.setLifesLeft(lifeCount);
    }
    public int getLifeCount() {
        return Integer.parseInt(lifeCount.getText());
    }
    public JLabel getTimeCount() {
        return timeCount;
    }
    public void setTimeCount(int min,int sec) {
        String timeFormat = String.format("%02d:%02d", min, sec);
        timeCount.setText(timeFormat);
        dataManager.setTime(timeFormat);
    }
    public void setPointsCount(int pointsCount) {
        this.pointsCount.setText(pointsCount+"");
        dataManager.setPoints(pointsCount);
    }
    public int getPointsCount() {
        return Integer.parseInt(pointsCount.getText());

    }
}
