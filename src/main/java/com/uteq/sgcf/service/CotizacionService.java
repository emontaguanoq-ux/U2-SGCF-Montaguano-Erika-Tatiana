
package com.uteq.sgcf.service;

import com.uteq.sgcf.dto.CotizacionRequestDTO;
import com.uteq.sgcf.dto.CotizacionResponseDTO;

import java.util.List;

public interface CotizacionService {

    CotizacionResponseDTO registrar(CotizacionRequestDTO datos);

    List<CotizacionResponseDTO> listar();

    CotizacionResponseDTO buscarPorId(Long id);

    CotizacionResponseDTO actualizar(Long id, CotizacionRequestDTO datos);

    void eliminar(Long id);
}

