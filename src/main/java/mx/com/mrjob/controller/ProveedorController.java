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


import mx.com.mrjob.dto.ProveedorDto;
import mx.com.mrjob.dto.ResponseDto;
import mx.com.mrjob.service.ProveedorService;

@Controller
@RequestMapping("proveedor")
public class ProveedorController {
	
	@Autowired
	private ProveedorService proveedorService;

	@ResponseBody
	@RequestMapping(value = "/getProveedor", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<ResponseDto> getProveedor() {
		final HttpHeaders httpHeaders = new HttpHeaders();
		ResponseDto response = proveedorService.getProveedor();
		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK);
	}

	@ResponseBody
	@RequestMapping(value = "/getProveedorById/id", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<ResponseDto> getProveedorById(@RequestParam("id") Integer id) {
		final HttpHeaders httpHeaders = new HttpHeaders();
		ResponseDto response = proveedorService.getProveedorById(id);
		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK);
	}

	@ResponseBody
	@RequestMapping(value = "/insertProveedor", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<ResponseDto> insertProveedor(@RequestBody ProveedorDto nuevoProveedor) {
		final HttpHeaders httpHeaders = new HttpHeaders();

		ResponseDto response = proveedorService.insertProveedor(nuevoProveedor);

		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK); // CODIGO 202
	}

	@ResponseBody
	@RequestMapping(value = "/updateProveedor", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<ResponseDto> updateProveedor(@RequestBody ProveedorDto nuevoProveedor) {
		final HttpHeaders httpHeaders = new HttpHeaders();

		ResponseDto response = proveedorService.updateProveedor(nuevoProveedor);

		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK); // CODIGO 202
	}

	@ResponseBody
	@RequestMapping(value = "/deleteProveedor/{id}", produces = "application/json")
	public ResponseEntity<ResponseDto> deleteProveedor(@PathVariable Long id) {
		final HttpHeaders httpHeaders = new HttpHeaders();
		ResponseDto response = proveedorService.deleteProveedor(id);
		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK);
	}
}
