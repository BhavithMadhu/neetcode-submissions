
class StockSpanner {

    Stack<int[]> s, t;

    public StockSpanner() {
        s = new Stack<>();
        t = new Stack<>();
    }

    public int next(int price) {

        int count = 1;

        while (!s.isEmpty()) {
            t.push(s.pop());
        }

        for (int i = 0; i < t.size(); i++) {
            if (t.get(i)[0] <= price) {
                count++;
            } else {
                break;
            }
        }

        while (!t.isEmpty()) {
            s.push(t.pop());
        }

        s.push(new int[]{price, count});

        return count;
    }
}