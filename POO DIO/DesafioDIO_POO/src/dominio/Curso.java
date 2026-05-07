package dominio;

public class Curso extends Conteudo {

    private int cargahoraria;

    public Curso() {
    }

    public int getCargahoraria() {
        return cargahoraria;
    }

    public void setCargahoraria(int cargahoraria) {
        this.cargahoraria = cargahoraria;
    }

    @Override
    public double calcularXP() {
        return XP_PADRAO * cargahoraria;
    }




    @Override
    public String toString() {
        return "Curso{" + getTitulo() + " - " +
                getDescricao() + " - " +
                "cargahoraria=" + cargahoraria +
                '}';
    }
}
