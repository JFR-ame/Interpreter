package main;
import interpreter.*;
//Clase principal para probar el intérprete
public class Main {
 public static void main(String[] args) {
     // Reglas individuales
     Expression lengthRule = new LengthExpression(8);
     Expression numberRule = new NumberExpression();
     Expression upperCaseRule = new UpperCaseExpression();

     // Combinamos las reglas usando AND (todas deben cumplirse)
     Expression passwordRule = new AndExpression(
         new AndExpression(lengthRule, numberRule),
         upperCaseRule
     );

     // Ejemplos
     String[] passwords = {"abc123", "Abcdefgh", "Abc12345", "abcdefghi1"};

     for (String password : passwords) {
         boolean isValid = passwordRule.interpret(password);
         System.out.println(password + " - " + (isValid ? "Válida" : "Inválida"));
     }
 }
}