# JVM Report

## Java Virtual Machine Architecture

### 1. Class Loader

The Class Loader is responsible for loading class files into the JVM. It follows a hierarchical delegation model:

#### Types of Class Loaders:
- **Bootstrap Class Loader**: Loads core Java classes from `rt.jar` (java.lang, java.util, etc.)
- **Extension Class Loader**: Loads classes from the extensions directory (`jre/lib/ext`)
- **Application Class Loader**: Loads classes from the application classpath

#### Class Loading Process:
1. **Loading**: Reads `.class` file and creates a `Class` object
2. **Linking**:
   - **Verification**: Ensures bytecode is valid and safe
   - **Preparation**: Allocates memory for static variables
   - **Resolution**: Converts symbolic references to direct references
3. **Initialization**: Executes static initializers and static blocks


---

### 2. Runtime Data Areas

The JVM divides memory into several runtime data areas:

#### 2.1 Method Area (Metaspace in Java 8+)
- Stores class-level data: class structures, method code, field data, constants
- Shared among all threads
- Permanent Generation (Java 7) → Metaspace (Java 8+)

**Example:** Class metadata for `Doctor`, `Patient`, and all static variables are stored here.

#### 2.2 Heap
- Stores all objects and instance variables
- Shared among all threads
- Garbage collected
- Divided into:
  - **Young Generation**: Eden Space + Survivor Spaces (S0, S1)
  - **Old Generation**: Long-lived objects
  - **Permanent Generation** (Java 7) / **Metaspace** (Java 8+)

**Example in MediTrack:**
```java
// These objects are created on the heap
Doctor doctor = new Doctor("D001", "Dr. Smith", Specialization.CARDIOLOGY, 1500.0);
Patient patient = new Patient("P001", "John Doe", 30);
```

#### 2.3 Stack
- Each thread has its own stack
- Stores method frames containing:
  - Local variables
  - Partial results
  - Method invocation and return values
- LIFO (Last In, First Out) structure
- Throws `StackOverflowError` if too deep

**Example:**
```java
public void createAppointment() {  // New frame pushed
    String id = "A001";             // Local variable in stack
    Patient p = getPatient("P001"); // Method call creates new frame
}                                   // Frame popped when method returns
```

#### 2.4 PC Register (Program Counter)
- Each thread has its own PC register
- Contains address of currently executing instruction
- If method is native, PC register value is undefined

#### 2.5 Native Method Stack
- Separate stack for native methods (written in C/C++)
- Used by JNI (Java Native Interface)

---

### 3. Execution Engine

The Execution Engine executes bytecode instructions. It consists of:

#### 3.1 Interpreter
- Reads bytecode line by line
- Interprets and executes instructions
- **Advantage**: Quick startup
- **Disadvantage**: Slower execution for repeated code

#### 3.2 JIT Compiler (Just-In-Time)
- Compiles frequently executed bytecode ("hot spots") into native machine code
- Optimizes performance
- **Types**:
  - **C1 Compiler** (Client): Fast compilation, less optimization
  - **C2 Compiler** (Server): Slower compilation, aggressive optimization
  - **Tiered Compilation**: Uses both C1 and C2

**JIT Optimization Techniques:**
- **Inlining**: Replaces method calls with method body
- **Dead Code Elimination**: Removes unreachable code
- **Loop Optimization**: Unrolling, hoisting
- **Escape Analysis**: Stack allocation for non-escaping objects

#### 3.3 Garbage Collector (GC)
- Automatically reclaims memory from unused objects
- **Algorithms**:
  - **Serial GC**: Single-threaded
  - **Parallel GC**: Multiple threads for minor GC
  - **CMS (Concurrent Mark Sweep)**: Low pause times
  - **G1 GC**: Predictable pause times (default in Java 9+)
  - **ZGC**: Ultra-low latency (Java 11+)

**GC Process:**
1. **Mark**: Identify live objects
2. **Sweep**: Remove dead objects
3. **Compact**: Defragment memory (optional)

