package com.acme.tienda.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

import com.acme.tienda.clients.ClientSoap;
import com.acme.tienda.dto.requests.EnviarPedidoRequest;
import com.acme.tienda.dto.responses.EnviarPedidoResponse;
import com.acme.tienda.dto.responses.EntityResponse;
import com.acme.tienda.mappers.PedidoMapper;
import com.acme.tienda.mappers.ResponseMapper;

@Service
@Slf4j
public class PedidoService {

	@Autowired
	private PedidoMapper pedidoMapper;

	@Autowired
	private ClientSoap client;

	@Autowired
	private ResponseMapper responseMapper;

	/**
	 * Procesa un pedido y devuelve un ResponseEntity cuyo body es
	 * EntityResponse<EnviarPedidoResponse>. - 200: body EntityResponse.ok(data) -
	 * 400: body EntityResponse.badRequest(msg) cuando la request o el mapeo son
	 * inválidos - 500: body EntityResponse.error(msg) si ocurre un error interno
	 *
	 * Importante sobre mappers: los mappers deben validar y lanzar
	 * IllegalArgumentException para casos de validación. No atrapar/excepcionar
	 * internamente errores que representen condiciones de validación; dejar que el
	 * servicio los capture y convierta a 400.
	 */
	public ResponseEntity<EntityResponse<EnviarPedidoResponse>> procesarPedido(EnviarPedidoRequest request) {
		if (request == null || !request.isValid()) {
			EntityResponse<EnviarPedidoResponse> resp = EntityResponse
					.badRequest("Request inválido: faltan campos obligatorios");
			return ResponseEntity.badRequest().body(resp);
		}

		try {
			// Mapear request to Soap
			String soapRequest = pedidoMapper.toSoapRequest(request);

			// Enviar petición XML
			String soapResponse = client.enviar(soapRequest);

			// Mapear respuesta XML
			EnviarPedidoResponse respuesta = responseMapper.fromSoapToJson(soapResponse);
			EntityResponse<EnviarPedidoResponse> ok = EntityResponse.ok(respuesta);
			return ResponseEntity.ok(ok);
		} catch (IllegalArgumentException ex) {
			log.warn("Validación/mapeo inválido: {}", ex.getMessage());
			EntityResponse<EnviarPedidoResponse> bad = EntityResponse.badRequest(ex.getMessage());
			return ResponseEntity.badRequest().body(bad);
		} catch (Exception ex) {
			log.error("Error al procesar pedido", ex);
			EntityResponse<EnviarPedidoResponse> err = EntityResponse.error("Error interno al procesar pedido");
			return ResponseEntity.status(500).body(err);
		}
	}

}
