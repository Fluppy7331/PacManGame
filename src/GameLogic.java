import javax.swing.*;

import java.util.*;


public class GameLogic {
    private static final int FPS = 20;
    private int UPDATE_INTERVAL_PACMAN = 3;
    private int UPDATE_INTERVAL_GHOST = 5;
    private static ArrayList<Thread> threads;
    private final JTable jTable;
    private final MyOverlay overlay;
    private Pacman pacman;
    private final List<Ghost> ghosts;

    int PACUP = 6;
    int PACRIGHT = 7;
    int PACDOWN = 8;
    int PACLEFT = 9;
    int EMPTYGROUND = 1;


    public GameLogic(JTable table, MyOverlay overlay) {

        this.jTable = table;
        this.overlay = overlay;

        table.setValueAt(7, 1, 1);
        //GHOSTS

//        GREEN
        table.setValueAt(2, table.getRowCount() - 2, table.getColumnCount() - 2);
//        ORANGE
        table.setValueAt(3, 1, table.getColumnCount() - 2);
//        BLUE
        table.setValueAt(4, table.getRowCount() - 2, 1);
//        RED
        table.setValueAt(5, table.getRowCount() / 2, table.getColumnCount() / 2);

        Map<Integer, int[]> initialPositions = new HashMap<>();
        initialPositions.put(1, new int[]{1, 1});
        initialPositions.put(2, new int[]{table.getRowCount() - 2, table.getColumnCount() - 2});
        initialPositions.put(3, new int[]{1, table.getColumnCount() - 2});
        initialPositions.put(4, new int[]{table.getRowCount() - 2, 1});
        initialPositions.put(5, new int[]{table.getRowCount() / 2, table.getColumnCount() / 2});

        GameTimer gameTimer = new GameTimer();
        FrameRateController frameRateController = new FrameRateController();

        pacman = new Pacman(initialPositions.get(1));
        Ghost ghost2 = new Ghost(initialPositions.get(2), 2);
        Ghost ghost3 = new Ghost(initialPositions.get(3), 3);
        Ghost ghost4 = new Ghost(initialPositions.get(4), 4);
        Ghost ghost5 = new Ghost(initialPositions.get(5), 5);

        ghosts = Arrays.asList(ghost2, ghost3, ghost4, ghost5);

        Thread pacmanThread = new Thread(pacman);
        Thread ghost2Thread = new Thread(ghost2);
        Thread ghost3Thread = new Thread(ghost3);
        Thread ghost4Thread = new Thread(ghost4);
        Thread ghost5Thread = new Thread(ghost5);

        threads = new ArrayList<>();

        threads.add(gameTimer);
        threads.add(frameRateController);
        threads.add(pacmanThread);
        threads.add(ghost2Thread);
        threads.add(ghost3Thread);
        threads.add(ghost4Thread);
        threads.add(ghost5Thread);


        gameTimer.start();
        frameRateController.start();
        SuperPowerGenerator superPowerGenerator = new SuperPowerGenerator();
        superPowerGenerator.start();

        pacmanThread.start();
        ghost2Thread.start();
        ghost3Thread.start();
        ghost4Thread.start();
        ghost5Thread.start();

    }

    public static void freezeAll() {
        for (Thread thread : threads) {
            thread.interrupt();
        }
    }

    enum DIRECTION {UP, RIGHT, DOWN, LEFT}


    public class Ghost implements Runnable {
        int x;
        int y;
        int myColorId;
        int rememberPreviousTileValue = 0;
        int nextTileValue;


        private List<DIRECTION> getPossibleDirections() {
            List<DIRECTION> possibleDirections = new ArrayList<>();
            if ((Integer) jTable.getValueAt(x - 1, y) != 10) {
                possibleDirections.add(DIRECTION.UP);
            }
            if ((Integer) jTable.getValueAt(x, y + 1) != 10) {
                possibleDirections.add(DIRECTION.RIGHT);
            }
            if ((Integer) jTable.getValueAt(x + 1, y) != 10) {
                possibleDirections.add(DIRECTION.DOWN);
            }
            if ((Integer) jTable.getValueAt(x, y - 1) != 10) {
                possibleDirections.add(DIRECTION.LEFT);
            }
            return possibleDirections;
        }

        public Ghost(int[] initialPosition, int myColorId) {
            x = initialPosition[0];
            y = initialPosition[1];
            this.myColorId = myColorId;
        }


