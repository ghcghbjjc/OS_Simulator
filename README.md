# Interactive Operating System Simulator

An interactive, GUI-based Operating System Simulator developed in **Java** (built with Eclipse) to demonstrate core OS concepts, resource management, and scheduling algorithms with dynamic user inputs and real-time visual results.

---

## 📋 Features & Modules

This simulator implements eight core Operating System modules, supporting flexible, dynamic datasets without hardcoded item limits:

### 1. CPU Scheduling
* **Algorithms:** First-Come, First-Served (FCFS), Shortest Job First (SJF), Priority Scheduling, and Round Robin (RR).
* **Capabilities:** Accepts a dynamic number of processes (Process ID, Arrival Time, Burst Time, Priority, Time Quantum). Displays the execution order and calculates Waiting Time and Turnaround Time.

### 2. Banker's Algorithm (Deadlock Avoidance)
* **Capabilities:** Supports user-defined process and resource counts. Accepts Allocation, Maximum Demand, and Available matrices. Calculates the **Need** matrix, checks system safety, and outputs a valid **Safe Sequence** if one exists.

### 3. Paging
* **Capabilities:** Simulates page-to-frame mapping and translates logical addresses into physical addresses based on user-configured page/frame sizes.

### 4. Page Replacement
* **Algorithms:** First-In, First-Out (FIFO), Least Recently Used (LRU), and Optimal Page Replacement.
* **Capabilities:** Accepts a variable-length page reference string and customizable frame count. Tracks step-by-step frame changes, total page hits, and page faults.

### 5. Segmentation
* **Capabilities:** Allows users to define custom segment tables (Segment Number, Base Address, Limit). Validates logical addresses and displays either the translated physical address or an out-of-range trap/error.

### 6. Memory Fragmentation
* **Capabilities:** Accepts multiple memory blocks and processes of varying sizes. Demonstrates memory allocation strategies and identifies **internal** and **external fragmentation**.

### 7. Disk Scheduling
* **Algorithms:** FCFS, SSTF, SCAN, C-SCAN, LOOK, C-LOOK *(adjust based on algorithms included in your build)*.
* **Capabilities:** Accepts a variable-length queue of disk track requests, initial head position, and disk boundaries. Outputs the exact head movement sequence and total head movement.

### 8. Multiprogramming
* **Capabilities:** Simulates multiple programs sharing memory and system resources simultaneously, displaying active system status, degree of multiprogramming, and resource/CPU utilization.

---


## 🚀 Getting Started

### Option 1: Run the Windows Executable
No IDE setup required—just download and run the packaged application:
1. Download the `.exe` file from the repository (or the **Releases** section).
2. Ensure you have **Java Runtime Environment (JRE) / JDK 8+** installed on your machine.
3. Double-click the `.exe` file to launch the simulator.

*(Alternatively, you can run the `.jar` file directly via terminal: `java -jar OS-Simulator.jar`)*

### Option 2: Import & Run in Eclipse IDE
1. **Clone the repository:**
   ```bash
   git clone https://github.com
   ```
2. Open **Eclipse IDE**.
3. Go to **File > Import > General > Existing Projects into Workspace**.
4. Browse to the cloned repository folder and click **Finish**.
5. Locate the main class in `src/`, right-click it, and select **Run As > Java Application**.

---

## 📂 Project Structure

```text
├── src/               # Java source code files
├── bin/               # Compiled .class files (if tracked)
├── OS-Simulator.jar   # Runnable JAR archive
├── OS-Simulator.exe   # Windows executable (packaged with Launch4j)
└── README.md          # Project documentation
```

---

## 📸 Screenshots

<img width="932" height="730" alt="{F588F90F-EAD0-4A81-B663-064116BF6083}" src="https://github.com/user-attachments/assets/2838229e-82fe-446b-8ade-e5a104073fba" />
<img width="920" height="722" alt="{D9810A21-E208-4BF1-A3CD-27AF18ABFED3}" src="https://github.com/user-attachments/assets/041abcdf-fcea-48f5-88f2-8749732a03a2" />


---

## 📄 License

This project was developed for academic purposes. Feel free to explore and reference the source code.
