package com.centerpark.cnab.service; import com.centerpark.cnab.entity.CnabFile; import com.centerpark.cnab.enums.StatusCNAB; import com.centerpark.cnab.repository.CnabFileRepository; import org.junit.jupiter.api.*; import org.junit.jupiter.api.extension.ExtendWith; import org.mockito.*; import org.mockito.junit.jupiter.MockitoExtension; import org.springframework.data.domain.PageImpl; import org.springframework.data.domain.PageRequest; import org.springframework.mock.web.MockMultipartFile; import java.util.List; import java.util.Optional; import java.util.UUID; import static org.assertj.core.api.Assertions.*; import static org.mockito.ArgumentMatchers.*; import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class) @DisplayName("CnabService Test")
class CnabServiceTest {
    @Mock CnabFileRepository repo; @InjectMocks CnabService service;
    UUID uuid = UUID.randomUUID();
    @Test void shouldList() { when(repo.findAllByOrderByCreatedAtDesc(any())).thenReturn(new PageImpl<>(List.of())); assertThat(service.listar(PageRequest.of(0,20)).getContent()).isEmpty(); }
    @Test void shouldFindByUuid() { when(repo.findByUuid(uuid)).thenReturn(Optional.of(CnabFile.builder().uuid(uuid).bankId(1L).tipo("REMESSA").layout("CNAB400").filename("test.rem").status(StatusCNAB.PENDENTE).build())); assertThat(service.buscar(uuid).getTipo()).isEqualTo("REMESSA"); }
}
