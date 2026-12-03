import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class day2year2026 {
    public static void main(String[] args) {
        System.out.println(part1());
        System.out.println(part2());
    }

    public static int part1() {
        int ans = 0;
        int letter = 0;
        ArrayList<String> fileData = getFileData("src/data");
        for (int i = 0; i < fileData.get(0).length(); i++) {
            char character = fileData.get(0).charAt(i);
            if (character == 'r') {
                letter++;
                if (letter == 6) letter = 0;
                ans++;
                while (letter != 0) {
                    letter++;
                    if (letter == 6) letter = 0;
                    ans++;
                }
            }
            if (character == 'o') {
                letter++;
                if (letter == 6) letter = 0;
                ans++;
                while (letter != 1) {
                    letter++;
                    if (letter == 6) letter = 0;
                    ans++;
                }
            }
            if (character == 'y') {
                letter++;
                if (letter == 6) letter = 0;
                ans++;
                while (letter != 2) {
                    letter++;
                    if (letter == 6) letter = 0;
                    ans++;
                }
            }
            if (character == 'g') {
                letter++;
                if (letter == 6) letter = 0;
                ans++;
                while (letter != 3) {
                    letter++;
                    if (letter == 6) letter = 0;
                    ans++;
                }
            }
            if (character == 'b') {
                letter++;
                if (letter == 6) letter = 0;
                ans++;
                while (letter != 4) {
                    letter++;
                    if (letter == 6) letter = 0;
                    ans++;
                }
            }
            if (character == 'v') {
                letter++;
                if (letter == 6) letter = 0;
                ans++;
                while (letter != 5) {
                    letter++;
                    if (letter == 6) letter = 0;
                    ans++;
                }
            }
        }
        return ans;
    }

    public static int part2() {
        int ans = 0;
        ArrayList<String> fileData = getFileData("src/data");
        int length = fileData.get(0).length();
        ans = length * 6 - 5;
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
