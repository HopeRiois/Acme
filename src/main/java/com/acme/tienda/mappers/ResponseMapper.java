package com.acme.tienda.mappers;

import org.springframework.stereotype.Component;

import com.acme.tienda.dto.responses.EnviarPedidoResponse;

@Component
public class ResponseMapper {

	public EnviarPedidoResponse fromSoapToJson(String xml) {

		String codigo = xml.split("<Codigo>")[1].split("</Codigo>")[0];
		String mensaje = xml.split("<Mensaje>")[1].split("</Mensaje>")[0];

		EnviarPedidoResponse response = EnviarPedidoResponse.builder().codigoEnvio(codigo).estado(mensaje).build();

		return response;
	}
}
