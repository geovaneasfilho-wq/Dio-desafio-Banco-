import dominio.*;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Curso curso1 = new Curso();
        curso1.setTitulo("Curso Java");
        curso1.setDescricao("Descrição Curso Java");
        curso1.setCargahoraria(8);

        Curso curso2 = new Curso();
        curso2.setTitulo("Curso Js");
        curso2.setDescricao("Descrição Curso Java scirpit");
        curso2.setCargahoraria(9);



        Mentoria mentoria = new Mentoria();
        mentoria.setTitulo("Mentoria Java");
        mentoria.setDescricao("Descrição mentoria Java");
        mentoria.setData(LocalDate.now());

        /*System.out.println(curso1);
        System.out.println(curso2);
        System.out.println(mentoria);*/

        Bootcamp bootcamp = new Bootcamp();

        bootcamp.setNome("Bootcamp Java");
        bootcamp.setDescricao("Sescrição Bootcamp Java");
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(curso2);
        bootcamp.getConteudos().add(mentoria);

        Dev Marcio = new Dev();
        Marcio.setNome("Marcio ");
        Marcio.inscreverBootcamp(bootcamp);
        Marcio.progredir();
        System.out.println("Conteudos Inscritos Marcio : " + Marcio.getConteudosInscritos());
        System.out.println("Conteudos Inscritos Marcio : " + Marcio.getConteudosConcluidos());
        System.out.println("XP total Marcio: " + Marcio.calcularTotalXP());
        System.out.println();
        Dev Joao = new Dev();

        Joao.inscreverBootcamp(bootcamp);
        Joao.setNome( "Joao ");
        Joao.progredir();
        Joao.progredir();
        Joao.progredir();

        System.out.println("Conteudos Inscritos João : " + Joao.getConteudosInscritos());
        System.out.println("Conteudos Inscritos João : " + Joao.getConteudosConcluidos());
        System.out.println("XP total João: " + Joao.calcularTotalXP());
    }
}
