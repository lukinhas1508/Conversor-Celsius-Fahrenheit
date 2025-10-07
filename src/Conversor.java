import java.util.Scanner;

public class Conversor {

    Scanner sc = new Scanner(System.in);

    void conversorTemp(){
        System.out.println("/////// Conversor de Temperatura de Celcius para Fahrenheit ///////");
        System.out.println("Digite a temperatura em Celcius: ");
        double TemperaturaCelcius = sc.nextDouble();
        double TemperaturaFahrenheit = TemperaturaCelcius * 9/5 + 32;
        System.out.println("A temperatura em Fahrenheit é "+ TemperaturaFahrenheit  );

    }

}