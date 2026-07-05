package mx.com.mrjob.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import mx.com.mrjob.dto.ClienteDto;
import mx.com.mrjob.dto.ResponseDto;
import mx.com.mrjob.service.ClienteService;

@Controller
@RequestMapping("cliente")
public class ClienteController {

	@Autowired
	private ClienteService clienteService;

	@ResponseBody
	@RequestMapping(value = "/getCliente", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<ResponseDto> getCliente() {
		final HttpHeaders httpHeaders = new HttpHeaders();
		ResponseDto response = clienteService.getCliente();
		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK);
	}

	@ResponseBody
	@RequestMapping(value = "/getClienteById/id", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<ResponseDto> getClienteById(@RequestParam("id") Integer id) {
		final HttpHeaders httpHeaders = new HttpHeaders();
		ResponseDto response = clienteService.getClienteById(id);
		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK);
	}

	@ResponseBody
	@RequestMapping(value = "/insertCliente", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<ResponseDto> insertCliente(@RequestBody ClienteDto nuevoCliente) {
		final HttpHeaders httpHeaders = new HttpHeaders();

		ResponseDto response = clienteService.insertCliente(nuevoCliente);

		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK); // CODIGO 202
	}

	@ResponseBody
	@RequestMapping(value = "/updateCliente", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<ResponseDto> updateCliente(@RequestBody ClienteDto nuevoCliente) {
		final HttpHeaders httpHeaders = new HttpHeaders();

		ResponseDto response = clienteService.updateCliente(nuevoCliente);

		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK); // CODIGO 202
	}

	@ResponseBody
	@RequestMapping(value = "/deleteCliente/{id}", produces = "application/json")
	public ResponseEntity<ResponseDto> deleteCliente(@PathVariable Long id) {
		final HttpHeaders httpHeaders = new HttpHeaders();
		ResponseDto response = clienteService.deleteCliente(id);
		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK);
	}
}
