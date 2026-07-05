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
import mx.com.mrjob.dto.ComputadoraDto;
import mx.com.mrjob.dto.ResponseDto;
import mx.com.mrjob.service.ComputadoraService;

@Controller
@RequestMapping("computadora")
public class ComputadoraController {

	// Inyeccion de dependencias
	// Instancia entre objetos que tienen alguna anotacion de spring,
	// Bean, Service, Repository, etc
	@Autowired
	private ComputadoraService computadoraService;
	// ServicioRest
	// GET- POST- PUT- DELETE

	// GET = OBTENER INFORMACION
	// POST = ENVIAR Y RECIBIR INFORMACION
	// PUT = ENVIA INFORMACION Y RECIBE UN ESTADO
	// DELETE = ENVIA INFORMACION Y RECIBE UN ESTADO

//		LOCALHOTS:8000/Miscelanea
//		3 imagenes
//		informacion que responde la url 
//		un archivo js que se carga desde el portal s  un recurso 

	// CODIGO DE RESPUESTA HTTP
	// 404 = NO SE ENCONTRO EL RECURSO
	// 400 = BAD REQUEST
	// 503 = SIN PERMISO
	// 500 = EXCEPCION DEL SERVIDOR
	// 200 = SE HIZO LA PETICI N EXITOSAMENTE
	// 202 = SE HIZO LA PETICI N EXITOSAMENTE Y RESPONDI EXITOSAMENTE

	// Servicios rest
	@ResponseBody // NOS PERMITE RETORNAR UNICAMENTE VALORES
	@RequestMapping(value = "/getComputadora", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<ResponseDto> getComputadora() {
		final HttpHeaders httpHeaders = new HttpHeaders();
		ResponseDto response = computadoraService.getComputadora();
		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK);
	}

	@ResponseBody // NOS PERMITE RETORNAR UNICAMENTE VALORES
	@RequestMapping(value = "/getComputadoraById/id", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<ResponseDto> getComputadoraById(@RequestParam("id") Integer id) {
		final HttpHeaders httpHeaders = new HttpHeaders();
		ResponseDto response = computadoraService.getComputadoraById(id);
		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK);
	}

	@ResponseBody // NOS PERMITE RETORNAR UNICAMENTE VALORES
	@RequestMapping(value = "/insertComputadora", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<ResponseDto> insertComputadora(@RequestBody ComputadoraDto nuevaComputadora) {
		final HttpHeaders httpHeaders = new HttpHeaders();

		ResponseDto response = computadoraService.insertComputadora(nuevaComputadora);

		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK); // CODIGO 202
	}

	@ResponseBody // NOS PERMITE RETORNAR UNICAMENTE VALORES
	@RequestMapping(value = "/updateComputadora", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<ResponseDto> updateComputadora(@RequestBody ComputadoraDto nuevaComputadora) {
		final HttpHeaders httpHeaders = new HttpHeaders();

		ResponseDto response = computadoraService.updateComputadora(nuevaComputadora);

		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK); // CODIGO 202
	}

	@ResponseBody // NOS PERMITE RETORNAR UNICAMENTE VALORES
	@RequestMapping(value = "/deleteComputadora/{id}", produces = "application/json")
	public ResponseEntity<ResponseDto> deleteComputadora(@PathVariable Long id) {
		final HttpHeaders httpHeaders = new HttpHeaders();
		
		ResponseDto response = computadoraService.deleteComputadora(id);

		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK);
	}
}
