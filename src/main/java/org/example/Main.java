package org.example;

import org.example.model.Pedido;
import org.example.model.TipoDesconto;
import org.example.repository.PedidoRepository;
import org.example.service.PedidoService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PedidoRepository repository = new PedidoRepository();
        PedidoService service = new PedidoService(repository);

        int opcao;

        do {
            System.out.println("\n===== TECHSTORE - SISTEMA DE PEDIDOS =====");
            System.out.println("1 - Cadastrar Pedido");
            System.out.println("2 - Listar Pedidos");
            System.out.println("3 - Calcular valor com desconto (por ID)");
            System.out.println("4 - Remover Pedido");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("ID do pedido: ");
                    String id = sc.nextLine();

                    System.out.print("Valor bruto: ");
                    double valor = sc.nextDouble();

                    System.out.print("Quantidade de itens: ");
                    int qtd = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Email do cliente: ");
                    String email = sc.nextLine();

                    System.out.println("Tipo de desconto:");
                    System.out.println("1 - CUPOM");
                    System.out.println("2 - VIP");
                    System.out.println("3 - SAZONAL");
                    System.out.println("4 - ANIVERSARIO");
                    System.out.print("Escolha: ");
                    int tipoOpcao = sc.nextInt();
                    sc.nextLine();

                    TipoDesconto tipo = TipoDesconto.CUPOM;

                    if (tipoOpcao == 1) tipo = TipoDesconto.CUPOM;
                    else if (tipoOpcao == 2) tipo = TipoDesconto.VIP;
                    else if (tipoOpcao == 3) tipo = TipoDesconto.SAZONAL;
                    else if (tipoOpcao == 4) tipo = TipoDesconto.ANIVERSARIO;

                    Pedido pedido = new Pedido(id, valor, qtd, email, tipo);
                    service.cadastrarPedido(pedido);

                    System.out.println("✅ Pedido cadastrado com sucesso!");
                    break;

                case 2:
                    System.out.println("\n--- LISTA DE PEDIDOS ---");
                    if (service.listarPedidos().isEmpty()) {
                        System.out.println("Nenhum pedido cadastrado.");
                    } else {
                        for (Pedido p : service.listarPedidos()) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Digite o ID do pedido: ");
                    String idBusca = sc.nextLine();

                    Pedido pedidoEncontrado = service.buscarPedido(idBusca);

                    if (pedidoEncontrado == null) {
                        System.out.println("❌ Pedido não encontrado!");
                    } else {
                        double valorFinal = service.calcularValorComDesconto(pedidoEncontrado);

                        System.out.println("Pedido: " + pedidoEncontrado.getId());
                        System.out.println("Valor bruto: R$ " + pedidoEncontrado.getValorBruto());
                        System.out.println("Tipo desconto: " + pedidoEncontrado.getTipoDesconto());
                        System.out.println("Valor com desconto: R$ " + valorFinal);
                    }
                    break;

                case 4:
                    System.out.print("Digite o ID para remover: ");
                    String idRemover = sc.nextLine();

                    if (service.removerPedido(idRemover)) {
                        System.out.println("✅ Pedido removido com sucesso!");
                    } else {
                        System.out.println("❌ Pedido não encontrado!");
                    }
                    break;

                case 0:
                    System.out.println("Saindo... 👋");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }

        } while (opcao != 0);

        sc.close();
    }
}