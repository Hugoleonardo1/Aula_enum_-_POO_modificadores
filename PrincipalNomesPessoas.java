package Aula_enum;

public class PrincipalNomesPessoas {

	public static void main(String[] args) {

		for (NomesEnum NomesPessoas : NomesEnum.values()) {
			System.out.println(NomesPessoas);
		}

	}

}
