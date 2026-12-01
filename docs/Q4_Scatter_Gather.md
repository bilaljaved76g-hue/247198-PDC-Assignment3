# Question 4: Collective Communication with Scatter and Gather

## 4.1 Mechanics of Collective Communication

A collective operation is called by every process of the communicator with matching arguments. One process may act as the root; the library moves the data, so the programmer does not write individual Send/Recv pairs.

- **Scatter:** the root splits its send buffer into size equal blocks of sendcount elements. Block i (elements i·sendcount ... (i+1)·sendcount−1) is delivered to rank i, including the root itself.
- **Gather:** the inverse operation. Every rank sends sendcount elements; the root stores the block from rank i at position i·recvcount of its receive buffer, so the data is rebuilt in rank order.

