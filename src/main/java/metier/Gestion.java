package metier;

import dao.ICalcul;

public class Gestion implements IGestion{
    //couplage faible
    private ICalcul cal;
    @Override
    public double calcul() {
        double d=cal.getValue() ;
        double resultat=d*10;
        return resultat;

    }
    public void setCal(ICalcul c) {
        this.cal = c;

    }}
