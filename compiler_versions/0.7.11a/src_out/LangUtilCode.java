import java.io.*;
import java.util.*;

public class LangUtilCode {
    public static CompResult get() {
        return Compiler.compileFile("LangUtil", """
use java.lang.reflect.*
use java.util.function.*;
use java.util.stream.*

class Null
    ...

public static class LangUtil

// print & println
print(object ... args):
    System.out.print(string.valueOf(x)) for x in args

println(object ... args):
    System.out.print(string.valueOf(x)) for x in args
    System.out.println("")

// exit
exit(int code):
    System.exit(code)

exit:
    System.exit(0)

// nullCheck
[T, R] R nullCheck(T value, Function[T, R] func):
    ret func.apply(value) if value != null else null

[T] statNullCheck(T value, Consumer[T] cons):
    cons.accept(value) if value != null

// random
double random:
    inline(return Math.random();)

double random(double max):
    inline(return Math.random() * max;)

double random(double min, double max):
    if min > max
        temp = min
        min = max
        max = temp
    inline(return min + Math.random() * (max - min);)

[T] T random(List[T] choices):
    ret null if not choices
    inline(return choices.get((int) (Math.random() * choices.size()));)

[T] T random(T[] choices):
    ret null if not choices
    inline(return choices[(int) (Math.random() * choices.length)];)

[T] T random(Iterable[T] choices):
    ret null if not choices
    ret random(choices.iterator())

[T] T random(Iterator[T] choices):
    ret null if choices is null or not choices.hasNext()
    res = choices.next()
    count = 1

    while choices.hasNext()
        item = choices.next()
        res = item if random(++count) < 1

    ret res

[K, V] K random(Map[K, V] choices):
    ret null if choices is null
    ret random(choices.keySet())

// round
double round(double v, int places):
    inline(return Math.round(v * Math.pow(10, places)) / Math.pow(10, places);)

double round(double v):
    inline(return Math.round(v);)

// roundstr
string roundstr(double v, int places):
    return string.format("%." + places + "f", v)

string roundstr(double v):
    return string.format("%f", v)

// listOf
@SafeVarargs
[T] ArrayList[T] listOf(T ... args):
    return ArrayList[.](Arrays.asList(args))

@SafeVarargs
inline(public static <K, V> HashMap<K, V> mapOf(Map.Entry<K, V>... entries))
    result = HashMap[K, V]()
    result.put(entry.getKey(), entry.getValue()) for entry in entries
    ret result

// arrstream
[T] Stream[T] arrstream(T[] v):
    ret Arrays.stream(v)

[T] Stream[T] arrstream(Iterable[T] v):
    ret StreamSupport.stream(v.spliterator(), false)

[T] Stream[T] arrstream(Iterator[T] v):
    ret StreamSupport.stream(
        Spliterators.spliteratorUnknownSize(v, Spliterator.ORDERED),
        false)

[TK, TV] Stream[Map.Entry[TK, TV]] arrstream(Map[TK, TV] v):
    ret arrstream(v.entrySet())

// min
[T extends Comparable[? super T]] T min(T[] v):
    ret arrstream(v).min(Comparator.naturalOrder()).orElse(null)

[T extends Comparable[? super T]] T min(Iterable[T] v):
    ret arrstream(v).min(Comparator.naturalOrder()).orElse(null)

[TK, TV extends Comparable[? super TV]] TK min(Map[TK, TV] v):
    ret (v.entrySet().stream()
        .min(Map.Entry.comparingByValue())
        .map(inline(Map.Entry::getKey))
        .orElse(null)
    )

// max
[T extends Comparable[? super T]] T max(T[] v):
    ret arrstream(v).max(Comparator.naturalOrder()).orElse(null)

[T extends Comparable[? super T]] T max(Iterable[T] v):
    ret arrstream(v).max(Comparator.naturalOrder()).orElse(null)

[TK, TV extends Comparable[? super TV]] TK max(Map[TK, TV] v):
    ret (v.entrySet().stream()
        .max(Map.Entry.comparingByValue())
        .map(inline(Map.Entry::getKey))
        .orElse(null)
    )

// sum
int sum(int[] v):
    ret Arrays.stream(v).sum()

int sum(Iterable[Int] v, int ... ignore):
    ret arrstream(v).mapToInt(inline(Integer::intValue)).sum()

int sum(Iterator[Int] v, int ... ignore):
    ret arrstream(v).mapToInt(inline(Integer::intValue)).sum()

long sum(long[] v):
    ret Arrays.stream(v).sum()

long sum(Iterable[Long] v, long ... ignore):
    ret arrstream(v).mapToLong(inline(Long::longValue)).sum()

long sum(Iterator[Long] v, long ... ignore):
    ret arrstream(v).mapToLong(inline(Long::longValue)).sum()

double sum(double[] v):
    ret Arrays.stream(v).sum()

double sum(Iterable[Double] v, double ... ignore):
    ret arrstream(v).mapToDouble(inline(Double::doubleValue)).sum()

double sum(Iterator[Double] v, double ... ignore):
    ret arrstream(v).mapToDouble(inline(Double::doubleValue)).sum()

string sum(string[] v):
    ret arrstream(v).collect(Collectors.joining())

string sum(Iterable[String] v, string ... ignore):
    ret arrstream(v).collect(Collectors.joining())

string sum(Iterator[String] v, string ... ignore):
    ret arrstream(v).collect(Collectors.joining())

// none
[T] bool none(T[] v):
    ret false if _ for v
    ret true

[T] bool none(Iterable[T] v, int ... ignore):
    ret false if _ for v
    ret true

[T] bool none(Iterator[T] v, int ... ignore):
    ret false if _ for v
    ret true

// any
[T] bool any(T[] v):
    ret true if _ for v
    ret false

[T] bool any(Iterable[T] v, int ... ignore):
    ret true if _ for v
    ret false

[T] bool any(Iterator[T] v, int ... ignore):
    ret true if _ for v
    ret false

// all
[T] bool all(T[] v):
    ret false if !_ for v
    ret true

[T] bool all(Iterable[T] v, int ... ignore):
    ret false if !_ for v
    ret true

[T] bool all(Iterator[T] v, int ... ignore):
    ret false if !_ for v
    ret true

// isTruthy
bool isTruthy(bool v):
    ret v

bool isTruthy(int v):
    ret v != 0

bool isTruthy(double v):
    ret v != 0

bool isTruthy(string v):
    ret false if v is null
    inline(return !v.isEmpty();)

[T] bool isTruthy(T[] v):
    ret false if v is null
    inline(return v.length > 0;)

[T] bool isTruthy(Collection[T] v):
    ret false if v is null
    inline(return !v.isEmpty();)

[K, V] bool isTruthy(Map[K, V] v):
    ret false if v is null
    inline(return !v.isEmpty();)

bool isTruthy(object v):
    inline(
        if (v instanceof Boolean x) return x;
        if (v instanceof Byte || v instanceof Short || v instanceof Integer || v instanceof Long || v instanceof Float || v instanceof Double)
            return ((Number) v).doubleValue() != 0;
        if (v != null && v.getClass().isArray()) return Array.getLength(v) > 0;
        if (v instanceof String x) return x == null ? false : !x.isEmpty();
        if (v instanceof Collection x) return x == null ? false : !x.isEmpty();
        if (v instanceof Map x) return x == null ? false : !x.isEmpty();
        return v != null;
    )

// asIterable
[T] T[] asIterable(T[] v):
    ret v

Iterable[Int] asIterable(int n):
    ret () -> range(0, n, 1)

[T] Iterable[T] asIterable(Iterable[T] v):
    ret v

[T] Iterable[T] asIterable(Iterator[T] v):
    ret IteratorToIterable[T](v)

[TK, TV] Set[TK] asIterable(Map[TK, TV] v):
    ret v.keySet()

char[] asIterable(string s):
    ret s.toCharArray()

// slice (string)
string slice(string s, int start, int end, int step):
    ret "" if s is null or step == 0
    start = sliceIndex(start, s.length(), step)
    end = sliceIndex(end, s.length(), step)

    if step == 1
        return s.substring(start, Math.max(start, end))

    newStr = ""
    inline(for (long i = start; step > 0 ? (i < end) : (i > end); i += step))
        newStr += s.charAt(i as int)
    ret newStr

string slice(string s, Null start, Null end, int step):
    ret "" if s is null
    return slice(s, step > 0 ? 0 : s.length() - 1, step > 0 ? s.length() : -s.length() - 1, step)

string slice(string s, Null start, int end, int step):
    ret "" if s is null
    return slice(s, step > 0 ? 0 : s.length() - 1, end, step)

string slice(string s, int start, Null end, int step):
    ret "" if s is null
    return slice(s, start, step > 0 ? s.length() : -s.length() - 1, step)

// slice (List)
[T] ArrayList[T] slice(List[T] v, int start, int end, int step):
    ret ArrayList[T]() if v is null or step == 0
    start = sliceIndex(start, v.size(), step)
    end = sliceIndex(end, v.size(), step)

    lst = ArrayList[T]()
    inline(for (long i = start; step > 0 ? (i < end) : (i > end); i += step))
        lst.add(v.get(i as int))
    ret lst

[T] ArrayList[T] slice(List[T] v, Null start, Null end, int step):
    ret ArrayList[T]() if v is null
    return slice(v, step > 0 ? 0 : v.size() - 1, step > 0 ? v.size() : -v.size() - 1, step)

[T] ArrayList[T] slice(List[T] v, Null start, int end, int step):
    ret ArrayList[T]() if v is null
    return slice(v, step > 0 ? 0 : v.size() - 1, end, step)

[T] ArrayList[T] slice(List[T] v, int start, Null end, int step):
    ret ArrayList[T]() if v is null
    return slice(v, start, step > 0 ? v.size() : -v.size() - 1, step)

// slice (array)
[T] ArrayList[T] slice(T[] v, int start, int end, int step):
    ret ArrayList[T]() if v is null or step == 0
    start = sliceIndex(start, v.length, step)
    end = sliceIndex(end, v.length, step)

    lst = ArrayList[T]()
    inline(for (long i = start; step > 0 ? (i < end) : (i > end); i += step))
        lst.add(v[i as int])
    ret lst

[T] ArrayList[T] slice(T[] v, Null start, Null end, int step):
    ret ArrayList[T]() if v is null
    return slice(v, step > 0 ? 0 : v.length - 1, step > 0 ? v.length : -v.length - 1, step)

[T] ArrayList[T] slice(T[] v, Null start, int end, int step):
    ret ArrayList[T]() if v is null
    return slice(v, step > 0 ? 0 : v.length - 1, end, step)

[T] ArrayList[T] slice(T[] v, int start, Null end, int step):
    ret ArrayList[T]() if v is null
    return slice(v, start, step > 0 ? v.length : -v.length - 1, step)

// sliceIndex (helper function)
int sliceIndex(int index, int size, int step):
    index = indexConvert(index, size)
    low = -1 if step < 0 else 0
    high = size - 1 if step < 0 else size
    ret Math.max(low, Math.min(index, high))

// indexConvert (helper function)
int indexConvert(int index, int size):
    index += size if index < 0
    return index

// range (int)
IntRange range(int start, int stop, int step):
    return new IntRange(start, stop, step)

IntRange range(int start, Null stop, Null step):
    return range(start, Int.MAX_VALUE, 1)

IntRange range(int start, Null stop, int step):
    return range(start, step > 0 ? Int.MAX_VALUE : Int.MIN_VALUE, step)

IntRange range(int start, int stop, Null step):
    return range(start, stop, start < stop ? 1 : -1)

// range (long)
LongRange range(long start, long stop, long step):
    return new LongRange(start, stop, step)

LongRange range(long start, Null stop, Null step):
    return range(start, Long.MAX_VALUE, 1)

LongRange range(long start, Null stop, long step):
    return range(start, step > 0 ? Long.MAX_VALUE : Long.MIN_VALUE, step)

LongRange range(long start, long stop, Null step):
    return range(start, stop, start < stop ? 1 : -1)

// range (double)
DoubleRange range(double start, double stop, double step):
    return new DoubleRange(start, stop, step)

DoubleRange range(double start, Null stop, Null step):
    return range(start, Double.MAX_VALUE, 1)

DoubleRange range(double start, Null stop, double step):
    return range(start, step > 0 ? Double.MAX_VALUE : Double.MIN_VALUE, step)

DoubleRange range(double start, double stop, Null step):
    return range(start, stop, start < stop ? 1 : -1)

// // range (char) - NOT USED
// CharRange range(char start, char stop, char step):
//     return new CharRange(start, stop, step)

// CharRange range(char start, Null stop, Null step):
//     return range(start, Char.MAX_VALUE, 1)

// CharRange range(char start, Null stop, char step):
//     return range(start, step > 0 ? Char.MAX_VALUE : Char.MIN_VALUE, step)

// CharRange range(char start, char stop, Null step):
//     return range(start, stop, start < stop ? 1 : -1)

// IntRange class
inline(
static class IntRange implements Iterator<Integer> {
    public int start;
    public int stop;
    public int step;
    public int current;

    public IntRange(Integer start, Integer stop, Integer step) {
        this.start = start;
        this.stop = stop;
        this.step = step;
        this.current = start;
    }

    @Override
    public boolean hasNext() {
        if (step > 0 && stop > start)
            return current < stop;
        if (step < 0 && stop < start)
            return current > stop;
        return step == 0;
    }

    @Override
    public Integer next() {
        if (!hasNext())
            throw new NoSuchElementException();

        int value = current;
        current += step;

        return value;
    }
})

// LongRange class
inline(
static class LongRange implements Iterator<Long> {
    public long start;
    public long stop;
    public long step;
    public long current;

    public LongRange(Long start, Long stop, Long step) {
        this.start = start;
        this.stop = stop;
        this.step = step;
        this.current = start;
    }

    @Override
    public boolean hasNext() {
        if (step > 0 && stop > start)
            return current < stop;
        if (step < 0 && stop < start)
            return current > stop;
        return step == 0;
    }

    @Override
    public Long next() {
        if (!hasNext())
            throw new NoSuchElementException();

        long value = current;
        current += step;

        return value;
    }
})

// DoubleRange class
inline(
static class DoubleRange implements Iterator<Double> {
    public double start;
    public double stop;
    public double step;
    public double current;

    public DoubleRange(Double start, Double stop, Double step) {
        this.start = start;
        this.stop = stop;
        this.step = step;
        this.current = start;
    }

    @Override
    public boolean hasNext() {
        if (step > 0 && stop > start)
            return current < stop;
        if (step < 0 && stop < start)
            return current > stop;
        return step == 0;
    }

    @Override
    public Double next() {
        if (!hasNext())
            throw new NoSuchElementException();

        double value = current;
        current += step;

        return value;
    }
})

// Iterator to iterable class
inline(
static class IteratorToIterable<T> implements Iterable<T> {
    private final Iterator<T> iterator;

    public IteratorToIterable(Iterator<T> iterator) {
        if (iterator == null)
            throw new IllegalArgumentException();
        this.iterator = iterator;
    }

    @Override
    public Iterator<T> iterator() {
        return iterator;
    }
})
    """.trim());
    }
}

