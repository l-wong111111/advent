import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class day3year2026 {
    public static void main(String[] args) {
        System.out.println(part1());
        System.out.println(part2());
    }

    public static int part1() {
        int ans = 0;

        ArrayList<String> fileData = getFileData("src/data");
        for (int i = 0; i < fileData.size(); i++) {
            for (int j = 0; j < fileData.get(0).length(); j++) {
                String letter = fileData.get(i).substring(j, j + 1);
                int length = 1;
                while (i + length < fileData.size() && j + length < fileData.get(i).length()) {
                    String bottom = fileData.get(i + length).substring(j, j + 1);
                    String right = fileData.get(i).substring(j + length, j + 1 + length);
                    String bottomright = fileData.get(i + length).substring(j + length, j + 1 + length);
                    if (bottom.equals(right) && right.equals(bottomright) && bottomright.equals(letter) && letter.equals("#")) ans++;
                    length++;
                }
            }
        }
        return ans;
    }

    public static int part2() {
        int ans = 0;
        ArrayList<String> fileData = getFileData("src/data");
        for (int i = 0; i < fileData.size(); i++) {
            for (int j = 0; j < fileData.get(0).length(); j++) {
                String letter = fileData.get(i).substring(j, j + 1);
                int length = 1;
                while (i + length < fileData.size() && j + length < fileData.get(i).length()) {
                    for (int k = 0; k < fileData.get(i).length(); k++) {
                        System.out.println(i + "." + j + "." + k + "." + length);
                        if (i + length + k < fileData.size() && j - k > 0) {
                            System.out.println("s");
                            String bottom = fileData.get(i + length).substring(j - k, j - k + 1);
                            System.out.print(bottom);
                            String right = fileData.get(i + k).substring(j + length, j + 1 + length);
                            System.out.print(right);
                            String bottomright = fileData.get(i + length + k).substring(j + length - k, j + 1 + length - k);


                            System.out.print(bottomright);
                            if (bottom.equals(right) && right.equals(bottomright) && bottomright.equals(letter) && letter.equals("#")) {
                                ans++;
                                System.out.println(ans);
                            }
                        }

                    }
                    System.out.println();
                    length++;
                }
            }
        }
        return ans;
    }

    public static ArrayList<String> getFileData(String fileName) {
        ArrayList<String> fileData = new ArrayList<String>();
        try {
            File f = new File(fileName);
            Scanner s = new Scanner(f);
            while (s.hasNextLine()) {
                String line = s.nextLine();
                fileData.add(line);
            }
            return fileData;
        }
        catch (FileNotFoundException e) {
            return fileData;
        }
    }
}
