public class DroneDriver {
    
    public static void main(String[] args)
    {
        DroneGrid g1 = new DroneGrid(5,7);

        g1.nextColor(1,2);
        g1.nextColor(1,4);
        g1.nextColor(3,1);
        g1.nextColor(3,5);
        g1.nextColor(4,2);
        g1.nextColor(4,3);
        g1.nextColor(4,4);
        
        System.out.println(g1);

        DroneGrid g2 = new DroneGrid(g1.getGrid1());
        DroneGrid g3 = new DroneGrid(g1.getGrid2());

        g2.nextColor(1,2);
        g2.nextColor(1,4);

        g3.nextColor(0,0);
        g3.nextColor(g3.getGrid1().length-1, g3.getGrid1()[0].length-1);

        System.out.println(g1);

    }
}
