import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        List<Integer> numeros = List.of(1, 2, 3, 4, 5);

        System.out.println(existeNumerosDuplicados(numeros));
    
    }

    public static boolean existeNumerosDuplicados(List<Integer> lista) {
        Set<Integer> listaVerificada = new HashSet<>(lista);
        return listaVerificada.size() != lista.size();
    }
}
