package com.misionsinfronteras.service;

import com.misionsinfronteras.dto.GuardarVersiculoRequestDTO;
import com.misionsinfronteras.dto.ResaltarRequestDTO;
import com.misionsinfronteras.dto.VersiculoMarcadoDTO;

import java.util.List;

public interface VersiculoService {

    List<VersiculoMarcadoDTO> listarGuardados(String libroCodigo, Integer capitulo);

    VersiculoMarcadoDTO guardar(GuardarVersiculoRequestDTO req);

    void quitarGuardado(Long id);

    List<VersiculoMarcadoDTO> listarResaltados(String libroCodigo, Integer capitulo);

    List<VersiculoMarcadoDTO> resaltar(ResaltarRequestDTO req);

    void quitarResaltados(String libroCodigo, Integer capitulo, List<Integer> versiculos);

    void quitarResaltado(Long id);
}
