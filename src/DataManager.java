import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.*;


public class DataManager implements Serializable,Comparable{

    private String name;
    private int points;
    private String time;
    private int lifesLeft;
    public DataManager(String points, String time, String lifesLeft) {


        this.points = Integer.parseInt(points);
        this.time = time;
        this.lifesLeft = Integer.parseInt(lifesLeft);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public int getPoints() {
        return points;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setLifesLeft(int lifesLeft) {
        this.lifesLeft = lifesLeft;
    }

    @Override
    public String toString() {
        return  "Player's name =" + name +
                ", points =" + points +
                ", time =" + time  +
                ", lifesLeft =" + lifesLeft;
    }

    @Override
    public int compareTo(Object o) {
            DataManager other = (DataManager) o;
            return Integer.compare(this.getPoints(), other.getPoints());
    }
}

