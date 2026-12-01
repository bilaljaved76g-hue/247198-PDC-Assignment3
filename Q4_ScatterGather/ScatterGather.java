import java.util.Arrays;
import mpi.*;

/**
 * Question 4 - Collective Communication with Scatter and Gather (MPJ Express)
 *
 * Process 0 (root) fills an array of 16 integers and scatters 4 elements
 * (unit size) to every process. Each process doubles its 4 values locally,
 * then Gather() collects the doubled blocks back into a new buffer at root.
 *
 * Run: mpjrun.bat -np 4 ScatterGather
 */
public class ScatterGather {

    private static final int ROOT = 0;
    private static final int UNIT_SIZE = 4;   // elements per process

    public static void main(String[] args) throws Exception {
        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        if (size != 4) {
            if (rank == ROOT) {
                System.out.println("ScatterGather needs exactly 4 processes (found " + size + ")");
            }
            MPI.Finalize();
            return;
        }

        int total = UNIT_SIZE * size;                // 16 integers
        int[] sendbuf = new int[total];              // only meaningful at root
        int[] recvbuf = new int[UNIT_SIZE];          // each process gets 4
        int[] resultbuf = new int[total];            // filled at root by Gather

        if (rank == ROOT) {
            for (int i = 0; i < total; i++) {
                sendbuf[i] = i + 1;                  // 1, 2, ..., 16
            }
            System.out.println("Root " + ROOT + " original array : " + Arrays.toString(sendbuf));
        }

        // Scatter: sendbuf, sendoffset, sendcount, sendtype,
        //          recvbuf, recvoffset, recvcount, recvtype, root
        MPI.COMM_WORLD.Scatter(sendbuf, 0, UNIT_SIZE, MPI.INT,
                               recvbuf, 0, UNIT_SIZE, MPI.INT, ROOT);
        System.out.println("Process " + rank + " received     : " + Arrays.toString(recvbuf));

        // local computation: double every received value
        for (int i = 0; i < UNIT_SIZE; i++) {
            recvbuf[i] = recvbuf[i] * 2;
        }
        System.out.println("Process " + rank + " doubled      : " + Arrays.toString(recvbuf));

        // Gather: the inverse of Scatter, blocks are placed in rank order at root
        MPI.COMM_WORLD.Gather(recvbuf, 0, UNIT_SIZE, MPI.INT,
                              resultbuf, 0, UNIT_SIZE, MPI.INT, ROOT);

        if (rank == ROOT) {
            System.out.println("Root " + ROOT + " gathered result: " + Arrays.toString(resultbuf));
        }

        MPI.Finalize();
    }
}
