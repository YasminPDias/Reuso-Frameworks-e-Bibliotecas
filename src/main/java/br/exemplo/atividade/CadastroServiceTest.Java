package br.exemplo.atividade;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CadastroServiceTest {

    private AuthService authService;
    private CadastroService cadastroService;

    @BeforeEach
    void setUp() {
        authService = new AuthService();
        cadastroService = new CadastroService(authService);
    }

    @Test
    void deveRetornarFalseParaEmailInvalido() {
        assertFalse(cadastroService.cadastrar("email-invalido", "senha123"), "E-mail sem @");
        assertFalse(cadastroService.cadastrar("email@invalido", "senha123"), "E-mail sem .com");
        assertFalse(cadastroService.cadastrar(null, "senha123"), "E-mail nulo");
    }

    @Test
    void deveRetornarTrueParaDadosValidos() {
        boolean resultado = cadastroService.cadastrar("usuario@valido.com", "senhaForte123!");
        assertTrue(resultado, "Cadastro com dados válidos deve retornar true");
    }

    @Test
    void deveValidarReusabilidadeAuthService() {
        String senha = "minhaSenhaSegura123";

        assertTrue(authService.isEmailValido("teste@dominio.com"));
        assertFalse(authService.isEmailValido("teste.invalido"));

        String hashGerado = authService.hashSenha(senha);

        assertNotNull(hashGerado);
        assertFalse(hashGerado.isEmpty());
        
        assertNotEquals(senha, hashGerado);
        
        assertTrue(authService.confereSenha(senha, hashGerado));
        assertFalse(authService.confereSenha("senhaErrada", hashGerado));
    }

    @Test
    void deveRetornarFalseParaSenhaInvalidaNoCadastro() {
        assertFalse(cadastroService.cadastrar("usuario@valido.com", null), "Senha nula");
        assertFalse(cadastroService.cadastrar("usuario@valido.com", ""), "Senha vazia");
    }
}