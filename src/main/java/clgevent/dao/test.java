package clgevent.dao;

public class test {
    public static void main(String[] args) {
        try {
        	RegistrationDAO dao = new RegistrationDAO();
        	dao.createUsersTable();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}