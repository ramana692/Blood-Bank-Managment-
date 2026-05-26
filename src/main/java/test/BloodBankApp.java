package test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class BloodBankApp {
    public static void main(String[] args) {
        Configuration cfg = new Configuration().configure("test/hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        Scanner sc = new Scanner(System.in);

        String choice;
        do {
            System.out.println("\n--- Blood Bank Inventory ---");
            System.out.println("1. Add Blood Unit");
            System.out.println("2. View All Units");
            System.out.println("3. Search by Blood Type / Rhesus");
            System.out.println("4. Update Unit Status");
            System.out.println("5. Delete Unit");
            System.out.println("6. Summary Report");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextLine();

            Session session = factory.openSession();
            Transaction tx = session.beginTransaction();

            switch (choice) {
                case "1":
                    System.out.print("Enter Unit ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("Blood Type (A/B/AB/O): ");
                    String bt = sc.nextLine();
                    System.out.print("Rhesus (+/-): ");
                    String rh = sc.nextLine();
                    System.out.print("Donor ID: ");
                    int donorId = Integer.parseInt(sc.nextLine());
                    System.out.print("Collection Date (yyyy-mm-dd): ");
                    LocalDate cDate = LocalDate.parse(sc.nextLine());
                    System.out.print("Expiry Date (yyyy-mm-dd): ");
                    LocalDate eDate = LocalDate.parse(sc.nextLine());
                    BloodUnit unit = new BloodUnit(id, bt, rh, donorId, cDate, eDate, BloodUnit.Status.AVAILABLE);
                    session.save(unit);
                    tx.commit();
                    System.out.println("Blood unit added.");
                    break;

                case "2":
                    List<BloodUnit> list = session.createQuery("from BloodUnit", BloodUnit.class).list();
                    list.forEach(System.out::println);
                    tx.commit();
                    break;

                case "3":
                    System.out.print("Search Blood Type (or leave blank): ");
                    String st = sc.nextLine();
                    System.out.print("Search Rhesus (or leave blank): ");
                    String sr = sc.nextLine();
                    String hql = "from BloodUnit where 1=1";
                    if (!st.isEmpty()) hql += " and bloodType='" + st + "'";
                    if (!sr.isEmpty()) hql += " and rhesus='" + sr + "'";
                    List<BloodUnit> searchList = session.createQuery(hql, BloodUnit.class).list();
                    searchList.forEach(System.out::println);
                    tx.commit();
                    break;

                case "4":
                    System.out.print("Enter Unit ID to update status: ");
                    int uid = Integer.parseInt(sc.nextLine());
                    BloodUnit u = session.get(BloodUnit.class, uid);
                    if (u != null) {
                        System.out.print("Enter new status (AVAILABLE, RESERVED, ISSUED, QUARANTINED): ");
                        String s = sc.nextLine();
                        u.setStatus(BloodUnit.Status.valueOf(s.toUpperCase()));
                        session.update(u);
                        tx.commit();
                        System.out.println("Status updated.");
                    } else {
                        System.out.println("Unit not found.");
                        tx.rollback();
                    }
                    break;

                case "5":
                    System.out.print("Enter Unit ID to delete: ");
                    int did = Integer.parseInt(sc.nextLine());
                    BloodUnit du = session.get(BloodUnit.class, did);
                    if (du != null) {
                        session.delete(du);
                        tx.commit();
                        System.out.println("Unit deleted.");
                    } else {
                        System.out.println("Unit not found.");
                        tx.rollback();
                    }
                    break;

                case "6":
                    List<Object[]> summary = session.createQuery(
                        "select bloodType, rhesus, count(*) from BloodUnit where status='AVAILABLE' group by bloodType, rhesus"
                    ).list();
                    System.out.println("Blood Type | Rhesus | Available Units");
                    for (Object[] row : summary) {
                        System.out.println(row[0] + "\t\t" + row[1] + "\t\t" + row[2]);
                    }
                    tx.commit();
                    break;

                case "0":
                    tx.commit();
                    break;

                default:
                    System.out.println("Invalid choice.");
                    tx.commit();
                    break;
            }
            session.close();
        } while (!choice.equals("0"));

        factory.close();
        sc.close();
        System.out.println("Exited.");
    }
}
