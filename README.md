# RAG Document Assistant

A Java-based web application for searching information and generating answers based on uploaded documents using Retrieval-Augmented Generation (RAG).

## Overview

RAG Document Assistant allows users to upload documents and ask questions about their content.

The application combines semantic search with Large Language Models (LLMs) to provide context-aware answers based on information extracted from uploaded files.

Instead of sending entire documents to an AI model, the application retrieves relevant text fragments and uses them as context for answer generation.

## How It Works

The application follows a Retrieval-Augmented Generation (RAG) pipeline:

1. **Document Upload** — users upload documents to the application.
2. **Text Extraction** — document content is extracted using Apache Tika.
3. **Text Chunking** — extracted text is split into smaller chunks.
4. **Embedding Generation** — each chunk is converted into a vector representation using an embedding model.
5. **Vector Storage** — embeddings and associated metadata are stored in PostgreSQL with the pgvector extension.
6. **Semantic Search** — user queries are converted into embeddings and used to retrieve relevant document chunks.
7. **Answer Generation** — retrieved context is passed to a Large Language Model (LLM), which generates an answer to the user's question.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Primary programming language |
| Spring Boot | Backend development and REST API |
| Spring AI | Integration with AI models and RAG components |
| PostgreSQL | Relational database |
| pgvector | Vector storage and similarity search |
| Apache Tika | Text extraction from documents |
| Maven | Dependency management and build automation |
| Docker | Containerization and environment setup |
| HTML, CSS, JavaScript | Frontend development |

## Architecture

The application consists of the following main components:

- **Frontend** — provides the user interface for document uploads and interaction with the assistant.
- **Backend** — handles business logic, document processing, API requests, and communication with external AI services.
- **Vector Database** — stores document embeddings and performs semantic similarity searches.
- **Embedding Model** — converts text and user queries into vector representations.
- **Large Language Model (LLM)** — generates responses using the retrieved document context.

## Project Status

This project is currently under development as part of a university internship.

---
