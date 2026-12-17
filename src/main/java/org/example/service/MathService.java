package org.example.service;

import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class MathService {

    public int sum(List<Integer> numbers) {
        return Optional.ofNullable(numbers)
                .orElseGet(Collections::emptyList)
                .stream()
                .filter(Objects::nonNull)
                .reduce(0, Integer::sum);
    }

    public List<Integer> getPrimeNumbers(List<Integer> numbers) {
        return Optional.ofNullable(numbers)
                .orElseGet(Collections::emptyList)
                .stream()
                .filter(Objects::nonNull)
                .filter(MathService::isPrime)
                .toList();
    }

    public List<List<Integer>> getListsWithPrimeElements(List<List<Integer>> list) {
        return Optional.ofNullable(list)
                .orElseGet(Collections::emptyList)
                .stream()
                .filter(Objects::nonNull)
                .filter(list1 -> !list1.isEmpty())
                .filter(
                        list1 -> list1.stream().allMatch(integer -> (integer != null && isPrime(integer)))
                )
                .toList();
    }

    private static boolean isPrime(int number) {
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
}
