package Pages.PojoClass;
import java.util.*;

public class User {

    private int id ;
    private String name;
    private boolean isActive;
    private  ProfileDetails profileDetails;
    private List<ContactLogistics> contactLogistics;

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public void setProfileDetails(ProfileDetails profileDetails) {
        this.profileDetails = profileDetails;
    }

    public void setContactLogistics(List<ContactLogistics> contactLogistics) {
        this.contactLogistics = contactLogistics;
    }




    public int getId()
    {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean isActive() {
        return isActive;
    }

    public ProfileDetails getProfileDetails() {
        return profileDetails;
    }

    public List<ContactLogistics> getContactLogistics() {
        return contactLogistics;
    }


}
