import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;


public class day1year2026 {
    public static void main(String[] args) {
        ArrayList<String> lines = getFileData("src/data");
        ArrayList<Integer> nums = new ArrayList<>();
        ArrayList<Integer> count = new ArrayList<>();
        System.out.println(lines);
        for (int i = 0; i < lines.size(); i++) {
            int val = Integer.parseInt(lines.get(i));
            if (!nums.contains(val)) {
                nums.add(val);
                count.add(0);
            }
            for (int j = 0; j < nums.size(); j++) {
                if (val == nums.get(j)) {
                    count.set(j, count.get(j) + 1);
                    break;
                }
            }
        }
        ArrayList<Integer> countSorted = (ArrayList<Integer>) count.clone();
        countSorted.sort(Comparator.reverseOrder());
        ArrayList<Integer> IDs = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            int val = countSorted.get(i);
            int pos = 0;
            for (int j = 0; j < count.size(); j++) {
                if (count.get(j) == val) {
                    pos = j;
                    break;
                }
            }
            System.out.println(pos);
            IDs.add(nums.get(pos));
        }
        int ans = 1;
        for (int i = 0; i < IDs.size(); i++) {
            ans *= IDs.get(i);
            System.out.println(IDs.get(i));
        }

        System.out.println(ans);
        System.out.println(nums.get(34));
    }




    public static ArrayList<String> getFileData(String fileName) {
        ArrayList<String> fileData = new ArrayList<String>();
        try {
            File f = new File(fileName);
            Scanner s = new Scanner(f);
            while (s.hasNextLine()) {
                String line = s.nextLine();
                if (!line.equals(""))
                    fileData.add(line);
            }
            return fileData;
        }
        catch (FileNotFoundException e) {
            return fileData;
        }
    }
}

