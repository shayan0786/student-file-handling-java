import java.io.*;
import java.util.*;

public class SaveStudent {

    private static final String DIR = "data";
    private static final String FILE = "data/students.csv";
    public static void saveToFile(List<Student> list) {

        try {
            File dir = new File(DIR);
            if (!dir.exists()) {
                dir.mkdir();
            }

            BufferedWriter bw =
                    new BufferedWriter(new FileWriter(FILE));

            for (Student s : list) {
                bw.write(s.id + "," + s.name + "," + s.marks);
                bw.newLine();
            }

            bw.close();

            System.out.println("Saved!!!!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static List<Student> loadFromFile() {

        List<Student> list = new ArrayList<>();

        File file = new File(FILE);
        if (!file.exists()) {
            return list;
        }

        try {

            BufferedReader br =
                    new BufferedReader(new FileReader(file));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int marks = Integer.parseInt(data[2]);

                list.add(new Student(id, name, marks));
            }

            br.close();

            System.out.println("Loaded!!!!");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
