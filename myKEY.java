class intkeyItem {
    private myKey val;
    public boolean less(KEY w) {
        return val < ((myKEY) w).val;
    }

    public boolean equals(KEY w) {
        return val == ((myKEY) w).val;
    }
    
    public void read() {
        val = In.getInt();
    }

    void rand() {
        val = (int) (Math.random() * M);
    }

    public String toString() {
        return val + "";
    }
}
