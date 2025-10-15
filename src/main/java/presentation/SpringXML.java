package presentation;

import metier.IGestion;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SpringXML {
    public static void main(String[] args) {
        ApplicationContext context =
                new ClassPathXmlApplicationContext("SpringConfig.xml");

        IGestion metier = (IGestion) context.getBean("metier");
        System.out.println("Résultat = " + metier.calcul());
    }
}
