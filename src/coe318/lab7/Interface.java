package coe318.lab7;

/**
 * The {@code Interface} defines the structure for classes that implement a user interface 
 * for an electrical circuit simulation program.
 * <p>
 * This interface includes methods for introducing the program, starting the simulation, 
 * and generating SPICE-compatible output for the circuit.
 * </p>
 * @author Garen Shanoian
 */

    public interface Interface {
    
   /**
    * Prints an introduction and user manual for the program.
    * <p>
    * This method is used to explain the purpose of the program and provide 
    * instructions for its operation.
    * </p>
    */
    public void Introduction();
    
   /**
    * Starts the program's operation by processing user inputs and managing 
    * the program flow through conditional operations.
    * <p>
    * This method is intended to handle the core logic and decision-making of the interface.
    * </p>
    */
    public void begin();
    
   /**
    * Generates a SPICE-compatible representation of the circuit.
    * <p>
    * The output adheres to the SPICE format as outlined in the lab manual,     
    * providing a description of the circuit suitable for simulation.
    * </p>
    */
    public void spice();
      
    
}//End interface Interface

