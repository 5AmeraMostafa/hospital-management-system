/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package projectswe1;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 *
 * @author Dell
 */
public class loginpageTest {
    
    public loginpageTest() {
    }
    loginpage login = new loginpage();
  

   @Test
      public void testCheckInputs_Valid() {
     boolean result = login.checkInput("maha245","14214");
        assertTrue(result);}
      @Test
      public void testCheckInputs_Valid1() {
     boolean result = login.checkInput("123maha","fsid2");
        assertFalse(result);}
@Test
      public void testCheckInputs_Valid2() {
     boolean result = login.checkInput("","");
        assertFalse(result);}
      
      @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        loginpage.main(args);
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }
    
}
