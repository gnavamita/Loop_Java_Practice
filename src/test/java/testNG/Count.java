package testNG;

import org.testng.annotations.Test;

public class Count {

    @Test(invocationCount = 50)
    public void runMultipletimes(){
        System.out.println("this is running...");
    }
}
