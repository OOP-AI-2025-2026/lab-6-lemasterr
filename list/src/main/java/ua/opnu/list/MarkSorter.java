package ua.opnu.list;

import java.util.Comparator;

public class MarkSorter implements Comparator {
    private final boolean order;
    public MarkSorter(boolean order) { this.order = order; }
    @Override
    public int compare(Object o1, Object o2) {
        if (o1 instanceof Student && o2 instanceof Student) {
            Student a = (Student) o1;
            Student b = (Student) o2;
            if (a.getAvgMark() == b.getAvgMark()) return 0;
            int base = a.getAvgMark() < b.getAvgMark() ? -1 : 1;
            return order ? base : -base;
        }
        return 0;
    }
}
