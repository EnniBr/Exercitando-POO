package AbstraindoPOO;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public class Dev {
    private String nome;
    private Set<Conteudos> conteudosInscritos = new LinkedHashSet<>();
    private Set<Conteudos> conteudosCompletos = new LinkedHashSet<>();

    public void inscreverBootCamp(BootCamp bootCamp){
        this.conteudosInscritos.addAll(bootCamp.getConteudos());
        bootCamp.getDevsInscritos().add(this);
    }

    public void progredir(){
        Optional<Conteudos>conteudos = this.conteudosInscritos.stream().findFirst();
        if (conteudos.isPresent()){
            this.conteudosCompletos.add(conteudos.get());
            this.conteudosInscritos.remove(conteudos.get());

        } else {
            System.out.println("Você não está inscrito em nhum bootcamp");
        }
    }

    public double calcularTotalXP(){
       return this.conteudosCompletos.stream().mapToDouble(conteudos -> conteudos.calcularXP()).sum();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Dev dev = (Dev) o;
        return Objects.equals(nome, dev.nome) && Objects.equals(conteudosInscritos, dev.conteudosInscritos) && Objects.equals(conteudosCompletos, dev.conteudosCompletos);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, conteudosInscritos, conteudosCompletos);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Set<Conteudos> getConteudosInscritos() {
        return conteudosInscritos;
    }

    public void setConteudosInscritos(Set<Conteudos> conteudosInscritos) {
        this.conteudosInscritos = conteudosInscritos;
    }

    public Set<Conteudos> getConteudosCompletos() {
        return conteudosCompletos;
    }

    public void setConteudosCompletos(Set<Conteudos> conteudosCompletos) {
        this.conteudosCompletos = conteudosCompletos;
    }
}
