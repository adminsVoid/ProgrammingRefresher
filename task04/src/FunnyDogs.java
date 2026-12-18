import java.util.ArrayList;
import java.util.List;


public class FunnyDogs {
    private String name;
    private int age;
    private String barkingSound;


    FunnyDogs(String name, int age, String barkingSound) {
        this.name = name;
        this.age = age;
        this.barkingSound = barkingSound;
    }

    public String getName() {
        return this.name;
    }

    public int getAge() {
        return this.age;
    }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        }
    }


    void bark() {
        IO.println(this.name + "(" + this.age + ") barks \"" + this.barkingSound + "\".");
    }

    static void main() {
        List<FunnyDogs> dogs = new ArrayList<>();
        FunnyDogs dog1 = new FunnyDogs("Peter", 7, "Gruff-Gruff");
        FunnyDogs dog2 = new FunnyDogs("Sunny", 3, "Wooooouuuuuuf");
        FunnyDogs dog3 = new FunnyDogs("Gandalf", 9, "Boooooof-pff");
        dogs.add(dog1);
        dogs.add(dog2);
        dogs.add(dog3);

        for (FunnyDogs dog : dogs) {
            dog.bark();
        }

        IO.println();
        IO.println("Getter-Test:");
        IO.println("name dog1: " + dog1.getName() + ", age: " + dog1.getAge());
        IO.println("name dog2: " + dog2.getName() + ", age: " + dog2.getAge());
        IO.println("name dog3: " + dog3.getName() + ", age: " + dog3.getAge());

        IO.println();
        IO.println("Setter-Test:");
        dog1.setAge(8);
        dog1.setName("Petaa");
        IO.println("dog1, new name: " + dog1.getName() + ", new age: " + dog1.getAge());
        dog2.setAge(4);
        dog2.setName("Barking Master");
        IO.println("dog2, new name: " + dog2.getName() + ", new age: " + dog2.getAge());
        dog3.setAge(10);
        dog3.setName("Sarlacc");
        IO.println("dog3, new name: " + dog3.getName() + ", new age: " + dog3.getAge());


    }
}
