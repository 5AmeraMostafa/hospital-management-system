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
public class SignuppageTest {
    
    public SignuppageTest() {
    }
    Signuppage sign = new Signuppage();
    
   

  @Test
      public void testCheckInputs_Valid() {
     boolean result = sign.checkInput("maha245","14214");
        assertTrue(result);}
      @Test
      public void testCheckInputs_Valid1() {
     boolean result = sign.checkInput("123maha","fsid2");
        assertFalse(result);}
@Test
      public void testCheckInputs_Valid2() {
     boolean result = sign.checkInput("","");
        assertFalse(result);}

@Test
    public void testMain() {
        System.out.println("SignUP");
        String[] args = null;
        Signuppage.main(args);
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }
    
}
