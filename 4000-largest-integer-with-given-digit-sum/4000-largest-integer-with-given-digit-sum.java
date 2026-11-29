// class Solution {
//     public int largestInteger(int n, int s) {

//         if (s > 9 * n) {
//             return -1;
//         }

//         if (s == 0) {
//             return 0;
//         }

//         if (n == 1) {
//             for (int i = 9; i >= 0; i--) {
//                 if (i == s) {
//                     return i;
//                 }
//             }
//         }

//         if (n == 2) {
//             for (int i = 99; i >= 10; i--) {

//                 int num = i;
//                 int sum = 0;

//                 while (num > 0) {
//                     sum += num % 10;
//                     num /= 10;
//                 }

//                 if (sum == s) {
//                     return i;
//                 }
//             }
//         }

//         if (n == 3) {
//             for (int i = 999; i >= 100; i--) {

//                 int num = i;
//                 int sum = 0;

//                 while (num > 0) {
//                     sum += num % 10;
//                     num /= 10;
//                 }

//                 if (sum == s) {
//                     return i;
//                 }
//             }
//         }

//         if (n == 4) {
//             for (int i = 9999; i >= 1000; i--) {

//                 int num = i;
//                 int sum = 0;

//                 while (num > 0) {
//                     sum += num % 10;
//                     num /= 10;
//                 }

//                 if (sum == s) {
//                     return i;
//                 }
//             }
//         }

//         if (n == 5) {
//             for (int i = 99999; i >= 10000; i--) {

//                 int num = i;
//                 int sum = 0;

//                 while (num > 0) {
//                     sum += num % 10;
//                     num /= 10;
//                 }

//                 if (sum == s) {
//                     return i;
//                 }
//             }
//         }

//         return -1;
//     }
// }
class Solution {
    public int largestInteger(int n, int s) {

        if (s > 9 * n) {
            return -1;
        }
        if (s == 0) {
            return 0;
      }

        int start = (int)Math.pow(10, n - 1);
        int end = (int)Math.pow(10, n) - 1;

        for (int i = end; i >= start; i--) {

            int num = i;
            int sum = 0;

            while (num > 0) {
                sum += num % 10;
                num /= 10;
            }

            if (sum == s) {
                return i;
            }
        }

        return -1;
    }
}