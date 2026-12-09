# OOP Security Tool — Java Network Port & Service Scanner

A lightweight, console-based **Java Network Port & Service Scanner** built to demonstrate core **Object-Oriented Programming (OOP)** principles in a practical cybersecurity context. The application scans TCP ports on either a local machine or a remote server using Java's `java.net.Socket` API and generates tailored security reports based on the target type and discovered open ports.

---

## Features

- **TCP Port & Range Scanning:** Probes individual ports or an inclusive port range with configurable connection timeouts.
- **Target-Specific Auditing:** Supports scanning both localhost (`127.0.0.1`) and remote IP targets with associated domain names.
- **Service-Aware Security Reporting:** Identifies common open ports (`21` FTP, `22` SSH, `25` SMTP, `53` DNS, `80` HTTP, `443` HTTPS, `3306` MySQL) and prints security advisories for exposed services.
- **Interactive CLI:** Prompts the user to select a scan target type, supply target details, and specify a port range.

---

## Object-Oriented Design & Principles

The codebase is structured around a clean class hierarchy to apply six core OOP principles:

### 1. Encapsulation
- In `SecurityTool`, the fields `TargetIp` and `TimeOut` are declared `private` and accessed through getters and setters (`getTargetIp()`, `setTargetIp()`, `getTimeOut()`, `setTimeOut()`).
- Input validation inside the setters guards object state by throwing an `IllegalArgumentException` if the target IP is `null`/empty or if the timeout is negative.
- The `openports` list (`ArrayList<Integer>`) is marked `protected` so subclasses can inspect discovered ports while hiding it from unrelated external classes.
- `LocalIP` and `RemoteServerTarget` keep their specialized attributes (`OsName` and `DomainName`) `private`.

### 2. Constructors & Constructor Chaining
- `SecurityTool` provides overloaded constructors:
  - `SecurityTool(String TargetIp, int TimeOut)` — validates and initializes the target IP, timeout, and `openports` list.
  - `SecurityTool(String TargetIp)` — chains to the primary constructor via `this(TargetIp, 200)` with a default 200 ms timeout.
- Subclasses delegate base initialization via `super(...)`:
  - `LocalIP(String OsName)` calls `super("127.0.0.1", 100)`.
  - `RemoteServerTarget(String TargetIp, String DomainName)` calls `super(TargetIp, 500)`.

### 3. Method Overloading
- `SecurityTool` overloads the `scan` method to support two scanning modes:
  - `scan(int port)` — tests connectivity to a single TCP port using `Socket.connect(new InetSocketAddress(TargetIp, port), TimeOut)` and records open ports.
  - `scan(int startPort, int endPort)` — scans every port in the inclusive range `[startPort, endPort]` by calling `scan(port)`.

### 4. Inheritance
- `LocalIP` and `RemoteServerTarget` both inherit from `SecurityTool` (`extends SecurityTool`), reusing connection-scanning logic, validation, port storage, and base report printing without duplicating code.

### 5. Method Overriding
- Both subclasses override `generateReport()` (`@Override`) and call `super.generateReport()` before adding target-specific analysis:
  - `LocalIP.generateReport()` prints the OS header and outputs a `[WARNING]` if open local ports are detected, or `[SAFE]` if none are found.
  - `RemoteServerTarget.generateReport()` prints the domain header and inspects each discovered port to emit targeted advisories for ports `21`, `22`, `25`, `53`, `80`, `443`, `3306`, or a general review notice for other open ports.

### 6. Polymorphism
- In `Main.java`, the variable `SecurityTool target;` holds a superclass reference that is instantiated at runtime as either `new LocalIP(os)` or `new RemoteServerTarget(ip, domain)` based on user input.
- Calling `target.generateReport()` dynamically dispatches to the overridden implementation of the actual runtime object.

---

## Project Structure

```text
project-OopSecurityTool/
├── .gitignore
├── README.md
└── src/
    ├── Main.java                 # CLI entry point & polymorphic target dispatch
    ├── SecurityTool.java         # Base scanner class (encapsulation, overloading)
    ├── LocalIP.java              # Localhost target subclass (127.0.0.1)
    └── RemoteServerTarget.java   # Remote server target subclass with service advisories
```

---

## Getting Started

### Prerequisites
- **Java Development Kit (JDK)** 8 or higher (`javac` and `java` available on your `PATH`).

### Compile & Run

1. **Clone the repository:**
   ```bash
   git clone https://github.com/Ziyad-saa/project-OopSecurityTool.git
   cd project-OopSecurityTool
   ```

2. **Compile the Java sources into an `out/` directory:**
   ```bash
   javac -d out src/*.java
   ```

3. **Run the application:**
   ```bash
   java -cp out Main
   ```

### Example Usage

```text
1 = LocalHost, 2 = Remote Server: 1
OS Name: Windows 11
Start Port: 75
End Port: 85
--- Local Host Securty  Report Windows 11 --- 
Target IP: 127.0.0.1
Open Ports: []
[SAFE]--- No open ports found in the scanned range.
```

> **Disclaimer:** This tool is intended for educational purposes and authorized security testing only. Only scan networks and hosts you own or have explicit permission to test.
