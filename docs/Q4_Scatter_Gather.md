# Question 4: Collective Communication with Scatter and Gather

## 4.1 Mechanics of Collective Communication

A collective operation is called by every process of the communicator with matching arguments. One process may act as the root; the library moves the data, so the programmer does not write individual Send/Recv pairs.

- **Scatter:** the root splits its send buffer into size equal blocks of sendcount elements. Block i (elements i·sendcount ... (i+1)·sendcount−1) is delivered to rank i, including the root itself.
- **Gather:** the inverse operation. Every rank sends sendcount elements; the root stores the block from rank i at position i·recvcount of its receive buffer, so the data is rebuilt in rank order.

## 4.2 The Nine Parameters of Scatter() and Gather()

| Parameter | Meaning |
|---|---|
| sendbuf | Array that holds the data to send (significant at root for Scatter, at all ranks for Gather). |
| sendoffset | Index in sendbuf where the data starts. |
| sendcount | Number of elements sent to each process (Scatter) or by each process (Gather). |
| sendtype | MPJ datatype of the sent elements, e.g. MPI.INT. |
| recvbuf | Array that receives the data (each rank for Scatter, root for Gather). |
| recvoffset | Index in recvbuf where received data is written. |
| recvcount | Number of elements received from each process. |
| recvtype | MPJ datatype of the received elements. |
| root | Rank that distributes (Scatter) or collects (Gather) the data. |

## 4.3 Narrative Specification of the Scatter/Gather Program

1. Run with four processes and UNIT_SIZE = 4; root = 0. The program checks that size is 4.
2. Process 0 fills sendbuf with the sixteen integers 1 ... 16.
3. Scatter(sendbuf, 0, 4, MPI.INT, recvbuf, 0, 4, MPI.INT, 0) gives rank 0 [1–4], rank 1 [5–8], rank 2 [9–12] and rank 3 [13–16].
4. Each worker doubles its four values locally (recvbuf[i] *= 2).
5. Gather(recvbuf, 0, 4, MPI.INT, resultbuf, 0, 4, MPI.INT, 0) collects the doubled blocks into the new buffer resultbuf at the root.
6. Process 0 prints the final array [2, 4, 6, ..., 32] and all processes call MPI.Finalize().

Source: [`Q4_ScatterGather/ScatterGather.java`](../Q4_ScatterGather/ScatterGather.java)

**Scatter Call and Program Output in Eclipse**

*Now we perform:* Showed the Scatter call with its nine arguments next to the console output of the run.  
*Important (boxed in red):* The Scatter statement, the original array at the root and the gathered result.

![Scatter Call and Program Output in Eclipse](../screenshots/annotated/e_q4_code2.png)

**Local Doubling and the Gather Call**

*Now we perform:* Scrolled to the local computation and the Gather call that rebuilds the array at the root.  
*Important (boxed in red):* The Gather statement with resultbuf as the receive buffer.

![Local Doubling and the Gather Call](../screenshots/annotated/e_q4_code3.png)

**ScatterGather Run Configuration (np = 4, multicore)**

*Now we perform:* Created the ScatterGather configuration with four processes on the multicore device.  
*Important (boxed in red):* ScatterGather selected, np = 4 and dev = multicore.

![ScatterGather Run Configuration (np = 4, multicore)](../screenshots/annotated/e_q4_cfg_mpj.png)

**Scatter/Gather Execution Result**

*Now we perform:* Ran the program: every rank received four elements, doubled them, and the root gathered the result.  
*Important (boxed in red):* The terminated ScatterGather launch, the original array and the gathered array [2, 4, ..., 32].

![Scatter/Gather Execution Result](../screenshots/annotated/e_q4_out.png)

