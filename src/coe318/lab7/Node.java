package coe318.lab7;

/**
 * The {@code Node} class represents a node in an electrical circuit.
 * Each node is assigned a unique identifier, which is managed automatically by the class.
 * <p>
 * Nodes are used to define connection points for components such as resistors and voltage sources.
 * </p>
 * @author Garen Shanoian
 */

//Using Code From Lab 6

public class Node {
    //Initilizing Instance variables 
   /**
    * The unique identifier for this node.
    */
    public int nodeNum;
   /**
    * A static counter used to assign unique identifiers to nodes.
    * This ensures that each node receives a distinct {@code nodeNum}.
    */
    public static int nodeCount = 0;  
    //First Node Value = 0 Static to prevent user from changing the value

   /**
    * Constructs a {@code Node} object and assigns it a unique identifier.
    * <p>
    * The identifier is assigned based on the current value of {@code nodeCount},
    * which is then incremented for the next node.
    * </p>
    */
    public Node(){
        this.nodeNum = nodeCount;
        nodeCount++;
        //using ++ operator to increment nodeCount/Num everytime a new object node is created
}//End Constructor Node()
   /**
    * Returns the unique identifier of this node.
    *
    * @return the node's unique identifier
    */
    public int getNode(){
       return nodeNum; 
       //returning the Node ID
    }//End getNode()

    /**
     * Returns a string representation of this node in the format:
     * <pre>
     * &lt;nodeNum&gt;
     * </pre>
     * @return a string representation of the node
     */
 @Override 
    public String toString(){
        return(" " + this.nodeNum);
    }//End toString()
}//End Class Node
