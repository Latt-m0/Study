public class Homework {
    public static void main(String[] args) {
        int a = 0;
        for (int i = 1; i < 10; i++) {
            switch (i) {
                case 1: a = 2000; break;
                case 2: a = 5000; break;
                case 3: a = 10000; break;
                case 4: a = 22000; break;
                case 5: a = 53000; break;
                case 6: a = 100000; break;
                case 7: a = 220000; break;
                case 8: a = 330000; break;
                case 9: a = 510000; break;
            }
            System.out.println("Массив длинной: " + a);
            int[] mas1 = new int[a];
            int[] mas2 = new int[a];
            int[] mas3 = new int[a];

            massiv(mas1);
            massiv(mas2);
            massiv(mas3);

            double time = System.currentTimeMillis();
            InsertionSort(mas1);
            System.out.println("Время выполнения для обычной сортировки вставками: " +
                    (System.currentTimeMillis() - time + " миллисекунд"));

            time = System.currentTimeMillis();
            Comb(mas2);
            System.out.println("Время выполнения для сортировки расчёской: " +
                    (System.currentTimeMillis() - time + " миллисекунд"));

            time = System.currentTimeMillis();
            Quick(mas3, 0, mas3.length - 1);
            System.out.println("Время выполнения для быстрой сортировки со случайным элементом в качестве опорного: "
                    + (System.currentTimeMillis() - time + " миллисекунд"));
            System.out.println();
        }
    }

    
    public static void massiv(int[] mas) {
        for (int i = 0; i < mas.length; i++) {
            mas[i] = (int) (Math.random() * 100001);
        }
    }

    public static void InsertionSort(int[] mas) {
        for (int i = 1; i < mas.length; i++) {
            int current = mas[i];
            int j = i;
            while (j > 0 && mas[j - 1] > current) {
                mas[j] = mas[j - 1];
                j--;
            }
            mas[j] = current;
        }
    }


    public static void Comb(int[] mas) {
        final double stepConstant = 1.24733095;
        int step = mas.length;
        while (step > 1) {
            step = (int) (step / stepConstant);
            for (int i = 0; step + i < mas.length; i++) {
                if (mas[i] > mas[i + step]) {
                    swap(mas, i, i + step);
                }
            }
        }
    }
        public static void swap ( int[] mas, int x, int y){
            int temp = mas[x];
            mas[x] = mas[y];
            mas[y] = temp;
        }


        public static void Quick ( int[] mas, int low, int high){
            if (low < high) {
                int pivot = partition(mas, low, high);
                Quick(mas, low, pivot - 1);
                Quick(mas, pivot + 1, high);
            }
        }
        public static int partition ( int[] mas, int low, int high){
            int randomIndex = low + (int) (Math.random() * ((high - low) + 1));
            int pivotValue = mas[randomIndex];

            swap(mas, randomIndex, high);
            int i = low - 1;
            for (int j = low; j < high; j++) {
                if (mas[j] <= pivotValue) {
                    i++;
                    swap(mas, i, j);
                }
            }
            swap(mas, i + 1, high);
            return i + 1;
        }
    }

