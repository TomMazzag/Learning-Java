public class ForLoops {
    public static void printOneToTen() {
        for(int i= 0; i < 10; i++) {
            System.out.println(i);
        }
    }

    public static void stopIfNameInArray(String[] names, String searchForName) {
        for(int i = 0; names.length > i; i++) {
            if(names[i].equals(searchForName)) {
                System.out.println("found name " + searchForName + " in array");
                break;
            }
        }
    }
}
