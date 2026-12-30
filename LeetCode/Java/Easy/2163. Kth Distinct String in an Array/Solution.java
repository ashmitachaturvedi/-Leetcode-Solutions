// class Solution {
//     public String kthDistinct(String[] arr, int k) {
//         int cnt = 0;

//         for(int i = 0; i < arr.length; i++) {
//             boolean flag = true;

//             for(int j = 0; j < arr.length; j++) {
//                 if(i != j && arr[i].equals(arr[j])) {
//                     flag = false;
//                     break;
//                 }
//             }

//             if(flag) {
//                 cnt++;
//                 if(cnt == k) return arr[i];
//             }
//         }

//         return "";
//     }
// }

class Solution {
    public String kthDistinct(String[] arr, int k) {
        int cnt = 0;

        for(int i = 0; i < arr.length; i++) {
            int j;

            for(j = 0; j < arr.length; j++) {
                if(i != j && arr[i].equals(arr[j])) {
                    break;
                }
            }

            if(j == arr.length) {
                cnt++;
            }

            if(cnt == k) return arr[i];
        }

        return "";
    }
}