package pbo.model;

import jakarta.persistence.*;
import java.util.*;

/**
 * Nama: Ingrate Joy Sihombing
 * NIM: 12S24022
 */
public class Exec {

    private EntityManager entityManager;

    public Exec(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void cleanTable() {
        entityManager.getTransaction().begin();
        entityManager.createQuery("DELETE FROM Vehicle").executeUpdate();
        entityManager.createQuery("DELETE FROM ParkingArea").executeUpdate();
        entityManager.getTransaction().commit();
    }

    public void addArea(String[] data) {
        entityManager.getTransaction().begin();
        if (entityManager.find(ParkingArea.class, data[1]) == null) {
            ParkingArea area = new ParkingArea(data[1], Integer.parseInt(data[2]), data[3]);
            entityManager.persist(area);
        }
        entityManager.getTransaction().commit();
    }

    public void addVehicle(String[] data) {
        entityManager.getTransaction().begin();
        if (entityManager.find(Vehicle.class, data[1]) == null) {
            Vehicle vehicle = new Vehicle(data[1], data[2], data[3]);
            entityManager.persist(vehicle);
        }
        entityManager.getTransaction().commit();
    }

    public void park(String[] data) {
        entityManager.getTransaction().begin();
        Vehicle vehicle = entityManager.find(Vehicle.class, data[1]);
        ParkingArea area = entityManager.find(ParkingArea.class, data[2]);

        if (vehicle != null && area != null
                && vehicle.getType().equals(area.getAllowedType())
                && area.getVehicles().size() < area.getCapacity()) {
            vehicle.setParkingArea(area);
            area.getVehicles().add(vehicle);
            entityManager.persist(vehicle);
            entityManager.persist(area);
            entityManager.getTransaction().commit();
        } else {
            entityManager.getTransaction().rollback();
        }
    }

    public void displayAll() {
        List<ParkingArea> areas = entityManager
            .createQuery("SELECT a FROM ParkingArea a ORDER BY a.name ASC", ParkingArea.class)
            .getResultList();

        for (ParkingArea area : areas) {
            System.out.println(area);
            List<Vehicle> vehicles = entityManager
                .createQuery("SELECT v FROM Vehicle v WHERE v.parkingArea = :area ORDER BY v.plateNumber ASC", Vehicle.class)
                .setParameter("area", area)
                .getResultList();
            for (Vehicle v : vehicles) {
                System.out.println(v);
            }
        }
    }
}