---

### 4. JIT Compiler vs Interpreter

| Aspect | Interpreter | JIT Compiler |
|--------|-------------|--------------|
| Execution | Line by line | Compiles to native code |
| Speed | Slower for loops | Faster for repeated code |
| Startup | Fast | Slower initially |
| Memory | Less memory | More memory (stores compiled code) |
| Use Case | Short-running programs | Long-running applications |

**How JVM Uses Both:**
1. Initially, bytecode is interpreted
2. JVM profiles code execution
3. Frequently executed methods ("hot spots") are identified
4. JIT compiler compiles hot spots to native code
5. Subsequent executions use compiled native code

**Example:**
```java
// First call: interpreted
// After threshold: JIT compiles to native code
for (int i = 0; i < 10000; i++) {
    calculateBill(appointment);  // Hot spot - will be JIT compiled
}
```

---

### 5. "Write Once, Run Anywhere" (WORA)

Java's platform independence is achieved through:

#### 5.1 Bytecode
- Java source code (`.java`) is compiled to bytecode (`.class`)
- Bytecode is platform-independent intermediate representation
- Same bytecode runs on any JVM

```
Java Source (.java) → Compiler → Bytecode (.class) → JVM → Native Code
```

#### 5.2 JVM Abstraction
- JVM acts as an abstraction layer between bytecode and OS
- Different JVMs for different platforms (Windows, Linux, macOS)
- Each JVM translates bytecode to platform-specific machine code

**Example Workflow:**
```
1. Write: Main.java (Windows)
2. Compile: javac Main.java → Main.class (platform-independent)
3. Run on Windows: java Main (Windows JVM)
4. Run on Linux: java Main (Linux JVM)
5. Run on macOS: java Main (macOS JVM)
```

#### 5.3 Standard Libraries
- Java API is consistent across platforms
- Platform-specific code is handled by JVM
- Developers write code once, without platform-specific logic

**Benefits:**
- ✓ Cross-platform compatibility
- ✓ Reduced development time
- ✓ Wider application reach
- ✓ Lower maintenance costs

**Limitations:**
- ✗ Performance overhead (vs native code)
- ✗ JVM installation required
- ✗ Platform-specific features may not be available

---

## Memory Management in MediTrack

### Stack vs Heap Example:

```java
public void createDoctor() {
    // Stack: method frame, local variables
    String id = "D001";                    // Stack
    int age = 45;                          // Stack (primitive)
    
    // Heap: objects
    Doctor doctor = new Doctor(...);       // Reference in stack, object on heap
    Specialization spec = Specialization.CARDIOLOGY;  // Enum constant in heap
}
```

### Static vs Instance Variables:

```java
public class Doctor {
    private static int totalDoctors = 0;   // Method Area (shared)
    private String name;                    // Heap (per instance)
    private double fee;                     // Heap (per instance)
}
```

---

## Garbage Collection in MediTrack

```java
public void example() {
    Doctor doctor = new Doctor("D001", ...);  // Object created on heap
    doctor = null;                             // Reference removed
    // Doctor object is now eligible for GC
    
    // Explicit GC request (not guaranteed)
    System.gc();
}
```

**GC Eligibility:**
- Object has no references pointing to it
- All references are null or out of scope
- Cyclic references with no external references

---

## Performance Considerations

1. **Object Creation**: Use object pools for frequently created objects
2. **String Handling**: Use `StringBuilder` for concatenation in loops
3. **Collection Sizing**: Initialize collections with appropriate capacity
4. **Primitives vs Objects**: Use primitives when possible (int vs Integer)
5. **Avoid Memory Leaks**: Clear collections, close resources

---

## Conclusion

The JVM provides:
- **Memory Management**: Automatic garbage collection
- **Platform Independence**: WORA through bytecode
- **Performance**: JIT compilation for optimization
- **Security**: Bytecode verification
- **Robustness**: Exception handling, type safety