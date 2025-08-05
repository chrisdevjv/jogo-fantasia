package FabricasConcretas;

import FabricaAbstrata.FabricaDePersonagens;
import ProdutosAbstratos.Arma;
import ProdutosAbstratos.Armadura;
import ProdutosConcretos.ArmaduraDeAnao;
import ProdutosConcretos.MachadoDeAnao;

// Fábrica concreta para criar itens de anões
public class FabricaDeAnoes implements FabricaDePersonagens {
    @Override
    public Arma criarArma() {
        return new MachadoDeAnao();
    }

    @Override
    public Armadura criarArmadura() {
        return new ArmaduraDeAnao();
    }

}
