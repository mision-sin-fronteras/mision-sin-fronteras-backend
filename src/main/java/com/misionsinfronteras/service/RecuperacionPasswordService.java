
package com.misionsinfronteras.service;

public interface RecuperacionPasswordService {

    void solicitarRecuperacion(String email);

    void restablecerPassword(String token, String nuevaPassword);

}
