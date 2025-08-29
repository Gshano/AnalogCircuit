package coe318.lab7;
/**
 * The {@code Resistor} class models a resistor in an electrical circuit.
 * It keeps track of its resistance value, the two nodes it connects, and a unique identifier for each resistor.
 * <p>
 * This class ensures that the resistor is created with valid parameters, such as non-negative resistance,
 * non-null nodes, and distinct nodes.
 * </p>
 * @author Garen Shanoian
 */

//CODE BASED OFF OF LAB 6

public class Resistor {
    //Initializing instance variables 
    /**
     * The resistance value of the resistor (in ohms).
     */
    public double resistance;
    /**
     * The unique identifier for this resistor.
     */
    public int resistorNum;
     /**
     * The node the resistor is connected to.
     */
    public Node node1, node2;
     /**
     * A static counter used to assign unique identifiers to resistors.
     */
    private static int resistorCount = 1;
    //Resistor Value Starts from 1 (Static) and increments

   /**
    * Constructs a {@code Resistor} object with the specified resistance value and connected nodes.
    * @param resistance the resistance value (in ohms)
    * @param node1      the first node the resistor is connected to
    * @param node2      the second node the resistor is connected to
    */    
    
public Resistor(double resistance, Node node1, Node node2){
    if(resistance < 0){
        throw new IllegalArgumentException("The value for resistor cannot be negative");
    }//Throwing an error for negative Resistor Values
    if(node1 == null || node2 == null){
        throw new IllegalArgumentException("Error, Set Nodes to a Value");
    }//Throwing an error for no value nodes
    if(node1 == node2){
        throw new IllegalArgumentException("Node 1 Cannot equal Node 2");
    }//Throwing error for equivalent Errors
    this.resistance = resistance;
    this.node1 = node1;
    this.node2 = node2;
    this.resistorNum = resistorCount;
    resistorCount++;
}//End Constructor Resistor()

  /**
    * Returns the two nodes connected by this resistor as an array.
    *
    * @return an array containing the two nodes
    */
public Node [] getNodes(){
    Node[] nodes = new Node[2];
    nodes[0] = this.node1;
    nodes[1] = this.node2;
    return nodes;
}//End getNodes()

   /**
    * Returns a string representation of this resistor in the format:
    * <pre>
    * R&lt;resistorNum&gt; &lt;node1&gt; &lt;node2&gt; &lt;resistance&gt;
    * </pre> 
    * @return a string representation of the resistor
    */
@Override
public String toString(){
    return("R"+resistorNum + " " + node1 + " " + node2 + " " + resistance);
    }//End toString()
}//End Class Resistor