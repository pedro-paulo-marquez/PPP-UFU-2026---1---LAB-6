public abstract class BebidaTemplate {

    public String aquecerAgua(){
        return "Aquecer a agua.\n";
    }
    public abstract String preparaBebida();

    public String colocarNaXicara() {
        return "Colcar na xicara.\n";
    }
    public abstract String adicionarCondimentos ();

    public String receita () {
        return aquecerAgua() + preparaBebida() + colocarNaXicara() + adicionarCondimentos();
    }

}
