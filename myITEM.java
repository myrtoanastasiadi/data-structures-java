class myITEM implements ITEM {
    private myKey val;
    private float info;

    myITEM(){ val = new myKey();}
    public KEY key() { return val; }

    void read() {
        val.read();
        info = In.getFloat();
    }

    void rand() {
        val.rand(); info = (float) Math.random();
    }

    public String toString() {
        return "(" + key() + "," + info + ")";
    }
}

