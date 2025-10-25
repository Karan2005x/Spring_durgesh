package testprograms;

public class TestClass {
    public static void main(String[] args) {

        TestClass testClass = new TestClass();

        System.out.println(testClass.lenght("Kara"));
    }
    public boolean lenght(String s)
    {
        if(s.length()>10){
            return true;
        }
        else {
            return false;
        }


    }
}
