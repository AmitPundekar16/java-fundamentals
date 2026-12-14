public class BubbleSort
{
    public static void main(String []ar)
    {    
        int arr[]={13,46,24,52,20,7};
        for(int i=0;i<arr.length-1;i++)
        {
            for(int j=i+1;j<arr.length;j++)
            {
                if(arr[i]>arr[j])
                {
                    int tmp=arr[j];
                    arr[j]=arr[i];
                    arr[i]=tmp;
                }
            }
        }
          for(int i :arr)
         {
           System.out.println(i);
         }
    }
}