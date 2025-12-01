
/**
 * Class that can calculate the cost of the room.
 *
 * @author Justin Leon
 * @version (v1.0
 * @since 11/30/2025
 */
public class CarpetCost
{
    // instance variables - replace the example below with your own
    private RoomSize room;
    private double costPerSqFt;

    /**
     * Constructor for objects of class CarpetCost
     * @param area the room that is being considered
     * @param cost the cost per square feet.
     */
    public CarpetCost(RoomSize area, double cost)
    {
        // initialise instance variables
        room = area;
        costPerSqFt = cost;
    }

    /**
     * This method calculates the cost for carpeting the room.
     *
     * @return    the cost of the carpet
     */
    public double getCost()
    {
        // put your code here
        double area = room.getArea();
        return costPerSqFt * area;
    }
    /**
     * This method returns a formatted string
     *
     * @return    the formatted string
     */
    public String toString()
    {
        String ret = room.toString() + "Area:" + room.getArea() + "\n" + 
        "The cost per sq ft is: $" + String.format("%,.2f", costPerSqFt) + 
        "\n" + "The total cost is: $" + String.format("%,.2f" , getCost());
        return ret;
    }
}