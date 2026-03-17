import java.util.Scanner;
import java.util.Queue;
import java.util.LinkedList;

class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data=data;
        this.left=null;
        this.right=null;
    }
}
class Tree{
    Node root=null;
    public Node create(int[] arr){
        if(arr.length==0)
            return null;
        Queue<Node> q=new LinkedList<>();
        root = new Node(arr[0]);
        q.add(root);
        int i=1;
        while(i < arr.length){
            Node cur = q.poll();
            if(i < arr.length){
                cur.left = new Node(arr[i]);
                q.add(cur.left);
                i++;
            }
            if(i < arr.length){
                cur.right = new Node(arr[i]);
                q.add(cur.right);
                i++;
            }
        }
        return root;
    }
    public void levelOrder(Node root){
        Queue<Node> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            Node cur=q.poll();
            System.out.print(cur.data + " ");
            if(cur.left!=null)
                q.add(cur.left);
            if(cur.right!=null)
                q.add(cur.right);
        }
    }
}
public class BinarySearch{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        Tree obj=new Tree();
        int y=sc.nextInt();
        int arr[]=new int[y];
        for(int i=0;i<y;i++){
            arr[i]=sc.nextInt();
        }
        Node root = obj.create(arr);
        obj.levelOrder(root);
    }
}