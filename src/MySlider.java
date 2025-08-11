import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.io.File;
import java.io.IOException;

public class MySlider extends JSlider {
    private JLabel currentAmountIndicator;
    private int currentAmount;
    private JSlider slider;
    private JPanel wrap;

    public JLabel getCurrentAmountIndicator() {
        return currentAmountIndicator;
    }

    public void setCurrentAmountIndicator(JLabel currentAmountIndicator) {
        this.currentAmountIndicator = currentAmountIndicator;
    }

    public int getCurrentAmount() {
        return currentAmount;
    }

    public MySlider(JSlider slider, String amountNamer) {
        this.slider = slider;
        this.wrap = new JPanel(new BorderLayout(0,10));
        this.currentAmountIndicator = new JLabel();

        Font pixelFont = new Font("Arial", Font.PLAIN, 64);
        try {
            pixelFont = Font.createFont(Font.TRUETYPE_FONT, new File("Assets/Fonts/thal.ttf"));
            pixelFont = pixelFont.deriveFont(36f);
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
        }
        currentAmountIndicator.setFont(pixelFont);
        currentAmountIndicator.setForeground(Color.white);
        wrap.add(slider, BorderLayout.CENTER);
        wrap.add(currentAmountIndicator, BorderLayout.EAST);
        slider.addChangeListener(new ChangeListener() {
            public void stateChanged(ChangeEvent e) {
                JSlider source = (JSlider) e.getSource();
                currentAmount=slider.getValue();
                currentAmountIndicator.setText(source.getValue() + " " + amountNamer + " ");
            }
        });
        currentAmountIndicator.setText(slider.getValue() + " " + amountNamer + " ");
        currentAmount=slider.getValue();
    }

    public JPanel getWrap() {
        return wrap;
    }

    @Override
    public void setBackground(Color bg) {
        if (wrap != null) {
            wrap.setBackground(bg);
            slider.setBackground(bg);
        }
    }
}
