package inheritanceDemo;

public class MultilevelInheritanceMain {

    public static void main(String[] args) {
        // Creates an object/instance of the lowest-level class, MultilevelInheritanceC.
        // This single object 'mic' has access to all members of A, B, and C.
        MultilevelInheritanceC mic = new MultilevelInheritanceC();
        
        // --- Accessing Members from MultilevelInheritanceA (Inherited) ---
        // Prints the value of 'mulA', which is inherited from class A.
        System.out.println("I am from  MultilevelInheritanceA variable: " +mic.mulA);
        // Calls the 'MultilevelA' method, which is inherited from class A.
        mic.MultilevelA();
        
        System.out.println("-----------------------------------------------------");
        
        // --- Accessing Members from MultilevelInheritanceB (Inherited) ---
        // Prints the value of 'mulB', which is inherited from class B.
        System.out.println("I am from  MultilevelInheritanceB variable: " +mic.mulB);
        // Calls the 'MultilevelB' method, which is inherited from class B.
        mic.MultilevelB();
        
        System.out.println("-----------------------------------------------------");
        
        // --- Accessing Members from MultilevelInheritanceC (Own Members) ---
        // Prints the value of 'mulC', which belongs directly to class C.
        System.out.println("I am from  MultilevelInheritanceC variable: " +mic.mulC);
        // Calls the 'MultilevelC' method, which belongs directly to class C.
        mic.MultilevelC();
        
    }

}