package dobackaofront.emagrece.shared.exceptions;

import java.util.Map;

public record ErroResponse(

        int status,
        String mensagem,
        Map<String, String> campos

) {
}