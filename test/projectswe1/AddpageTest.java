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
public class AddpageTest {
    
    public AddpageTest() {
    }
    Addpage add = new Addpage();
  
    
    @Test
      public void testCheckInputs_Valid20() {
     boolean result = add.checkInput("maha","ahmed","1232","10","178123");
        assertTrue(result);}

        @Test
        public void testCheckInputs_Valid19() {
        
        boolean result = add.checkInput("","","","","");
        assertFalse(result);
           }
    
   @Test
   public void testCheckInputs_Valid1() {
        
        boolean result = add.checkInput("sd224","sf35","12","ds","1324");
        assertFalse(result);
    }
  
  @Test
    public void testMain() {
        System.out.println("Addpage");
        String[] args = null;
        Addpage.main(args);
        // TODO review the generated test code and remove the default call to fail.
       //fail("The test case is a prototype.");
    }
   
 
   
    
}
