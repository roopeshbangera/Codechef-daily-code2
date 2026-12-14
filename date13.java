int getLength(Node* head) {
    // temp points to the first node
    Node* temp = head;

    int count = 0;

    // move through the linked list node by node
    while (temp != nullptr) {
        count++;             // one node visited
        temp = temp->next;   // go to the next node
    }

    return count; // total nodes in the list
}

// 2nd code

Node* removeKey(Node* head, int key) {
    // Remove nodes from the beginning
    while (head != NULL && head->data == key) {
        head = head->next;
    }

    if (head == NULL) return NULL;

    Node* curr = head;

    // Remove nodes equal to key
    while (curr->next != NULL) {
        if (curr->next->data == key) {
            curr->next = curr->next->next;
        } else {
            curr = curr->next;
        }
    }

    return head;
}
