package br.com.alura.screenmatch.service;

/**
 * @deprecated Migrado para ConsultaGemini. Redireciona chamadas para ConsultaGemini.
 */
@Deprecated
public class ConsultaChatGPT {
    public static String obterTraducao(String texto) {
        return ConsultaGemini.obterTraducao(texto);
    }
}
