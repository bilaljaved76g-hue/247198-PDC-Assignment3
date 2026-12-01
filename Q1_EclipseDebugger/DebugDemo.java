import mpi.*;

/**
 * Question 1 - Program used to practise debugging MPJ Express in Eclipse.
 *
 * Put a breakpoint on the line marked BREAKPOINT, add the MPJ parameter
 * debug = 8000 in the run configuration, run it, then attach a
 * "Remote MPJExpress Application" debug configuration to localhost:8000.
 * Each MPJ process appears as Thread [0], Thread [1], ... in the Debug view.
 */
public class DebugDemo {

    public static void main(String[] args) throws Exception {
        MPI.Init(args);

        int me = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        int partial = square(me);                     // BREAKPOINT - use Step Into here
        System.out.println("Hi from <" + me + "> of " + size + ", square = " + partial);

        int[] sendBuf = { partial };
        int[] total = new int[1];
        MPI.COMM_WORLD.Reduce(sendBuf, 0, total, 0, 1, MPI.INT, MPI.SUM, 0);

        if (me == 0) {
            System.out.println("Sum of squares of all ranks = " + total[0]);
        }

        MPI.Finalize();
    }

    // Step Into enters this method, Step Return comes back to main()
    private static int square(int value) {
        int result = value * value;
        return result;
    }
}
