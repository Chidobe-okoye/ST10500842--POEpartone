/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poepart1;

 import java.util.regex.Pattern;
import java.util.regex.Matcher;
public class Login {
    


           // declare 5 attributes 
    private String userName;
    private String password;
    private String cellphoneNumber; 
    private String registerUser;
    private String loginUser;
   
      // Constructor
   public Login(String userName, String password, String cellphoneNumber, String registerUser, String loginUser){
   
        this.userName=userName;
        this.password=password;
        this.cellphoneNumber=cellphoneNumber;
        this.registerUser=registerUser;
        this.loginUser=loginUser;
   }
        
        // Validate username: must contain "_" and be <= character
      public boolean chechUserName() {
        return userName.contains("_")&& userName.length() <=5;
      
    }
        // validate password with complexity rules
      public boolean checkPassword(String password){
      boolean hasLength =password.length() >=8;
      boolean hasUppercase = password.matches(".*[A-Z].*");
      boolean hasNumber=password.matches(".*[0-9].*");
      boolean hasSpecialChar = password. matches(".*[!@#$%^&*(),.?\":{}|<>].*");
      
      return hasLength && hasUppercase && hasNumber && hasSpecialChar;      
      
      }
        // Validate cellphone Number
      public boolean checkCellphoneNumber() {
             boolean startsWithCode = cellphoneNumber. startsWith("27"); //south africa code
             boolean correctLength= cellphoneNumber.length() ==12;
             
             return startsWithCode && correctLength;
             
             
    }
        // Register user
      
      public String registerUser() {
       if (userName.contains("_") && userName.length() <=5){
       
       return "the username is incorrectly formatted";
       
       }else if (!checkPassword(password)){
         return "the password does not meet the complexity requirements";
       
       }else {
           return "the user has been registered successfully";
       }
      }
        // check login credentials
         public boolean loginUser() {
            return this.userName.equals(registerUser)&& this.password.equals(loginUser);
        
       }
       
       //Return login status message
         public String returnLoginStatus() {
         if (this.userName.equals(registerUser) && this.password.equals(loginUser)){
          return "welcom" + userName + "it is nice to see you again!";
         
         
           }else {
         return "Username or password is incorrect, pls try again.";
         }
      

  }

   

    
    
        

   }