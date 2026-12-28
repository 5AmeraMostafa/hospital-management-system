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
public class DeletepageTest {
    
    public DeletepageTest() {
    }
    Deletepage delete = new Deletepage();
  
    
     @Test
      public void testCheckInputs_Valid20() {
     boolean result = delete.checkInput("137813");
        assertTrue(result);}

        @Test
        public void testCheckInputs_Valid19() {
        
        boolean result = delete.checkInput("");
        assertFalse(result);
           }
    
   @Test
   public void testCheckInputs_Valid1() {
        
        boolean result = delete.checkInput("jhfdksdh");
        assertFalse(result);
    }

    
   @Test
    public void testMain() {
        System.out.println("Deletepage");
        String[] args = null;
        Deletepage.main(args);
        // TODO review the generated test code and remove the default call to fail.
       //fail("The test case is a prototype.");
    }
    
}
