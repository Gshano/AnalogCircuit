package coe318.lab7;

import java.util.*;
//importing all packages
/**
 * The {@code UserMain} class implements the {@link Interface} to provide a user interface 
 * for creating and simulating an analog circuit.
 * <p>
 * Users can input circuit elements (resistors and voltage sources) following a specific format, 
 * view the circuit in SPICE-compatible format, and terminate the program with commands.
 * </p>
 * @author Garen Shanoian
 */
public class UserMain implements Interface{
    String user;
    ArrayList<Object> Element = new ArrayList<>();
    Scanner scan = new Scanner(System.in);
    //intilizing scanner scan to recieve user inputs
    
@Override
    public void Introduction(){
        System.out.println("             Welcome To The Analog Circuit Program");  
        System.out.println("             -------------------------------------");        
        System.out.println("To input a Voltage or Resistor use the follwing format (V/R n1 n2 Value)");
        System.out.println("To print out your Circuit type \"SPICE\"");
        System.out.println("To end/exit the program type \"END\"");
        System.out.println("DISCLAIMER: Igonre Case Sensitivity for all Inputs");
        System.out.println("\nEnter your input:");
        begin();
    }//End Introduction()
    //introduction method used to print introduction manual for user
    
    @Override
    public void begin(){
        //while loop to keep the if-else statments running infinitly until a break statment is met
        while(true){
            user = scan.nextLine().trim();   
            //scaning String inputs from the user with .trim() to exclude any spaces
            if(user.equalsIgnoreCase("end")){
                System.out.println("All done");
                break;
            }//Statment To End the program
            else if(user.equalsIgnoreCase("spice")){
                spice();
            }//Statment to implement spice command as mentioned in manual 
            else{
                String[] value = user.split(" ");
                if(value.length != 4){            
                    System.out.println("Error: ^^Make Sure To Follow Manual Format^^");
                }//Statement to make sure the Array of Strings do not surpase 4 characters 
                else{
                    if(user.toLowerCase().startsWith("v")){
                        double x;
                        Node n1 = new Node();
                        Node n2 = new Node();
                        //using parse into to turn String into int/double Values
                        n1.nodeNum = Integer.parseInt(value[1]);
                        n2.nodeNum = Integer.parseInt(value[2]);
                        x = Double.parseDouble(value[3]);
                        VoltSource v = new VoltSource(x, n1, n2);
                        Element.add(v);
                    }
                    else if (user.toLowerCase().startsWith("r")){
                       double y;
                       Node n1 = new Node();
                       Node n2 = new Node();
                       n1.nodeNum = Integer.parseInt(value[1]);
                       n2.nodeNum = Integer.parseInt(value[2]);
                       y = Double.parseDouble(value[3]);
                       Resistor r = new Resistor(y, n1, n2);
                       Element.add(r);                              
                    }//End Inner Else-if
                }
            }//End Outter Else-if 
        }//End While loop
    }//End Begin
    
    
    @Override
    public void spice(){
        for(Object print : Element){
            System.out.println(print);
        }//using inhanced for loop to print all object in Array element on the Variable object o (Used to print out when user input spice)
    }//End Spice()
    
    public static void main(String[] args){
        UserMain m = new UserMain();
        m.Introduction();
    }
}