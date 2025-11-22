class pro2{
    public static void main(String[] args){
        int target=10;
        int[] arr={1,2,3,4,5,6,7,8,9};
        System.out.println(target(arr,target));
    }
        public static int target(int[] arr,int tr){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;i++){
                if(arr[i]+arr[j]==tr){
                    return arr[i]+arr[j];
                }
            }
        }
        return 0;
        }
    }
