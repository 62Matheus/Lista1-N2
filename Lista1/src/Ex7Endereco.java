public class Ex7Endereco {

    private String rua;
    private String cidade;
    private String uf;

    public Ex7Endereco(String rua, String cidade, String uf){
        this.rua = rua;
        this.cidade = cidade;
        setUf(uf);
    }

    public String getRua() {
        return rua;
    }

    public String getCidade() {
        return cidade;
    }

    public String getUf() {
        return uf;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public void setUf(String uf) {
        if(uf != null && uf.length() == 2){
         this.uf = uf.toUpperCase();

        }else{
            System.out.println("Uf inválida! Deve ter exatamente 2 letras.");
            this.uf = "??";
        }
    }

    @Override
    public String toString(){
        return rua + ", " + cidade  +" - " + uf;
    }
}
