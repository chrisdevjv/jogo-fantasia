package FabricasConcretas;

import FabricaAbstrata.FabricaDePersonagens;
import ProdutosAbstratos.Arma;
import ProdutosAbstratos.Armadura;
import ProdutosConcretos.ArcoElfico;
import ProdutosConcretos.ArmaduraElfica;

// Fábrica concreta para criar itens de elfos
public class FabricaDeElfos implements FabricaDePersonagens {
    @Override
    public Arma criarArma() {
        return new ArcoElfico();
    }

    @Override
    public Armadura criarArmadura() {
        return new ArmaduraElfica();
    }
}
