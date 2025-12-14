#include <stdio.h>
#include <stdlib.h>

typedef struct node {
    int value;
    struct node * next;
} node;

int main() {
    // Creates the first node (the head)
    node * head = malloc(sizeof(node));
    head->value = 10;

    // Adds two more nodes after it
    node * first = malloc(sizeof(node));
    first->value = 20;

    node * second = malloc(sizeof(node));
    second->value = 30;

    // Link
    head->next = first;
    first->next = second;
    second->next = NULL;

    // Traversal
    node * nav = NULL;

    // Prints all three values
    for(nav = head; nav != NULL; nav = nav->next) {
        printf("%d", nav->value);
    }

    // General pseudocode
    // 0.) Create head (first node)
    // 1.) Create nodes
    // 2.) Link nodes
    // 3.) Create node for traversal
    // 4.) Access values
}