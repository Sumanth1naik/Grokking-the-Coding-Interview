// Define interface Validator with:
// - boolean isValid(String value)
// - String name()
//
// Implement EmailValidator, LengthValidator, and DigitValidator.
// Each class must implement Validator. LengthValidator must have a
// constructor that accepts int minLength.
//
// RegistrationForm is provided. Do not modify it.
import java.util.*;

interface Validator{
    public boolean isValid(String value);
    public String name();
}

class EmailValidator implements Validator{
    @Override 
    public boolean isValid(String value){
        return (value.contains("@"));
    }
    @Override 
    public String name(){
        return "Email";
    }
}
class LengthValidator implements Validator{
    private final int minLength;
    LengthValidator(int minLength){
        this.minLength = minLength;
    }
    @Override 
    public boolean isValid(String value){
        return (value.length()>minLength);
    }
    @Override 
    public String name(){
        return "Length";
    }
}
class DigitValidator implements Validator{
    @Override 
    public boolean isValid(String value){
        return value.matches(".*\\d.*");
    }
    @Override 
    public String name(){
        return "Digit";
    }
}
class RegistrationForm {
    private final List<Validator> rules = new ArrayList<>();

    public RegistrationForm() {
    }

    public int addEmailRule() {
        rules.add(new EmailValidator());
        return rules.size() - 1;
    }

    public int addLengthRule(int minLength) {
        rules.add(new LengthValidator(minLength));
        return rules.size() - 1;
    }

    public int addDigitRule() {
        rules.add(new DigitValidator());
        return rules.size() - 1;
    }

    public boolean validate(String value) {
        for (Validator rule : rules) {
            if (!rule.isValid(value)) {
                return false;
            }
        }
        return true;
    }

    public String report(String value) {
        for (Validator rule : rules) {
            if (!rule.isValid(value)) {
                return value + " - FAILED (" + rule.name() + ")";
            }
        }
        return value + " - PASSED";
    }

    public int ruleCount() {
        return rules.size();
    }

    public static void main(String[] args) {
        RegistrationForm obj = new RegistrationForm();
        System.out.println(obj.addEmailRule());
        System.out.println(obj.addLengthRule(8));
        System.out.println(obj.report("abcd@gmail.com"));
        System.out.println(obj.report("abcd"));
        System.out.println(obj.validate("abcd@gmail.com"));
    }
}