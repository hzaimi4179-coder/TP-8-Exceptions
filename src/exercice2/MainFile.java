package exercice2;

import java.util.*;

public class MainFile {
    public static void main(String[] args) {
        List<Integer> nums = FileUtil.readNumbers("file.txt");

        // Affichage 
        System.out.println("Nombres lus : " + nums);
        if (!nums.isEmpty()) {
            int sum = 0;
            for (int n : nums) sum += n;
            double avg = sum / (double) nums.size();
            System.out.println("Somme = " + sum + ", Moyenne = " + avg);
        }
    }
}