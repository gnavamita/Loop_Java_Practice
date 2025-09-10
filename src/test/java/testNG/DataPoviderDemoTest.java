package testNG;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataPoviderDemoTest {

//    @Test(dataProvider ="dataSet" )
//    public void test(String username, String password){
//        System.out.println(username + "==="+ password);
//    }
//
//    @Test(dataProvider ="dataSet1" )
//    public void test(String username, String password, String test){
//        System.out.println(username + "==="+ password+ "==="+ test);
//    }
//
//@DataProvider
//public Object[][] dataSet1(){
//
//        return new Object[][] {
//                {"username", "password", "test"},
//                {"username1", "password1","test1"},
//                {"username2", "password2", "test2"},
//                {"username3", "password3", "test3"},
//        };
//}
//
//    @DataProvider
//    public Object[][] dataSet(){
//        Object[][] dataset = new Object[4][2];
//
//        dataset[0][0] = "ueer1";
//        dataset[0][1] = "pass1";
//
//        dataset[1][0] = "ueer2";
//        dataset[1][1] = "pass2";
//
//        dataset[2][0] = "ueer3";
//        dataset[2][1] = "pass3";
//
//        dataset[3][0] = "ueer4";
//        dataset[3][1] = "pass4";
//
//       return dataset;
//    }
//@Test(dataProvider = "navamita")
//    public void excel(String username , String password){
//    System.out.println(username+"="+password);
//    }
//
//
//
//    @DataProvider
//    public Object[][] navamita(){
//
//        Object[][] obj = new Object[4][2];
//
//        obj[0][0] = "user1";
//        obj[0][1] = "pass1";
//
//        obj[1][0] = "user2";
//        obj[1][1] = "pass2";
//
//
//        return obj;
//    }


    @Test(dataProvider = "mindtree")
    public void lti(String row, String column){
        System.out.println(row+"="+ column);
    }

    @DataProvider
    public Object[][] mindtree(){
    Object[][] interview = new Object[4][2];

    interview[0][0] = "user1";
    interview[0][1] = "pass1";

    interview[1][0] = "user2";
    interview[1][1] = "user2";


    return interview;

    }
}
