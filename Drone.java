import java.awt.Color;

public class Drone
{
    private Color[] colors = {Color.BLACK, Color.RED, Color.BLUE, Color.YELLOW};
    private int colorIndex;

    public Drone()
    {
        colorIndex = 0;
    }

    public Drone(int index)
    {
        colorIndex = index;
    }

    public Color getColor()
    {
        return colors[colorIndex];
    }

    public int getColorIndex()
    {
        return colorIndex;
    }

    public void nextColor()
    {
        colorIndex = (colorIndex+1)%colors.length;
    }

    public void reset()
    {
        colorIndex = 0;
    }

}
