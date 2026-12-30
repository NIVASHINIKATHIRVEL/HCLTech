package validation;

public class UserValidator implements Validator {

    
    public boolean validate(String name) {

        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        return true;
    }
}