package codogym;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ContactManager manager = new ContactManager();
        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        do{
            try{
                System.out.println("====== MENU ======");
                System.out.println("1. Xem danh sách");
                System.out.println("2. Thêm mới");
                System.out.println("3. Cập nhập");
                System.out.println("4. Xoá");
                System.out.println("5. Tìm kiếm theo tên");
                System.out.println("0. thoát");
                System.out.print("Chọn chức năng: ");
                choice = Integer.parseInt(scanner.nextLine());

                switch(choice){
                    case 1:
                        manager.displayAll();
                        break;
                    case 2:
                        System.out.println("Nhập số điện thoại: ");
                        String phone = scanner.nextLine();
                        System.out.println("Nhập tên: ");
                        String name =  scanner.nextLine();
                        System.out.println("Nhập Email: ");
                        String email = scanner.nextLine();
                        manager.AddContact(new Contact(phone, name, email));
                        break;
                    case 3:
                        System.out.print("Nhập số điện thoại cần cập nhập: ");
                        manager.updateContact(scanner.nextLine());
                        break;
                    case 4:
                        System.out.print("Nhập số điện thoại cần xoá: ");
                        manager.deleteContact(scanner.nextLine());
                        break;
                    case 5:
                        System.out.println("Nhập từ khoá tên: ");
                        manager.searchByName(scanner.nextLine());
                        break;
                    case 0:
                        System.out.println("Thoát chương trình!");
                        break;
                    default:
                        System.out.println("Chọn sai, vui lòng chọn lại.");
                }
            }catch (NumberFormatException e){
                System.out.println("Nhập sai định dạng! vui lòng chỉ nhập số.");
            }
        }while(choice != 0);
    }
}