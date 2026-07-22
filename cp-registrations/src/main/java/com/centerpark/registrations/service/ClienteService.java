package com.centerpark.registrations.service;

import com.centerpark.registrations.dto.request.ClienteRequest;
import com.centerpark.registrations.dto.response.ClienteResponse;
import com.centerpark.registrations.dto.response.BancoResponse;
import com.centerpark.registrations.entity.Banco;
import com.centerpark.registrations.entity.Cliente;
import com.centerpark.registrations.entity.Tenant;
import com.centerpark.registrations.exception.BusinessRuleException;
import com.centerpark.registrations.exception.DuplicateResourceException;
import com.centerpark.registrations.exception.ResourceNotFoundException;
import com.centerpark.registrations.repository.BancoRepository;
import com.centerpark.registrations.repository.ClienteRepository;
import com.centerpark.registrations.repository.TenantRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ClienteService {

    private static final Long DEFAULT_TENANT_ID = 1L;

    private final ClienteRepository clienteRepository;
    private final BancoRepository bancoRepository;
    private final TenantRepository tenantRepository;

    public Page<ClienteResponse> listarClientes(String nome, Pageable pageable) {
        Page<Cliente> page;
        if (nome != null && !nome.isBlank()) {
            page = clienteRepository.findByTenantIdAndNomeContainingIgnoreCase(
                    DEFAULT_TENANT_ID, nome, pageable);
        } else {
            page = clienteRepository.findActiveByTenantId(DEFAULT_TENANT_ID, pageable);
        }
        return page.map(this::toResponse);
    }

    public ClienteResponse buscarPorUuid(UUID uuid) {
        Cliente cliente = clienteRepository.findByUuid(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente", "uuid", uuid));
        return toResponse(cliente);
    }

    @Transactional
    public ClienteResponse criarCliente(ClienteRequest request) {
        if (clienteRepository.existsByTenantIdAndCpfCnpj(DEFAULT_TENANT_ID, request.getCpfCnpj())) {
            throw new DuplicateResourceException("Cliente", "cpfCnpj", request.getCpfCnpj());
        }

        Tenant tenant = tenantRepository.findById(DEFAULT_TENANT_ID)
                .orElseThrow(() -> new ResourceNotFoundException("Tenant", "id", DEFAULT_TENANT_ID));

        Cliente cliente = Cliente.builder()
                .tenant(tenant)
                .nome(request.getNome())
                .cpfCnpj(request.getCpfCnpj())
                .email(request.getEmail())
                .telefone(request.getTelefone())
                .placaVeiculo(request.getPlacaVeiculo())
                .veiculoDescricao(request.getVeiculoDescricao())
                .endereco(request.getEndereco())
                .vencimentoDia(request.getVencimentoDia())
                .observacoes(request.getObservacoes())
                .build();

        if (request.getBancoIds() != null && !request.getBancoIds().isEmpty()) {
            Set<Banco> bancos = request.getBancoIds().stream()
                    .map(id -> bancoRepository.findById(id)
                            .orElseThrow(() -> new ResourceNotFoundException("Banco", "id", id)))
                    .collect(Collectors.toSet());
            cliente.setBancos(bancos);
        }

        cliente = clienteRepository.save(cliente);
        log.info("Cliente criado: uuid={}, nome={}", cliente.getUuid(), cliente.getNome());
        return toResponse(cliente);
    }

    @Transactional
    public ClienteResponse atualizarCliente(UUID uuid, ClienteRequest request) {
        Cliente cliente = clienteRepository.findByUuid(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente", "uuid", uuid));

        // Verificar duplicidade de CPF/CNPJ (se mudou)
        if (!cliente.getCpfCnpj().equals(request.getCpfCnpj()) &&
                clienteRepository.existsByTenantIdAndCpfCnpj(DEFAULT_TENANT_ID, request.getCpfCnpj())) {
            throw new DuplicateResourceException("Cliente", "cpfCnpj", request.getCpfCnpj());
        }

        cliente.setNome(request.getNome());
        cliente.setCpfCnpj(request.getCpfCnpj());
        cliente.setEmail(request.getEmail());
        cliente.setTelefone(request.getTelefone());
        cliente.setPlacaVeiculo(request.getPlacaVeiculo());
        cliente.setVeiculoDescricao(request.getVeiculoDescricao());
        cliente.setEndereco(request.getEndereco());
        cliente.setVencimentoDia(request.getVencimentoDia());
        cliente.setObservacoes(request.getObservacoes());

        // Atualizar vínculos com bancos
        if (request.getBancoIds() != null) {
            Set<Banco> bancos = request.getBancoIds().stream()
                    .map(id -> bancoRepository.findById(id)
                            .orElseThrow(() -> new ResourceNotFoundException("Banco", "id", id)))
                    .collect(Collectors.toSet());
            cliente.setBancos(bancos);
        }

        cliente = clienteRepository.save(cliente);
        log.info("Cliente atualizado: uuid={}", cliente.getUuid());
        return toResponse(cliente);
    }

    @Transactional
    public void removerCliente(UUID uuid) {
        Cliente cliente = clienteRepository.findByUuid(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente", "uuid", uuid));

        // Soft delete: cliente pode ter movimentações financeiras futuras
        cliente.softDelete();
        clienteRepository.save(cliente);
        log.info("Cliente removido (soft delete): uuid={}", uuid);
    }

    private ClienteResponse toResponse(Cliente cliente) {
        return ClienteResponse.builder()
                .id(cliente.getId())
                .uuid(cliente.getUuid())
                .tenantId(cliente.getTenant().getId())
                .nome(cliente.getNome())
                .cpfCnpj(cliente.getCpfCnpj())
                .email(cliente.getEmail())
                .telefone(cliente.getTelefone())
                .placaVeiculo(cliente.getPlacaVeiculo())
                .veiculoDescricao(cliente.getVeiculoDescricao())
                .endereco(cliente.getEndereco())
                .vencimentoDia(cliente.getVencimentoDia())
                .observacoes(cliente.getObservacoes())
                .isActive(cliente.getIsActive())
                .createdAt(cliente.getCreatedAt())
                .updatedAt(cliente.getUpdatedAt())
                .bancos(cliente.getBancos().stream().map(this::toBancoResponse).collect(Collectors.toSet()))
                .build();
    }

    private BancoResponse toBancoResponse(Banco banco) {
        return BancoResponse.builder()
                .id(banco.getId())
                .uuid(banco.getUuid())
                .codigoBanco(banco.getCodigoBanco())
                .nome(banco.getNome())
                .nomeReduzido(banco.getNomeReduzido())
                .build();
    }
}
