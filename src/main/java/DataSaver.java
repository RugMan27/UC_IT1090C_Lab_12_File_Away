import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class DataSaver {

    private static ArrayList<ArrayList<String>> data = new ArrayList<>();
    private static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<String> headers = new ArrayList<>();
        headers.add("First Name");
        headers.add("Last Name");
        headers.add("ID Number");
        headers.add("Email");
        headers.add("Year Of Birth");
        data.add(headers);
        do {
            String name = SafeInput.getNonZeroLenString(in, "First name");
            String lastName = SafeInput.getNonZeroLenString(in, "Last name");
            String idNumber = String.format("%06d", SafeInput.getRangedInt(in, "ID number",1,999999));
            String email = SafeInput.getNonZeroLenString(in, "Email");
            String yearOfBirth = String.valueOf(SafeInput.getRangedInt(in,"Enter Birth Year", 1000, 2025));

            ArrayList<String> record = new ArrayList<>();
            record.add(name);
            record.add(lastName);
            record.add(idNumber);
            record.add(email);
            record.add(yearOfBirth);

            data.add(record);

        }while (SafeInput.YNConfirm(in,"Would you like to add another entry?"));

        saveData(data, SafeInput.getNonZeroLenString(in, "Name Of File") +".csv");
    }

    private static void saveData(ArrayList<ArrayList<String>> data, String fileName) {
        try (FileWriter writer = new FileWriter(fileName)) {  // try-with-resources auto closes

            for (ArrayList<String> record : data) {

                for (int i = 0; i < record.size(); i++) {
                    writer.append(record.get(i));
                    if (i < record.size() - 1) {
                        writer.append(",");  // no trailing comma
                    }
                }

                writer.append("\n");
            }

        } catch (IOException e) {
            System.out.println("Error writing to file");
            throw new RuntimeException(e);
        }
    }
}
