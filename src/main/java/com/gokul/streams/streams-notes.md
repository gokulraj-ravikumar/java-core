# Java Streams Notes

## 01 - Introduction to Streams
A stream is a sequence of elements supporting aggregate operations.
Typical pipeline:
- Source (`list.stream()`, `Stream.of(...)`)
- Intermediate operations (`map`, `filter`, `sorted`)
- Terminal operation (`collect`, `forEach`, `reduce`)

## 02 - Imperative vs Declarative Style
- **Imperative**: You control the loop and mutable state.
- **Declarative/Functional**: You describe transformation steps.

Imperative:

```java
for (String n : names) {
    if (n.length() > 3) {
        result.add(n.toUpperCase());
    }
}
```

Declarative:

```java
List<String> result = names.stream()
    .filter(n -> n.length() > 3)
    .map(String::toUpperCase)
    .toList();
```

## 03 - Creating Streams
Ways to create streams:
- `collection.stream()`
- `Arrays.stream(array)`
- `Stream.of(...)`
- `Stream.iterate(...)`
- `Stream.generate(...)`
- `IntStream.range(...)`, `rangeClosed(...)`

## 04 - Intermediate vs Terminal Operations
- **Intermediate (lazy)**: `map`, `filter`, `distinct`, `sorted`, `skip`, `limit`, `peek`
- **Terminal (executes pipeline)**: `collect`, `forEach`, `count`, `reduce`, `findFirst`, `anyMatch`

## 05 - Mapping and Filtering
- `map`: transform each element
- `filter`: keep matching elements

## 06 - Slicing Streams
- `limit(n)`: first `n` elements
- `skip(n)`: ignore first `n` elements

Pagination pattern:

```java
int page = 2;
int size = 10;
list.stream().skip((long) (page - 1) * size).limit(size)
```

## 07 - Sorting and Unique Elements
- `sorted()` for natural order
- `sorted(comparator)` for custom order
- `distinct()` for unique elements

## 08 - Debugging with peek
Use `peek` for debugging pipelines, not business side effects.

## 09 - Finding Elements and Optional
`findFirst` and `findAny` are **terminal short-circuit operations**.
They return `Optional<T>` because there may be no result.

```java
Optional<String> value = names.stream().filter(n -> n.startsWith("A")).findFirst();
```

## 10 - Simple Reducers
Common terminal reductions:
- `count`
- `min`, `max`
- `anyMatch`, `allMatch`, `noneMatch`

## 11 - Reducing a Stream
`reduce` combines elements into one value.

```java
int sum = numbers.stream().reduce(0, Integer::sum);
```

## 12 - Collectors
Common collectors:
- `Collectors.toList()`
- `Collectors.toSet()`
- `Collectors.joining()`
- `Collectors.groupingBy(...)`
- `Collectors.partitioningBy(...)`

## 13 - Grouping Elements
Group by key using `groupingBy`:

```java
Map<String, List<Employee>> byDept = employees.stream()
    .collect(Collectors.groupingBy(Employee::department));
```

## 14 - Partitioning Elements
Split into two groups using predicate:

```java
Map<Boolean, List<Integer>> parts = numbers.stream()
    .collect(Collectors.partitioningBy(n -> n % 2 == 0));
```

## 15 - Primitive Streams
- `IntStream`, `LongStream`, `DoubleStream`
- Avoid boxing overhead for numeric pipelines
- Useful methods: `sum`, `average`, `summaryStatistics`

## 16 - Summary
- Streams give readable transformation pipelines.
- Prefer stateless, side-effect-free operations.
- Understand operation categories (intermediate vs terminal).
- Use `Optional` handling for safe find operations.
- Use collectors/grouping/partitioning for reporting-style outputs.

## Runnable Files in This Package
- `StreamsBasicsDemo.java`
- `StreamsOperationsDemo.java`
- `StreamsAggregationDemo.java`

