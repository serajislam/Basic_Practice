package inheritanceDemo;

// 'extends MultilevelInheritanceB' means class C inherits the variables and methods of class B.
// Since B inherited from A, C indirectly inherits from A as well.
public class MultilevelInheritanceC extends MultilevelInheritanceB{
    
    // Declares an integer variable 'mulC' and initializes it to 30.
    int mulC = 30;

    // Defines a public method that prints a message indicating it's from class C.
    public void MultilevelC() {
        System.out.println("I am from MultilevelInheritanceC class");
    }

}