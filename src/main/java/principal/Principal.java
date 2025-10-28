package principal;
import calculadora.Calculadora;
import calculadora.ICalculadora;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class Principal {

    public static void main(String[] args) {
        try {
            String nomeServico = "mensagens";
            ICalculadora hello = new Calculadora();
            ICalculadora stub = (ICalculadora) UnicastRemoteObject.exportObject(hello, 0);
            Registry registro = LocateRegistry.createRegistry(1099);
            registro.bind(nomeServico, stub);
            System.out.println("Servidor no ar. Nome do objeto servidor: \' mensagens\'");
        } catch (Exception e) {
            System.out.println("Excecao:" + e);
        }
    }

}