package inheritanceDemo;

// 'extends MultilevelInheritanceA' means class B inherits the variables and methods of class A.
public class MultilevelInheritanceB extends MultilevelInheritanceA{
    
    // Declares an integer variable 'mulB' and initializes it to 20.
    // This variable, along with those inherited from A, will be inherited by C.
    int mulB = 20;
    
    // Defines a public method that prints a message indicating it's from class B.
    // This method, along with those inherited from A, will be inherited by C.
    public void MultilevelB() {
        System.out.println("I am from MultilevelInheritanceB class");
    }


}