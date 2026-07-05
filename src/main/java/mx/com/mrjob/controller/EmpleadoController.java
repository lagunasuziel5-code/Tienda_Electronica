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

import mx.com.mrjob.dto.EmpleadoDto;
import mx.com.mrjob.dto.ResponseDto;
import mx.com.mrjob.service.EmpleadoService;

@Controller
@RequestMapping("empleado")
public class EmpleadoController {
	
	@Autowired
	private EmpleadoService empleadoService;
	
	@ResponseBody
	@RequestMapping(value = "/getEmpleado", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<ResponseDto> getEmpleado() {
		final HttpHeaders httpHeaders = new HttpHeaders();
		ResponseDto response = empleadoService.getEmpleado();
		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK);
	}
	
	@ResponseBody
	@RequestMapping(value = "/getEmpleadoById/id", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<ResponseDto> getEmpleadoById(@RequestParam("id") Integer id) {
		final HttpHeaders httpHeaders = new HttpHeaders();
		ResponseDto response = empleadoService.getEmpleadoById(id);
		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK);
	}
	
	@ResponseBody
	@RequestMapping(value = "/insertEmpleado", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<ResponseDto> insertEmpleado(@RequestBody EmpleadoDto nuevoEmpleado) {
		final HttpHeaders httpHeaders = new HttpHeaders();
		ResponseDto response = empleadoService.insertEmpleado(nuevoEmpleado);
		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK); // CODIGO 202
	}
	
	@ResponseBody
	@RequestMapping(value = "/updateEmpleado", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<ResponseDto> updateEmpleado(@RequestBody EmpleadoDto nuevoEmpleado) {
		final HttpHeaders httpHeaders = new HttpHeaders();

		ResponseDto response = empleadoService.updateEmpleado(nuevoEmpleado);

		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK); // CODIGO 202
	}
	
	@ResponseBody
	@RequestMapping(value = "/deleteEmpleado/{id}", produces = "application/json")
	public ResponseEntity<ResponseDto> deleteEmpleado(@PathVariable Long id) {
		final HttpHeaders httpHeaders = new HttpHeaders();
		ResponseDto response = empleadoService.deleteEmpleado(id);
		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK);
	}

}
