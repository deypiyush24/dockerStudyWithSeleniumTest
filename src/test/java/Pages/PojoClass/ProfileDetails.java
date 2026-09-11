package Pages.PojoClass;

public class ProfileDetails {

    public void setRole(String role) {
        this.role = role;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    private String role;
    private String department;

    public String getRole() {
        return role;
    }

    public String getDepartment() {
        return department;
    }

}
