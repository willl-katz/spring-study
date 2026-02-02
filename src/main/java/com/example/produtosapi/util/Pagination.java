package com.example.produtosapi.util;

import java.util.List;
import lombok.Data;

@Data
public class Pagination<T> {
  private List<T> data;
  private int page = 1;
  private int totalPage;
  private int totalElement;
  private int pageSize = 10;

  public static <T> Pagination<T> create(List<T> data, int page, int pageSize) {
    Pagination<T> pagination = new Pagination<>();
    int totalElement = data.size();
    
    if (data.isEmpty()) {
      return pagination;
    }
    
    int totalPage = (int) Math.ceil((double) totalElement / pageSize);
    int startIndex = (page - 1) * pageSize;
    int endIndex = Math.min(startIndex + pageSize, totalElement);

    if (startIndex >= totalElement) {
        pagination.setData(List.of());
        return pagination;
    }

    pagination.setData(List.copyOf(data.subList(startIndex, endIndex)));
    pagination.setPage(page);
    pagination.setTotalPage(totalPage);
    pagination.setTotalElement(totalElement);
    pagination.setPageSize(pageSize);

    return pagination;
  }
}
