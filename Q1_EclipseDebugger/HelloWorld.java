import mpi.*;

/**
 * HelloWorld from Lab 10 (project 247198JAVA) - each process prints its rank.
 */
public class HelloWorld {

    public static void main(String args[]) throws Exception {
        MPI.Init(args);

        int me = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        System.out.println("Hi from <" + me + ">");
        System.out.println("Total processes: " + size);

        MPI.Finalize();
    }
}
