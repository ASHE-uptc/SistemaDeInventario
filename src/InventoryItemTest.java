import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class InventoryItemTest {
    
    @Test
    public void testGetQuantityNotNegative(){
        InventoryItem inventory=new InventoryItem("Mouse",20, 6000);
        assertTrue(inventory.getQuantity()>0);

        InventoryItem inventory2=new InventoryItem("Stereo",0, 0);
        assertFalse(inventory2.getQuantity()>0);
    }

    @Test
    public void testGetPriceNotNegative(){
        InventoryItem inventory=new InventoryItem("Mouse",20, 6000);
        assertTrue(inventory.getPrice()>0);

        InventoryItem inventory2=new InventoryItem("Keyboard",0, 0);
        assertFalse(inventory2.getPrice()>0);
    }


    @Test
    public void testAddStock() {
        InventoryItem inventory=new InventoryItem("Hojas", 30, 100);
        inventory.addStock(10);
        assertEquals(30+10, inventory.getQuantity());
    }   

    @Test
    public void testGetQuantity() {
        InventoryItem inventory=new InventoryItem("Hojas", 30, 100);
    }

    @Test
    public void testSell() {
        InventoryItem inventory=new InventoryItem("Hojas", 30, 100);
        inventory.sell(20);
        assertEquals(10, inventory.getQuantity());
    }

    @Test
    public void testTotalValue() {
        InventoryItem inventory=new InventoryItem("Hojas", 30, 100);
        assertEquals(30*100, inventory.totalValue(), 0.001);
    }

    @Test
    public void testNegativeItem(){
        assertThrows(IllegalArgumentException.class, ()->{
            InventoryItem inventory=new InventoryItem("Bananos", -30, 800);
        });
    }

    @Test
    public void testNegativePrice(){
        assertThrows(IllegalArgumentException.class, ()->{
            InventoryItem inventory=new InventoryItem("Bananos", 30, -800);
        });
    }

    @Test
    public void testAddNegativeOrZeroStock(){
        InventoryItem inventory=new InventoryItem("Curuba", 300, 1000);
        assertThrows(IllegalArgumentException.class,()->{
            inventory.addStock(-5);
        });
        assertThrows(IllegalArgumentException.class,()->{
            inventory.addStock(0);
        });
    }

    @Test
    public void testSellNegativeOrZeroStock(){
        InventoryItem inventory=new InventoryItem("Curuba", 300, 1000);
        assertThrows(IllegalArgumentException.class,()->{
            inventory.sell(-8);
        });
        assertThrows(IllegalArgumentException.class,()->{
            inventory.sell(0);
        });
    }

    @Test
    public void testSellUnavailableStock(){
        InventoryItem inventory=new InventoryItem("Kiwi", 200, 1500);
        assertThrows(IllegalStateException.class,()->{
            inventory.sell(210);
        });
    }
}
