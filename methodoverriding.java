class parent {
    void show() {
        System.out.println("parent");
    }
}

class child extends parent { 
    void show() {
        System.out.println("child");
    }
}

class main {
    public static void main(String args[]) {
        child ob = new child(); 
        ob.show();
    }
}