package AmazonLocker;

public class Parcel {
    private Size size;
    private String content;

    Parcel(Size size,String content){
        this.size = size;
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Size getSize() {
        return size;
    }

    public void setSize(Size size) {
        this.size = size;
    }
}
