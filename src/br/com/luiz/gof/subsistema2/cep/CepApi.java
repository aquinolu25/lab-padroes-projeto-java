package br.com.luiz.gof.subsistema2.cep;

import br.com.luiz.gof.singleton.SingletonEager;

public class CepApi {

    private static CepApi instancia = new CepApi();

    private CepApi() {
        super();
    }

    public static CepApi getInstancia() {
        return instancia;
    }

    public String recuperarCidade(String cep) {
        return "Poá";
    }

    public String recuperarEstado(String cep) {
        return "SP";
    }

}
