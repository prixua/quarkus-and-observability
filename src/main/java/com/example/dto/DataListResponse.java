package com.example.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;
import java.util.List;

@RegisterForReflection
public class DataListResponse {
    public List<DataItem> data;
    public long total;
    public int page;
    public int pageSize;

    public DataListResponse() {}

    public DataListResponse(List<DataItem> data, long total, int page, int pageSize) {
        this.data = data;
        this.total = total;
        this.page = page;
        this.pageSize = pageSize;
    }

    @RegisterForReflection
    public static class DataItem {
        public String id;
        public String value;
        public String createdBy;
        public String createdAt;

        public DataItem() {}

        public DataItem(String id, String value, String createdBy, String createdAt) {
            this.id = id;
            this.value = value;
            this.createdBy = createdBy;
            this.createdAt = createdAt;
        }
    }
}
