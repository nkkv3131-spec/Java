JAVA COLLECTION EXERCISES: HASHSET, TREESET, PRIORITYQUEUE

Exactly 40 separate Java programs:
- 12 HashSet exercises
- 16 TreeSet exercises
- 12 PriorityQueue exercises

Each .java file is standalone and has its own main() method.

Compile all:
    javac *.java

Run examples:
    java HashSet01AppendEnd
    java TreeSet01CreateAddColors
    java PriorityQueue01CreateAddColors

Notes:
- The question saying "hash list" is interpreted as HashSet because it appears in the HashSet exercise section.
- TreeSet ceiling(x) returns the least element >= x; floor(x) returns the greatest element <= x.
- TreeSet higher(x) returns the least element strictly > x; lower(x) returns the greatest element strictly < x.
- PriorityQueue iteration order is not guaranteed to be sorted. Repeated poll() calls retrieve elements in priority order.
- PriorityQueue12 uses Collections.reverseOrder() to create a maximum-priority queue.
