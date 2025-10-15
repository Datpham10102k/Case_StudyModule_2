import java.util.List;

public class Request {
    private String action;        // add, update, remove, find
    private List<String> params;  // danh sách tham số
    private String keyword;       // dùng cho tìm kiếm, xóa

    public Request(String action, List<String> params, String keyword) {
        this.action = action;
        this.params = params;
        this.keyword = keyword;
    }

    public String getAction() {
        return action;
    }

    public List<String> getParams() {
        return params;
    }

    public String getKeyword() {
        return keyword;
    }
}



