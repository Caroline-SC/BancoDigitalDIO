import java.util.Arrays;

//TIP Para <b>executar</b> o código, pressione <shortcut actionId="Run"/> ou
// clique no ícone <icon src="AllIcons.Actions.Execute"/> no gutter.
public class Main {
    public static void main(String[] args) {
        Banco bancoDigital = new Banco("BD");

        Cliente venilton = new Cliente("Venilton");

        Cliente amalia = new Cliente("Amalia");

        Conta ccv = new ContaCorrente(venilton,1200,1900);
        Conta cpv = new ContaPoupanca(venilton,600,2);

        Conta cca = new ContaCorrente(amalia,2500,1200);
        Conta cpa = new ContaPoupanca(amalia,600,2);

        ccv.transferir(100, cpv);
        if (cpv instanceof ContaPoupanca) {
            ((ContaPoupanca) cpv).aplicarRendimentoMensal();
        }

        cpa.sacar(200);
        if (cca instanceof ContaCorrente) {
            ((ContaCorrente) cca).pagarComCheque(300, cpv);
        }

        bancoDigital.setContas(Arrays.asList(ccv,cpv,cca,cpa));

        for (Conta conta: bancoDigital.getContas()){
            conta.imprimirInfosComuns();
        }
    }
}
