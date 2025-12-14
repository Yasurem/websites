#include <stdio.h>
#include <stdlib.h>

// Node structure definition
typedef struct Node {
    int key;
    struct Node * left;
    struct Node * right;
    int height;
} Node;

// Function Declarations
int height(Node * n);
int max(int a, int b);
Node * newNode(int key);
Node * rightRotate(Node * y);
Node * leftRotate(Node * x);
int getBalance(Node * n);
Node * insert(Node * node, int key);
Node * minValueNode(Node * node);
Node * deleteNode(Node * root, int key);
Node * search(Node * root, int key);
void inOrderTraversal(Node * root);
void preOrderTraversal(Node * root);
void postOrderTraversal(Node * root);

// Main function
int main() {
    system("clear");
    Node * root = NULL;

    printf("| Hi! What can I do for you?\n");
    int userInput;
    while (1) {
        // User menu
        printf("|-----------------------------\n");
        printf("| 1 - Insert values\n");
        printf("| 2 - Delete values\n");
        printf("| 3 - Search a value\n");
        printf("| 4 - Traverse Tree\n");
        printf("| 0 - Exit\n");
        printf("|-----------------------------\n");
        printf("| Answer: ");
        scanf("%d", &userInput);
        printf("|-----------------------------\n");

        if(userInput == 0) {
            break;
        }

        int userValue;
        switch (userInput)
        {
            case 1:
                while (1) {
                    printf("| Insert a value: ");
                    scanf("%d", &userValue);

                    root = insert(root, userValue);
                    printf("| %d inserted!\n", userValue);

                    // Ask user if they want to continue
                    char choice;
                    printf("| Insert again? (y/n): ");
                    scanf(" %c", &choice); // space before %c prevents reading leftover newline

                    if (choice == 'n' || choice == 'N') {
                        break;
                    }

                    printf("|-----------------------------\n");
                }
                break;
            
            case 2:
                // Prompt user
                printf("| Delete a value: ");
                scanf("%d", &userValue);

                // Insert value to node
                root = deleteNode(root, userValue);

                break; 

            case 3:
                // Prompt user
                printf("| Search a value: ");
                scanf("%d", &userValue);

                // Insert value to node
                if (search(root, userValue) == NULL) {
                    printf("| ERROR: Value not found!\n");
                } else {
                    printf("| Value found!\n");
                }
                break;

            case 4: {
                int travChoice;

                while (1) {
                    printf("| Choose traversal method:\n");
                    printf("| 1 - Post-order\n");
                    printf("| 2 - In-order\n");
                    printf("| 3 - Pre-order\n");
                    printf("| 0 - Back to main menu\n");
                    printf("| Choose: ");
                    scanf("%d", &travChoice);
                    if (travChoice == 0) {
                        break;
                    }
                    switch (travChoice) {
                        case 1:
                            printf("| Post-order traversal: ");
                            postOrderTraversal(root);
                            printf("\n");                                break;

                        case 2:
                            printf("| In-order traversal of AVL tree: ");
                            inOrderTraversal(root);
                            printf("\n");
                            break;

                        case 3:
                            printf("| Pre-order traversal: ");
                            preOrderTraversal(root);
                            printf("\n");
                            break;

                        default:
                            printf("| Invalid traversal option\n");
                            break;
                    }

                    printf("|-----------------------------\n");
                }

                break;
            }
    
            default:
                printf("Invalid!\n");
                break;
        }
    }

    // Exit message
    printf("\n");
    printf("Program finished succesfully.");
    return 0;
}

// |------------------FUNCTION IMPLEMENTATIONS/DEFINITIONS------------------|

// Function for getting height of a node
int height(Node * n) {
    if (n == NULL) {
        return 0;
    } 
    return n->height;
}

// Get max of two integers
int max(int a, int b) {
    return (a > b) ? a : b;
}

// Allocate new node
Node * newNode(int key) {
    Node * node = malloc(sizeof(Node));
    node->key = key;
    node->left = NULL;
    node->right = NULL;
    node->height = 1; // new node is begins as a leaf
    return node;
}

// ROTATIONS

