package com.centerpark.payable.dto.common; import lombok.*; import org.springframework.data.domain.Page; import java.util.List;
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class PageResponse<T> { List<T> content; int page, size; long totalElements; int totalPages; boolean first, last;
    public static <T> PageResponse<T> from(Page<T> p) { return PageResponse.<T>builder().content(p.getContent()).page(p.getNumber()).size(p.getSize()).totalElements(p.getTotalElements()).totalPages(p.getTotalPages()).first(p.isFirst()).last(p.isLast()).build(); }
}
