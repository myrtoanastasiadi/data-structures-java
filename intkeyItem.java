class intkeyItem {
    private int val;
    private float info;

    public int key() { return val; }

    public void read() {
        val = In.getInt();
        info = In.getFloat();
    }

    void rand() {
        val = (int) (Math.random() * M);
        info = (float) Math.random();
    }

    public String toString() {
        return "(" + key() + "," + info + ")";
    }

    public boolean less(KEY w) {
        return val < ((myKEY) w).val;
    }

    public boolean equals(KEY w) {
        return val == ((myKEY) w).val;
    }
}
