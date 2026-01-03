package io.github.samuelbrito2535.arquiteturaspring.montadora.configuration;

import io.github.samuelbrito2535.arquiteturaspring.montadora.Motor;
import io.github.samuelbrito2535.arquiteturaspring.montadora.TipoMotor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class MontadoraConfiguration {
    @Bean(name = "motorAspirado")
    @Primary
    public Motor motorAspirado(){
        var motor = new Motor();
        motor.setCavalos(120);
        motor.setCilindros(16);
        motor.setModelo("XPTO-0");
        motor.setLitragem(1.0);
        motor.setTipo(TipoMotor.ELETRICO);
        return motor;
    }

    @Bean(name="motorLento")
    public Motor motorLento(){
        var motor = new Motor();
        motor.setCavalos(120);
        motor.setCilindros(15);
        motor.setModelo("XPTO-0");
        motor.setLitragem(1.0);
        motor.setTipo(TipoMotor.ASPIRADO);
        return motor;
    }

    @Bean(name = "motorVeloz")
    public Motor motorVeloz(){
        var motor = new Motor();
        motor.setCavalos(120);
        motor.setCilindros(4);
        motor.setModelo("XPTO-0");
        motor.setLitragem(3.0);
        motor.setTipo(TipoMotor.ELETRICO);
        return motor;
    }


}
