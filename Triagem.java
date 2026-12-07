public class Triagem {
    private String pressaoArterial;
    private String sintomas;
    private double temperatura;
    private int oximetro;
    private NivelUrgencia nivelUrgencia;

    public Triagem(String pressaoArterial, String sintomas, double temperatura, int oximetro, NivelUrgencia nivelUrgencia) {
        this.pressaoArterial = pressaoArterial;
        this.sintomas = sintomas;
        this.temperatura = temperatura;
        this.oximetro = oximetro;
        this.nivelUrgencia = nivelUrgencia;
    }

    public String getPressaoArterial() {
        return pressaoArterial;
    }

    public void setPressaoArterial(String pressaoArterial) {
        this.pressaoArterial = pressaoArterial;
    }
    
    public String getSintomas() {
        return sintomas;
    }

    public void setSintomas(String sintomas) {
        this.sintomas = sintomas;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    public int getOximetro() {
        return oximetro;
    }

    public void setOximetro(int oximetro) {
        this.oximetro = oximetro;
    }

    public NivelUrgencia getNivelUrgencia(){
        return nivelUrgencia;
    }

    public void setNivelUrgencia(NivelUrgencia nivelUrgencia){
        this.nivelUrgencia = nivelUrgencia;
    }
}