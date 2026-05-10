package exercicio.devdojo.maratonajava.javacore.Bintroducaometodos.test;

import exercicio.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.Estudante;
import exercicio.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.ImpressoraEstudante;

public class EstudanteTest01 {
    public static void main(String[] args) {
        Estudante estudante01 = new Estudante();
        Estudante estudante02  = new Estudante();
        ImpressoraEstudante impressora = new ImpressoraEstudante();

        estudante01.nome ="midorima";
        estudante01.idade = 15;
        estudante01.sexo = 'M';

        estudante02.nome = "Sakura";
        estudante02.idade = 16;
        estudante02.sexo = 'F';

        impressora.imprime(estudante01);

        impressora.imprime(estudante02);

    }
}

--------------------------------------------------------------------

package exercicio.devdojo.maratonajava.javacore.Bintroducaometodos.dominio;


public class ImpressoraEstudante {
    public void imprime(Estudante estudante){
        System.out.println("--------------------");

        System.out.println(estudante.nome);
        System.out.println(estudante.idade);
        System.out.println(estudante.sexo);


    }
}

  
