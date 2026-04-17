package P1;
import java.util.*;
class RegNode{
	String Data1,Data4,Data5;
	int Data2,Data3;
	RegNode Next;
}
class RegOpp{
	RegNode NewNode,CNode,Head;
	void create() {
		NewNode=new RegNode();
		NewNode.Data1="Ramayan";
		NewNode.Data2=111;
		NewNode.Data3=101;
		NewNode.Data4="Mar 11th 2026";
		NewNode.Data5="Mar 21th 2026";
		if(Head==null) {
			Head=NewNode;
		}
		else {
			CNode=Head;
			while(CNode.Next!=null) {
				CNode=CNode.Next;
			}
			CNode.Next=NewNode;
		}
		NewNode.Next=null;
	}
	void Display() {
		CNode=Head;
		while(CNode!=null) {
			System.out.println("Book Name:"+CNode.Data1);
			System.out.println("Book Id:"+CNode.Data2);
			System.out.println("Student id:"+CNode.Data3);
			System.out.println("Book Borrowed:"+CNode.Data4);
			System.out.println("Book Return:"+CNode.Data5);
			CNode=CNode.Next;
		}
	}
	void AddLast(AvailableBooks[] AB) {
	    Scanner sc = new Scanner(System.in);
	    NewNode = new RegNode();

	    System.out.println("Enter Book Id: ");
	    int bookId = sc.nextInt();

	    AvailableBooks book = null;

	    for(int i=0;i<AB.length;i++) {
	        if(AB[i] != null && AB[i].BId == bookId) {

	            if(AB[i].Quantity > 0) {
	                AB[i].Quantity--;   // ✅ decrease
	                book = AB[i];
	            } else {
	                System.out.println("Book Out of Stock!");
	                return;
	            }
	            break;
	        }
	    }

	    if(book == null) {
	        System.out.println("Book not found!");
	        return;
	    }

	    NewNode.Data1 = book.Title;
	    NewNode.Data2 = book.BId;

	    System.out.println("Enter Student Id: ");
	    NewNode.Data3 = sc.nextInt();

	    System.out.println("Enter Borrowing Date: ");
	    NewNode.Data4 = sc.next();

	    System.out.println("Enter Return Date: ");
	    NewNode.Data5 = sc.next();

	    if(Head == null) {
	        Head = NewNode;
	    } else {
	        CNode = Head;
	        while(CNode.Next != null) {
	            CNode = CNode.Next;
	        }
	        CNode.Next = NewNode;
	    }

	    NewNode.Next = null;
	}
	void returnBook(AvailableBooks[] AB) {
	    Scanner sc = new Scanner(System.in);

	    System.out.println("Enter Book ID to return:");
	    int id = sc.nextInt();

	    RegNode temp = Head;

	    while(temp != null) {
	        if(temp.Data2 == id) {

	            for(int i=0;i<AB.length;i++) {
	                if(AB[i] != null && AB[i].BId == id) {
	                    AB[i].Quantity++;  
	                    break;
	                }
	            }

	            System.out.println("Book returned!");
	            return;
	        }
	        temp = temp.Next;
	    }

	    System.out.println("Record not found!");
	}
}


