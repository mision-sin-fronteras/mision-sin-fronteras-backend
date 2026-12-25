package com.misionsinfronteras.service;

import com.misionsinfronteras.dto.PerfilActualizarDTO;
import com.misionsinfronteras.dto.PerfilDTO;
import org.springframework.web.multipart.MultipartFile;

public interface PerfilService {

     PerfilDTO findAll();
     PerfilDTO update(PerfilActualizarDTO dto);
     PerfilDTO savePhoto(MultipartFile archivo);
}
