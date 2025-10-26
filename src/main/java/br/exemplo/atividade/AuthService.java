package br.exemplo.atividade;

import org.apache.commons.validator.routines.EmailValidator;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class AuthService {

    private final EmailValidator emailValidator = EmailValidator.getInstance();
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public boolean isEmailValido(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return emailValidator.isValid(email); // [cite: 22]
    }

    public String hashSenha(String senha) {
        if (senha == null || senha.isEmpty()) {
            // Regra: Não vaze exceções sem mensagem [cite: 26]
            throw new IllegalArgumentException("A senha não pode ser nula ou vazia.");
        }
        return passwordEncoder.encode(senha);
    }

    public boolean confereSenha(String senhaPlana, String hash) {
        if (senhaPlana == null || hash == null || hash.isEmpty()) {
            return false;
        }
        return passwordEncoder.matches(senhaPlana, hash);
    }
}