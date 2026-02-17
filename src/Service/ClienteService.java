package Service;

import Model.Cliente;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

public class ClienteService {

    private List<Cliente> clientes = new ArrayList<>();
    private int contadorId = 1;

    // CREATE
    public void adicionarCliente(String nome, String email){
        Cliente cliente = new Cliente(contadorId++, nome, email);
        clientes.add(cliente);
        System.out.println("Cliente cadastrado com sucesso!");
    }

    // READ
    public void listarClientes(){
        if (clientes.isEmpty()){
            System.out.println("Nenhum cliente cadastrado.");
        } else {
            clientes.forEach(System.out::println);
        }
    }

    // UPDATE
    public void atualizarCliente(int id, String novoNome, String novoEmail){
        for (Cliente cliente : clientes){
            if (cliente.getId() == id){
                cliente.setNome(novoNome);
                cliente.setEmail(novoEmail);
                System.out.println("Cliente atualizado com sucesso!");
                return;
            }
        }
        System.out.println("Cliente não encontrado.");
    }

    //DELETE

    public void removerCliente(int id){
        clientes.removeIf(cliente -> cliente.getId() == id);
        System.out.println("Cliente removido (se existia).");
    }
}
