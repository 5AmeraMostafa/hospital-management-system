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
public class UpdateTest {
    updatepage update = new updatepage();

   
    @Test
      public void testCheckInputs_Valid20() {
     boolean result = update.checkInputs("137813");
        assertTrue(result);}

        @Test
        public void testCheckInputs_Valid19() {
        
        boolean result = update.checkInputs("");
        assertFalse(result);
           }
    
   @Test
   public void testCheckInputs_Valid1() {
        
        boolean result = update.checkInputs("jhfdksdh");
        assertFalse(result);
    }
  
   @Test
   public void testCheckInputs_Valid3() {
        
        boolean result = update.checkInputs1("1196" ,"19");
        assertTrue(result);
    }
   @Test
   public void testCheckInputs_Valid4() {
        
        boolean result = update.checkInputs1("" ,"");
        assertFalse(result);
    }
   @Test
   public void testCheckInputs_Valid5() {
        
        boolean result = update.checkInputs1("35345f" ,"-3j");
        assertFalse(result);
    }
   
@Test
    public void testMain() {
        System.out.println("updatepage");
        String[] args = null;
        updatepage.main(args);
        // TODO review the generated test code and remove the default call to fail.
       // fail("The test case is a prototype.");
    }

    

    
}
