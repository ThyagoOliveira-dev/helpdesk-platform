public class Validator {

    public static String validarEmail(String email) {
        if (email.isBlank() || email.isEmpty() || email == null) {
            throw new IllegalArgumentException("Email não pode ser vazio!");
        }else if (!email.contains("@") || !email.contains(".")) {
            throw new IllegalArgumentException("Formato de email incorreto!");
        }        
        return email;
    }
}
