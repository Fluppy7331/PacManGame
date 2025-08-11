import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.TableColumnModel;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.Map;

public class GameWindow extends JFrame implements MyTableFillerGenerator, KeyListener {
    private final GameWindow gameWindow=this;
    private MyOverlay overlayPanel;
    private JTable jtable;
    private JPanel gameMapPanel;
    private Map<Integer, ImageIcon> images = new HashMap<>();
    private GameLogic gameLogic;


    public GameWindow(int cols, int rows) {
        initializeImages();
        createWindowPanels(rows, cols);
        setWindow();
        addKeyListener(this);
    }

    public void setWindow() {
        ImageIcon logo = new ImageIcon("Assets/Icon/PacMan.png");
        setIconImage(logo.getImage());
        getContentPane().setBackground(new Color(0x100D1B));
        setTitle("PacMan - LIVE GAME");
        setSize(new Dimension(720, 720));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        setLayout(new BorderLayout());
        getContentPane().add(gameMapPanel, BorderLayout.CENTER);
        getContentPane().add(overlayPanel, BorderLayout.PAGE_START);
        setLocationRelativeTo(null);
        setFocusable(true);

    }

    public void createWindowPanels(int rows, int cols){
        MyGameTableModel model = new MyGameTableModel(rows, cols);
        jtable = new JTable(model);
        fillMe(jtable);

        overlayPanel = new MyOverlay(gameWindow);


        gameMapPanel = new JPanel(new GridBagLayout());
        gameMapPanel.setBackground(new Color(0x100D1B));
        jtable.setShowVerticalLines(false);
        jtable.setShowHorizontalLines(false);
        jtable.setDragEnabled(false);
        jtable.setRowSelectionAllowed(false);
        jtable.setColumnSelectionAllowed(false);
        jtable.setBackground(new Color(0x100D1B));
        jtable.setForeground(Color.gray);
        jtable.setGridColor(Color.gray);
        jtable.setTableHeader(null);
        jtable.setCellSelectionEnabled(false);

        // Object.class zeby uzyc na calej tabeli
        jtable.setDefaultRenderer(Object.class, new MyIconRenderer(images));

        jtable.setBorder(new LineBorder(new Color(0xA86E1D), 2));

        gameLogic = new GameLogic(jtable,overlayPanel);

        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.CENTER;
        gameMapPanel.add(jtable, c);

        gameMapPanel.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                adjustTableSize(gameMapPanel, rows, cols);
            }
        });
    }
    private void adjustTableSize(JPanel container, int rows, int cols) {
        TableColumnModel columnModel = jtable.getColumnModel();
        int totalWidth = container.getWidth();
        int totalHeight = container.getHeight();

        int cellSize = Math.min(totalHeight / rows, totalWidth / cols);

        for (int i = 0; i < cols; i++) {
            columnModel.getColumn(i).setMaxWidth(cellSize);
            columnModel.getColumn(i).setPreferredWidth(cellSize);
        }
        jtable.setRowHeight(cellSize);
    }
    public void initializeImages() {
        try {
        ImageIcon groundCoin = new ImageIcon("Assets/Game/GroundCoin.png");
        ImageIcon ground = new ImageIcon("Assets/Game/Ground.png");
        ImageIcon singlePacManUp = new ImageIcon("Assets/Game/singlePacManUp.png");
        ImageIcon singlePacManRight = new ImageIcon("Assets/Game/singlePacManRight.png");
        ImageIcon singlePacManDown = new ImageIcon("Assets/Game/singlePacManDown.png");
        ImageIcon singlePacManLeft = new ImageIcon("Assets/Game/singlePacManLeft.png");
        ImageIcon singleGreenGhost = new ImageIcon("Assets/Game/SingleGreenGhost.png");
        ImageIcon singleOrangeGhost = new ImageIcon("Assets/Game/SingleOrangeGhost.png");
        ImageIcon singleBlueGhost = new ImageIcon("Assets/Game/SingleBlueGhost.png");
        ImageIcon singleRedGhost = new ImageIcon("Assets/Game/SingleRedGhost.png");
        ImageIcon wall = new ImageIcon("Assets/Game/Wall1.png");
        ImageIcon cherry = new ImageIcon("Assets/Game/Cherry.png");
        ImageIcon banana = new ImageIcon("Assets/Game/Banana.png");
        ImageIcon clock = new ImageIcon("Assets/Game/Clock.png");
        ImageIcon boots = new ImageIcon("Assets/Game/Boots.png");
        ImageIcon shield = new ImageIcon("Assets/Game/Shield.png");
        ImageIcon SinglePacManUpShield = new ImageIcon("Assets/Game/SinglePacManUpShield.png");
        ImageIcon SinglePacManRightShield = new ImageIcon("Assets/Game/SinglePacManRightShield.png");
        ImageIcon SinglePacManDownShield = new ImageIcon("Assets/Game/SinglePacManDownShield.png");
        ImageIcon SinglePacManLeftShield = new ImageIcon("Assets/Game/SinglePacManLeftShield.png");
        images.put(0, groundCoin);
        images.put(1, ground);
        images.put(2, singleGreenGhost);
        images.put(3, singleOrangeGhost);
        images.put(4, singleBlueGhost);
        images.put(5, singleRedGhost);
        images.put(6, singlePacManUp);
        images.put(7, singlePacManRight);
        images.put(8, singlePacManDown);
        images.put(9, singlePacManLeft);
        images.put(10, wall);
        images.put(11, cherry);
        images.put(12, banana);
        images.put(13, clock);
        images.put(14, boots);
        images.put(15, shield);
        images.put(16, SinglePacManUpShield);
        images.put(17, SinglePacManRightShield);
        images.put(18, SinglePacManDownShield);
        images.put(19, SinglePacManLeftShield);
        } catch (Exception e) {
            System.out.println("Błąd podczas ładowania ikon: " + e.getMessage());
        }
    }


    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        switch (key) {
            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:
                gameLogic.getPacman().setLastInput(GameLogic.DIRECTION.UP);
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                gameLogic.getPacman().setLastInput(GameLogic.DIRECTION.RIGHT);
                break;
            case KeyEvent.VK_DOWN:
            case KeyEvent.VK_S:
                gameLogic.getPacman().setLastInput(GameLogic.DIRECTION.DOWN);
                break;
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                gameLogic.getPacman().setLastInput(GameLogic.DIRECTION.LEFT);
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}
