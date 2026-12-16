// Ders kayıt isteklerini FIFO sırasıyla tutan kuyruk yapısı
public class RegistrationQueue {

    // 1. FIELDS
    private RequestNode head;  // (kuyruğun önü / ilk çıkacak eleman)
    private RequestNode tail;  //(kuyruğun sonu / O(1) ekleme için)
    private int size; // toplam istek sayısı

    // 2. CONSTRUCTOR
    public RegistrationQueue(){
        this.head=null;
        this.tail=null;
        this.size=0;
    }

    // 3. enqueue
    // Kuyruğun sonuna yeni istek ekler (tail tuttuğum için O(1))
    public void enqueue(RegistrationRequest request) {
        if (request == null) {
            System.out.println("Cannot enqueue a null request.");
            return;
        }

        RequestNode newNode = new RequestNode(request);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    // 4. dequeue()
    //Kuyruğun başındaki isteği çıkarıp döndürür (O(1))
    public RegistrationRequest dequeue(){
        if (head==null){
            return null;
        }

        RegistrationRequest result = head.data;
        head=head.next;

        // Son elemanı çıkardıysak head null olur; tailin artık silinmiş düğümü göstermesin diye null yapıyorum.

        if (head==null){
            tail = null;
        }
        size--;
        return result;
    }

    // 5. size()
    // Kuyruktaki eleman sayısını O(1) sürede döndürür
    public int size(){
        return size;
    }

    // 6. printQueue()
    // Kuyruktaki tüm istekleri baştan sona yazdırır. O(n) baştan sona gezdiği için
    public void printQueue() {
        if (head == null) {
            System.out.println("Registration queue is empty.");
            return;
        }
        RequestNode current = head;
        while (current != null){
            System.out.println(current.data);
            current=current.next;
        }
    }
}
