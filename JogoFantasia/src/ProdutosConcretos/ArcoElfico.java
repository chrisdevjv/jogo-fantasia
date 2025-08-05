package ProdutosConcretos;

import ProdutosAbstratos.Arma;

// Produtos concretos para a "família" Elfo
public class ArcoElfico implements Arma {
    @Override
    public void usar() {
        System.out.println("Usando um arco élfico elegante.");
    }
}
