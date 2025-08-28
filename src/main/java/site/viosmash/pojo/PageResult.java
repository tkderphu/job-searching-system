package site.viosmash.pojo;

import lombok.Data;

import java.util.List;

@Data
public class PageResult<T>{
    private int page;
    private int limit;
    private int totalPages;
    private List<T> list;
    public PageResult() {}
    public PageResult(int page, int limit, int totalPages, List<T> list) {
        this.page = page;
        this.limit = limit;
        this.totalPages = totalPages;
        this.list = list;
    }
}
