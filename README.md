# MapReduce Desktop Search Engine

A high-performance desktop search engine built using the **MapReduce programming model** to efficiently index and search large collections of local text documents. The project demonstrates how distributed computing concepts such as parallel mapping, reducing, inverted indexing, and concurrent processing can be applied to desktop-scale information retrieval.

---

## Features

- Fast full-text search across local documents
- Parallel document indexing using MapReduce
- Inverted index generation for efficient retrieval
- Multi-threaded execution for improved performance
- Supports indexing of large document collections
- Clean command-line interface
- Modular architecture for easy extension

---

## Architecture

```
                    +----------------------+
                    |   Document Folder    |
                    +----------+-----------+
                               |
                               v
                    +----------------------+
                    | Document Reader      |
                    +----------+-----------+
                               |
                               v
                    +----------------------+
                    |     Mapper Phase     |
                    | Extract Words        |
                    | Generate (word,file) |
                    +----------+-----------+
                               |
                        Intermediate Pairs
                               |
                               v
                    +----------------------+
                    | Shuffle & Sort       |
                    | Group by Word        |
                    +----------+-----------+
                               |
                               v
                    +----------------------+
                    |     Reducer Phase    |
                    | Build Inverted Index |
                    +----------+-----------+
                               |
                               v
                    +----------------------+
                    | Inverted Index Store |
                    +----------+-----------+
                               |
                               v
                    +----------------------+
                    | Search Query Engine  |
                    +----------+-----------+
                               |
                               v
                    Ranked Search Results
```

---

## Technologies Used

- Java
- Java Collections Framework
- Multithreading
- MapReduce Programming Model
- File I/O
- Concurrent Data Structures
- Inverted Indexing
- Object-Oriented Programming

---

## Project Structure

```
MapReduce-Desktop-Search-Engine/
│
├── src/
│   ├── mapper/
│   │     Mapper.java
│   │
│   ├── reducer/
│   │     Reducer.java
│   │
│   ├── index/
│   │     InvertedIndex.java
│   │
│   ├── search/
│   │     SearchEngine.java
│   │
│   ├── parser/
│   │     DocumentParser.java
│   │
│   ├── util/
│   │     FileUtils.java
│   │
│   └── Main.java
│
├── documents/
│
├── index/
│
├── README.md
│
└── LICENSE
```

---

## How It Works

### 1. Document Reading

The system scans all documents from the specified directory.

Example:

```
documents/
    report1.txt
    notes.txt
    article.txt
```

---

### 2. Mapper Phase

Each mapper processes a subset of documents independently.

Input:

```
Machine learning is amazing.
```

Output:

```
(machine, report1)
(learning, report1)
(is, report1)
(amazing, report1)
```

Multiple mapper threads execute simultaneously.

---

### 3. Shuffle & Sort

Intermediate key-value pairs are grouped by word.

Example:

```
machine
    report1
    notes

learning
    report1
    article
```

---

### 4. Reducer Phase

Reducers merge all occurrences into an inverted index.

Example:

```
machine ->
    report1
    notes

learning ->
    report1
    article
```

---

### 5. Search

When a query is entered,

```
machine learning
```

the engine

- tokenizes the query
- looks up the inverted index
- calculates relevance
- ranks matching documents
- displays results

---

## Sample Search

```
Enter Search Query:

distributed systems
```

Output

```
1. report.pdf
   Score : 0.91

2. notes.txt
   Score : 0.84

3. assignment.txt
   Score : 0.72
```

---

## MapReduce Workflow

```
Documents
     │
     ▼
 ┌─────────┐
 │ Mapper  │
 └────┬────┘
      │
      ▼
(word,document)

      │
      ▼
Shuffle & Sort

      │
      ▼
Reducer

      │
      ▼
Inverted Index

      │
      ▼
Search Engine

      │
      ▼
Ranked Results
```

---

## Time Complexity

### Indexing

```
O(N × W)
```

Where

- N = Number of documents
- W = Average words per document

---

### Search

Average

```
O(log M)
```

Where

```
M = Number of unique words
```

---

## Performance Optimizations

- Parallel document processing
- Concurrent mapper execution
- Efficient hash-based inverted index
- Reduced disk I/O
- Memory-efficient token storage
- Fast lookup using HashMaps
- Thread-safe indexing

---

## Applications

- Desktop document search
- Enterprise file indexing
- Local search utilities
- Digital libraries
- Research paper search
- Knowledge management systems

---

## Future Improvements

- GUI using JavaFX or Swing
- PDF and DOCX indexing
- Phrase search
- Wildcard search
- Boolean query support
- Fuzzy search
- Stemming and lemmatization
- Stop-word removal
- TF-IDF ranking
- PageRank-inspired relevance scoring
- Incremental indexing
- Distributed indexing across multiple machines

---

## Learning Outcomes

This project demonstrates practical implementation of:

- MapReduce programming model
- Concurrent programming in Java
- Multithreading
- Synchronization
- Inverted indexing
- Search engine fundamentals
- Information retrieval concepts
- File system processing
- Data structures and algorithms
- Parallel computing

---

## Author

**Arjun I**

B.Tech Electronics and Computer Engineering  
VIT Chennai

---

## License

This project is intended for educational and academic purposes.
