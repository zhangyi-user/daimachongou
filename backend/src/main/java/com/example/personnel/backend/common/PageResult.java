package com.example.personnel.backend.common;

import lombok.Data;

import java.util.List;

/**
 * 分页响应结果类
 * 用于封装分页查询的返回数据
 * @param <T> 数据类型
 */
@Data
public class PageResult<T> {
    /**
     * 数据列表
     */
    private List<T> content;

    /**
     * 总记录数
     */
    private Long totalElements;

    /**
     * 总页数
     */
    private Integer totalPages;

    /**
     * 当前页码
     */
    private Integer currentPage;

    /**
     * 每页大小
     */
    private Integer size;

    /**
     * 默认构造方法
     */
    public PageResult() {}

    /**
     * 带参构造方法
     */
    public PageResult(List<T> content, Long totalElements, Integer totalPages, Integer currentPage, Integer size) {
        this.content = content;
        this.totalElements = totalElements;
        this.totalPages = totalPages;
        this.currentPage = currentPage;
        this.size = size;
    }
}
