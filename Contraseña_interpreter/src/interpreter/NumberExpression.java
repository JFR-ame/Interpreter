package interpreter;

//Expresión para verificar si contiene al menos un número
public class NumberExpression implements Expression {

 public boolean interpret(String context) {
     return context != null && context.matches(".*\\d.*");
 }
}
