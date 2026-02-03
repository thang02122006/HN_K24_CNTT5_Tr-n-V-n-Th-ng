import javax.lang.model.element.Name;
import java.util.Scanner;

class Student{
    private String Id;
    private  String Name;
    private  double Score;

    public Student(){
    }
    public Student(String Id , String Name , double Score){
        this.Id = Id;
        this.Name = Name;
        this.Score = Score;
    }
    public String getId(){
        return Id;
    }
    public void setId(String Id){
        this.Id = Id;
    }
    public  String getName(){
        return Name;
    }
    public void setName(String Name){
        this.Name = Name;
    }
    public double getScore(){
        return Score;
    }
    public void setScore(double Score){
        this.Score = Score;
    }

    public String Ranking(){
        if (Score >= 8.0){
            return "Giỏi";
        }else if (Score >= 6.5){
            return "Khá";
        } else if (Score >= 5.0) {
            return "Trung bình";
        }else {
            return "Yếu";
        }
    }
    public String toString(){
        return "Mã Sv: "+Id+
                "Tên: "+Name+
                "Điểm: "+Score+
                "Học lực: "+Ranking();

    }

}

public class HN_KS24_CNTT5_TranVanThang {
    static Scanner sc = new Scanner(System.in);
    static Student[] Student = new Student[50];
    static int n = 0;
    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== QUẢN LÝ ĐIỂM SINH VIÊN =====");
            System.out.println("1. Nhập danh sách sinh viên");
            System.out.println("2. Hiển thị danh sách sinh viên");
            System.out.println("3. Tìm kiếm sinh viên theo học lực");
            System.out.println("4. Sắp xếp theo học lực giảm dần");
            System.out.println("5. Thoát");
            System.out.println("==================================");
            System.out.print("Chọn chức năng: ");
            choice = sc.nextInt();
            sc.nextLine(); // chống trôi lệnh

            switch (choice) {
                case 1:
                    inputStudents();
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    searchByRank();
                    break;
                case 4:
                    break;
                case 5:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Chọn sai chức năng!");
            }
        } while (choice != 5);
    }
    static void inputStudents() {
        System.out.print("Nhập số lượng sinh viên: ");
        int count = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < count; i++) {
            System.out.println("Sinh viên thứ " + (n + 1));

            String id;
            while (true) {
                System.out.print("Nhập mã SV (SV001): ");
                id = sc.nextLine();
                if (id.matches("^SV\\d{3}$")) {
                    break;
                }
                System.out.println(" Mã SV không hợp lệ!");
            }

            System.out.print("Nhập tên: ");
            String name = sc.nextLine();

            System.out.print("Nhập điểm: ");
            double score = sc.nextDouble();
            sc.nextLine();

           Student[n++] = new Student(id, name, score);
        }
    }
    static void displayStudents() {
        if (n == 0) {
            System.out.println("Danh sách rỗng!");
            return;
        }
        for (int i = 0; i < n; i++) {
            System.out.println(Student[i]);
        }
    }
    static void searchByRank() {
        System.out.print("Nhập học lực (Gioi/Kha/Trung Binh/Yeu): ");
        String rank = sc.nextLine();

        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (Student[i].Ranking().equalsIgnoreCase(rank)) {
                System.out.println(Student[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy sinh viên phù hợp!");
        }
    }


}
