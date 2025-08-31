package dev.yashshekhar.expensetrackerbackend.request;

import java.util.List;
import java.util.Objects;

public class SuccessResponse {

    public SuccessResponse() {
    }

    public SuccessResponse(String status, List<Object> data) {
        this.status = status;
        this.data = data;
    }

    private String status;
    private List<Object> data;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<Object> getData() {
        return data;
    }

    public void setData(List<Object> data) {
        this.data = data;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SuccessResponse that)) return false;
        return Objects.equals(status, that.status) && Objects.equals(data, that.data);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status, data);
    }

    @Override
    public String toString() {
        return "SuccessResponse{" +
                "status='" + status + '\'' +
                ", data=" + data +
                '}';
    }
}
