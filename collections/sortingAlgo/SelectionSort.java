import java.util.Arrays;

public class SelectionSort {
    public static void main(String ar[])
    {
    int arr[]={13,46,24,52,20,7};

for(int i = 0; i < arr.length - 1; i++)
{
    int minIndex = i;

    for(int j = i + 1; j < arr.length; j++)
    {
        if(arr[j] < arr[minIndex])
        {
            minIndex = j;
        }
    }

    int temp = arr[i];
    arr[i] = arr[minIndex];
    arr[minIndex] = temp;
}
    for(int i :arr)
    {
        System.out.println(i);
    }
    }

}
