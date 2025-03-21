## Question 10: Runtime for ArrayList vs Linked List
![image](https://github.com/user-attachments/assets/8c5abd29-f744-4311-91d6-bd27c0e1d23c)

## Question 11: Results
  The time complexity for the program using the linked list was, on average, less than the time complexity of the arraylist version of 
  the program. Although the 100-4000 range for the size of N resulted in a similar runtime, the two start to deviate past this point. 
  Until approximately 10000, it appears as though the linked list is more time inefficient, however it becomes obvious that the linked 
  list is the faster of the two. By the largest size of N, 16600, the linked list program ran nearly 50% faster than the arraylist
  version. This is reflected by the Big O of the linked list version: O(n). Instead of iterating through arraylists through nested
  for loops, while loops are used to access the nodes within the linked list. Additionally, swapping elements in an arraylist is more
  costly in the memory compared to swapping nodes in a linked list, and this despairity greatly contributes to the length of the Sort() method. 
