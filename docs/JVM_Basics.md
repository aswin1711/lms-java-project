# JVM Basics

## JDK, JRE, and JVM

### JDK (Java Development Kit)
- Complete development environment for Java
- Includes compiler (javac), debugger, and other development tools
- Contains JRE + development tools

### JRE (Java Runtime Environment)
- Runtime environment needed to run Java applications
- Includes JVM + core libraries
- End users need JRE to run Java programs

### JVM (Java Virtual Machine)
- Executes Java bytecode
- Platform-specific (different for Windows, Linux, Mac)
- Provides memory management and garbage collection

## Bytecode
Bytecode is the intermediate form of Java code that gets generated when you compile Java source code (.java files) using javac. This bytecode (.class files) is platform-independent and can run on any system with a JVM installed.

## "Write Once, Run Anywhere" (WORA)
This principle means that Java code written and compiled on one platform can run on any other platform without modification. The Java source code is compiled into platform-independent bytecode, which can then be executed by the JVM on any operating system. This portability is achieved because each platform has its own JVM implementation that translates the bytecode into platform-specific machine code.