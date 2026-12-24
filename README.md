# Text Search Index Using a Binary Search Tree

A small search engine written in Java. It reads several text files, breaks them into words, and builds an **inverted index**: for every word it records how many times the word appears and **in which file and on which line**. You can then search for a word, remove a word, or list the whole vocabulary in alphabetical order.

I built the index from scratch, without the Java Collections Framework, using a **binary search tree** whose nodes each hold a **singly linked list** of locations. It was a project for my CS210 data structures course while studying Information Systems / Cybersecurity at Prince Sultan University.

## How it works

The top of the tree built from the example below (the first word read, "security", becomes the root):

```
                           ┌────────────┐
                           │ "security" │ freq 2 ──► notes.txt:1 ──► report.txt:2
                           └─────┬──────┘
                       ┌─────────┴─────────┐
                 ┌─────▼────┐         ┌────▼─────┐
                 │   "is"   │         │ "strong" │ freq 2 ──► notes.txt:2 ──► report.txt:1
                 └─────┬────┘         └──────────┘
             ┌─────────┴─────────┐
       ┌─────▼────┐        ┌─────▼─────┐
       │   "a"    │        │ "process" │ freq 2 ──► notes.txt:1 ──► notes.txt:3
       └──────────┘        └───────────┘
```

Each tree node is a word. Its arrow points to a linked list of every place the word appears.

1. **Tokenizing.** Each line is cleaned (punctuation removed, lower-cased) and split on whitespace.
2. **Insert.** Each word is placed in the BST by alphabetical order. A new word creates a node. A word already in the tree has its frequency increased and the new `(file, line)` added to its linked list.
3. **Search.** Walks the tree left or right by comparing strings, then prints the frequency and every location.
4. **Delete.** Standard BST removal covering all three cases: leaf, one child, and two children (replaced by the in-order successor).
5. **Traverse.** In-order traversal prints every word in sorted order.

## Data structures

| Class | Role |
|---|---|
| `Index` | The BST: `insert`, `search`, `remove`, `traverse`, each with a recursive helper |
| `BSTNode` | One word: the token, its frequency, its list of locations, and left/right children |
| `SList` | Singly linked list of where the word appears |
| `Node` | One location: file name, line number, next pointer |
| `Solution` | Reads commands from standard input and calls the index |

## Commands

The program reads commands from standard input:

| Command | Format | Output |
|---|---|---|
| `1` Load files | `1`, then the number of files `S`, then for each file: `filename N` followed by `N` lines of text | nothing |
| `2` Search | `2 word` | the frequency, then one `filename line` per occurrence (or `0` if not found) |
| `3` Delete | `3 word` | nothing (the word is removed from the index) |
| `4` List all | `4` | every word in alphabetical order |
| anything else | | `-1` |

## Example

Input ([`examples/sample-input.txt`](examples/sample-input.txt)):

```
1
2
notes.txt 3
Security is a process, not a product.
A strong password protects the account.
The process must be reviewed often.
report.txt 2
Every account needs a strong password!
Review the security report.
2 security
2 password
2 firewall
4
3 the
2 the
4
```

Output ([`examples/expected-output.txt`](examples/expected-output.txt)):

```
2
notes.txt 1
report.txt 2
2
notes.txt 2
report.txt 1
0
a account be every is must needs not often password process product protects report review reviewed security strong the
0
a account be every is must needs not often password process product protects report review reviewed security strong
```

"security" appears twice (notes.txt line 1, report.txt line 2). "firewall" isn't in either file. After deleting "the", searching for it returns `0` and it is gone from the list.

## Run it

**Requirements:** JDK 8 or newer.

```bash
javac -d out src/Solution.java
java -cp out Solution < examples/sample-input.txt
```

To use NetBeans instead, open this folder with **File → Open Project** and run it, then type the commands into the output window.

## Complexity

With `n` distinct words and tree height `h`:

| Operation | Average (random order) | Worst case (words arrive sorted) |
|---|---|---|
| Insert / search / delete | O(log n) | O(n) |
| List all (in-order traversal) | O(n) | O(n) |
| Add a location to a word | O(k) for k existing locations | O(k) |

## What I would improve

- **Keep the tree balanced.** A plain BST becomes a linked list if words arrive in sorted order. An **AVL** or **red-black tree** would guarantee O(log n).
- **Add a tail pointer to `SList`.** Then adding a location takes O(1) instead of walking the whole list.
- **Handle bad input more gently.** Right now the program prints `-1` and stops on malformed input instead of skipping that command.
- **Unicode support.** The cleaning step keeps only `a–z` and `0–9`, so Arabic or accented text would be dropped.

---

*Course project for CS210 at Prince Sultan University.*
