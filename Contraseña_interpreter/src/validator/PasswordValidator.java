package validator;
import interpreter.*;
public class PasswordValidator {

    private Expression rule;

    public PasswordValidator() {
        Expression lengthRule = new LengthExpression(8);
        Expression numberRule = new NumberExpression();
        Expression upperCaseRule = new UpperCaseExpression();

        // Todas deben cumplirse
        this.rule = new AndExpression(
            new AndExpression(lengthRule, numberRule),
            upperCaseRule
        );
    }

    public boolean isValid(String password) {
        return rule.interpret(password);
    }
}