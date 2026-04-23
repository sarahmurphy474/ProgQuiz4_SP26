/**
 * DroneGrid represents a 2D array of drones that indicate what color 
 * each drone will shine.
 */
public class DroneGrid
{
    Drone[][] grid;    

    public DroneGrid(int rows, int cols)
    {
        grid = new Drone[rows][cols];
        for(int r = 0; r < rows; r++)
        {
            for(int c = 0; c < cols; c++)
            {
                grid[r][c] = new Drone();
            }
        }
    }

    public DroneGrid(Drone[][] grid)
    {
        this.grid = grid;
    }

    public void nextColor(int row, int col)
    {
        grid[row][col].nextColor();
    }

    public void reset()
    {
        for(int r = 0; r < grid.length; r++)
        {
            for(int c = 0; c < grid[0].length; c++)
            {
                grid[r][c] = new Drone();
            }
        }
        
    }

    public Drone[][] getGrid1()
    {
        return grid;
    }

    public Drone[][] getGrid2()
    {
        Drone[][] grid2 = new Drone[grid.length][grid[0].length];
        for(int r = 0; r < grid.length; r++)
        {
            for(int c = 0; c < grid[0].length; c++)
            {
                grid2[r][c] = new Drone(grid[r][c].getColorIndex());
            }
        }
        
        return grid2;
    }

    public String toString()
    {
        String retVal = "";
        for(int r = 0; r < grid.length; r++)
        {
            for(int c = 0; c < grid[0].length; c++)
            {
                if (grid[r][c].getColorIndex() == 0)
                {
                    retVal += " ";
                }
                else
                {
                    retVal += grid[r][c].getColorIndex();
                }
            }
            retVal += "\n";
        }

        return retVal;
    }

}
