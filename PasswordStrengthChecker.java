import java.util.Scanner;

public class PasswordStrengthChecker {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       String password = sc.next();
       int score = 0;


       if(password.length() >= 10)
       {
           System.out.println("Length: Yes");
           score++;
       }
       else
       {
           System.out.println("Length: No");
       }
        
        if(password.matches(".*[A-Z].*"))
       {
           System.out.println("Uppercase: Yes");
           score++;
       }
       else
       {
           System.out.println("Uppercase: No");
       }
       if(password.matches(".*[a-z].*")) 
       {
           System.out.println("Lowercase: Yes");
           score++;
       }
       else
       {
           System.out.println("Lowercase: No");
       }
       if(password.matches(".*[0-9].*"))
       {
           System.out.println("Digit: Yes");   
           score++;
       }
       else
       {
           System.out.println("Digit: No");
       }
       if(password.matches(".*[!@#$%^&*()].*"))
       {
           System.out.println("Special Character: Yes");
           score++;
       }
       else
       {
           System.out.println("Special Character: No");
       }
       if(score == 5)
       {
           System.out.println("Password is strong");
       }
       else if(score >= 3)
       {
           System.out.println("Password is medium");
       }
       else
       {
           System.out.println("Password is weak");
       }
    }
}