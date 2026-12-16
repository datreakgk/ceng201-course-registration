// Tek bir düğümü temsil eder . RegistrationRequest nesnesini tutar
public class RequestNode {

    // 1. FIELDS
    // RegistrationQueue ile aynı pakette olduğu için getter/setter kullanmadan yaptım
    RegistrationRequest data;
    RequestNode next;

    // 2. CONSTRUCTOR
    public RequestNode(RegistrationRequest data){
        this.data = data;
        this.next = null;
    }
}
