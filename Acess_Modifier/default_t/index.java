package Acess_Modifier.default_t;

public class index {
    protected String name="pratyush"; // protected access modifier, accessible within the same package
    int passcode=7037; // Default access modifier, accessible within the same package
    public static void main(String[] args) {
        index obj = new index();
        System.out.println("Hello, " + obj.name); // Accessible in same class
        System.out.println("Passcode: " + obj.passcode); // Accessible in same class
    }
}
class index_sub extends index {
    public void display() {
        System.out.println("Hello, " + name); // Accessible in subclass - protected access modifier
        System.out.println("Passcode: " + passcode); // Accessible in subclass - default access modifier
    //Both the protected member name and the default member passcode are accessible in the subclass index_sub, because they are in the same package.
    }
}
