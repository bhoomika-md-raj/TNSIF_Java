package org.tnsif.cg.c2tc.InterviewQuestions.basics;

/*public class Singleton {

	//public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}*/

public class Singleton {
    static class Singleton {
        private static volatile Singleton instance;

        private Singleton() {}

        static Singleton getInstance() {
            if (instance == null) {
                synchronized (Singleton.class) {
                    if (instance == null)
                        instance = new Singleton();
                }
            }
            return instance;
        }
    }

    public static void main(String[] args) {
        Singleton a = Singleton.getInstance();
        Singleton b = Singleton.getInstance();
        System.out.println("Same instance: " + (a == b));
    }
}
