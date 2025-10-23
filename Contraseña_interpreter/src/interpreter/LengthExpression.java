package interpreter;

//Expresión para verificar longitud mínima
public class LengthExpression implements Expression {
 private int minLength;

 public LengthExpression(int minLength) {
     this.minLength = minLength;
 }


 public boolean interpret(String context) {
     return context != null && context.length() >= minLength;
 }
}