        @Override
        public void run() {
            synchronized (this) {
                while (true) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }

                    List<DIRECTION> possibleDirections = getPossibleDirections();
                    if (!possibleDirections.isEmpty()) {
                        Collections.shuffle(possibleDirections);
                        DIRECTION nextMove = possibleDirections.get(0);


                        switch (nextMove) {
                            case UP -> {
                                nextTileValue = (Integer) jTable.getValueAt(x - 1, y);
                                if (nextTileValue != 10) {
                                    switch (nextTileValue) {
                                        case 6, 7, 8, 9 -> {
                                            if (pacman.isTouchable) {
                                                pacman.setXandY(1, 1);
                                                overlay.setLifeCount(overlay.getLifeCount() - 1);
                                            }
                                        }
                                    }
                                    jTable.setValueAt(rememberPreviousTileValue, x, y);
                                    x = x - 1;
                                    jTable.setValueAt(myColorId, x, y);
                                    if ((nextTileValue >= 0 && nextTileValue < 2) || (nextTileValue > 9 && nextTileValue < 16))
                                        rememberPreviousTileValue = nextTileValue;
                                }
                            }
                            case RIGHT -> {
                                nextTileValue = (Integer) jTable.getValueAt(x, y + 1);
                                if (nextTileValue != 10) {
                                    switch (nextTileValue) {
                                        case 6, 7, 8, 9 -> {
                                            if (pacman.isTouchable) {
                                                pacman.setXandY(1, 1);
                                                overlay.setLifeCount(overlay.getLifeCount() - 1);
                                            }
                                        }
                                    }
                                    jTable.setValueAt(rememberPreviousTileValue, x, y);
                                    y = y + 1;
                                    jTable.setValueAt(myColorId, x, y);
                                    if ((nextTileValue >= 0 && nextTileValue < 2) || (nextTileValue > 9 && nextTileValue < 16))
                                        rememberPreviousTileValue = nextTileValue;
                                }
                            }
                            case DOWN -> {
                                nextTileValue = (Integer) jTable.getValueAt(x + 1, y);
                                if (nextTileValue != 10) {
                                    switch (nextTileValue) {
                                        case 6, 7, 8, 9 -> {
                                            if (pacman.isTouchable) {
                                                pacman.setXandY(1, 1);
                                                overlay.setLifeCount(overlay.getLifeCount() - 1);
                                            }
                                        }
                                    }
                                    jTable.setValueAt(rememberPreviousTileValue, x, y);
                                    x = x + 1;
                                    jTable.setValueAt(myColorId, x, y);
                                    if ((nextTileValue >= 0 && nextTileValue < 2) || (nextTileValue > 9 && nextTileValue < 16))
                                        rememberPreviousTileValue = nextTileValue;
                                }
                            }
                            case LEFT -> {
                                nextTileValue = (Integer) jTable.getValueAt(x, y - 1);
                                if (nextTileValue != 10) {
                                    switch (nextTileValue) {
                                        case 6, 7, 8, 9 -> {
                                            if (pacman.isTouchable) {
                                                pacman.setXandY(1, 1);
                                                overlay.setLifeCount(overlay.getLifeCount() - 1);
                                                if(overlay.getLifeCount()<=0) freezeAll();
                                            }
                                        }
                                    }
                                    jTable.setValueAt(rememberPreviousTileValue, x, y);
                                    y = y - 1;
                                    jTable.setValueAt(myColorId, x, y);
                                    if ((nextTileValue >= 0 && nextTileValue < 2) || (nextTileValue > 9 && nextTileValue < 16))
                                        rememberPreviousTileValue = nextTileValue;
                                }
                            }


                        }
                    }
                }
            }
        }

        public void setRememberPreviousTileValue(int rememberPreviousTileValue) {
            this.rememberPreviousTileValue = rememberPreviousTileValue;
        }
    }

    public class Pacman implements Runnable {
        int x;
        int y;
        boolean isTouchable;
        int nextTileValue = 0;
        DIRECTION lastInput = DIRECTION.RIGHT;
        public Pacman(int[] initialPosition) {
            x = initialPosition[0];
            y = initialPosition[1];
            isTouchable=true;
        }
        public void movePac(int x2, int y2, int direction) {
            nextTileValue = (Integer) jTable.getValueAt(x + x2, y + y2);
            if (nextTileValue != 10) {
                switch (nextTileValue) {
                    case 0 -> {
                        overlay.setPointsCount(overlay.getPointsCount() + 10);
                    }
                    case 2, 3, 4, 5 -> {
                        if (isTouchable) {
                            overlay.setLifeCount(overlay.getLifeCount() - 1);
                            jTable.setValueAt(EMPTYGROUND, x, y);
                            x = 1;
                            y = 1;
                            jTable.setValueAt(direction, x, y);
                            if(overlay.getLifeCount()<=0) freezeAll();
                            return;
                        }
                    }
                    case 11 -> {
                        overlay.setLifeCount(overlay.getLifeCount() + 1);
                    }
                    case 12 -> {
                        overlay.setPointsCount(overlay.getPointsCount() + 500);
                    }
                    case 13 -> {
                        TimePower timePower = new TimePower();
                        timePower.start();
                    }
                    case 14 -> {
                        BootPower bootPower = new BootPower();
                        bootPower.start();
                    }
                    case 15 -> {
                        ShieldPower shieldPower = new ShieldPower();
                        shieldPower.start();
                    }
                }
                jTable.setValueAt(EMPTYGROUND, x, y);
                x = x + x2;
                y = y + y2;
                jTable.setValueAt(direction, x, y);
            }
        }
        public void setLastInput(DIRECTION lastInput) {
            this.lastInput = lastInput;
        }
        @Override
        public void run() {
            synchronized (this) {
                while (true) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    switch (lastInput) {
                        case UP -> movePac(-1, 0, PACUP);
                        case RIGHT -> movePac(0, 1, PACRIGHT);
                        case DOWN -> movePac(1, 0, PACDOWN);
                        case LEFT -> movePac(0, -1, PACLEFT);
                        default -> System.out.println("Not possible");
                    }
                }
            }
        }
        public void setXandY(int x, int y) {
            this.x = x;
            this.y = y;
            jTable.setValueAt(PACRIGHT, x, y);
        }
        public void setTouchable(boolean touchable) {
            isTouchable = touchable;
        }
    }
    private class GameTimer extends Thread {
        int minutes = 0;
        int seconds = 0;

        @Override
        public void run() {
            try {
                while (true) {
                    Thread.sleep(1000);
                    seconds++;
                    if (seconds >= 60) {
                        minutes++;
                        seconds = 0;
                    }
                    overlay.setTimeCount(minutes, seconds);
                }
            } catch (InterruptedException e) {
            }
        }
    }

    private class TimePower extends Thread {

        @Override
        public void run() {
            try {
                int currentInterval = UPDATE_INTERVAL_GHOST;
                UPDATE_INTERVAL_GHOST = 15;
                Thread.sleep(7000);
                UPDATE_INTERVAL_GHOST = currentInterval;

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private class BootPower extends Thread {

        @Override
        public void run() {
            try {
                int currentInterval = UPDATE_INTERVAL_PACMAN;
                UPDATE_INTERVAL_PACMAN = 1;
                Thread.sleep(7000);
                UPDATE_INTERVAL_PACMAN = currentInterval;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private class ShieldPower extends Thread {

        @Override
        public void run() {
            try {
                pacman.setTouchable(false);
                if (PACUP < 10) {
                    PACUP += 10;
                    PACRIGHT += 10;
                    PACDOWN += 10;
                    PACLEFT += 10;
                }
                Thread.sleep(10000);
                if (PACUP > 10) {
                    PACUP -= 10;
                    PACRIGHT -= 10;
                    PACDOWN -= 10;
                    PACLEFT -= 10;
                }
                Thread.sleep(1000);
                pacman.setTouchable(true);

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private class SuperPowerGenerator extends Thread {
        int[] superPowers = new int[]{11, 12, 13, 14, 15};
        private final List<Ghost> ghostBox = new ArrayList<>();

        public SuperPowerGenerator() {
            for (Ghost ghost : ghosts) {
                ghostBox.add(ghost);
            }
        }

        int seconds = 0;

        @Override
        public void run() {
            try {
                while (true) {
                    Thread.sleep(1000);
                    seconds++;
                    if (seconds >= 5) {
                        seconds = 0;
                        if (Math.random() < 0.25) {
                            Collections.shuffle(ghostBox);
                            Ghost randomGhost = ghostBox.get(0);
                            int randomPowerIndex = (int) (Math.random() * getSuperPowers().length);
                            randomGhost.setRememberPreviousTileValue(superPowers[randomPowerIndex]);
                        }
                    }
                }
            } catch (
                    InterruptedException e) {
                e.printStackTrace();
            }
        }

        public int[] getSuperPowers() {
            return superPowers;
        }
    }

    private class FrameRateController extends Thread {
        @Override
        public void run() {
            long startTime;
            long frameTime = 1000 / FPS;
            int frameCount = 0;

            while (true) {
                startTime = System.currentTimeMillis();

                if (frameCount % UPDATE_INTERVAL_PACMAN == 0) {
                    synchronized (pacman) {
                        pacman.notify();
                    }
                }
                if (frameCount % UPDATE_INTERVAL_GHOST == 0) {
                    for (Ghost ghost : ghosts) {
                        synchronized (ghost) {
                            ghost.notify();
                        }
                    }
                }
                long endTime = System.currentTimeMillis();
                long deltaTime = endTime - startTime;
                if (deltaTime < frameTime) {
                    try {
                        Thread.sleep(frameTime - deltaTime);
                    } catch (InterruptedException e) {
                        return;
                    }
                }
                frameCount++;
            }
        }
    }

    public Pacman getPacman() {
        return pacman;
    }

}