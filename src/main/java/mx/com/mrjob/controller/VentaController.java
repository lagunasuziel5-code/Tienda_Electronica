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

import mx.com.mrjob.dto.ResponseDto;
import mx.com.mrjob.dto.VentaDto;
import mx.com.mrjob.service.VentaService;

@Controller
@RequestMapping("venta")
public class VentaController {
	
	@Autowired
	private VentaService ventaService;
	
	@ResponseBody
	@RequestMapping(value = "/getVenta", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<ResponseDto> getVenta() {
		final HttpHeaders httpHeaders = new HttpHeaders();
		ResponseDto response = ventaService.getVenta();
		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK);
	}

	@ResponseBody
	@RequestMapping(value = "/getVentaById/id", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<ResponseDto> getVentaById(@RequestParam("id") Integer id) {
		final HttpHeaders httpHeaders = new HttpHeaders();
		ResponseDto response = ventaService.getVentaById(id);
		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK);
	}

	@ResponseBody
	@RequestMapping(value = "/insertVenta", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<ResponseDto> insertVenta(@RequestBody VentaDto nuevaVenta) {
		final HttpHeaders httpHeaders = new HttpHeaders();

		ResponseDto response = ventaService.insertVenta(nuevaVenta);

		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK); // CODIGO 202
	}

	@ResponseBody
	@RequestMapping(value = "/updateVenta", method = RequestMethod.POST, produces = "application/json")
	public ResponseEntity<ResponseDto> updateVenta(@RequestBody VentaDto nuevaVenta) {
		final HttpHeaders httpHeaders = new HttpHeaders();

		ResponseDto response = ventaService.updateVenta(nuevaVenta);

		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK); // CODIGO 202
	}

	@ResponseBody
	@RequestMapping(value = "/deleteVenta/{id}", produces = "application/json")
	public ResponseEntity<ResponseDto> deleteVenta(@PathVariable Long id) {
		final HttpHeaders httpHeaders = new HttpHeaders();
		ResponseDto response = ventaService.deleteVenta(id);
		httpHeaders.setContentType(MediaType.APPLICATION_JSON);
		return new ResponseEntity<ResponseDto>(response, httpHeaders, HttpStatus.OK);
	}
	

}
