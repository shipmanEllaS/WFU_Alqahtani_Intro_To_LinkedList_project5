/**********************************************************************************************
 * @file : LinkedList.java
 * @description : Stores Game objects as Nodes within a linked list.
 * @author : Ella Shipman
 * @date : 21 March 2025
 *********************************************************************************************/

import java.util.*;

class Node{
    Game data;
    Node next=null;

    public Node(Game g){
        data=g;
        next = null;
    }

    public Node(Game g, Node n){
        data=g;
        next=n;
    }
}


class LinkedList{
    public Node head;

    /*  --------------------------------------------------------------------------------------
     *   Default Constructor
     */
    public LinkedList() {
        head = null;
    }

    /*  --------------------------------------------------------------------------------------
     *   Copy Constructor
     */
    public LinkedList(Game g) {
        head = new Node(g);
    }

    /*  --------------------------------------------------------------------------------------
     *   append - Adds new node on to the end of the list.
     *   g : the game object within the node
     */
    public void append(Game g) {
        Node curr = head;

        if (head == null) {
            head = new Node(g);
        } else {
            while (curr.next != null) {
                curr = curr.next;
            }
            curr.next = new Node(g);
        }
    }
}