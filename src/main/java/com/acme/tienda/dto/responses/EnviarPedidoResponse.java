package com.acme.tienda.dto.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import io.swagger.v3.oas.annotations.media.Schema;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Respuesta del envío de pedido")
public class EnviarPedidoResponse {

    @Schema(description = "Código de envío", example = "OK123")
    private String codigoEnvio;
    
    @Schema(description = "Estado del envío", example = "ENTREGADO")
    private String estado;
}
