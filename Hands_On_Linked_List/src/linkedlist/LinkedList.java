package linkedlist;

public class LinkedList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Node root = new Node('A',null);
		Node node2 = new Node('B', null);
		root.next=node2;
		Node node3 = new Node('C',null);
		node2.next = node3;
		traverse(root);
	}
	public static void traverse(Node r) {
		while(r!=null) {
			System.out.println(r.data +" ");
			r=r.next;
		}
	}

}
