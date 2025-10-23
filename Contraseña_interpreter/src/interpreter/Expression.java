package interpreter;

//Interfaz base para todas las expresiones
public interface Expression {
 boolean interpret(String context);
}
