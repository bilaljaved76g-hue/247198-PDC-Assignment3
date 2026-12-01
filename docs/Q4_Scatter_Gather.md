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

