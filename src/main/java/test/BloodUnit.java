package test;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "blood_units")
public class BloodUnit {

    @Id
    private int unitId;  // User-provided ID

    @Column(nullable = false)
    private String bloodType; // A, B, AB, O

    @Column(nullable = false)
    private String rhesus; // + or -

    @Column(nullable = false)
    private int donorId;

    @Column(nullable = false)
    private LocalDate collectionDate;

    @Column(nullable = false)
    private LocalDate expiryDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    public enum Status {
        AVAILABLE, RESERVED, ISSUED, QUARANTINED
    }

    public BloodUnit() {}  // Required by Hibernate

    public BloodUnit(int unitId, String bloodType, String rhesus, int donorId,
                     LocalDate collectionDate, LocalDate expiryDate, Status status) {
        this.unitId = unitId;
        this.bloodType = bloodType;
        this.rhesus = rhesus;
        this.donorId = donorId;
        this.collectionDate = collectionDate;
        this.expiryDate = expiryDate;
        this.status = status;
    }

    // Getters and setters
    public int getUnitId() { return unitId; }
    public void setUnitId(int unitId) { this.unitId = unitId; }
    public String getBloodType() { return bloodType; }
    public void setBloodType(String bloodType) { this.bloodType = bloodType; }
    public String getRhesus() { return rhesus; }
    public void setRhesus(String rhesus) { this.rhesus = rhesus; }
    public int getDonorId() { return donorId; }
    public void setDonorId(int donorId) { this.donorId = donorId; }
    public LocalDate getCollectionDate() { return collectionDate; }
    public void setCollectionDate(LocalDate collectionDate) { this.collectionDate = collectionDate; }
    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    @Override
    public String toString() {
        return "UnitID: " + unitId + ", Blood: " + bloodType + rhesus + ", Donor: " + donorId +
               ", Collection: " + collectionDate + ", Expiry: " + expiryDate + ", Status: " + status;
    }
}
