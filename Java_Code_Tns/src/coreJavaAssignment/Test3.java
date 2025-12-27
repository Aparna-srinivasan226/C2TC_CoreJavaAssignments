package coreJavaAssignment;

class Test3 {
    int x;
    int y;

    Test3(int x) {
        this.x = 10;
    }

    void display() {
        System.out.println(x);
    }

    public static void main(String[] args) {
        Test3 t = new Test3(5);
        t.display();
    }
}