
package com.dio.ordenacaopessoas;


public class Principal {

    public static void main(String[] args) {
        
        OrdenacaoPessoa ordenacaoPessoa = new OrdenacaoPessoa();

        ordenacaoPessoa.adicionarPessoa("Nome 1", 25, 1.85);
        ordenacaoPessoa.adicionarPessoa("Nome 2", 39, 1.73);
        ordenacaoPessoa.adicionarPessoa("Nome 3", 20, 1.68);
        ordenacaoPessoa.adicionarPessoa("Nome 4", 18, 1.73);

        System.out.println(ordenacaoPessoa.ordenarPorIdade());
        System.out.println(ordenacaoPessoa.ordenarPorAltura());
    }
}
