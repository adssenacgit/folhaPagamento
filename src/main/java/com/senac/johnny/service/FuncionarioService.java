package com.senac.johnny.service;

import com.senac.johnny.config.SecurityConfiguration;
import com.senac.johnny.dto.request.FuncionarioRequest;
import com.senac.johnny.dto.response.FuncionarioResponse;
import com.senac.johnny.entity.Funcionario;
import com.senac.johnny.entity.Role;
import com.senac.johnny.entity.RoleName;
import com.senac.johnny.repository.FuncionarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FuncionarioService {
    private final FuncionarioRepository funcionarioRepository;
    private final SecurityConfiguration securityConfig;
    private final RoleService roleService;
    public FuncionarioService(FuncionarioRepository funcionarioRepository, SecurityConfiguration securityConfig, RoleService roleService) {
        this.funcionarioRepository = funcionarioRepository;
        this.securityConfig = securityConfig;
        this.roleService = roleService;
    }
    public FuncionarioResponse criarFuncionario(FuncionarioRequest funcionarioRequest){

       Funcionario funcionarioSalvo = new Funcionario();

       funcionarioSalvo.setMatricula(funcionarioRequest.getMatricula());
       funcionarioSalvo.setChaveAcesso(securityConfig.passwordEncoder().encode(funcionarioRequest.getChaveAcesso()));
       funcionarioSalvo.setNome(funcionarioRequest.getNome());
       funcionarioSalvo.setDataNascimento(funcionarioRequest.getDataNacimento());
       funcionarioSalvo.setStatus(funcionarioRequest.getStatus());
       Role role;
       RoleName roleNome = funcionarioRequest.getRole();
       role = roleService.getRolesByName(roleNome);
       funcionarioSalvo.setRoles(List.of(role));

       Funcionario funcionarioTemp = funcionarioRepository.save(funcionarioSalvo);
       FuncionarioResponse funcionarioResponse = new FuncionarioResponse();

       funcionarioResponse.setMatricula(funcionarioTemp.getMatricula());
       funcionarioResponse.setNome(funcionarioTemp.getNome());
       funcionarioResponse.setDataNacimento(funcionarioTemp.getDataNascimento());
       funcionarioResponse.setStatus(funcionarioTemp.getStatus());
       funcionarioResponse.setRoles(funcionarioSalvo.getRoles());

       return funcionarioResponse;
    }
    public List<Funcionario> listarTodos(){
        return funcionarioRepository.findAll();
    }
    public Funcionario listaPorId(Integer id){
        return funcionarioRepository.findById(id).orElse(null);
    }
}
