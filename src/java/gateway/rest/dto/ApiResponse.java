package gateway.rest.dto;

public class ApiResponse<T> {
    public int status;
    public String message;
    public T data;

    public ApiResponse(int status, String message, T data) {
        this.status = status;
        this.message = message;
        this.data = data;
    }

    public ApiResponse(int status, String message) {
        this.status = status;
        this.message = message;
    }
}
