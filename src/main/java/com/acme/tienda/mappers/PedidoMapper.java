package com.acme.tienda.mappers;

import org.springframework.stereotype.Component;

import com.acme.tienda.dto.requests.EnviarPedidoRequest;

@Component
public class PedidoMapper {

	public String toSoapRequest(EnviarPedidoRequest request) {
		var p = request;

		return """
				<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
				                  xmlns:env="http://WSDLs/EnvioPedidos/EnvioPedidosAcme">
				   <soapenv:Header/>
				   <soapenv:Body>
				      <env:EnvioPedidoAcme>
				         <EnvioPedidoRequest>
				            <pedido>%s</pedido>
				            <Cantidad>%s</Cantidad>
				            <EAN>%s</EAN>
				            <Producto>%s</Producto>
				            <Cedula>%s</Cedula>
				            <Direccion>%s</Direccion>
				         </EnvioPedidoRequest>
				      </env:EnvioPedidoAcme>
				   </soapenv:Body>
				</soapenv:Envelope>
				""".formatted(p.getNumPedido(), p.getCantidadPedido(), p.getCodigoEAN(), p.getNombreProducto(),
				p.getNumDocumento(), p.getDireccion());
	}
}