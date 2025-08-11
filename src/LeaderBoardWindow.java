import javax.lang.model.element.Element;
import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class LeaderBoardWindow extends JFrame implements Serializable {

    JList<String> leadersList;
    private DefaultListModel<String> listModel;
    private ArrayList<DataManager> gamesSaved = null;

    public LeaderBoardWindow() throws HeadlessException {
        ImageIcon logo = new ImageIcon("Assets/Icon/PacMan.png");
        setIconImage(logo.getImage());
        setSize(new Dimension(810, 810));
        setTitle("Leaderboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        DataManager dataManager = null;
        setLayout(new BorderLayout());


        Font pixelFont = null;
        try {
            pixelFont = Font.createFont(Font.TRUETYPE_FONT, new File("Assets/Fonts/thal.ttf"));
            pixelFont = pixelFont.deriveFont(24f);
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
        }

        try {
            FileInputStream fileInputStream = new FileInputStream("Assets/Data/GameData.ser");
            ObjectInputStream objectOutputStream = null;
            objectOutputStream = new ObjectInputStream(fileInputStream);
            gamesSaved = (ArrayList<DataManager>) objectOutputStream.readObject();
            objectOutputStream.close();
            fileInputStream.close();

        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        JPanel headlineWrap = new JPanel();
        headlineWrap.setLayout(new BorderLayout());

        listModel = new DefaultListModel<>();


        for (DataManager gameSaved : gamesSaved) {
            listModel.addElement(gameSaved.toString());
        }

        JButton exitButton= new JButton("EXIT");

        JLabel label=new JLabel("Our current leaders :");
        label.setOpaque(true);


        headlineWrap.setFont(pixelFont.deriveFont(48f));
        headlineWrap.setBackground(new Color(0xE4BB81));
        headlineWrap.setForeground(new Color(0x2B1F1C));

        exitButton.setBackground(new Color(0xE4BB81));
        exitButton.setForeground(new Color(0x2B1F1C));
        exitButton.setFocusPainted(false);
        exitButton.setBorder(new LineBorder(new Color(0xA86E1D), 2));

        label.setFont(pixelFont.deriveFont(48f));
        label.setBackground(new Color(0xE4BB81));
        label.setForeground(new Color(0x2B1F1C));

        exitButton.addActionListener(e -> {
            this.dispose();
            SwingUtilities.invokeLater(() -> new MenuWindow());
        });

        label.setHorizontalAlignment(JLabel.CENTER);
        label.setVerticalAlignment(JLabel.CENTER);

        headlineWrap.add(label,BorderLayout.CENTER);
        headlineWrap.setBorder(new LineBorder(new Color(0xA86E1D), 2));

        add(headlineWrap,BorderLayout.NORTH);
        add(exitButton,BorderLayout.SOUTH);
        add(exitButton,BorderLayout.SOUTH);

        leadersList = new JList<>(listModel);
        leadersList.setBackground(new Color(0x100D1B));
        leadersList.setForeground(new Color(0xA86E1D));
        if (pixelFont != null) {
            exitButton.setFont(pixelFont.deriveFont(42f));
            leadersList.setFont(pixelFont);
        }

        JScrollPane jScrollPane = new JScrollPane(leadersList);

        add(jScrollPane,BorderLayout.CENTER);
    }
}
