package exercice2;

import java.io.*;
import java.util.*;
public class FileUtil {

    public static List<Integer> readNumbers(String path) {
        List<Integer> list = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();              
                if (line.isEmpty()) continue;    
                if (line.startsWith("#")) continue;

                list.add(Integer.parseInt(line));
            }

        } catch (IOException e) {
            LoggerTP2.logError("I/O error: " + e.getMessage());
        } catch (NumberFormatException e) {
            LoggerTP2.logError("Format invalide dans le fichier: " + e.getMessage());
        }

        return list;
    }

  
    public static Map<String, Double> stats(List<Integer> numbers) {
        Map<String, Double> map = new LinkedHashMap<>();
        if (numbers.isEmpty()) {
            map.put("somme", 0.0);
            map.put("moyenne", 0.0);
            map.put("min", 0.0);
            map.put("max", 0.0);
            return map;
        }

        int sum = 0, min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        for (int n : numbers) {
            sum += n;
            if (n < min) min = n;
            if (n > max) max = n;
        }
        map.put("somme", (double) sum);
        map.put("moyenne", sum / (double) numbers.size());
        map.put("min", (double) min);
        map.put("max", (double) max);

        return map;
    }
}
