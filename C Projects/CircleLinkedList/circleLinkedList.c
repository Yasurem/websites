#include <stdio.h>
#include <stdlib.h>

// Structure for nodes
typedef struct node {
    int value;
    struct node * next;
} node;

// Main function
int main() {
    int listSize, digit;

    // Prompt user for number of nodes
    printf("Input the number of nodes: ");
    scanf("%d", &listSize);

    // Create the head and tail pointers
    node * head = NULL;
    node * tail = NULL;

    // Create nodes
    for(int i = 0; i < listSize; i++) {
        // Create new node
        node * newNode = malloc(sizeof(node));

        // Set node values
        printf("Input for node %d: ", i + 1);
        scanf("%d", &newNode->value);

        // newNode should always point to null
        newNode->next = NULL;

        // If this is the first iteration, then the first created node is the head
        if(i == 0) {
            head = newNode;
            tail = newNode;
        // Else, if this is not the first iteration, then the created node is new and should be the tail
        } else {
            tail->next = newNode;
            tail = newNode;
        }
    }

    // Connect the tail to the head to form the circle
    tail->next = head;

    // Create navigator for traversal
    node * nav = NULL;

    // Access list and print the circular list (one full cycle)
    printf("\nData entered in the list are:\n");
    int j = 1;
    if (head != NULL) {
        node *nav = head;
        do {
            printf("Data %d = %d\n", j, nav->value);
            nav = nav->next;
            j++;
        } while (nav != head);
    }
}