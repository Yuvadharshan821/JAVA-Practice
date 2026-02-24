class parent
{
    int i=10;
    void show() {
        System.out.println("parent");
    }
}

class child extends parent { 
    int i=20;
    void show() {
        super.show();
        System.out.println("child");
        System.out.println(i);
        System.out.println(super.i);
    }
}

class main {
    public static void main(String args[]) {
        child ob = new child(); 
        ob.show();
    }
}