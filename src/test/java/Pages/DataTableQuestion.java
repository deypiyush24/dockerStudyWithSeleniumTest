package Pages;

import io.cucumber.java.en.Given;

import java.util.List;
import java.util.Map;

public class DataTableQuestion
{


    static void main() {

        // List<Map<String,String>> rowsOfTheList = dataTable.asMap(String.class, String.class);

    }

/*
Scenario: Successful user registration
  Given the user enters the following details:
    | firstName | lastName | email            |
    | Piyush    | Sharma   | piyush@email.com |
    | Aarav     | Patel    | aarav@email.com  |
 */


//    List<Map<String,String>> rows = datatable.asMaps(String.class,String.class);

//
//    @Given("the user enters the following details:")
//    public void the_user_enters_the_following_details(DataTableQuestion dataTable) {
//        // Convert the data table into a List of Maps
//        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
//
//        for (Map<String, String> columns : rows) {
//            String fName = columns.get("firstName");
//            String lName = columns.get("lastName");
//            String email = columns.get("email");
//
//            System.out.println("Registering: " + fName + " " + lName + " (" + email + ")");
//            // Your automation logic (Selenium/API calls) goes here
//        }
//    }


}
