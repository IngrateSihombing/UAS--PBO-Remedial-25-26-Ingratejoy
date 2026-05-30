package pbo.f01;

import jakarta.persistence.*;
import java.util.Scanner;
import pbo.model.Exec;

/**
 * Nama: Ingrate joy sihombing
 * NIM: 12S24022
 */
public class App {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("parkit-pu");
        EntityManager em = emf.createEntityManager();
        Scanner scanner = new Scanner(System.in);

        Exec exec = new Exec(em);
        exec.cleanTable();

        String line;
        while (scanner.hasNextLine()) {
            line = scanner.nextLine().trim();

            if (line.isEmpty() || line.equals("---")) break;

            String[] data = line.split("#");
            String command = data[0];

            switch (command) {
                case "area-add":
                    exec.addArea(data);
                    break;
                case "vehicle-add":
                    exec.addVehicle(data);
                    break;
                case "park":
                    exec.park(data);
                    break;
                case "display-all":
                    exec.displayAll();
                    break;
            }
        }

        scanner.close();
        em.close();
        emf.close();
    }
}