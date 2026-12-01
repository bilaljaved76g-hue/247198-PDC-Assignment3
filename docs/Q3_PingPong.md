# Question 3: MPI Environment Lifecycle, Communicators and Point-to-Point Ping-Pong

## 3.1 Three-Stage Lifecycle of an MPI Application

1. **Initialise:** MPI.Init(args) creates the MPI environment, connects the processes and builds MPI.COMM_WORLD. No MPI call may come before it.
2. **Exchange data:** each process finds its identity (Size, Rank) and communicates with point-to-point or collective calls.
3. **Exit cleanly:** MPI.Finalize() releases buffers, sockets and threads. Every process must call it, and no MPI call may follow it.

