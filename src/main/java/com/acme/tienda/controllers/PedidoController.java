package com.acme.tienda.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.acme.tienda.dto.requests.EnviarPedidoRequest;
import com.acme.tienda.dto.responses.EntityResponse;
import com.acme.tienda.dto.responses.EnviarPedidoResponse;
import com.acme.tienda.service.PedidoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

@RestController()
@RequestMapping("pedido")
public class PedidoController {

	@Autowired
	PedidoService service;

	@Operation(summary = "Enviar un pedido", responses = {
			@ApiResponse(responseCode = "200", description = "Pedido procesado", content = @Content(mediaType = "application/json", schema = @Schema(implementation = EnviarPedidoResponse.class))),
			@ApiResponse(responseCode = "400", description = "Petición inválida"),
			@ApiResponse(responseCode = "500", description = "Error en el procesamiento del pedido") })
	@PostMapping
	public ResponseEntity<EntityResponse<EnviarPedidoResponse>> enviarPedido(@RequestBody EnviarPedidoRequest request) {
		return service.procesarPedido(request);
	}
}
