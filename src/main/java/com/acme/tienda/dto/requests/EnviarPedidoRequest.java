package com.acme.tienda.dto.requests;

import com.acme.tienda.utils.StringUtils;
import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import io.swagger.v3.oas.annotations.media.Schema;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Datos para enviar un pedido")
public class EnviarPedidoRequest {

    @Schema(description = "Número del pedido", example = "12345")
    private String numPedido;

    @Schema(description = "Cantidad del pedido", example = "2")
    private String cantidadPedido;

    @Schema(description = "Código EAN", example = "1234567890123")
    private String codigoEAN;

    @Schema(description = "Nombre del producto", example = "Camiseta")
    private String nombreProducto;

    @Schema(description = "Número de documento del cliente", example = "987654321")
    private String numDocumento;

    @Schema(description = "Dirección de entrega", example = "Calle Falsa 123")
    private String direccion;

    @JsonIgnore
    public boolean isValid() {
        return !StringUtils.isNullOrEmpty(numPedido) && !StringUtils.isNullOrEmpty(cantidadPedido)
                && !StringUtils.isNullOrEmpty(codigoEAN) && !StringUtils.isNullOrEmpty(nombreProducto)
                && !StringUtils.isNullOrEmpty(numDocumento) && !StringUtils.isNullOrEmpty(direccion);
    }
}
