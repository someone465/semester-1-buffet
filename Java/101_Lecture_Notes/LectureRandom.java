/*
    Lecture note example - Random!!
*/

class LectureRandom{
    public static void main(String args[]) {
    double x = 5.0;
    System.out.println(Math.random() * (x));
    double y = 15;
    double z = 20;
    System.out.println(Math.random() * (z-y) + 15);
    double x2 = 1323;
    double y2 = 2435;
    System.out.println(Math.random() *(y2-x2) + 1323);

    double x3 = 32412;
    double y3 = 61384;
    int goated = ((int) (Math.random() * (y3-x3) + 32412));
    System.out.println(goated);
	}
}
