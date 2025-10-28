import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.myzoo.animals.*;
import com.myzoo.cages.*;
import com.myzoo.*;
import com.myzoo.exceptions.*;

public class ZooTest {

    private Zoo zoo;
    private LionCage lionCage;
    private UngulateCage ungulateCage;
    private BirdCage<Bird> birdCage;

    @BeforeEach
    void setUp() {
        zoo = new Zoo();
        lionCage = new LionCage(2);
        ungulateCage = new UngulateCage(3);
        birdCage = new BirdCage<>(1);
    }

    @Test
    void testAddAndRemoveAnimal_Success() {
        Lion simba = new Lion("Сімба");
        lionCage.addAnimal(simba);

        assertEquals(1, lionCage.getOccupiedCount());
        assertEquals(2, lionCage.getMaxCapacity());

        lionCage.removeAnimal(new Lion("Сімба")); // Перевірка .equals()
        assertEquals(0, lionCage.getOccupiedCount());
    }

    @Test
    void testAddAnimal_ThrowsCageFullException() {
        birdCage.addAnimal(new Eagle("Орел1"));
        assertEquals(1, birdCage.getOccupiedCount());

        // перевіряю, що спроба додати тварину у повний вольєр кидає виняток
        CageFullException exception = assertThrows(CageFullException.class, () -> {
            birdCage.addAnimal(new Eagle("Орел2"));
        });

        assertEquals("Вольєр заповнений. Максимальна ємність: 1", exception.getMessage());
        assertEquals(1, birdCage.getOccupiedCount()); // кількість не змінюється
    }

    @Test
    void testRemoveAnimal_ThrowsAnimalNotFoundException() {
        Lion simba = new Lion("Сімба");
        lionCage.addAnimal(simba);

        // намагаюсь виселити тварину з вольєру, якої там немає
        AnimalNotFoundException exception = assertThrows(AnimalNotFoundException.class, () -> {
            lionCage.removeAnimal(new Lion("Муфаса"));
        });

        assertEquals("Тварина Lion Муфаса не знайдена у вольєрі.", exception.getMessage());
        assertEquals(1, lionCage.getOccupiedCount()); // Кількість не змінилась
    }

    @Test
    void testGenericConstraints_UngulateCage_AcceptsSubtypes() {
        // Вольєр для копитних (UngulateCage) має приймати Zebra та Giraffe
        ungulateCage.addAnimal(new Zebra("Марті"));
        ungulateCage.addAnimal(new Giraffe("Мелман"));

        assertEquals(2, ungulateCage.getOccupiedCount());

    }

    @Test
    void testZoo_GetCountOfAnimals_WithWildcards() {
        lionCage.addAnimal(new Lion("Сімба"));
        lionCage.addAnimal(new Lion("Нала"));

        ungulateCage.addAnimal(new Zebra("Марті"));
        ungulateCage.addAnimal(new Giraffe("Мелман"));

        birdCage.addAnimal(new Eagle("Скай"));

        zoo.addCage(lionCage);
        zoo.addCage(ungulateCage);
        zoo.addCage(birdCage);

        assertEquals(5, zoo.getCountOfAnimals());
    }
}