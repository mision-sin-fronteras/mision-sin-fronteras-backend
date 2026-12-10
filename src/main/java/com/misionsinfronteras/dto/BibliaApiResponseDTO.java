package com.misionsinfronteras.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BibliaApiResponseDTO {

    private List<BibliaApiDTO> data;
}