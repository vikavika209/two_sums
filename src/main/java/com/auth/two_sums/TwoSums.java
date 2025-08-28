package com.auth.two_sums;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class TwoSums {

    private static int[] findTwoSum(int[] arr, int target) {
        int l = 0, r = arr.length - 1;
        while (l < r) {
            int sum = arr[l] + arr[r];
            if (sum == target) {
                return new int[]{arr[l], arr[r]};
            } else if (sum < target) {
                l++;
            } else {
                r--;
            }
        }
        return null;
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String line = br.readLine();
        String targetLine = br.readLine();

        if (line == null || targetLine == null) {
            System.err.println("Ожидаются две строки: массив и целевая сумма.");
            return;
        }

        try {
            int[] arr = Arrays.stream(line.trim().split("[,\\s]+"))
                    .filter(s -> !s.isEmpty())
                    .mapToInt(Integer::parseInt)
                    .toArray();

            int target = Integer.parseInt(targetLine.trim());

            int[] pair = findTwoSum(arr, target);
            if (pair != null) {
                System.out.println(pair[0] + "+" + pair[1] + " = " + target);
            } else {
                System.out.println("Нет решений");
            }

        }catch (NumberFormatException e){
            System.out.println("Неверный формат ввода -> необходимо ввести числа");
        }
    }

}
