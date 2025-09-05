package org.example;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[][] myArray = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 },
                { 13, 14, 15, 16 }
        };

        System.out.println(myArray[1][2]);
        System.out.println(myArray[3][2]);

        for (int[] baris : myArray) {
            for (int value : baris) {
                System.out.println(value);
            }
        }

        for (int baris = 0; baris < myArray.length; baris++) {
            for (int kolom = 0; kolom < myArray[baris].length; kolom++) {
                int cell = myArray[baris][kolom];
                System.out.println("Baris ke " + baris + " Kolom ke " + kolom + " Nilainya adalah = " + cell);
            }
        }

        int [][] gameMap = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}
        };
    String spawn = " ";

        for (int baris = 0; baris < gameMap.length; baris++) {
            for (int kolom = 0; kolom < gameMap[baris].length; kolom++) {
                int cell = myArray[baris][kolom];
                if (cell % 3 == 0) {
                    spawn += "\nX: " + baris + "," + "Y: " + kolom;
                    continue;
                }

                System.out.println("Safe => X: " + baris + "," + "Y: " + kolom + " " + cell);
            }
        }

        System.out.println("Spawn: " + spawn);
        // berikut adalah map untuk game
        // map yang sisa bagi 3 = 0 adalah
        // tempat enemy berada, hindari map itu
        // spawn -> nyatet letak koordinat musuh (x % 3 = 0).
        // catatan spawn di cetak
    }
} 