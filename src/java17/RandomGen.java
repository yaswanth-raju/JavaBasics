package java17;

import java.util.Random;
import java.util.random.RandomGenerator;

public class RandomGen {
    public static void main(String[] args) {
        RandomGenerator generator = RandomGenerator.of("L64X128MixRandom");
        System.out.println(generator.nextInt(100));
    }
}
