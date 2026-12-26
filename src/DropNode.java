// Stack'teki tek bir düğümü temsil eder
public class DropNode {

    // 1.FIELDS
    DropRecord data; //düğümün tuttuğu ders bırakma kaydı
    DropNode next;  //stackteki bir alttaki düğüm

    // 2. CONSTRUCTOR
    public DropNode(DropRecord data){
        this.data = data;
        this.next = null;
    }
}
