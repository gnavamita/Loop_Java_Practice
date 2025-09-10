package testNG;

import org.testng.annotations.Test;

public class Parellel {

    @Test(invocationCount = 2, threadPoolSize = 3)
    public void runParallel(){
        System.out.println("Running in thread "+ Thread.currentThread().getId());
    }
}
