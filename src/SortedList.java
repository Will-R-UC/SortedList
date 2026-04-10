import java.util.ArrayList;

public class SortedList {
    private final ArrayList<String> list = new ArrayList<>();


    public void add(String item) {
        int index = binarySearchInsertionIndex(item);
        list.add(index, item);
    }

    /**
     * @param item the item to be searched for
     * @return the index of the item or the index at which the item would be inserted
     */
    public int search(String item) {
        return binarySearchInsertionIndex(item);
    }

    public void clear() {
        list.clear();
    }

    public String get(int index) {
        return list.get(index);
    }

    public String toLines() {
        StringBuilder sb = new StringBuilder();

        for (String item : list) {
            sb.append(item);
            sb.append("\n");
        }

        return sb.toString();
    }

    /**
     * @param item the item that to be inserted
     * @return the index to insert the item at
     */
    private int binarySearchInsertionIndex(String item) {
        int low = 0;
        int high = list.size() - 1;

        while(low <= high) {
            int mid = low + (high - low) / 2;
            int comp = item.compareTo(list.get(mid));

            if (comp == 0) {
                return mid;
            } else if (comp < 0) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }
}
