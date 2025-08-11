import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.io.File;
import java.io.IOException;

// Mój background color do uzytku 0x100D1B
//   0xA86E1D

public class MenuWindow extends JFrame {
    private JPanel menuWrapper;

    public MenuWindow() {
        setWindow();
        setMenu();
    }

    public void setWindow() {
        ImageIcon logo = new ImageIcon("Assets/Icon/PacMan.png");
        setIconImage(logo.getImage());
        setSize(new Dimension(720, 720));
        setTitle("Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void setMenu() {
        menuWrapper = createPanel(0, 0);
        add(menuWrapper,BorderLayout.CENTER);

        menuWrapper.setBorder(new EmptyBorder(100,100,100,100));

        menuWrapper.setLayout(new GridLayout(4, 1, 20, 50));
        JLabel label = new JLabel("PacMan");
        Font pixelFont = new Font("Arial", Font.PLAIN, 64);

        try {
            pixelFont = Font.createFont(Font.TRUETYPE_FONT, new File("Assets/Fonts/superpixel.ttf"));
            pixelFont = pixelFont.deriveFont(64f);
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
        }
        label.setFont(pixelFont);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setVerticalAlignment(SwingConstants.CENTER);
        label.setForeground(new Color(0xA86E1D));
        menuWrapper.add(label);

        JButton playButton = createButton("New Game", pixelFont, menuWrapper);
        JButton scoresButton = createButton("Leaderboard", pixelFont, menuWrapper);
        JButton exitButton = createButton("Exit", pixelFont, menuWrapper);


        Font finalPixelFont = pixelFont;

        playButton.addActionListener(e -> {
            menuWrapper.remove(label);
            menuWrapper.remove(playButton);
            menuWrapper.remove(scoresButton);
            menuWrapper.remove(exitButton);

            JButton confirm = createButton("Confirm", finalPixelFont, menuWrapper);

            MySlider widthSlider = new MySlider(new JSlider(JSlider.HORIZONTAL, 10, 30, 20),"width");
            MySlider heightSlider = new MySlider(new JSlider(JSlider.HORIZONTAL, 10, 30, 20),"height");

            widthSlider.setBackground(new Color(0x100D1B));
            heightSlider.setBackground(new Color(0x100D1B));
            menuWrapper.add(widthSlider.getWrap());
            menuWrapper.add(heightSlider.getWrap());
            JButton goBack = createButton("Go back", finalPixelFont, menuWrapper);

            confirm.addActionListener((e2 -> {
                this.dispose();
                SwingUtilities.invokeLater(() -> new GameWindow(widthSlider.getCurrentAmount(),heightSlider.getCurrentAmount()));
            }));
            goBack.addActionListener(e2 -> {
                menuWrapper.removeAll();
                setMenu();
                menuWrapper.revalidate();
                menuWrapper.repaint();
            });

            menuWrapper.revalidate();
            menuWrapper.repaint();

        });
        scoresButton.addActionListener((e -> {
            this.dispose();
            SwingUtilities.invokeLater(() -> new LeaderBoardWindow());
        }));
        exitButton.addActionListener(e -> {
            this.dispose();
            System.exit(0);
        });
    }


    private JButton createButton(String text, Font font, JPanel container) {
        JButton button = new JButton(text);
        font = font.deriveFont(32f);
        button.setBackground(new Color(0xE4BB81));
        button.setForeground(new Color(0x2B1F1C));
        button.setFont(font);
        button.setFocusPainted(false);
        button.setBorder(new LineBorder(new Color(0xA86E1D), 5));
        button.setMinimumSize(new Dimension(50,50));
        container.add(button);
        return button;
    }

    private JPanel createPanel(int width, int height) {
        JPanel tempMargin = new JPanel();
        tempMargin.setBackground(new Color(0x100D1B));
        tempMargin.setPreferredSize(new Dimension(width, height));
        return tempMargin;
    }


}
