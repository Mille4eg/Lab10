public class SortedList {

    private String[] data;
    private int size;

    public SortedList() {
        data = new String[100];
        size = 0;
    }

    // Insert in sorted order using binary search for position
    public void add(String value) {
        if (size == data.length) {
            return;
        }

        int pos = findInsertPosition(value);

        for (int i = size; i > pos; i--) {
            data[i] = data[i - 1];
        }

        data[pos] = value;
        size++;
    }

    // Binary search - find index OR negative insertion point
    public int binarySearch(String value) {
        int low = 0;
        int high = size - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = value.compareToIgnoreCase(data[mid]);

            if (cmp == 0)
                return mid;
            else if (cmp < 0)
                high = mid - 1;
            else
                low = mid + 1;
        }

        return -(low + 1);
    }

    // Find where to insert
    private int findInsertPosition(String value) {
        int low = 0;
        int high = size - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = value.compareToIgnoreCase(data[mid]);

            if (cmp <= 0)
                high = mid - 1;
            else
                low = mid + 1;
        }

        return low;
    }

    // Display the whole list
    public String display() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < size; i++) {
            sb.append(i).append(": ").append(data[i]).append("\n");
        }
        return sb.toString();
    }
}
