import mpi.*;

/**
 * Question 3 - Point-to-Point Ping-Pong Messaging (MPJ Express)
 *
 * Process 0 initialises an integer counter and sends it to Process 1.
 * Process 1 receives it, increments it by 1 and sends it back to Process 0.
 * The exchange repeats until the counter reaches the threshold (10),
 * after which both processes leave the loop and call MPI.Finalize().
 *
 * Run: mpjrun.bat -np 2 PingPong
 */
public class PingPong {

    private static final int THRESHOLD = 10;   // stop when counter reaches 10
    private static final int PING_TAG = 100;   // message tag 0 -> 1
    private static final int PONG_TAG = 200;   // message tag 1 -> 0

    public static void main(String[] args) throws Exception {
        // Stage 1: initialise the MPI environment
        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();   // MPI_COMM_RANK
        int size = MPI.COMM_WORLD.Size();   // MPI_COMM_SIZE

        if (size != 2) {
            if (rank == 0) {
                System.out.println("PingPong needs exactly 2 processes (found " + size + ")");
            }
            MPI.Finalize();
            return;
        }

        // one-element buffer that carries the counter
        int[] counter = new int[1];

        // Stage 2: exchange data with MPI_SEND / MPI_RECV
        if (rank == 0) {
            counter[0] = 0;
            System.out.println("Process 0: initial counter = " + counter[0]);
            while (counter[0] < THRESHOLD) {
                MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, 1, PING_TAG);
                System.out.println("Process 0: PING sent counter " + counter[0] + " to Process 1");
                MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, 1, PONG_TAG);
                System.out.println("Process 0: PONG received counter " + counter[0] + " from Process 1");
            }
            System.out.println("Process 0: threshold " + THRESHOLD + " reached, finishing");
        } else {
            while (true) {
                MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, 0, PING_TAG);
                counter[0]++;
                System.out.println("Process 1: received, incremented counter to " + counter[0]);
                MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, 0, PONG_TAG);
                if (counter[0] >= THRESHOLD) {
                    System.out.println("Process 1: threshold " + THRESHOLD + " reached, finishing");
                    break;
                }
            }
        }

        // Stage 3: exit cleanly
        MPI.Finalize();
    }
}
