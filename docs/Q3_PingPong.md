# Question 3: MPI Environment Lifecycle, Communicators and Point-to-Point Ping-Pong

## 3.1 Three-Stage Lifecycle of an MPI Application

1. **Initialise:** MPI.Init(args) creates the MPI environment, connects the processes and builds MPI.COMM_WORLD. No MPI call may come before it.
2. **Exchange data:** each process finds its identity (Size, Rank) and communicates with point-to-point or collective calls.
3. **Exit cleanly:** MPI.Finalize() releases buffers, sockets and threads. Every process must call it, and no MPI call may follow it.

## 3.2 The Six Core MPI Routines

| MPI routine | MPJ Express call | Role |
|---|---|---|
| MPI_INIT | MPI.Init(args) | Start the MPI environment; returns the user arguments. |
| MPI_COMM_SIZE | MPI.COMM_WORLD.Size() | Number of processes in the communicator. |
| MPI_COMM_RANK | MPI.COMM_WORLD.Rank() | Rank (0 ... size-1) of the calling process. |
| MPI_SEND | COMM_WORLD.Send(buf, offset, count, type, dest, tag) | Blocking send of count elements to rank dest. |
| MPI_RECV | COMM_WORLD.Recv(buf, offset, count, type, source, tag) | Blocking receive matching source and tag; returns a Status. |
| MPI_FINALIZE | MPI.Finalize() | Shut down the MPI environment. |

## 3.3 Point-to-Point vs Collective Communication

| Point-to-point | Collective |
|---|---|
| Exactly two processes: one sender and one receiver. | All processes of a communicator take part. |
| Send/Recv (and Isend/Irecv) matched by source, destination and tag. | Bcast, Scatter, Gather, Reduce, Allreduce, Barrier ... no tags. |
| Programmer controls the order and pairing of messages. | Library uses optimised algorithms (MST/bucket trees in MPJ Express). |

## 3.4 Predefined Communicators

- **MPI_COMM_WORLD (MPI.COMM_WORLD):** contains every process started by mpjrun; ranks 0 ... np-1. Used for almost all communication.
- **MPI_COMM_SELF (MPI.COMM_SELF):** contains only the calling process (size 1). Useful for libraries or I/O that must run per process.
- **MPI_COMM_NULL:** the null/invalid communicator handle. It is returned, for example, to a process that is excluded from a new communicator (Split with MPI.UNDEFINED); in MPJ Express this is represented by a null reference and must not be used for communication.

## 3.5 Architecture Narrative of the Ping-Pong Program

Two processes share a single integer "ball". Process 0 owns the counter and serves it; Process 1 returns it after incrementing. Two tags separate the directions (PING_TAG = 100 for 0 → 1, PONG_TAG = 200 for 1 → 0). Because Send and Recv are blocking, each process waits for the other, so the messages strictly alternate and no race on the counter is possible.

## 3.6 Implementation Logic

1. Both processes call MPI.Init and read rank and size; the program stops with a message if size is not 2.
2. Process 0 sets counter[0] = 0. While counter < 10 it calls Send(counter, 0, 1, MPI.INT, 1, PING_TAG) and then Recv(counter, 0, 1, MPI.INT, 1, PONG_TAG).
3. Process 1 loops: Recv from rank 0 with PING_TAG, counter++, Send back with PONG_TAG; it leaves the loop after sending 10.
4. Process 0 receives 10, the loop condition fails, and both processes call MPI.Finalize().

Source: [`Q3_PingPong/PingPong.java`](../Q3_PingPong/PingPong.java)

**Ping-Pong Send/Recv Logic in the Eclipse Editor**

*Now we perform:* Opened PingPong.java in Eclipse (editor maximised) to show the exchange loop of both ranks.  
*Important (boxed in red):* The Send/Recv pair of Process 0 and the Recv/increment/Send of Process 1.

![Ping-Pong Send/Recv Logic in the Eclipse Editor](../screenshots/annotated/e_q3_code_max.png)

**PingPong Run Configuration (np = 2, multicore)**

*Now we perform:* Created the PingPong MPJExpress Application configuration with two processes.  
*Important (boxed in red):* PingPong selected, np = 2, dev = multicore and MPJ_HOME.

![PingPong Run Configuration (np = 2, multicore)](../screenshots/annotated/e_q3_cfg_mpj.png)

**Complete Ping-Pong Output**

*Now we perform:* Ran the configuration and maximised the Console to show the full exchange from 0 to 10.  
*Important (boxed in red):* The multicore start banner and the final messages where both processes reach the threshold 10.

![Complete Ping-Pong Output](../screenshots/annotated/e_q3_out_full.png)

**Ping-Pong Result in the Eclipse Workbench**

*Now we perform:* The normal workbench view with the project, the source and the terminated PingPong run.  
*Important (boxed in red):* PingPong.java in the project, the terminated launch and the last exchanges.

![Ping-Pong Result in the Eclipse Workbench](../screenshots/annotated/e_q3_out_end.png)

