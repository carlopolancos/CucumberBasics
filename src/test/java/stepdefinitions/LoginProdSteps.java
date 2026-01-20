package stepdefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;

import java.util.List;
import java.util.Map;

public class LoginProdSteps {

    @And("user validates captcha image")
    public void userValidatesCaptchaImage() {
        System.out.println("@And - user validates captcha image");
    }

//    DataTable as Lists
//    @And("user enters firstname and lastname")
//    public void userEntersFirstnameAndLastname(io.cucumber.datatable.DataTable dataTable) {
//        List<List<String>> data = dataTable.asLists();
//        //First row
//        System.out.println("First name is : " +  data.getFirst().getFirst() + " and last name is : " +  data.getFirst().get(1));
//        //Second row
//        System.out.println("First name is : " +  data.get(1).getFirst() + " and last name is : " +  data.get(1).get(1));
//        System.out.println("@And - user enters firstname and lastname");
//    }

//    DataTable as Maps
//    @And("user enters firstname and lastname")
//    public void userEntersFirstnameAndLastname(io.cucumber.datatable.DataTable dataTable) {
//        List<Map<String, String>> map = dataTable.asMaps();
//        //First row
//        System.out.println("First name is: " + map.getFirst().get("Firstname") + " and last name is: " + map.getFirst().get("Lastname"));
//        //Second row
//        System.out.println("First name is: " + map.get(1).get("Firstname") + " and last name is: " + map.get(1).get("Lastname"));
//        System.out.println("@And - user enters firstname and lastname");
//    }

//    Parameterize DataTable as Maps
    @And("user enters firstname and lastname")
    public void userEntersFirstnameAndLastname(io.cucumber.datatable.DataTable dataTable) {
        for (Map<String, String> data : dataTable.asMaps(String.class, String.class)) {
            System.out.println("Firstname is: " + data.get("Firstname") + " and last name is: " + data.get("Lastname"));
        }
        System.out.println("@And - user enters firstname and lastname");
    }
}
