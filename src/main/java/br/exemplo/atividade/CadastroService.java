package br.exemplo.atividade;

public class CadastroService {

    private final AuthService authService;

    public CadastroService(AuthService authService) {
        this.authService = authService;
    }

    public boolean cadastrar(String email, String senha) {

        if (!authService.isEmailValido(email)) { 
            System.out.println("E-mail inválido");
            return false;
        }
        String hash;
        try {
            hash = authService.hashSenha(senha); // 
        } catch (IllegalArgumentException e) {
            System.out.println("Senha inválida: " + e.getMessage());
            return false;
        }

        System.out.println("Usuário salvo com hash seguro: " + hash);
        return true;
    }
}