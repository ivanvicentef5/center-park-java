package com.centerpark.cnab.repository; import com.centerpark.cnab.entity.CnabFile; import com.centerpark.cnab.enums.StatusCNAB; import org.junit.jupiter.api.*; import org.springframework.beans.factory.annotation.Autowired; import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest; import org.springframework.test.context.ActiveProfiles; import static org.assertj.core.api.Assertions.assertThat;
@DataJpaTest @ActiveProfiles("test") @DisplayName("CnabFileRepository Test")
class CnabFileRepositoryTest {
    @Autowired CnabFileRepository repo;
    @Test void shouldCreateAndFind() { var c = repo.save(CnabFile.builder().bankId(1L).tipo("REMESSA").layout("CNAB400").filename("test.rem").build()); assertThat(c.getId()).isNotNull(); assertThat(repo.findByUuid(c.getUuid())).isPresent(); }
}
