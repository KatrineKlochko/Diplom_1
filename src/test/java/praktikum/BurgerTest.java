package praktikum;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class BurgerTest {

    private Burger burger;
    private Bun bunMock;
    private Ingredient fillingMock;
    private Ingredient sauceMock;

    @Before
    public void setUp() {
        burger = new Burger();

        bunMock = mock(Bun.class);
        fillingMock = mock(Ingredient.class);
        sauceMock = mock(Ingredient.class);

        when(bunMock.getName()).thenReturn("black bun");

        when(fillingMock.getName()).thenReturn("cutlet");
        when(fillingMock.getType()).thenReturn(IngredientType.FILLING);

        when(sauceMock.getName()).thenReturn("hot sauce");
        when(sauceMock.getType()).thenReturn(IngredientType.SAUCE);
    }

    @Test
    public void testSetBuns() {
        burger.setBuns(bunMock);
        assertEquals(bunMock, burger.bun);
    }

    @Test
    public void testAddIngredient() {
        burger.addIngredient(fillingMock);
        assertEquals(1, burger.ingredients.size());
    }

    @Test
    public void testAddIngredientAddsCorrectElement() {
        burger.addIngredient(fillingMock);
        assertEquals(fillingMock, burger.ingredients.get(0));
    }

    @Test
    public void testRemoveIngredientSize() {
        burger.addIngredient(fillingMock);
        burger.addIngredient(sauceMock);

        burger.removeIngredient(0);

        assertEquals(1, burger.ingredients.size());
    }

    @Test
    public void testRemoveIngredientShiftsElements() {
        burger.addIngredient(fillingMock);
        burger.addIngredient(sauceMock);

        burger.removeIngredient(0);

        assertEquals(sauceMock, burger.ingredients.get(0));
    }

    @Test
    public void testMoveIngredientPlacesSecondOnFirstPosition() {
        burger.addIngredient(fillingMock);
        burger.addIngredient(sauceMock);

        burger.moveIngredient(0, 1);

        assertEquals(sauceMock, burger.ingredients.get(0));
    }

    @Test
    public void testMoveIngredientPlacesFirstOnSecondPosition() {
        burger.addIngredient(fillingMock);
        burger.addIngredient(sauceMock);

        burger.moveIngredient(0, 1);

        assertEquals(fillingMock, burger.ingredients.get(1));
    }

    @Test
    public void testReceiptContainsBunName() {
        when(bunMock.getPrice()).thenReturn(100f);
        burger.setBuns(bunMock);
        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("(==== black bun ====)"));
    }

    @Test
    public void testReceiptContainsFilling() {
        burger.setBuns(bunMock);
        burger.addIngredient(fillingMock);
        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("= filling cutlet ="));
    }

    @Test
    public void testReceiptContainsSauce() {
        burger.setBuns(bunMock);
        burger.addIngredient(sauceMock);
        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("= sauce hot sauce ="));
    }

    @Test
    public void testReceiptContainsPriceLine() {
        when(bunMock.getPrice()).thenReturn(100f);
        burger.setBuns(bunMock);
        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("Price:"));
    }
}
