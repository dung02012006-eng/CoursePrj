package iuh.fit.httt;

import iuh.fit.httt;

public class CourseList {
    private Course[] items;
    private int size;

    public CourseList(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Length of the array must be greater than 0");
        }
        this.items = new Course[n];
        this.size = 0;
    }

    public int size() { return size; }

    public Course[] getAll() {
        return java.util.Arrays.copyOf(items, size);
    }

    public void add(Course c) {
        if (c == null) return;
        if (findById(c.getId()) != null) {
            throw new IllegalArgumentException("Course id already exists");
        }
        if (size == items.length) {
            // tăng gấp đôi dung lượng mảng, +1 để tránh length = 0
            items = java.util.Arrays.copyOf(items, items.length * 2 + 1);
        }
        items[size++] = c;
    }

    public Course remove(String id) {
        for (int i = 0; i < size; i++) {
            if (items[i].getId().equalsIgnoreCase(id)) {
                Course removed = items[i];
                for (int j = i + 1; j < size; j++) {
                    items[j - 1] = items[j];
                }
                items[--size] = null;
                return removed;
            }
        }
        throw new IllegalArgumentException("Course id not found");
    }

    public Course findById(String id) {
        for (int i = 0; i < size; i++) {
            if (items[i].getId().equalsIgnoreCase(id)) return items[i];
        }
        return null; // tìm 1 thì có thể để null
    }

    public Course[] findByTitleLike(String keyword) {
        java.util.List<Course> rs = new java.util.ArrayList<>();
        for (int i = 0; i < size; i++) {
            if (items[i].getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                rs.add(items[i]);
            }
        }
        return rs.toArray(new Course[0]); // không còn null
    }

    public Course[] findByDepartment(String dept) {
        java.util.List<Course> rs = new java.util.ArrayList<>();
        for (int i = 0; i < size; i++) {
            if (items[i].getDepartment().equalsIgnoreCase(dept)) {
                rs.add(items[i]);
            }
        }
        return rs.toArray(new Course[0]); // không còn null
    }

    public Course[] sortByTitle() {
        Course[] copy = getAll();
        java.util.Arrays.sort(copy, (a, b) -> a.getTitle().compareToIgnoreCase(b.getTitle()));
        return copy;
    }

    public Course[] findMaxCreditCourses() {
        if (size == 0) return new Course[0]; // sửa lại
        int max = 0;
        for (int i = 0; i < size; i++) max = Math.max(max, items[i].getCredit());
        java.util.List<Course> rs = new java.util.ArrayList<>();
        for (int i = 0; i < size; i++) if (items[i].getCredit() == max) rs.add(items[i]);
        return rs.toArray(new Course[0]);
    }

    public String[] findDepartmentsWithMostCourses() {
        if (size == 0) return new String[0]; // sửa lại
        java.util.Map<String, Integer> count = new java.util.HashMap<>();
        for (int i = 0; i < size; i++) {
            String dep = items[i].getDepartment();
            count.put(dep, count.getOrDefault(dep, 0) + 1);
        }
        int max = java.util.Collections.max(count.values());
        java.util.List<String> rs = new java.util.ArrayList<>();
        for (var e : count.entrySet()) if (e.getValue() == max) rs.add(e.getKey());
        return rs.toArray(new String[0]);
    }
}
