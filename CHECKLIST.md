# CSC 210 Data Structures
## Assignment 4 Checklist

Listed below are various aspects of the assignment.  When you turn in
your work, please indicate the status of each item

- YES: indicates that the item is fully complete
- NO: indicates that the item is not attempted
- PART: indicates that the item is attempted but not fully complete

Note: this checklist covers only the coding part of the assignment (80%).
You should also make sure that your logic and ideas are clearly expressed to fulfill the prototyping requirement (20%).


## Grade-ability Check
Please confirm the following minimum criteria are met:

__Y___ Program compiles without errors 

___Y__ All required files included with submission (including basic readme info and completed checklist file) 

___Y__ README.md contains answers to any questions and your reflection on the assignment 

**Assignments that do not meet the above criteria cannot be graded**


## Coding Points:

___Y__ 1 pts: Code implements QueueADT<T> and StackADT<T> exactly

### Queue Implementation

__Y___ 1 pts: enqueue(x) increases size by 1

__Y___ 1 pts: dequeue() returns elements in first-in-first-out order

___Y__ 1 pts: peek() returns next element without removing it

___Y__ 1 pts: isEmpty() and size() return correct values

___Y__ 1 pts: dequeue() on empty throws required IllegalArgumentException

___Y__ 2 pts: Uses appropriate backing operations (no unnecessary O(n) behavior)

### Stack Implementation

___Y__ 1 pts: push(x) increases size by 1

___Y__ 1 pts: pop() returns elements in last-in-first-out order

__Y___ 1 pts: peek() returns next element without removing it

___Y__ 1 pts: isEmpty() and size() return correct values

__Y___ 1 pts: pop() on empty throws IllegalArgumentException

___Y__ 2 pts: Uses appropriate backing operations (no unnecessary O(n) behavior)

### PostFix

__Y___ 1 pts: Pushes numeric tokens onto the stack

___Y__ 2 pts: Processes operators by popping & combining numbers

___Y__ 2 pts: Produces correct answer to any valid postfix expression

___Y__ 1 pts: Throws an exception with an informative error message in case of malformed expressions


## Code Hygiene (4 pts):

___Y_ 1 pt: No copy/paste near-duplicate code blocks for the same behavior (reusing your code is better for everyone!)

__Y___ 1 pt: Common logic is factored into helpers 

__Y___ 1 pt: Methods are short enough to read (no 100-line monster methods unless justified)

___Y__ 1 pt: Names communicate intent (especially for helper methods)

### Kudos:
_____ 0 pt: Evaluation of InFix expressions is attempted with the Shunting Yard Algorithm (code compiles and shows meaningful progress)

## General Items (6 pts):

__Y___ 1 pt: Student-written code compiles without warnings that indicate correctness problems

___Y__ 2 pts: Student-provided code runs and executes without unexpected crashing

_Y____ 2 pt: Javadoc builds without errors/warnings

__Y___ 1 pt: Indentation and other style norms are followed
