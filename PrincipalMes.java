package Aula_enum;

public class PrincipalMes {

	public static void main(String[] args) {

		for (MesEnum mes : MesEnum.values()) {
			System.out.println("O mês é: " + mes);
			System.out.println("-------------------");
		}

	}

}
