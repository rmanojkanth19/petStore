package api.endpoints;

public class  Route {

    public static String baseUrl = "https://petstore.swagger.io/v2";
    public static String createUser = baseUrl+"/user";
    public static String getUser = baseUrl+"/user/{username}";
    public static String updateUser = baseUrl+"/user/{username}";
    public static String deleteUser = baseUrl+"/user/{username}";
    
    public static String addPetUrl = baseUrl+"/pet";
    public static String findPetById = baseUrl+"/pet/{petId}";
    public static String updatePetById = baseUrl+"/pet/{petId}";
    public static String deletePetById = baseUrl+"/pet/{petId}";

}
