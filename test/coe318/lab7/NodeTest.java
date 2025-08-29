package coe318.lab7;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * @author Garen Shanoian
 * Using JUnit4
 */
public class NodeTest {
    
    public NodeTest() {
    }
   /**
    * Test of getNode method, of class Node.
    */
    @Test
    public void testGetNode() {
        Node.nodeCount = 0;
        Node node1 = new Node();
        Node node2 = new Node();
        Node node3 = new Node();
        assertEquals(0, node1.nodeNum);
        assertEquals(1, node2.nodeNum);
        assertEquals(2, node3.nodeNum);
        System.out.println("NodeTest Tested");

    }//testGetNode()
    //Testing the Counter

   /**
    * Test of toString method, of class Node.
    */
    @Test
    public void testNode() {
        Node node1 = new Node();
        Node node2 = new Node();
        node1 = node2;
        assertEquals(node1, node2);
        System.out.println("ToString Tested");

    }//End TestNode()
}//End Junit NodeTest()
