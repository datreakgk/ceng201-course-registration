// Bir öğrencinin ders bırakma kaydını tutar
public class DropRecord {

    // 1. FIELDS
    private final int studentId; // Dersi bırakan öğrencinin ID'si
    private final String courseCode; // Bırakılan dersin kodu
    private final long dropTime; // Dersin bırakıldığı an

    // 2. CONSTRUCTOR
    // Zamanı otomatik atıyor
    public DropRecord(int studentId, String courseCode){
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.dropTime=System.currentTimeMillis();
    }

    // 3.GETTER
    public int getStudentId(){
        return studentId;
    }

    public String getCourseCode(){
        return courseCode;
    }

    public long getDropTime(){
        return dropTime;
    }

    // 4. toString()
    @Override
    public String toString(){
        return "Student ID: " + studentId + " | Dropped Course: " + courseCode + " | Time: " + dropTime;
    }
}
