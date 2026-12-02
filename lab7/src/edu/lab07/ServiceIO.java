package edu.lab07;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Scanner;

public class ServiceIO {

    private static final Path fileName = Path.of("params.dat");

    public void saveParams(ServiceIOSettings settings) throws IOException {
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(fileName.toFile()))) {
            bw.write(String.format(Locale.US, "%f", settings.number())+'\n');
            bw.write(String.format(Locale.US, "%f", settings.precision())+'\n');
            bw.write(settings.type().name()+'\n');
            bw.write(String.format(Locale.US, "%d", settings.logged() ? 1 : 0)+'\n');
        }
    }

    public ServiceIOSettings loadParams() throws IOException {
        try(Scanner fileScanner = new Scanner(fileName)) {
            return new ServiceIOSettings(
                Double.parseDouble(fileScanner.nextLine().replace(",",".")),
                Double.parseDouble(fileScanner.nextLine().replace(",",".")),
                fileScanner.nextLine().equals(RootType.SQUARE.name()) ? RootType.SQUARE : RootType.CUBIC,
                fileScanner.nextLine().equals("1")
            );
        }
    }

    static public void reportFileSave(String reportName, String contents) throws IOException {
        if(!reportName.endsWith(".txt")) reportName += ".txt";
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(reportName))) {
            bw.write(contents);
        }
    }


}
