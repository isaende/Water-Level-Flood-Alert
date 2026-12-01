package br.fiap.isabella564803.web.dto;

public class PainelItemDTO {
    private String logradouro;
    private String tipoCalcada;
    private Integer ultimaLamina;
    private Integer altitude;
    private String ultimoStatus;


    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public String getTipoCalcada() {
        return tipoCalcada;
    }

    public void setTipoCalcada(String tipoCalcada) {
        this.tipoCalcada = tipoCalcada;
    }

    public Integer getUltimaLamina() {
        return ultimaLamina;
    }

    public void setUltimaLamina(Integer ultimaLamina) {
        this.ultimaLamina = ultimaLamina;
    }

    public Integer getAltitude() {
        return altitude;
    }

    public void setAltitude(Integer altitude) {
        this.altitude = altitude;
    }

    public String getUltimoStatus() {
        return ultimoStatus;
    }

    public void setUltimoStatus(String ultimoStatus) {
        this.ultimoStatus = ultimoStatus;
    }
}
