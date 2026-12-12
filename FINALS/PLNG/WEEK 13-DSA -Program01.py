class Node:
    def __init__(self, key):
        self.val = key
        self.left = None
        self.right = None

def inorder(root, res):
    if root:
        inorder(root.left, res)
        res.append(str(root.val))
        inorder(root.right, res)

def preorder(root, res):
    if root:
        res.append(str(root.val))
        preorder(root.left, res)
        preorder(root.right, res)

def postorder(root, res):
    if root:
        postorder(root.left, res)
        postorder(root.right, res)
        res.append(str(root.val))

root = Node(10)
root.left = Node(5)
root.right = Node(15)
root.left.left = Node(2)
root.left.right = Node(7)
root.right.left = Node(12)
root.right.right = Node(20)

print("Binary Tree Structure:")
print("      10")
print("     /  \\")
print("    5    15")
print("   / \\   / \\")
print("  2   7 12  20")
print()

while True:
    print("Choose traversal method:")
    print("1. In-order")
    print("2. Pre-order")
    print("3. Post-order")
    print("4. All")
    print("5. Exit")
    choice = input("Enter choice (1-5): ").strip()
    
    if choice == "1":
        res = []
        inorder(root, res)
        print("In-order: " + ", ".join(res))
    elif choice == "2":
        res = []
        preorder(root, res)
        print("Pre-order: " + ", ".join(res))
    elif choice == "3":
        res = []
        postorder(root, res)
        print("Post-order: " + ", ".join(res))
    elif choice == "4":
        in_res, pre_res, post_res = [], [], []
        inorder(root, in_res)
        preorder(root, pre_res)
        postorder(root, post_res)
        print("In-order: " + ", ".join(in_res))
        print("Pre-order: " + ", ".join(pre_res))
        print("Post-order: " + ", ".join(post_res))
    elif choice == "5":
        break
    else:
        print("invalid")
