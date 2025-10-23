package com.senac.johnny.controller;

import com.senac.johnny.dto.LoginUserDto;
import com.senac.johnny.dto.RecoveryJwtTokenDto;
import com.senac.johnny.dto.request.FuncionarioRequest;
import com.senac.johnny.dto.response.FuncionarioResponse;
import com.senac.johnny.entity.Funcionario;
import com.senac.johnny.service.FuncionarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/funcionario")
public class FuncionarioController {
    private final FuncionarioService funcionarioService;

    public FuncionarioController(FuncionarioService funcionarioService) {
        this.funcionarioService = funcionarioService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Funcionario>> listarFuncionarios(){
        return ResponseEntity.ok(funcionarioService.listarTodos());
    }

    @GetMapping("/lista/{id}")
    public ResponseEntity<Funcionario> listarFuncionario(@PathVariable("id") Integer id){
        return ResponseEntity.ok(funcionarioService.listaPorId(id));
    }

    @PostMapping("/criar")
    public ResponseEntity<FuncionarioResponse> criarFuncionario(@RequestBody FuncionarioRequest funcionarioRequest){
        return ResponseEntity.ok(funcionarioService.criarFuncionario(funcionarioRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<RecoveryJwtTokenDto> loginFuncionario(@RequestBody LoginUserDto loginUserDto){
        RecoveryJwtTokenDto tokenDto = funcionarioService.autenticarFuncionario(loginUserDto);
        return new ResponseEntity<>(tokenDto, HttpStatus.OK);
    }

}
