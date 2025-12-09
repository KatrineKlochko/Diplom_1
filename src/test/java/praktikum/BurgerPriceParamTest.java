package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@RunWith(Parameterized.class)
public class BurgerPriceParamTest {

    private final float bunPrice;
    private final float saucePrice;
    private final float fillingPrice;

    private Burger burger;
    private Bun bunMock;
    private Ingredient sauceMock;
    private Ingredient fillingMock;

    public BurgerPriceParamTest(float bunPrice, float saucePrice, float fillingPrice) {
        this.bunPrice = bunPrice;
        this.saucePrice = saucePrice;
        this.fillingPrice = fillingPrice;
    }

    @Parameterized.Parameters(name = "bun={0}, ing1={1}, ing2={2}")
    public static Collection<Object[]> params() {
        return Arrays.asList(new Object[][]{
                {100f, 20f, 40f},
                {50f, 5f, 5f},
                {1.5f, 0.5f, 0.7f}
        });
    }

    @Before
    public void setUp() {
        burger = new Burger();

        bunMock = mock(Bun.class);
        sauceMock = mock(Ingredient.class);
        fillingMock = mock(Ingredient.class);

        when(bunMock.getPrice()).thenReturn(bunPrice);
        when(bunMock.getName()).thenReturn("white bun");

        when(sauceMock.getPrice()).thenReturn(saucePrice);
        when(sauceMock.getType()).thenReturn(IngredientType.FILLING);
        when(sauceMock.getName()).thenReturn("dinosaur");

        when(fillingMock.getPrice()).thenReturn(fillingPrice);
        when(fillingMock.getType()).thenReturn(IngredientType.SAUCE);
        when(fillingMock.getName()).thenReturn("sour cream");
    }

    @Test
    public void testGetPriceParameterized() {
        burger.setBuns(bunMock);
        burger.addIngredient(sauceMock);
        burger.addIngredient(fillingMock);

        float expected = bunPrice * 2 + saucePrice + fillingPrice;
        assertEquals(expected, burger.getPrice(), 0.0001);
    }
}
