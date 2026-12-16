//The main class is the class that contains the main method
public class TestMadLib {
    public static void main(String[] args) {
        MadLib.xDisplay();

        MadLib madlibObject = new MadLib(); //instantiating the madlib object

        //call the madlib object
        madlibObject.createMadLib();
    }
}