// Right rotate (LL Case)
Node * rightRotate(Node * y) {
    // Initialize nodes
    Node * x = y->left;
    Node * T2 = x->right;

    // Perform rotation
    x->right = y;
    y->left = T2;

    // Update heights
    y->height = max(height(y->left), height(y->right)) + 1;
    x->height = max(height(x->left), height(x->right)) + 1;

    return x; // new root
}

// Left rotate (RR Case)
Node * leftRotate(Node * x) {
    Node * y = x->right;
    Node * T2 = y->left;

    // Perform rotation
    y->left = x;
    x->right = T2;

    // Update heights
    x->height = max(height(x->left), height(x->right)) + 1;
    y->height = max(height(y->left), height(y->right)) + 1;

    return y; // new root
}

// Get balance factor
int getBalance(Node * n) {
    if (n == NULL)
        return 0;
    return height(n->left) - height(n->right);
}


// Insert Operation
Node * insert(Node * node, int key) {
    // Normal BST insertion
    if (node == NULL)
        return newNode(key);

    if (key < node->key)
        node->left = insert(node->left, key);
    else if (key > node->key)
        node->right = insert(node->right, key);
    else
        return node; // no duplicates allowed

    // Update height
    node->height = 1 + max(height(node->left), height(node->right));

    // Check balance factor
    int balance = getBalance(node);

    // 4 AVL ROTATION CASES
    // Case 1: Left Left
    if (balance > 1 && key < node->left->key)
        return rightRotate(node);

    // Case 2: Right Right
    if (balance < -1 && key > node->right->key)
        return leftRotate(node);

    // Case 3: Left Right
    if (balance > 1 && key > node->left->key) {
        node->left = leftRotate(node->left);
        return rightRotate(node);
    }

    // Case 4: Right Left
    if (balance < -1 && key < node->right->key) {
        node->right = rightRotate(node->right);
        return leftRotate(node);
    }

    return node; // Unchanged
}

// AVL min value (USED IN DELETE)
Node * minValueNode(Node * node) {
    Node * current = node;
    while (current->left != NULL)
        current = current->left;
    return current;
}

// AVL Delete Operation
Node * deleteNode(Node * root, int key) {
    if (root == NULL)
        return root;

    // Normal BST deletion
    if (key < root->key)
        root->left = deleteNode(root->left, key);
    else if (key > root->key)
        root->right = deleteNode(root->right, key);
    else {
        // Node with one child or none
        if ((root->left == NULL) || (root->right == NULL)) {
            Node * temp = root->left ? root->left : root->right;

            if (temp == NULL) { // no child
                temp = root;
                root = NULL;
            } else { // one child
                * root = * temp;
            }
            free(temp);
        } else {
            // Two children: get inOrderTraversal successor
            Node * temp = minValueNode(root->right);

            root->key = temp->key;
            root->right = deleteNode(root->right, temp->key);
        }
    }

    if (root == NULL)
        return root;

    // Update height
    root->height = max(height(root->left), height(root->right)) + 1;

    // Check balance
    int balance = getBalance(root);

    // Balancing cases
    // Left Left
    if (balance > 1 && getBalance(root->left) >= 0)
        return rightRotate(root);

    // Left Right
    if (balance > 1 && getBalance(root->left) < 0) {
        root->left = leftRotate(root->left);
        return rightRotate(root);
    }

    // Right Right
    if (balance < -1 && getBalance(root->right) <= 0)
        return leftRotate(root);

    // Right Left
    if (balance < -1 && getBalance(root->right) > 0) {
        root->right = rightRotate(root->right);
        return leftRotate(root);
    }

    return root;
}

// Search Operation
Node * search(Node * root, int key) {
    if (root == NULL || root->key == key)
        return root;

    if (key < root->key)
        return search(root->left, key);

    return search(root->right, key);
}

// In-order Traversal
void inOrderTraversal(Node * root) {
    if (root != NULL) {
        inOrderTraversal(root->left);
        printf("%d ", root->key);
        inOrderTraversal(root->right);
    }
}

// Preorder Traversa
void preOrderTraversal(Node * root) {
    if (root != NULL) {
        printf("%d ", root->key);
        preOrderTraversal(root->left);
        preOrderTraversal(root->right);
    }
}

// Postorder Traversal
void postOrderTraversal(Node * root) {
    if (root != NULL) {
        postOrderTraversal(root->left);
        postOrderTraversal(root->right);
        printf("%d ", root->key);
    }
}
