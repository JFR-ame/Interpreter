package interpreter;

//Expresión para verificar si contiene al menos una letra mayúscula
public class UpperCaseExpression implements Expression {
 
 public boolean interpret(String context) {
     return context != null && context.matches(".*[A-Z].*");
 }
}