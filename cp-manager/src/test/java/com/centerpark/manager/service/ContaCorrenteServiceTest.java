package com.centerpark.manager.service; import com.centerpark.manager.dto.response.*; import com.centerpark.manager.entity.*; import com.centerpark.manager.repository.*; import org.junit.jupiter.api.*; import org.junit.jupiter.api.extension.ExtendWith; import org.mockito.*; import org.mockito.junit.jupiter.MockitoExtension; import org.springframework.data.domain.*; import java.math.BigDecimal; import java.util.*; import static org.assertj.core.api.Assertions.*; import static org.mockito.ArgumentMatchers.*; import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class) @DisplayName("ContaCorrenteService Test")
class ContaCorrenteServiceTest {
    @Mock ContaCorrenteRepository ccRepo; @Mock BalanceRepository bRepo;
    @InjectMocks ContaCorrenteService service;
    @Test void shouldGetExtrato() { when(ccRepo.findByClienteIdOrderByDataMovimentoDesc(anyLong(),any())).thenReturn(new PageImpl<>(List.of())); assertThat(service.extrato(1L,PageRequest.of(0,20)).getContent()).isEmpty(); }
    @Test void shouldGetSaldo() { when(bRepo.findByClienteId(1L)).thenReturn(Optional.of(Balance.builder().clienteId(1L).saldo(BigDecimal.TEN).totalReceber(BigDecimal.ZERO).totalPago(BigDecimal.TEN).build())); var s = service.saldo(1L); assertThat(s.getSaldo()).isEqualByComparingTo(BigDecimal.TEN); }
    @Test void shouldLancar() { when(bRepo.findByClienteId(1L)).thenReturn(Optional.of(Balance.builder().clienteId(1L).saldo(BigDecimal.ZERO).totalReceber(BigDecimal.ZERO).totalPago(BigDecimal.ZERO).build())); when(ccRepo.save(any())).thenAnswer(i->i.getArgument(0)); service.lancar(1L,"RECEBER",new BigDecimal("100"),"PIX","Teste",null); verify(ccRepo).save(any()); }
}
