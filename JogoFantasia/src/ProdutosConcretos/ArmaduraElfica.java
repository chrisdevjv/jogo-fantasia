package ProdutosConcretos;

import ProdutosAbstratos.Armadura;

public class ArmaduraElfica implements Armadura {
    @Override
    public void vestir() {
        System.out.println("Vestindo uma armadura de elfo leve.");
    }
}
