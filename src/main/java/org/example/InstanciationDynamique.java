package org.example;

import dao.ICalcul;
import metier.Gestion;
import metier.IGestion;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class InstanciationDynamique {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("springConfig.xml");
        ICalcul calcul =  context.getBean(ICalcul.class);
        IGestion gestion =  context.getBean(IGestion.class);
        System.out.println(calcul.getValue());
        System.out.println(gestion.calcul());

    }
}
