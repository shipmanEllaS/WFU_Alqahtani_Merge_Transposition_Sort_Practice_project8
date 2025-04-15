## Graphs of mergeSort and transpositionSort
![image](https://github.com/user-attachments/assets/88c342ac-5944-4e2e-b2ce-3eae2d610a98)
![image](https://github.com/user-attachments/assets/bd9e0cca-521e-451a-82e1-ddd720bf2a4d)

## mergeSort vs transpositionSort
![image](https://github.com/user-attachments/assets/47369412-db80-4714-868c-8b6e0a69e16f)

By looking at the graphs above, mergeSort appears to have a linear time complexity, but this is not the case. 
In reality, mergeSort has a complexity of O(n log(n)) in all cases. 
Whether an ArrayList is sorted or not is not taken into consideration during the mergeSort process--its worst, average, and best cases are all O(n log(n)). 
This is in contrast to the transportationSort method, where the best case is simply O(n) because the method checks whether the list is sorted during each iteration of the while loop. 
The transportationSort method is true to its graph's appearance: the worst-case scenario for this method is O(n<sup>2</sup>).
So, unless the ArrayList is sorted already, mergeSort will have a more efficient time complexity than transpositionSort. 
