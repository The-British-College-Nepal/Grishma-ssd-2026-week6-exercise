
package collections;

import java.util.Stack;

public class NumberSorter {

    public void sort(int[] numbers, boolean ascending) {

        Stack<Integer> srcStack = new Stack<>();
        Stack<Integer> destStack = new Stack<>();

        for (int number : numbers) {
            srcStack.push(number);
        }

        while (!srcStack.isEmpty()) {

            int next = srcStack.pop();

            while (!destStack.isEmpty() &&
                    ((ascending && destStack.peek() > next) ||
                            (!ascending && destStack.peek() < next))) {

                srcStack.push(destStack.pop());
            }

            destStack.push(next);
        }

        System.out.print("Sorted: ");

        for (int number : destStack) {
            System.out.print(number + " ");
        }

        System.out.println();
    }
}
