class LinkedList implements List {
    private cell head = null;
    private cell tail = null;
    private int size = 0;

    private static class cell {
        Object value;
        cell next;

        public cell(Object value) {
            this.value = value;
            this.next = null;
        }
    }

    @Override
    public int indexOf(Object o) {
        cell current = head;
        int index = 0;
        while (current != null) {
            if ((o == null && current.value == null) || (o != null && o.equals(current.value))) {
                return index;
            }
            current = current.next;
            index++;
        }
        return -1;
    }

    @Override
    public void add(Object o) {
        cell newCell = new cell(o);
        tail = newCell;
        if (size == 0) {
            head = newCell;
            tail = newCell;
        } else {
            tail.next = newCell;
            tail = newCell;
        }
        size++;
    }

    @Override
    public boolean contains(Object o) {
        return indexOf(o) != -1;
    }

    @Override
    public void remove(Object o) {
       
        if ((o == null && head.value == null) || (o != null && o.equals(head.value))) {
            head = head.next;
            size--;
           
        }
        cell current = head;
        while (current.next != null) {
            if ((o == null && current.next.value == null) || (o != null && o.equals(current.next.value))) {
                current.next = current.next.next;
                size--;
                if (current.next == null) tail = current;
                return;
            }
            current = current.next;
        }
    }

    @Override
    public void add(Object o, int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        if (index == size) {
            add(o);
        } else if (index == 0) {
            cell newCell = new cell(o);
            newCell.next = head;
            head = newCell;
            if (size == 0) tail = newCell;
            size++;
        } else {
            cell current = head;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }
            cell newCell = new cell(o);
            newCell.next = current.next;
            current.next = newCell;
            size++;
        }
    }

    @Override
    public void removeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        if (index == 0) {
            head = head.next;
            size--;
            if (size == 0) tail = null;
            return;
        }
        cell current = head;
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }
        current.next = current.next.next;
        if (current.next == null) tail = current;
        size--;
    }
}