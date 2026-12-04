package org.example.intro;

import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        // napisz metode ktora przyjmuje liste list integerow, jako wynik zwraca listy ktore zawierają tylko liczby pierwsze
        // [[2, 5, 7], [], [null, 7], [13], [1, 7]] -> [[2, 5, 7], [13]]

        // liczba pierwsza ma tylko wwa dzielniki 1 i sama siebie

        List<List<Integer>> list = new ArrayList<>();
        List<Integer> listIntegers1 = new ArrayList<>(List.of(2, 35, 6));
        List<Integer> listIntegers2 = new ArrayList<>();
        List<Integer> listIntegers3 = new ArrayList<>();
        listIntegers3.add(null);
        listIntegers3.add(7);
        List<Integer> listIntegers4 = new ArrayList<>(List.of(13));
        List<Integer> listIntegers5 = new ArrayList<>(List.of(1, 7));

        list.add(listIntegers1);
        list.add(listIntegers2);
        list.add(listIntegers3);
        list.add(listIntegers4);
        list.add(listIntegers5);

        List<List<Integer>> result = getListsWithPrimeIntegers(list);

        System.out.println(result);
    }

//    public static List<List<Integer>> getListsWithPrimeIntegers(List<List<Integer>> list) {
//        List<List<Integer>> result = new ArrayList<>();
//        for (List<Integer> integerList : list) {
//            if (listContainsPrimeIntegers(integerList)) {
//                result.add(integerList);
//            }
//        }
//
//        return result;
//    }
//
//    public static boolean listContainsPrimeIntegers(List<Integer> list) {
//        if (list.isEmpty()) {
//            return false;
//        }
//
//        for (Integer i : list) {
//            if (i == null || !isPrime(i)) {
//                return false;
//            }
//        }
//
//        return true;
//    }

    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }

    // zmodyfikuj zadanie, zeby tynm razem zwracało listy, ktorych suma liczb jest liczbą pierwszą

    public static List<List<Integer>> getListsWithPrimeIntegers(List<List<Integer>> list) {
        return Optional.ofNullable(list).orElseGet(Collections::emptyList)
                .stream()
                .filter(Objects::nonNull)
                .filter(Main::listContainsPrimeIntegers)
                .toList();
    }

    public static boolean listContainsPrimeIntegers(List<Integer> list) {
        int sum = list.stream()
                .filter(Objects::nonNull)
                .reduce(0, Integer::sum);

        return isPrime(sum);
    }

    public static int sumOfDigits(int num) {
        int sum = 0;
        num = Math.abs(num);
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }
}
