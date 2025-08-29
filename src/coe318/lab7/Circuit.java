package coe318.lab7;
import java.util.ArrayList;
/**
 * The {@code Circuit} class represents an electrical circuit containing resistors and voltage sources.
 * It uses the Singleton design pattern to ensure that only one instance of the circuit exists during program execution.
 * <p>
 * This class provides methods to add resistors and voltage sources to the circuit,
 * as well as to retrieve a string representation of the circuit's components.
 * </p>
 * @author Garen Shanoian
 */

//CODE MOSTLY FROM LAB 6
public class Circuit {
    
    //Initilizing Private Insatance Variables   
    /**
     * A list to store all resistors in the circuit.
     */
    public ArrayList<Resistor> resistors = new ArrayList<Resistor>();
    /**
     * A list to store all voltage sources in the circuit.
     */
    public ArrayList<VoltSource> voltSource = new ArrayList<VoltSource>();
    /**
     * The single instance of the {@code Circuit} class (Singleton design pattern).
     */
    private static Circuit instance = null;
    //NEW: Added Array list for Voltages

    /**
     * Returns the single instance of the {@code Circuit} class.
     * If no instance exists, it creates one.
     * <p>
     * This method ensures that only one circuit instance is created and shared across the program.
     * </p>
     * @return the single instance of the {@code Circuit} class
     */
    public static Circuit getInstance(){
        if(instance == null){
            instance = new Circuit();
        }
        return instance;
    }//End getInstance()
    //Implementing Singlton Code from Manual (Lab6)

    /**
     * Private constructor to prevent instantiation from outside the class.
     * This is a key feature of the Singleton design pattern.
     */
    private Circuit(){}//End Constructor Circuit()

   /**
    * Adds a resistor to the circuit.
    * @param r the resistor to add
    */
    public void addResistor(Resistor r){
        resistors.add(r);
    }//End addResistor()
    
    /**
     * Adds a voltage source to the circuit.
     * @param v the voltage source to add
     */
    public void addVoltage(VoltSource v){
        voltSource.add(v);
    }//End addVoltage()
    //NEW: Added add method for Voltage

   /**
    * Returns a string representation of the circuit.
    * <p>
    * The representation includes the details of all resistors in the circuit.
    * Voltage sources are currently not included in the output.
    * </p>
    * @return a string listing all resistors in the circuit
    */
    @Override
    public String toString(){
        String CircuitStr = new String();

    for(int i=0; i<this.resistors.size(); i++){
        CircuitStr += this.resistors.get(i).toString() + "\n";
        }//Using for loop to go through ArrayList
    //printing String representation of each Resistor
    return(CircuitStr);
    }//end toString()
     
}//End Class Circuit