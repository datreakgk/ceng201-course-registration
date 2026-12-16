// Bir öğrencinin derse kayıt olma isteğini tutar
public class RegistrationRequest {

    // 1. FIELDS
    private final int studentId; // istek yapan öğrencilerin IDsi
    private final String courseCode; // istek yapılan dersin kodu
    private final long requestTime; // isteğin yapıldığı zaman

    // 2. CONSTRUCTOR zamanı dışardan almıyorum istek oluşunca otomatik atıyorum
    public RegistrationRequest(int studentId, String courseCode){
        this.studentId=studentId;
        this.courseCode=courseCode;
        this.requestTime=System.currentTimeMillis();
    }
    // 3. GETTER
    public int getStudentId(){
        return studentId;
    }
    public String getCourseCode(){
        return courseCode;
    }
    public long getRequestTime(){
        return requestTime;
    }

    // 4. toString()
    @Override
    public String toString(){
        return "Student ID: " + studentId + " | Course: " + courseCode + " | Time: " + requestTime;
    }

}
