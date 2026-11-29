import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;
public class DataSaver
{
    public static void main(String[] args)
    {
        Scanner pipe = new Scanner(System.in);

        ArrayList<String> records = new ArrayList<>();

        int idNumber = 1;
        boolean addAnother = true;

        while (addAnother)
        {
            System.out.println("\nEnter User Information");

            String firstName =
                    SafeInput.getNonZeroLenString(pipe, "Enter first name");

            String lastName =
                    SafeInput.getNonZeroLenString(pipe, "Enter last name");

            String email =
                    SafeInput.getNonZeroLenString(pipe, "Enter email");

            int birthYear =
                    SafeInput.getRangedInt(pipe, "Enter year of birth", 1000, 9999);

            String formattedID = String.format("%06d", idNumber);

            String record = firstName + ", " +
                    lastName + ", " +
                    formattedID + ", " +
                    email + ", " +
                    birthYear;

            records.add(record);

            System.out.println("\nRecord added!");

            idNumber++;

            addAnother = SafeInput.getYNConfirm(pipe,
                    "Would you like to enter another record?");
        }
        System.out.print("\nEnter the CSV file name (without .csv): ");
        String fileName = pipe.nextLine().trim();

        if (!fileName.toLowerCase().endsWith(".csv"))
        {
            fileName += ".csv";
        }

        File outputFile = new File("src", fileName);
        try
        {
            PrintWriter writer = new PrintWriter(outputFile);
            for (String record : records)
            {
                writer.println(record);
            }
            writer.close();
            System.out.println("\nData successfully saved!");
            System.out.println("File: " + outputFile.getPath());
            System.out.println("Records saved: " + records.size());
        }
        catch (FileNotFoundException e)
        {
            System.out.println("Error: Could not create the file.");
        }
        pipe.close();
    }
}