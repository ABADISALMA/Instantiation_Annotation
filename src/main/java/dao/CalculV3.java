package dao;


import org.springframework.stereotype.Component;

@Component("dao")
public class CalculV3 implements ICalcul {
    @Override
    public double getValue() {
        return 200;
    }
}

