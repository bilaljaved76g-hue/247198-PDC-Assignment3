import java.util.Arrays;
import mpi.*;

/**
 * Question 2 - Device drivers, JVM options and application arguments
 *
 * Every process reports the host it runs on, the JVM heap limit (-Xmx),
 * and the user arguments returned by MPI.Init(). An Allreduce of the ranks
 * proves that the selected device (multicore / niodev / hybdev) really moves
 * data between processes.
 *
 * Run examples:
 *   mpjrun.bat -np 2 -dev niodev DeviceInfo
 *   mpjrun.bat -np 4 -dev hybdev DeviceInfo
 *   mpjrun.bat -np 2 -Xms256M -Xmx512M DeviceInfo a b c
 */
public class DeviceInfo {

    public static void main(String[] args) throws Exception {
        // MPI.Init returns only the user arguments (a b c), MPJ's own are removed
        String[] appArgs = MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        String host = MPI.Get_processor_name();
        long maxHeapMb = Runtime.getRuntime().maxMemory() / (1024 * 1024);

        System.out.println("Rank " + rank + "/" + size + " on " + host
                + " | max heap = " + maxHeapMb + " MB"
                + " | app args = " + Arrays.toString(appArgs));

        int[] mine = { rank };
        int[] sum = new int[1];
        MPI.COMM_WORLD.Allreduce(mine, 0, sum, 0, 1, MPI.INT, MPI.SUM);

        if (rank == 0) {
            System.out.println("Allreduce sum of ranks = " + sum[0]
                    + " (expected " + (size * (size - 1) / 2) + ")");
        }

        MPI.Finalize();
    }
}
