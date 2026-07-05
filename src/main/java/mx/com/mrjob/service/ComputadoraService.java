package mx.com.mrjob.service;


import mx.com.mrjob.dto.ComputadoraDto;
import mx.com.mrjob.dto.ResponseDto;

public interface ComputadoraService {

	ResponseDto getComputadora();

	ResponseDto getComputadoraById(Integer idComputadora);

	ResponseDto insertComputadora(ComputadoraDto computadora);

	ResponseDto updateComputadora(ComputadoraDto computadora);

	ResponseDto deleteComputadora(Long id);

	ResponseDto validarComputadora(ComputadoraDto computadora);

}