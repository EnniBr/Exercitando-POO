package AbstraindoPOO;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Curso curso1 = new Curso();
        curso1.setData(LocalDate.now());
        curso1.setDescrição("Curso que ensina POO");
        curso1.setTitulo("Curso de POO");
        curso1.setCargaHoraria(8);
        System.out.println(curso1.toString());

        Mentoria mentoria1 = new Mentoria();
        mentoria1.setTitulo("Mentoria Java");
        mentoria1.setDescrição("Descrição mentoria Java");
        mentoria1.setCargaHoraria(10);
        mentoria1.setData(LocalDate.now());
        System.out.println(mentoria1.toString());

        BootCamp bootCamp = new BootCamp();
        bootCamp.setNome("Dio BootCamp");
        bootCamp.setDescrição("BootCamp GFT");
        bootCamp.getConteudos().add(curso1);
        bootCamp.getConteudos().add(mentoria1);

        System.out.println("=================");

        Dev devCamila = new Dev();
        devCamila.setNome("Camila");
        devCamila.inscreverBootCamp(bootCamp);
        System.out.println("Conteudos Incritos: "+ devCamila.getConteudosInscritos());
        devCamila.progredir();
        System.out.println("Conteudos Incritos: "+ devCamila.getConteudosInscritos());
        System.out.println("Conteudos Concluidos: "+ devCamila.getConteudosCompletos());
        System.out.println("XP: "+devCamila.calcularTotalXP());

        System.out.println("=================");

        Dev devRonaldo = new Dev();
        devRonaldo.setNome("Ronaldo");
        devRonaldo.inscreverBootCamp(bootCamp);
        System.out.println("Conteudos Incritos: "+ devRonaldo.getConteudosInscritos());
        devRonaldo.progredir();
        System.out.println("Conteudos Incritos: "+ devRonaldo.getConteudosInscritos());
        System.out.println("Conteudos Concluidos: "+ devRonaldo.getConteudosCompletos());
        System.out.println("XP: "+devCamila.calcularTotalXP());

    }
}
