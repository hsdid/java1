package org.example.intro;

import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;

@Slf4j
public class Test {
    public static void main(String[] args) {

//        napisz metode ktora przyjmuje tablice intow
        // chcemy policzyc iloczyn wszystkich liczb w tablicy
        // wykorzystaj stream api
        int[] numbers = new int[]{100000, 2000000000};

        System.out.println(calculateNumbers(numbers));

        System.out.println((double) (5/2));
        System.out.println((double) 5/2);

        int a = 100_00;
        int b = 100_00;
        long iloczyn = (long) a * b;
        System.out.println(iloczyn);
    }

    public static long calculateNumbers(int[] array) {
        if (array == null) {
            return 0;
        }
        return Arrays.stream(array)
                .asLongStream()
                .reduce(1, (a,b) -> a * b);
    }
}
