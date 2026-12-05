package lab7;

import java.util.Stack;

/**
 * Sorts an integer array using two {@link Stack} instances.
 */
public class NumberSorter {

    /**
     * Sorts the given array in ascending order using two stacks.
     *
     * @param numbers the array of integers to sort in place
     */
    public void sort(int[] numbers) {
        sort(numbers, true);
    }

    /**
     * Sorts the given array in ascending or descending order using two stacks.
     *
     * @param numbers   the array of integers to sort in place
     * @param ascending {@code true} to sort in ascending order, {@code false} for descending order
     */
    public void sort(int[] numbers, boolean ascending) {
        if (numbers == null || numbers.length <= 1) {
            return;
        }

        // Source stack from which elements are popped
        Stack<Integer> srcStack = new Stack<Integer>();
        // Destination stack holding partially sorted elements
        Stack<Integer> destStack = new Stack<Integer>();

        // Push all elements from the array onto the source stack
        for (int number : numbers) {
            srcStack.push(number);
        }

        while (!srcStack.isEmpty()) {
            int temp = srcStack.pop();

            // Move misplaced elements from destStack back to srcStack
            while (!destStack.isEmpty() && shouldMoveBack(destStack.peek(), temp, ascending)) {
                srcStack.push(destStack.pop());
            }

            // Place current element into its sorted position on destStack
            destStack.push(temp);
        }

        // Transfer from destStack to srcStack so popping srcStack yields sorted order
        while (!destStack.isEmpty()) {
            srcStack.push(destStack.pop());
        }

        // Write sorted elements back into the original array
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = srcStack.pop();
        }
    }

    /**
     * Determines whether the top element of {@code destStack} should return to
     * {@code srcStack} before inserting {@code current}.
     *
     * @param top       current top element of {@code destStack}
     * @param current   element being placed
     * @param ascending {@code true} for ascending order, {@code false} for descending order
     * @return {@code true} if {@code top} must be moved back to {@code srcStack}
     */
    private boolean shouldMoveBack(int top, int current, boolean ascending) {
        if (ascending) {
            return top > current;
        }
        return top < current;
    }
}