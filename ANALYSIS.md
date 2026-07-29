# Task 2 – ConcurrentModificationException Analysis

## 1. Cause
ConcurrentModificationException occurs when a collection is structurally modified while it is being iterated using an Iterator or enhanced for-loop, except through the Iterator's own remove() method.

## 2. Likely Code Pattern

```java
for (Transaction transaction : transactions) {
    if (transaction.isInvalid()) {
        transactions.remove(transaction);
    }
}
```

## 3. Minimal Fix

```java
Iterator<Transaction> iterator = transactions.iterator();
while (iterator.hasNext()) {
    Transaction transaction = iterator.next();
    if (transaction.isInvalid()) {
        iterator.remove();
    }
}
```
