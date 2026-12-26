// Ders bırakma (drop) kayıtlarını LIFO mantığıyla tutan stack yapısı.
public class DropStack {

    // 1. FIELDS
    private DropNode top; // stack'in en üstündeki düğüm
    private int size;     // stack'teki toplam kayıt sayısı

    // 2. CONSTRUCTOR
    public DropStack() {
        this.top = null; // başlangıçta stack boş olduğu için en üst yok
        this.size = 0;
    }

    // 3. push(DropRecord record)
    // En üste yeni bir kayıt ekler. Döngü olmadığı için O(1) sürede çalışır.
    public void push(DropRecord record) {
        if (record == null) {
            System.out.println("Cannot push a null drop record.");
            return;
        }

        DropNode newNode = new DropNode(record);
        newNode.next = top; // yeni düğümün altı, eski en üstteki düğümü göstersin
        top = newNode;      // artık en üstteki düğüm yeni eklediğimiz düğüm oldu
        size++;
    }

    // 4. pop()
    // En üstteki kaydı stack'ten çıkarıp geri döndürür (O(1)).
    public DropRecord pop() {
        if (top == null) {
            return null; // stack boşsa çıkaracak bir şey yok
        }

        DropRecord result = top.data; // döndürmek için en üstteki veriyi sakla
        top = top.next;               // en üstü bir alttaki düğüme kaydır (eski top çıkarılmış olur)
        size--;
        return result;
    }

    // 5. peek()
    // En üstteki kayda sadece bakar ama stack'ten çıkarmaz (O(1)).
    public DropRecord peek() {
        if (top == null) {
            return null;
        }
        return top.data;
    }

    // 6. size()
    // Stack'teki eleman sayısını O(1) sürede döndürür.
    public int size() {
        return size;
    }

    // 7. printStack()
    // En üstten (en yeniden) en alta doğru tüm kayıtları yazdırır (O(n)).
    public void printStack() {
        if (top == null) {
            System.out.println("Drop stack is empty.");
            return;
        }

        DropNode current = top; // top'ı kaybetmemek için geçici bir current ile geziyoruz
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}