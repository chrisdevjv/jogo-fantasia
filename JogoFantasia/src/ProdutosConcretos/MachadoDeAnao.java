package ProdutosConcretos;

import ProdutosAbstratos.Arma;

public class MachadoDeAnao implements Arma {
    @Override
    public void usar() {
        System.out.println("Usando um machado de anão.");
    }
}
