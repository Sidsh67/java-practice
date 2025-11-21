package com.sse.client.entity;

import lombok.Data;
import java.util.List;

@Data
public class TableRequest {
    private String tableName;
    private List<Column> columns;

    @Data
    public static class Column {
        private String name;
        private String type;
        private int typeSize;
        private boolean primaryKey;
        private boolean notNull;
        private boolean unique;
        private boolean autoIncrement;
    }
}