package presentation;

import dao.CalculV1;
import metier.Gestion;

public class InstantiationStatique {
    public static void main(String[] args) throws Exception
    {
//injection des dépendances par instanciation statique
        Gestion gestion=new Gestion();
        CalculV1 cal=new CalculV1();
        gestion.setCal(cal);
        System.out.println(gestion.calcul());
    }
}
