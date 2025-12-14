#include <stdio.h>
#include <stdlib.h>
#include <math.h>

typedef struct node {
    int value;
    struct node * next;
} node;

void createLinkedList(int userInput, node ** head, node ** tail);
void addLinkedValues(node * addend1, node * addend2, node ** sum);
void printLinkedList(node * linkedList);
void printListAsInt(node * linkedList);
void freeList(node ** linkedList);

int main() {
    // Variables
    int userInput1, userInput2;

// Create two linked lists
    // Create two head nodes
    node * head1 = NULL; 
    node * head2 = NULL; 
    node * sumHead = NULL;   

    // Create two tails
    node * tail1 = NULL;
    node * tail2 = NULL;    

    // Prompt user for the first value
    printf("Enter values to add\n");
    printf("Value 1: ");
    scanf("%d", &userInput1);

    // Linked List for first value
    createLinkedList(userInput1, &head1, &tail1);

    // Prompt user for the second value
    printf("Value 2: ");
    scanf("%d", &userInput2);

    // Linked List for second value
    createLinkedList(userInput2, &head2, &tail2);
    
    // Add the digits of the two integers
    addLinkedValues(head1, head2, &sumHead);

    // Print the two linked lists
    printLinkedList(head1);
    printLinkedList(head2);

    // Print digits of the sum
    printf("---------------------------------\n");
    printLinkedList(sumHead);

    // Print sum as a whole number
    printListAsInt(sumHead);

    // Free memory
    freeList(&head1);
    freeList(&head2);
    freeList(&sumHead);

    return 0;
}

void createLinkedList(int userInput, node ** head, node ** tail) {
    // Store digits to nodes
    while(userInput != 0) {
        // Create New node
        node * newNode = malloc(sizeof(node));

        // Set values for instance variables
        newNode->value = userInput % 10;
        newNode->next = NULL;

        // If head is empty, newNode is the first node
        if (*head == NULL) {
            *head = newNode;
            *tail = newNode;

        // Else, if tail is empty, newNode is a tail
        } else {
            (*tail)->next = newNode; // Link nodes
            *tail = newNode;       // New tail node
        }
        // Reduce digit size
        userInput /= 10;
    }
}

void addLinkedValues(node * addend1, node * addend2, node ** sum) {
    // Head placeholder
    node * tempHead = NULL;

    // Carry variable
    int carry = 0;

    // Do this while a digit still exists
    while(addend1 != NULL || addend2 != NULL || carry != 0) {
        // Create newNode
        node * newNode = malloc(sizeof(node));
        int sumValue = 0;         // Initialize sum variable

        // Carry is added to the sum
        sumValue += carry;

        // Add addend1's and addend2's digits to the sum variable
        // if both exists
        if(addend1 != NULL) {
            sumValue += addend1->value;
            addend1 = addend1->next;
        } 

        if(addend2 != NULL) {
            sumValue += addend2->value;
            addend2 = addend2->next;
        }

        // Update carry value
        carry = sumValue / 10;

        // Update newNode value
        newNode->value = sumValue % 10;

        // Set default pointer to NULL
        newNode->next = NULL;

        // Insert this to head placeholder (tempHead)
        if(*sum == NULL) {
            *sum = newNode;
            tempHead = newNode;
        } else {
            tempHead->next = newNode;
            tempHead = newNode;
        }
    }

    // If carry remains, add to the nodes
    if (carry != 0) {
        node * carryNode = malloc(sizeof(node));
        carryNode->value = carry;
        carryNode->next = NULL;
        tempHead->next = carryNode;
    }
}

void printLinkedList(node * linkedList) {
    // Create a node for traversal
    node * nav = linkedList;

    // Print value of the node until node reaches a null pointer
    while(nav != NULL) {
        // Print value that the current node contains
        printf("%d", nav->value);

        // Formatting purposes
        if(nav->next != NULL) {
            printf(" -> ");
        }

        // Go to the next node
        nav = nav->next;
    }
    printf("\n");
}

void printListAsInt(node * linkedList) {
    // Convert List to Integer by doing standard form
    // Standard form ex: 
    // 1234 = 1 * 10^3 + 2 * 10^2 + 3 * 10^1 + 4 * 10^0

    // Initialize sum variable, i = iteration
    int i = 0, sumValue = 0;

    // For every iteration, the digit is multiplied 10 to the power of i (number of iterations)
    for(node * nav = linkedList; nav != NULL; nav = nav->next, i++) {
        sumValue = sumValue + nav->value * pow(10, i);
    }
    // Print the integer value of the converted linkedList
    printf("---------------------------------\n");
    printf("Sum: %d", sumValue);
}

void freeList(node ** linkedList) {
    // Free the memory allocated for each node
    for(node * nodes = *linkedList; nodes != NULL; nodes = nodes->next) {
        free(nodes);
    }
}