# queuectl-background-job-system
A lightweight, CLI-based background job queue system built in Java.
queuectl lets you enqueue jobs, manage worker processes, retry failed jobs with exponential backoff, and automatically move permanently failed tasks to a Dead Letter Queue (DLQ).

---

## 1. Setup Instructions
#### - Install Java 17, Maven, MySQL 8+.
#### - Import project 
#### - Build the project: "mvn clean package"
#### - Run CLI: "java -jar target/queuectl.jar --help"

---

## 2. Usage Examples
#### - queuectl enqueue "echo hello"
#### - queuectl list
#### - queuectl work
#### - queuectl dlq

---

## 3. Architecture Overview
#### - CLI Layer: Handles commands (enqueue, list, work).
#### - JobService: Manages job creation, updates, retry counters.
#### - WorkerService: Pulls pending jobs, executes them, applies backoff.
#### - BackoffService: Uses exponential backoff.
#### - Database: MySQL stores job states, attempts, DLQ, config values.
#### - Lifecycle: eued → running → success / retry → dlq.

---

## 4. Assumptions & Trade-offs
#### - Command execution uses Java ProcessBuilder.
#### - No distributed workers — local only.
#### - Backoff and max retries are read from the config table.
#### - Minimal error handling to keep assignment concise.

---

## 5. Testing Instructions
#### - Enqueue multiple jobs and verify they appear in the jobs table.
#### - Run worker and confirm transitions: queued → running → success.
#### - Force a failing command to test retries + DLQ.
#### - Validate retry timing matches exponential backoff.
#### - Check DLQ entry is created after max retries.