Assignment 3: Sorting and Searching Algorithm Analysis
Project Overview
This project is about comparing sorting and searching algorithms.I implemented one basic sorting algorithm (Bubble Sort), one advanced sorting algorithm (Quick Sort), and one searching algorithm (Binary Search).The goal of this project is to understand how algorithms work and compare their performance using execution time.

Algorithms Description
Bubble Sort
Bubble Sort compares adjacent elements and swaps them if they are in the wrong order.It repeats this process until the array is sorted.
Time Complexity: O(n²)

Quick Sort
Quick Sort uses a divide and conquer approach.It selects a pivot element and splits the array into smaller parts, then sorts them recursively.
Time Complexity: O(n log n)

Binary Search
Binary Search works only on sorted arrays.It checks the middle element and divides the search space into halves.
Time Complexity: O(log n)
Experimental Results
Example output:
Array size: 10
Bubble Sort time: 4400
Quick Sort time: 1800
Binary Search time: 1700

Array size: 100
Bubble Sort time: 164700
Quick Sort time: 30200
Binary Search time: 800

Array size: 1000
Bubble Sort time: 3552500
Quick Sort time: 61000
Binary Search time: 1700
Analysis
Quick Sort is faster than Bubble Sort, especially for large arrays.This is because Quick Sort uses divide and conquer, while Bubble Sort checks all elements many times.As the array size increases, the execution time also increases.Bubble Sort becomes much slower on large data.Binary Search is very fast because it reduces the search space by half each time.However, it only works on sorted arrays.The results match the expected Big-O complexity.
Reflection
In this project, I learned how different algorithms work and how their performance changes depending on the input size.I also understood the difference between theoretical complexity and actual execution time.The main challenge was implementing Quick Sort and understanding how recursion works.
## Screenshots

![Result 1](docs/screenshots/result1.jpeg)

![Result 2](docs/screenshots/result2.jpeg)

![Result 3](docs/screenshots/result3.jpeg)

