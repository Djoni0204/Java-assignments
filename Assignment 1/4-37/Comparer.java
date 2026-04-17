public class Comparer {
    public boolean compare(Coordinate coord1, Coordinate coord2){
        if (coord1.x == coord2.x) {
            return true;
        }
        else if (coord1.y == coord2.y) {
            return true;
        }
        return false;
    }
}
