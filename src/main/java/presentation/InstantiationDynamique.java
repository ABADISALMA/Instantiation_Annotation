package presentation;


import dao.ICalcul;
import metier.IGestion;

import java.util.Properties;

public class InstantiationDynamique {
    public static void main(String[] args) throws Exception {
        // Load class names from a configuration file
        Properties props = new Properties();
        props.load(InstantiationDynamique.class.getClassLoader().getResourceAsStream("config.properties"));

        String daoClassName = props.getProperty("dao.class");
        String metierClassName = props.getProperty("metier.class");

        // Dynamic instantiation
        Class<?> cDao = Class.forName(daoClassName);
        Class<?> cMetier = Class.forName(metierClassName);

        ICalcul dao = (ICalcul) cDao.getDeclaredConstructor().newInstance();
        IGestion metier = (IGestion) cMetier.getDeclaredConstructor().newInstance();

        // Link them together
        metier.getClass().getMethod("setCal", ICalcul.class).invoke(metier, dao);

        System.out.println("Résultat = " + metier.calcul());
    }
}