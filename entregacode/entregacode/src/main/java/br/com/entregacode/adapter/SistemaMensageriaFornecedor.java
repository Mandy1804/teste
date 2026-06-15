package br.com.entregacode.adapter;

// Simula o sistema de mensageria do fornecedor — não altere esta classe
public class SistemaMensageriaFornecedor {

    public void enviarMensagem(String destinatario, String assunto, String corpo) {
        System.out.println("[MENSAGERIA FORNECEDOR] Para: " + destinatario);
        System.out.println("[MENSAGERIA FORNECEDOR] Assunto: " + assunto);
        System.out.println("[MENSAGERIA FORNECEDOR] Corpo: " + corpo);
    }

    public void enviarAlerta(String destinatario, String codigoAlerta, String detalhe) {
        System.out.println("[MENSAGERIA FORNECEDOR] ALERTA " + codigoAlerta
                + " para " + destinatario + ": " + detalhe);
    }
}
