package com.acme.tienda.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import com.acme.tienda.clients.ClientSoap;
import com.acme.tienda.dto.requests.EnviarPedidoRequest;
import com.acme.tienda.dto.responses.EnviarPedidoResponse;
import com.acme.tienda.dto.responses.EntityResponse;
import com.acme.tienda.mappers.PedidoMapper;
import com.acme.tienda.mappers.ResponseMapper;

@ExtendWith(MockitoExtension.class)
public class PedidoServiceTest {

	@InjectMocks
	private PedidoService service;

	@Mock
	private PedidoMapper pedidoMapper;

	@Mock
	private ClientSoap client;

	@Mock
	private ResponseMapper responseMapper;

	@Test
	void procesarPedido_validRequest_returns200() {
		EnviarPedidoRequest req = EnviarPedidoRequest.builder().numPedido("123").cantidadPedido("2")
				.codigoEAN("1234567890123").nombreProducto("Producto").numDocumento("987654321").direccion("Calle 1")
				.build();

		String soapRequest = "<soap>req</soap>";
		String soapResponse = "<soap>ok</soap>";

		EnviarPedidoResponse resp = EnviarPedidoResponse.builder().codigoEnvio("OK123").estado("ENTREGADO").build();

		when(pedidoMapper.toSoapRequest(any(EnviarPedidoRequest.class))).thenReturn(soapRequest);
		when(client.enviar(eq(soapRequest))).thenReturn(soapResponse);
		when(responseMapper.fromSoapToJson(eq(soapResponse))).thenReturn(resp);

		ResponseEntity<EntityResponse<EnviarPedidoResponse>> result = service.procesarPedido(req);

		assertNotNull(result);
		assertEquals(200, result.getStatusCode());
		assertNotNull(result.getBody());
		assertEquals(200, result.getBody().getStatus());
		assertNotNull(result.getBody().getData());
		assertEquals("OK123", result.getBody().getData().getCodigoEnvio());
	}

	@Test
	void procesarPedido_invalidRequest_returns400() {
		EnviarPedidoRequest req = new EnviarPedidoRequest();

		ResponseEntity<EntityResponse<EnviarPedidoResponse>> result = service.procesarPedido(req);

		assertNotNull(result);
		assertEquals(400, result.getStatusCode());
		assertNotNull(result.getBody());
		assertEquals(400, result.getBody().getStatus());
		assertTrue(result.getBody().getMessage().toLowerCase().contains("inválido")
				|| result.getBody().getMessage().toLowerCase().contains("faltan"));
	}

	@Test
	void procesarPedido_responseMapperThrowsIllegalArgumentException_returns400() {
		EnviarPedidoRequest req = EnviarPedidoRequest.builder().numPedido("123").cantidadPedido("2")
				.codigoEAN("1234567890123").nombreProducto("Producto").numDocumento("987654321").direccion("Calle 1")
				.build();

		String soapRequest = "<soap>req</soap>";
		String soapResponse = "<soap>bad</soap>";

		when(pedidoMapper.toSoapRequest(any(EnviarPedidoRequest.class))).thenReturn(soapRequest);
		when(client.enviar(eq(soapRequest))).thenReturn(soapResponse);
		when(responseMapper.fromSoapToJson(eq(soapResponse))).thenThrow(new IllegalArgumentException("mapeo inválido"));

		ResponseEntity<EntityResponse<EnviarPedidoResponse>> result = service.procesarPedido(req);

		assertNotNull(result);
		assertEquals(400, result.getStatusCode());
		assertNotNull(result.getBody());
		assertEquals(400, result.getBody().getStatus());
		assertTrue(result.getBody().getMessage().contains("mapeo inválido"));
	}

	@Test
	void procesarPedido_clientThrowsRuntimeException_returns500() {
		EnviarPedidoRequest req = EnviarPedidoRequest.builder().numPedido("123").cantidadPedido("2")
				.codigoEAN("1234567890123").nombreProducto("Producto").numDocumento("987654321").direccion("Calle 1")
				.build();

		String soapRequest = "<soap>req</soap>";

		when(pedidoMapper.toSoapRequest(any(EnviarPedidoRequest.class))).thenReturn(soapRequest);
		when(client.enviar(eq(soapRequest))).thenThrow(new RuntimeException("boom"));

		ResponseEntity<EntityResponse<EnviarPedidoResponse>> result = service.procesarPedido(req);

		assertNotNull(result);
		assertEquals(500, result.getStatusCode());
		assertNotNull(result.getBody());
		assertEquals(500, result.getBody().getStatus());
		assertNotNull(result.getBody().getMessage());
	}
}