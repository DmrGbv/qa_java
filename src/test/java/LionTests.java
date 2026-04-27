import com.example.Feline;
import com.example.Lion;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class LionTests {

    @Mock
    private Feline feline;

    @Test
    public void testGetKittensReturnsMockedValue() throws Exception {
        when(feline.getKittens()).thenReturn(2);

        Lion lion = new Lion("Самец", feline);

        assertEquals(2, lion.getKittens());
    }

    @Test
    public void testGetFoodReturnsMockedFood() throws Exception {
        when(feline.getFood("Хищник")).thenReturn(List.of("Животные", "Птицы", "Рыба"));

        Lion lion = new Lion("Самка", feline);

        assertEquals(List.of("Животные", "Птицы", "Рыба"), lion.getFood());
    }

    @Test
    public void testThrowsExceptionForInvalidSex() {
        try {
            new Lion("Неизвестно", feline);
        } catch (Exception e) {
            assertEquals("Используйте допустимые значения пола животного - самец или самка", e.getMessage());
        }
    }
}