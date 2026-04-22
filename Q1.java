import java.util.*;

class Node{

Scanner sc=new Scanner(System.in);

public int data,size;

public Node next,first,pre;

public Node(){

	first=pre=null;

	next=null;

	size=0;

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

			++size;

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

			boolean found=false;

			Node curr;

curr=first;

			while(curr!=null){

				if(curr.data==pos){

					found=true;

					}

					if(found){

						System.out.print(curr.data+" ");

						}

				curr=curr.next;

				}

				if(!found){

						System.out.print("Element Not Found!");

					}

			}

			public void reverse(){

				Node curr;

				curr=first;

				int[] arr=new int[size];

				if(first==null){

					System.out.println("Empty Linked List");

					return;

					}

					for(int i=0;curr!=null;i++){

						arr[i]=curr.data;

						curr=curr.next;

						}

			curr=first;

				    for(int i=size-1;i>=0;i--){

                      curr.data=arr[i];

						curr=curr.next;

						}

							curr=first;

		System.out.println( "Reversed Linked List! ");

						while(curr!=null){

									System.out.print(curr.data+" ");

									curr=curr.next;

			}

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

			n.show();

			n.oddShow();

n.reverse();

		//	n.specificShow();

			}

			}
