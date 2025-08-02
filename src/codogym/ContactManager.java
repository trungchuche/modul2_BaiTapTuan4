package codogym;

import com.sun.org.apache.xpath.internal.compiler.Keywords;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class ContactManager {
    private ArrayList <Contact> contacts;

    public ContactManager() {
        contacts = new ArrayList<>();
    }

    public ContactManager(ArrayList<Contact> contacts) {
        this.contacts = contacts;
    }
    public void AddContact(Contact contact) {
        contacts.add(contact);
        System.out.println("Đã thêm liên hệ");
    }
    public void updateContact(String phone){
        if (contacts.isEmpty()){
            System.out.println("Danh bạ rỗng. Không có liên hệ để cập nhập");
        }
        Scanner sc = new Scanner(System.in);
        for(Contact c : contacts){
            if(c.getPhoneNumber().equals(phone)){
                System.out.println("Nhập tên mới: ");
                c.setName(sc.nextLine());
                System.out.println("Nhập email mới: ");
                c.setEmail(sc.nextLine());
                System.out.println("Cập nhập thành công!");
                return;
            }
        }
        System.out.println("Không tìm thấy số điện thoại!");
    }
    public void deleteContact(String phone){
        if (contacts.isEmpty()){
            System.out.println("Danh bạ rỗng. Không có liên hệ để xoá!");
            return;
        }
        for (Contact c : contacts) {
            if (c.getPhoneNumber().equals(phone)) {
                contacts.remove(c);
                System.out.println("Đã xoá liên hệ");
                return;
            }
        }
        System.out.println("không tìm thấy liên hệ!");
    }
    public void searchByName(String keyword){
        if (contacts.isEmpty()){
            System.out.println("Danh bạ rỗng. Không có liên hệ để tìm kiếm");
            return;
        }
        boolean found = false;
        for (Contact c : contacts) {
            if (c.getName().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(c);
                found = true;
            }
        }
        if (!found) {
            System.out.println("không tìm thấy tên!");
        }
    }
    public void displayAll(){
        if (contacts == null || contacts.isEmpty()) {
            System.out.println("Danh bạ rỗng");
            return;
        }
        System.out.println("Danh bạ: ");
        for (Contact c : contacts) {
            System.out.println(c);
        }
    }
}
