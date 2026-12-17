// Function to detect the start index of the cycle in a linked list
int detectCycle(Node* head) {
    if (!head) return -1;

    Node* slow = head;
    Node* fast = head;

    // Step 1: Detect cycle
    while (fast && fast->next) {
        slow = slow->next;
        fast = fast->next->next;
        if (slow == fast)
            break;
    }

    if (!fast || !fast->next)
        return -1; // No cycle

    // Step 2: Find start of the cycle
    slow = head;
    int index = 0;
    while (slow != fast) {
        slow = slow->next;
        fast = fast->next;
        index++;
    }

    return index;
}
// 2nd prgrm
Node* deleteAllOccurrences(Node* head, int X) {
    Node* curr = head;

    while (curr != NULL) {
        if (curr->data == X) {

            if (curr == head) {
                head = curr->next;
                if (head != NULL) head->prev = NULL;

            } else {
                curr->prev->next = curr->next;
                if (curr->next != NULL)
                    curr->next->prev = curr->prev;
            }
        }
        curr = curr->next;
    }
    return head;
}


