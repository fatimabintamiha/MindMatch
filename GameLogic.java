
package mindmatch;

import java.util.ArrayList;
import java.util.Collections;

public class GameLogic {

    private ArrayList<String> animals;

    public GameLogic() {

        animals = new ArrayList<>();

        // Eight cute animals
        String[] animalList = {

            "🐱",  // Cat
            "🐼",  // Panda
            "🐰",  // Rabbit
            "🦊",  // Fox
            "🐻",  // Bear
            "🐸",  // Frog
            "🐵",  // Monkey
            "🐧"   // Penguin

        };

        // Add each animal twice
        for (String animal : animalList) {

            animals.add(animal);
            animals.add(animal);

        }

        // Shuffle animals randomly
        Collections.shuffle(animals);
    }

    // Return animal at a specific position
    public String getAnimal(int index) {

        return animals.get(index);
    }
}
