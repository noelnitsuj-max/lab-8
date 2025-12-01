
/**
 * RoomSize keeps track of room measurement.
 *
 * @author Justin Leon
 * @version v1.0
 * @since 11/30/2025
 */
public class RoomSize
{
    // instance variables - replace the example below with your own
    private double length;
    private double width;
    private String name;

    /**
     * Constructor for objects of class RoomSize
     * @param inName The name of the room
     * @param inLen The length of the room
     * @param inWidth The width of the room
     */
    public RoomSize(String inName, double inLen, double inWidth)
    {
        length = inLen;
        width = inWidth;
        name = inName;
    }
    /**
     * Copy constructor for objects of class RoomSize
     * @param other the room being coppied
     */
    public RoomSize(RoomSize other)
    {
        length = other.length;
        width = other.width;
        name = other.name;
    }

    /**
     * This method finds the area of the room.
     *
     * @return    the area of the room
     */
    public double getArea()
    {
        return length * width;
    }
    /**
     * This method returns the name of the room
     * @return    the area of the room
     */
    public String toString(){
        String ret = "Room Name: " + name + "\n" + "Length: " + length 
        + "\n" + "Width: " + width + "\n";
        return ret;
    }
}