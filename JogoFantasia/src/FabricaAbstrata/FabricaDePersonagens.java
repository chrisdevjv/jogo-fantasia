package FabricaAbstrata;

import ProdutosAbstratos.Arma;
import ProdutosAbstratos.Armadura;

// A Fábrica Abstrata que define os métodos de criação
public interface FabricaDePersonagens {
    Arma criarArma();
    Armadura criarArmadura();
}
