public class SortestDistnceEWNS {

    public static double sortestDistance(String str) {
        int x = 0;
        int y = 0;
        for(int i=0; i<str.length(); i++) {
            if(str.charAt(i) == 'E') {
                x++;
            }
            else if(str.charAt(i) == 'W') {
                x--;
            }
            else if(str.charAt(i) == 'N') {
                y++;
            }
            else if(str.charAt(i) == 'S') {
                y--;
            }
        }
        int X2 = x*x;
        int Y2 = y*y;
        return (double)Math.sqrt(X2 + Y2); // square root return double value
    }
    public static void main(String[] args) {
        System.out.println(sortestDistance("WNEENESENNN"));
    }
}
