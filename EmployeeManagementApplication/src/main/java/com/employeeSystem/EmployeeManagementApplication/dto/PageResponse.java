package com.employeeSystem.EmployeeManagementApplication.dto;
import java.util.List;
import org.springframework.data.domain.Page;
import lombok.Data;

@Data
public class PageResponse<T> {

    private List<T> content;
    private int page;
    private int size;
    private boolean hasNext;
    private boolean hasPrevious;
    private boolean first;
    private boolean last;

    public PageResponse(Page<T> pageData) {
        this.content = pageData.getContent();
        this.page = pageData.getNumber();
        this.size = pageData.getSize();
        this.hasNext = pageData.hasNext();
        this.hasPrevious = pageData.hasPrevious();
        this.first = pageData.isFirst();
        this.last = pageData.isLast();

    }

}
