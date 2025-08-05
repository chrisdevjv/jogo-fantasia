package ProdutosConcretos;

import ProdutosAbstratos.Armadura;

public class ArmaduraDeAnao implements Armadura {
    @Override
    public void vestir() {
        System.out.println("Vestindo uma armadura de anão pesada.");
    }
}
