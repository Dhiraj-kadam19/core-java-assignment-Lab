package frienduii;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import friend.model.Friend;
import friend.servise.FriendServiceimpl;
import friend.servise.FriendServise;

public class Friendmap {

	public static void main(String[] args) {
//		1. Display All Friend
//		2. Search by id
//		3. Search by name
//		4. Display all friend with a particular hobby
//		5. Exit

		Scanner sc=new Scanner (System.in);
		
		FriendServise vservise=new FriendServiceimpl();
		int choice=0;
		do {
			System.out.println("1.Displa all friends\n2.Search by id\n3.Search by name\n");
			System.out.println("4.display all friends with a prticular hobby\n5.Exit\nENTER YOUUR  CHOICE");
		choice=sc.nextInt();
		
		switch(choice) {
		
		case 1->{
//			System.out.println("display all friends");
			List <Friend> vlist= vservise.displayall();
           vlist.forEach(System.out::println);
		}
		case 2->{
			System.out.println("sort by id");
			System.out.println("enter id");
			int id=sc.nextInt();
			boolean status=vservise.getid(id);
			if(status) {
				System.out.println("found sussesfully");
			}else {
				System.out.println("not found");
			}
		}
		case 3->{}
		case 4->{}
		case 5->{
			sc.close();
			System.out.println("<<<THANKS FOR VISITING>>.............");
			
			
		}
			default->{
				
				System.out.println("wrong choice pls inter valid number");
			}
		}
			
			
			
		}while(choice!=5);
		
		
		
	}

}
