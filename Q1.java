import java.util.*;

class Node{

Scanner sc=new Scanner(System.in);

public int data;
public Node next,first,pre;

public Node(){

	first=pre=null;
	next=null;

	}


public void entry(){


	Node temp=new Node();

	System.out.print("Enter Data: ");
	temp.data=sc.nextInt();

	if(first==null){

		first=temp;
		}

	else{

	    Node curr;
	    curr=first;

		while(curr.next!=null){

			curr=curr.next;


			}
		curr.next=temp;

			}

	}



	public void show(){

		Node curr;
		curr=first;

		while(curr!=null){


			System.out.print(curr.data+" ");
			curr=curr.next;

			}

			}

	public void oddShow(){

		Node curr;
				curr=first;

				while(curr!=null){

		            if(curr.data%2!=0){
						System.out.print(curr.data+" ");
						}



					curr=curr.next;

			}

		}


		public void specificShow(){

			System.out.print("Enter Specific Position: ");
			int pos=sc.nextInt();

			Node curr;



			}


	}


	public class Q1{

		public static void main(String[] args){

			Node n=new Node();

			n.entry();
			n.entry();
			n.entry();
				n.entry();
					n.entry();
						n.entry();
							n.entry();
								n.entry();
									n.entry();
										n.entry();


			n.show();
			n.oddShow();

			}


			}