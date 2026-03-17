import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MainOtimizado {
    public static void main(String[] args) {
        List<Integer> numeros = List.of(1, 2, 3, 4, 5, 3);

        System.out.println(existeNumerosDuplicados(numeros));
    }

    /**
     * Verifica duplicados com early exit — para ao encontrar o primeiro duplicado.
     * Melhor que converter a lista inteira para Set antes de comparar.
     */
    public static boolean existeNumerosDuplicados(List<Integer> lista) {
        Set<Integer> vistos = new HashSet<>();
        for (Integer item : lista) {
            if (!vistos.add(item)) { // add() retorna false se o elemento já existe
                return true;
            }
        }
        return false;
    }
}
