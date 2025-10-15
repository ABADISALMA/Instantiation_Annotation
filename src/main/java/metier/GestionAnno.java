package metier;

import dao.ICalcul;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.Serializable;
@Component("metier")

public class GestionAnno implements IGestion {
    @Autowired
    private ICalcul cal;

    @Override
    public double calcul() {
        return cal.getValue() * 10;
    }
}
