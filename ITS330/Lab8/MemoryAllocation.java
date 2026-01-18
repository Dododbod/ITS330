import java.util.*;

public class MemoryAllocation {
    public static void main(String[] args) {
        int[] partitions = {125, 350, 300, 200, 750, 600}; 
        int[] processes = {200, 115, 375, 358, 500};        
        System.out.println("First-Fit Allocation:");
        firstFit(partitions, processes);
    }   
    public static void firstFit(int[] partitions, int[] processes) {
        int[] partitionStatus = new int[partitions.length];
        
        for (int i = 0; i < processes.length; i++) {
            boolean allocated = false;
            for (int j = 0; j < partitions.length; j++) {
                if (partitionStatus[j] == 0 && partitions[j] >= processes[i]) {
                    partitionStatus[j] = 1; 
                    partitions[j] -= processes[i]; 
                    System.out.println("Process of size " + processes[i] + " KB allocated to partition " + (j + 1));
                    allocated = true;
                    break;
                }
            }
            if (!allocated) {
                System.out.println("Process of size " + processes[i] + " KB could not be allocated.");
            }
        }
    }
}
