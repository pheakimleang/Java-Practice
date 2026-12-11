package Bank;

public class Auth {
    private String filePath = "data.csv";
    String getFilePath() {
        return filePath;
    }
    void setFilePath(String path){
        this.filePath = path;
    }
}
