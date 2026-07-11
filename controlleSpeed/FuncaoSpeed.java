
package controlleSpeed;

import javax.swing.JOptionPane;

public class FuncaoSpeed {

	public boolean VerificaLogin(String senha, String usuario) {
		return senha.equals("1234") && usuario.equals("senai");
	}

	public boolean LimparLogin(String Nome, String senha) {
		return !Nome.isEmpty() || !senha.isEmpty();
		// isEmpty verificar se o campo esta vazio.
		// exclamação na frente é para indicar que é o contrário/negação
	}

	public boolean verificar_login(String Nome, String senha) {
		return Nome.isEmpty() || senha.isEmpty();
	}

	public boolean LimparCadastro(String Nome, String Senha) {
		return !Nome.isEmpty() || !Senha.isEmpty();

	}

}
