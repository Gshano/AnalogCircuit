package coe318.lab7;

/**
 * The {@code VoltSource} class models a voltage source in an electrical circuit.
 * It maintains information about its voltage value, the two nodes it connects,
 * and a unique identifier for each voltage source instance.
 * <p>
 * This class includes methods to retrieve the nodes connected by the voltage source
 * and to represent the voltage source in a text-based format.
 * </p>
 * @author Garen Shanoian
 */

//Code Based off of Class Resistor From Lab 6/7
public class VoltSource {
    //Initializing instance variables  
   /**
    * The voltage value of the voltage source.
    */
    private double voltage;
   /**
    * The node the voltage source is connected to.
    */
    private Node node1, node2;
   /**
    * The unique identifier for this voltage source.
    */
    private int voltNum;
   /**
    * A static counter used to assign unique identifiers to voltage sources.
    */
    private static int voltCount = 1;
    
    /**
    * Constructs a {@code VoltSource} object with the specified voltage and connected nodes.
    * @param volt  the voltage of the source
    * @param node1 the first node the source is connected to
    * @param node2 the second node the source is connected to
    */
    public VoltSource(double volt, Node node1, Node node2)
    {
    this.node1 = node1;
    this.node2 = node2; 
    this.voltage = volt;
    this.voltNum = voltCount;
    voltCount ++;
    //Same function as Resistor Class Constructor
    }//End Constructor VoltSource()
    
    /**
    * Returns the two nodes connected by this voltage source as an array.
    * @return an array containing the two nodes
    */
    public Node[] getNodes()
    {
    Node[] nodes = new Node[2];
    nodes[0] = this.node1;
    nodes[1] = this.node2;
    return nodes;
    //Identical to Resistor Class
    }//End getNodes()
    
    
    /**
    * Returns a string representation of this voltage source in the format:
    * <pre>
    * V&lt;voltNum&gt; &lt;node1&gt; &lt;node2&gt; DC &lt;voltage&gt;
    * </pre>
    * The polarity of the voltage is determined by the node numbers:
    * if {@code node1.nodeNum} is less than {@code node2.nodeNum}, the voltage is negative.
    * @return a string representation of the voltage source
    */
    @Override
    public String toString()
    {
        //using If statment to properly assign polarity as desicibed in the manual
        if (this.node1.nodeNum < this.node2.nodeNum) //negative Voltage
             return "V" + this.voltNum + " " + this.node1 + " " + this.node2 + " DC  " + "-" + this.voltage;
        else //Positive Voltage
             return "V" + this.voltNum + " " + this.node1 + " " + this.node2 + " DC  " + this.voltage;    
    }//End toString()
}//End Class VoltSource
