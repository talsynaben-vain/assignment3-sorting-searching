public class Experiment {

    Sorter sorter = new Sorter();
    Searcher searcher = new Searcher();

    public long measureSortTime(int[] arr, String type) {
        int[] copy = arr.clone();

        long start = System.nanoTime();

        if (type.equals("basic")) {
            sorter.basicSort(copy);
        } else {
            sorter.advancedSort(copy);
        }

        long end = System.nanoTime();

        return end - start;
    }

    public long measureSearchTime(int[] arr, int target) {
        long start = System.nanoTime();
        searcher.search(arr, target);
        long end = System.nanoTime();

        return end - start;
    }

    public void runAllExperiments() {

        int[] sizes = {10, 100, 1000};

        for (int size : sizes) {

            System.out.println("Array size: " + size);

            int[] randomArray = sorter.generateRandomArray(size);

            int[] sortedArray = randomArray.clone();
            sorter.advancedSort(sortedArray);

            long bubbleTime = measureSortTime(randomArray, "basic");
            long quickTime = measureSortTime(randomArray, "advanced");

            int target = sortedArray[size / 2];
            long searchTime = measureSearchTime(sortedArray, target);

            System.out.println("Bubble Sort time: " + bubbleTime);
            System.out.println("Quick Sort time: " + quickTime);
            System.out.println("Binary Search time: " + searchTime);

            System.out.println("------------------------");
        }
    }
}
