class pro1
{
    public static void main(String[] args)
    {
        int[] arr={3,4,5,6,7,8};
        int sumeven=0;
        int sumodd=0;
        for(int i=0;i<=arr.length;i++){
            if(arr[i]%2==0){
                sumeven=sumeven+arr[i];
            }
            else{
                sumodd=sumodd+arr[i];
            }
            System.out.println(sumeven);
        }
    }
}