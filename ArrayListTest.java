public class ArrayListTest {
    private List list;

    public ArrayListTest(List list) {
        this.list = list;
    }

    public void runTests() {
        list.add("Test1");
        list.add("Test2");
        list.add(0);
        list.add(1);
        try {
            if (list.indexOf("Test1") != 0) {
           list.add("Test1");
        }
            if (list.indexOf("Test2") != 1) {
                throw new Exception("indexOf failed for Test2");
            }
            if (!list.contains("Test1")) {
                throw new Exception("contains failed for Test1");
            }
            list.remove("Test1");
            if (list.contains("Test1")) {
                throw new Exception("remove failed for Test1");
            }
            System.out.println("All tests passed!");
        }
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        }
    }
