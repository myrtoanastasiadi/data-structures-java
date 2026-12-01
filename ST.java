class ST {

    private class Node {
        ITEM item; Node l, r;
        Node (ITEM x ) {item = x;}
    }

    private Node head;
    ST(int maxN) { head = null; }
    
    private Node insertR(Node h, ITEM x) {
        if (h==null) return new Node(x);
        if (less(x.key(), h.item.key())) h.l = insertR(h.l, x);
        else h.r = insertR(h.r, x);
        return h;
    }

    private ITEM searchR(Node h, KEY v) {
        if (h==null) return null;
        if (equals(v, h.item.key())) return h.item;
        if (less(v, h.item.key())) return searchR(h.l, v);
        else return searchR(h.r, v);
    }

    ITEM search(KEY key) { return searchR(head, key); }

    private int countR(Node h){
        if (h==null) return 0;
        return 1 + countR(h.l) + countR(h.r);
    }

    int count() { return countR(head); }

    private String toStringR(Node h) {
        if  (h==null) return "";
        String s = toStringR(h.l);
        s += h.item.toString() + "\n";
        s += toStringR(h.r);
        return s;
    }

    public String toString() { return toStringR(head); }

    public void insert(ITEM x) {
        KEY key = x.key();
        if (head == null) {
            head = new Node(x);
            return;
        }
        
        Node p = head; p = q;
        while(q != null) {
            if (less(key, q.item.key())) {
                p =  q; q = q.l;
            } else {
                p=q; q =q.r;
            }

        }

        if (less(key, p.item.key())) { p.l = new Node(x); }
        else {p.r = new Node(x);}


    }

    private Node rotR(Node h){
        Node x = h.l; h.l = x.r; x.r = h; return x;
    }

    private Node rotL(Node h) {
        Node x = h.r; h.r = x.l; x.l =h; return x;
    }

    private Node insertT (Node h, ITEM x) {
        if (h == null) return new Node(x);
        if (less(x.key(), h.item.key())) {
            h.l = insertT(h.l, x);
            h = rotR(h);
        } else {
            h.r = insertT(h.r, x);
            h = rotL(h);
        }
        return h;
    }

    public void insert2(ITEM x) {head = insertT(head, x);}

    private ITEM selectR (Node h, int k) {
        if (h == null) return null;
        int t = (h.l == null) ? 0 : h.l.N;
        if (t > k) return selectR(h.l, k);
        if (t < k) return selectR(h.r, k-t-1);
        return h.item;
    }

    ITEM select(int k) {return select(head,k);}

    Node partR (Node h, int k) {
        int t = (h.l == null) ? 0 : h.l.N;
        if (t>k) {partR(h.l, k); h = rotR(h);}
        if (t<k) {partR(h.r, k-t-1); h = rotL(h);}
        return h;
    }

    private Node joinLR(Node a, Node b) {
        if (b==null) return a;
        b = partR(b, 0); b.l = a;
        return b;
    }

    private Node removeR (Node h, KEY v) {
        if (h == null) return null;
        KEY w = h.item.key();
        if (less(v,w)) removeR(h.l, v);
        if (less(w,v)) removeR (h.r, v);
        if (equals(v,w)) h = joinLR(h.l, h.r);
        return h;
    }

    void remove(KEY v) { removeR(head, v);}

    private Node joinR(Node a, Node b) {
        if (b==null) return a;
        if (a == null) return b;

        insertT(b, a.item);
        b.l = joinR(a.l, b.l);
        b.r = joinR(a.r, b.r);
        return b;
    }

    public void join(ST b) { head = joinR(head, b.head);}
}