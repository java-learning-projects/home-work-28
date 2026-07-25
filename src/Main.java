//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        int count = 0;
//        for(int i = 1; i <= 101; i++){
//            if(i % 7 == 0 | i % 11 == 0){
//                System.out.println(i + " ");
//                count ++;
//            }
//        }
//        System.out.println();
//        System.out.println(count);

//        int count = 0, i = 5;
//        while (count < 10){
//            if( i % 5 == 0 | i % 10 ==0){
//                count++;
//                System.out.println(i + " ");
//            }
//            i++;
//            do це коли умова може не виконуватись але нам треба щоб цил виконався хоча б 1 раз
//        }


//        for(int row = 0;row < 10; row++){
//            for(int col = 0;col < 10; col++){
//                System.out.print(".");
//            }
//            System.out.println();
//        }
//        прямокутник 10 на 10


//        далі буде трикутник

//        for(int row = 0;row < 10; row++){
//            for(int col = row;col < 10; col++){
//                System.out.print(".");
//            }
//            System.out.println();
//        }
//                                              ДЗ
//
//        for (int row = 0; row < 4; row++) {
//
//            for (int space = 0; space < 3 - row; space++) {
//                System.out.print(" ");
//            }
//
//            for (int dot = 0; dot < 2 * row + 1; dot++) {
//                System.out.print(".");
//            }
//
//            System.out.println();
//        }

//
//        int h = 5;
//
//        // 1. Лівий прямокутний трикутник
//        for (int row = 0; row < h; row++) {
//            for (int col = 0; col <= row; col++) {
//                System.out.print(".");
//            }
//            System.out.println();
//        }
//
//        System.out.println();
//
//        // 2. Правий прямокутний трикутник
//        for (int row = 0; row < h; row++) {
//            for (int space = 0; space < h - row - 1; space++) {
//                System.out.print(" ");
//            }
//            for (int dot = 0; dot <= row; dot++) {
//                System.out.print(".");
//            }
//            System.out.println();
//        }
//
//        System.out.println();
//
//        // 3. Перевернутий лівий трикутник
//        for (int row = 0; row < h; row++) {
//            for (int col = 0; col < h - row; col++) {
//                System.out.print(".");
//            }
//            System.out.println();
//        }
//
//        System.out.println();
//
//        // 4. Перевернутий правий трикутник
//        for (int row = 0; row < h; row++) {
//            for (int space = 0; space < row; space++) {
//                System.out.print(" ");
//            }
//            for (int dot = 0; dot < h - row; dot++) {
//                System.out.print(".");
//            }
//            System.out.println();
//        }
//
//        System.out.println();
//
//        // 5. Прямокутник
//        for (int row = 0; row < h; row++) {
//            for (int col = 0; col < h + 2; col++) {
//                System.out.print(".");
//            }
//            System.out.println();
//        }

//        int h = 5;
//
//// верх
//        for (int row = 0; row < h; row++) {
//            for (int space = 0; space < h - row - 1; space++) {
//                System.out.print(" ");
//            }
//            for (int dot = 0; dot < row + 1; dot++) {
//                System.out.print(".");
//            }
//            System.out.println();
//        }
//
//// низ
//        for (int row = h - 2; row >= 0; row--) {
//            for (int space = 0; space < h - row - 1; space++) {
//                System.out.print(" ");
//            }
//            for (int dot = 0; dot < row + 1; dot++) {
//                System.out.print(".");
//            }
//            System.out.println();
//        }


//        int h = 5;
//
//        for (int row = 0; row < h; row++) {
//            for (int space = 0; space < h - row - 1; space++) {
//                System.out.print(" ");
//            }
//            for (int dot = 0; dot < h + row; dot++) {
//                System.out.print(".");
//            }
//            System.out.println();
//        }


//        int h = 5;
//        int w = 6;
//
//        for (int row = 0; row < h; row++) {
//            for (int space = 0; space < row; space++) {
//                System.out.print(" ");
//            }
//            for (int dot = 0; dot < w; dot++) {
//                System.out.print(".");
//            }
//            System.out.println();
//        }


//        int h = 5;
//
//// верх
//        for (int row = 0; row < h; row++) {
//            for (int col = 0; col <= row; col++) {
//                System.out.print(".");
//            }
//            System.out.println();
//        }
//
//// низ
//        for (int row = h - 2; row >= 0; row--) {
//            for (int col = 0; col <= row; col++) {
//                System.out.print(".");
//            }
//            System.out.println();
//        }


//
//        int h = 5;
//
//        for (int row = 0; row < h; row++) {
//            for (int dot = 0; dot < h + row; dot++) {
//                System.out.print(".");
//            }
//            System.out.println();
//        }


//
//        int h = 5;
//
//        for (int row = 0; row < h; row++) {
//
//            // пробіли
//            for (int space = 0; space < h - 1 - row; space++) {
//                System.out.print(" ");
//            }
//
//            // крапки
//            for (int dot = 0; dot < h + row; dot++) {
//                System.out.print(".");
//            }
//
//
//            System.out.println();
//        }

//
//        int h = 5;
//
//        for (int row = 0; row < h; row++) {
//
//            // 1️⃣ права фігура — пробіли
//            for (int space = 0; space < h - 1 - row; space++) {
//                System.out.print(" ");
//            }
//
//            // 2️⃣ права фігура — крапки
//            for (int dot = 0; dot < h + row; dot++) {
//                System.out.print(".");
//            }
//
////            // 3️⃣ проміжок між фігурами
////            System.out.print("   ");
//
//            // 4️⃣ ліва фігура — крапки
//            for (int dot = 0; dot < h + row; dot++) {
//                System.out.print(".");
//            }
//
//            // 5️⃣ новий рядок
//            System.out.println();
//        }


//                                   HOMEWORK


        //Завдання 1.2


/* ===============================
   1️⃣ Вертикальний рівнобедрений трикутник
   =============================== */
        int h = 6;
// верх
        for (int row = 0; row < h; row++) {
            for (int col = 0; col <= row; col++) {
                System.out.print(".");
            }
            System.out.println();
        }

// низ
        for (int row = h - 2; row >= 0; row--) {
            for (int col = 0; col <= row; col++) {
                System.out.print(".");
            }
            System.out.println();
        }

        System.out.println();











        int width = 5;
        char symbol = '.';

//LeftTopTriangle




        int lines = 7, shifts = 0;
        String symbol2 = "#";

        int lines2 = lines - 1;
        int blocks = 4;
        for (int block = 0; block < blocks; block++) {
            for (int row = 0; row < lines - blocks + block + 1; row++) {
                for (int column = 0; column < shifts + lines - 1 - row; column++) {
                    System.out.print(" ");
                }
                for (int column = 0; column < 2 * row + 1; column++) {
                    System.out.print(symbol2);
                }
                System.out.println();
            }
        }


    }
}