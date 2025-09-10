package Aula_enum;

public class PrincipalDisciplinasEM {

	public static void main(String[] args) {
		for( DisciplinasEnum Materias : DisciplinasEnum.values()) {
			System.out.println(Materias);
		}

	}

}
