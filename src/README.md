# Java Servers - Implementation & Load Testing

This project demonstrates implementation and performance evaluation of different Java servers.

Each server was implemented from scratch using Java sockets and then tested using Apache Jmeter to understand scalability limits.

## Implemented Servers
### 1. Single-threaded Server
- Implemented using ServerSocket
- Handles one client at a time

### 2. Multi-threaded Server (Thread per connection)
- Creates a new Thread for every incoming client
- Improves concurrency over Single-threaded Server

### 3. Thread Pool Server
- Implemented using ExecutorService with a fixed thread pool
- Achieved ~386k requests/min on localhost

## Load Testing
- Tool: Apache Jmeter
- Throttled Tests up to 600k/min

