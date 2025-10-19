class bubble{
    public static void print(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
        public static void main(String args[]){
        int arr[]={7,8,3,1,2};
        for( int i=0;i<arr.length-1;i++){ //n-1 times
            for(int j=0;j<arr.length-i-1;j++){ // i just for j loop beacuse j last element ko chod rahe hai after every loop so 
                // is for afer n-1 loop we left one element behind and why -1 we doing j+1 if not then last elemnt out of index will be
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }

            }

        }
        print(arr);

    }
}