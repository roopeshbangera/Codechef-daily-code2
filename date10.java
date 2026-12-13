static Node reverseDLL(Node head) {
    if (head == null || head.next == null) {
        return head;
    }

    Node curr = head;
    Node newHead = null;

    while (curr != null) {
        // Save old next before swapping so we can advance curr
        Node nextNode = curr.next;

        // Swap prev and next pointers
        curr.next = curr.prev;
        curr.prev = nextNode;

        // Current node becomes the candidate new head
        newHead = curr;

        // Move to the next node in the original forward direction
        curr = nextNode;
    }

    return newHead;
}

// 2nd question
static int getMiddleElement(Node head) {
    if (head == null) {
        return -1; // Return -1 for empty list
    }
    
    Node slow = head;
    Node fast = head;
    
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }
    
    return slow.val;
}
