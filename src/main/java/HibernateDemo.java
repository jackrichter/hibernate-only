import org.hibernate.Session;

/**
 * This app demonstrates using Hibernate without JPA involvement
 */
public class HibernateDemo {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSession();

        try {
            UserInfo user = new UserInfo("Alice", "alice@email.com");

            session.beginTransaction();
            session.persist(user);
            session.getTransaction().commit();

            System.out.println("User saved with Id: " + user.getId());
        } finally {
            session.close();
        }
    }
}
