package util;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class CSVWriter {

    public static void writeLine(
            String fileName,
            String line) {

        try {

            File file =
                    new File(fileName);

            File parent =
                    file.getParentFile();

            if(parent != null &&
               !parent.exists()) {

                parent.mkdirs();
            }

            FileWriter writer =
                    new FileWriter(
                            file,
                            true);

            writer.write(
                    line + "\n");

            writer.close();

        } catch(IOException e) {

            e.printStackTrace();
        }
    }
}