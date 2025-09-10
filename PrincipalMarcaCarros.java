package Aula_enum;

public class PrincipalMarcaCarros {

	public static void main(String[] args) {

		for (CarrosEnum MarcaCarros : CarrosEnum.values()) {
			System.out.println(MarcaCarros);
		}

	}

}
