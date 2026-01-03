package io.github.samuelbrito2535.arquiteturaspring.montadora;

import java.awt.*;

public class HondaHRV extends Carro{

    public HondaHRV(Motor motor) {
        super(motor);
        setModelo("Honda Hrv");
        setCor(Color.black);
        setMontadora(Montadora.HONDA);
    }
}
