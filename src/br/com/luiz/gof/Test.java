package br.com.luiz.gof;

import br.com.luiz.gof.facade.Facade;
import br.com.luiz.gof.singleton.SingletonEager;
import br.com.luiz.gof.singleton.SingletonLazy;
import br.com.luiz.gof.singleton.SingletonLazyHolder;
import br.com.luiz.gof.strategy.*;

public class Test {

    public static void main (String[] args) {

        // testes referentes ao Design Pattern Singleton:

        SingletonLazy lazy = SingletonLazy.getInstancia();
        System.out.println(lazy);
        lazy = SingletonLazy.getInstancia();
        System.out.println(lazy);

        SingletonEager eager = SingletonEager.getInstancia();
        System.out.println(eager);
        eager = SingletonEager.getInstancia();
        System.out.println(eager);

        SingletonLazyHolder lazyHolder = SingletonLazyHolder.getInstancia();
        System.out.println(lazyHolder);
        lazyHolder = SingletonLazyHolder.getInstancia();
        System.out.println(lazyHolder);

        // testes referentes ao Design Pattern Strategy:

        Comportamento defensivo = new ComportamentoDefensivo();
        Comportamento normal = new ComportamentoNormal();
        Comportamento agressivo = new ComportamentoAgressivo();

        Robo robo = new Robo();
        robo.setComportamento(normal);
        robo.mover();
        robo.mover();
        robo.setComportamento(defensivo);
        robo.mover();
        robo.mover();
        robo.setComportamento(agressivo);
        robo.mover();
        robo.mover();

        // testes referentes ao Design Pattern Facade:

        Facade facade = new Facade();
        facade.migrarCliente("Luiz", "48943681453");

    }
}
