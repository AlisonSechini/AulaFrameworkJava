package br.com.unipar.frameworks.command;

import br.unipar.frameworks.miniframework.CommandHandler;
import br.unipar.frameworks.miniframework.Request;
import br.unipar.frameworks.miniframework.Response;

public class ConcatenaFrase implements CommandHandler {

    @Override
    public Response handle(Request request) {

        // Verifica se o usuário passou pelo menos 2 palavras
        if (request.getArgs().size() < 2) {
            return Response.badRequest("Uso deve ser: frase <palavra1> <palavra2>");
        }

        // Pega as strings diretamente da lista de argumentos
        String frase1 = request.getArgs().get(0);
        String frase2 = request.getArgs().get(1);

        // Concatena as duas frases com um espaço entre elas
        String resultado = frase1 + " " + frase2;

        return Response.ok("Frase concatenada: " + resultado);
    }
}