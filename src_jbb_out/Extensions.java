import java.util.List;
import java.io.*;
import java.util.*;
import java.util.stream.*;
import java.util.regex.Pattern;
import java.nio.file.Path;

public class Extensions {
    public static int len(String s) {
        return s.length();
    }
    public static <T> int len(Iterable<T> v) {
        var c = 0;
        for (var x : LangUtil.asIterable(v)) { ++ c; }
        return c;
    }
    public static <T> int len(Collection<T> v) {
        return v.size();
    }
    public static <K, V> int len(Map<K, V> m) {
        return m.size();
    }
    public static <T> int len(T[] v) {
        return v.length;
    }
    public static int len(byte[] v) {
        return v.length;
    }
    public static int len(short[] v) {
        return v.length;
    }
    public static int len(int[] v) {
        return v.length;
    }
    public static int len(long[] v) {
        return v.length;
    }
    public static int len(float[] v) {
        return v.length;
    }
    public static int len(double[] v) {
        return v.length;
    }
    public static int len(char[] v) {
        return v.length;
    }
    public static int len(boolean[] v) {
        return v.length;
    }
    public static char operGetIndex(String s, int i) {
        i = LangUtil.indexConvert(i, s.length());
        return s.charAt(i);
    }
    public static <T> T operGetIndex(T[] v, int i) {
        i = LangUtil.indexConvert(i, v.length);
        return v[i];
    }
    public static byte operGetIndex(byte[] v, int i) {
        i = LangUtil.indexConvert(i, v.length);
        return v[i];
    }
    public static short operGetIndex(short[] v, int i) {
        i = LangUtil.indexConvert(i, v.length);
        return v[i];
    }
    public static int operGetIndex(int[] v, int i) {
        i = LangUtil.indexConvert(i, v.length);
        return v[i];
    }
    public static long operGetIndex(long[] v, int i) {
        i = LangUtil.indexConvert(i, v.length);
        return v[i];
    }
    public static float operGetIndex(float[] v, int i) {
        i = LangUtil.indexConvert(i, v.length);
        return v[i];
    }
    public static double operGetIndex(double[] v, int i) {
        i = LangUtil.indexConvert(i, v.length);
        return v[i];
    }
    public static char operGetIndex(char[] v, int i) {
        i = LangUtil.indexConvert(i, v.length);
        return v[i];
    }
    public static boolean operGetIndex(boolean[] v, int i) {
        i = LangUtil.indexConvert(i, v.length);
        return v[i];
    }
    public static <T> T operGetIndex(List<T> v, int i) {
        i = LangUtil.indexConvert(i, v.size());
        return v.get(i);
    }
    public static <TK, TV> TV operGetIndex(Map<TK, TV> v, TK key) {
        return v.get(key);
    }
    public static <T> T operSetIndex(T[] v, int i, T value) {
        i = LangUtil.indexConvert(i, v.length);
        return v[i] = value;
    }
    public static byte operSetIndex(byte[] v, int i, byte value) {
        i = LangUtil.indexConvert(i, v.length);
        return v[i] = value;
    }
    public static byte operSetIndex(byte[] v, int i, int value) {
        return operSetIndex(v, i, ((byte) value));
    }
    public static short operSetIndex(short[] v, int i, short value) {
        i = LangUtil.indexConvert(i, v.length);
        return v[i] = value;
    }
    public static short operSetIndex(short[] v, int i, int value) {
        return operSetIndex(v, i, ((short) value));
    }
    public static int operSetIndex(int[] v, int i, int value) {
        i = LangUtil.indexConvert(i, v.length);
        return v[i] = value;
    }
    public static long operSetIndex(long[] v, int i, long value) {
        i = LangUtil.indexConvert(i, v.length);
        return v[i] = value;
    }
    public static float operSetIndex(float[] v, int i, float value) {
        i = LangUtil.indexConvert(i, v.length);
        return v[i] = value;
    }
    public static double operSetIndex(double[] v, int i, double value) {
        i = LangUtil.indexConvert(i, v.length);
        return v[i] = value;
    }
    public static char operSetIndex(char[] v, int i, char value) {
        i = LangUtil.indexConvert(i, v.length);
        return v[i] = value;
    }
    public static char operSetIndex(char[] v, int i, int value) {
        return operSetIndex(v, i, ((char) value));
    }
    public static boolean operSetIndex(boolean[] v, int i, boolean value) {
        i = LangUtil.indexConvert(i, v.length);
        return v[i] = value;
    }
    public static <T> T operSetIndex(List<T> v, int i, T value) {
        i = LangUtil.indexConvert(i, v.size());
        v.set(i, value);
        return value;
    }
    public static <TK, TV> TV operSetIndex(Map<TK, TV> v, TK key, TV value) {
        v.put(key, value);
        return value;
    }
    public static <T> void operDel(Collection<T> value) {
        value.clear();
    }
    public static <K, V> void operDel(Map<K, V> value) {
        value.clear();
    }
    public static <T> void operDel(List<T> v, int i) {
        v.remove(LangUtil.indexConvert(i, v.size()));
    }
    public static <K, V> void operDel(Map<K, V> v, K key) {
        v.remove(key);
    }
    public static boolean operEq(String a, String b) {
        if (LangUtil.isTruthy(a == null)) { return b == null; }
        return a.equals(b);
    }
    public static boolean operEq(Object a, Object b) {
        if (LangUtil.isTruthy(a == null)) { return b == null; }
        return a.equals(b);
    }
    public static boolean operIn(char c, String s) {
        return !((boolean) Extensions.operEq(s.indexOf(c), Extensions.operUnarySub(1)));
    }
    public static boolean operIn(String part, String s) {
        return !((boolean) Extensions.operEq(s.indexOf(part), Extensions.operUnarySub(1)));
    }
    public static boolean operIn(Object o, List lst) {
        return lst.contains(o);
    }
    public static boolean operIn(Object o, Object[] lst) {
        return Arrays.stream(lst).anyMatch(x -> Extensions.operEq(x, o));
    }
    public static boolean operIn(Object o, Set s) {
        return s.contains(o);
    }
    public static boolean operIn(Object o, Map m) {
        return m.containsKey(o);
    }
    public static boolean operIn(int n, LangUtil . IntRange range) {
        var a = range.start;
        var b = range.stop;
        var s = range.step;
        if (LangUtil.isTruthy(Extensions.operGt(s, 0))) { return (LangUtil.isTruthy(Extensions.operGe(n, a))) ? ((LangUtil.isTruthy(Extensions.operLt(n, b))) ? (Extensions.operEq(Extensions.operMod((Extensions.operSub(n, a)), s), 0)) : (Extensions.operLt(n, b))) : (Extensions.operGe(n, a)); }
        if (LangUtil.isTruthy(Extensions.operLt(s, 0))) { return (LangUtil.isTruthy(Extensions.operLe(n, a))) ? ((LangUtil.isTruthy(Extensions.operGt(n, b))) ? (Extensions.operEq(Extensions.operMod((Extensions.operSub(n, a)), s), 0)) : (Extensions.operGt(n, b))) : (Extensions.operLe(n, a)); }
        return Extensions.operEq(n, a);
    }
    public static boolean operIn(int n, LangUtil . LongRange range) {
        var a = range.start;
        var b = range.stop;
        var s = range.step;
        if (LangUtil.isTruthy(Extensions.operGt(s, 0))) { return (LangUtil.isTruthy(Extensions.operGe(n, a))) ? ((LangUtil.isTruthy(Extensions.operLt(n, b))) ? (Extensions.operEq(Extensions.operMod((Extensions.operSub(n, a)), s), 0)) : (Extensions.operLt(n, b))) : (Extensions.operGe(n, a)); }
        if (LangUtil.isTruthy(Extensions.operLt(s, 0))) { return (LangUtil.isTruthy(Extensions.operLe(n, a))) ? ((LangUtil.isTruthy(Extensions.operGt(n, b))) ? (Extensions.operEq(Extensions.operMod((Extensions.operSub(n, a)), s), 0)) : (Extensions.operGt(n, b))) : (Extensions.operLe(n, a)); }
        return Extensions.operEq(n, a);
    }
    public static boolean operIn(int n, LangUtil . DoubleRange range) {
        var a = range.start;
        var b = range.stop;
        var s = range.step;
        if (LangUtil.isTruthy(Extensions.operGt(s, 0))) { return (LangUtil.isTruthy(Extensions.operGe(n, a))) ? ((LangUtil.isTruthy(Extensions.operLt(n, b))) ? (Extensions.operEq(Extensions.operMod((Extensions.operSub(n, a)), s), 0)) : (Extensions.operLt(n, b))) : (Extensions.operGe(n, a)); }
        if (LangUtil.isTruthy(Extensions.operLt(s, 0))) { return (LangUtil.isTruthy(Extensions.operLe(n, a))) ? ((LangUtil.isTruthy(Extensions.operGt(n, b))) ? (Extensions.operEq(Extensions.operMod((Extensions.operSub(n, a)), s), 0)) : (Extensions.operGt(n, b))) : (Extensions.operLe(n, a)); }
        return Extensions.operEq(n, a);
    }
    public static boolean operGt(int a, int b) {
        return a > b;
    }
    public static boolean operGt(long a, long b) {
        return a > b;
    }
    public static boolean operGt(double a, double b) {
        return a > b;
    }
    public static boolean operLt(int a, int b) {
        return a < b;
    }
    public static boolean operLt(long a, long b) {
        return a < b;
    }
    public static boolean operLt(double a, double b) {
        return a < b;
    }
    public static boolean operGe(int a, int b) {
        return a >= b;
    }
    public static boolean operGe(long a, long b) {
        return a >= b;
    }
    public static boolean operGe(double a, double b) {
        return a >= b;
    }
    public static boolean operLe(int a, int b) {
        return a <= b;
    }
    public static boolean operLe(long a, long b) {
        return a <= b;
    }
    public static boolean operLe(double a, double b) {
        return a <= b;
    }
    public static int operOr(int a, int b) {
        return a | b;
    }
    public static long operOr(long a, long b) {
        return a | b;
    }
    public static boolean operOr(boolean a, boolean b) {
        return (LangUtil.isTruthy(a)) ? (a) : (b);
    }
    public static <T> List<T> operOr(List<T> a, List<T> b) {
        var res = new ArrayList<T>(a);
        for (var x : LangUtil.asIterable(b)) { if (LangUtil.isTruthy(!((boolean) Extensions.operIn(x, res)))) { res.add(x); } }
        return res;
    }
    public static <T> List<T> operOr(T[] a, T[] b) {
        var res = new ArrayList<T>();
        for (var x : LangUtil.asIterable(a)) { res.add(x); }
        for (var x : LangUtil.asIterable(b)) { if (LangUtil.isTruthy(!((boolean) Extensions.operIn(x, res)))) { res.add(x); } }
        return res;
    }
    public static int operXor(int a, int b) {
        return a ^ b;
    }
    public static long operXor(long a, long b) {
        return a ^ b;
    }
    public static boolean operXor(boolean a, boolean b) {
        return !((boolean) Extensions.operEq(a, b));
    }
    public static <T> List<T> operXor(List<T> a, List<T> b) {
        var res = new ArrayList<T>();
        for (var x : LangUtil.asIterable(a)) { if (LangUtil.isTruthy(!((boolean) Extensions.operIn(x, b)))) { res.add(x); } }
        for (var y : LangUtil.asIterable(b)) { if (LangUtil.isTruthy(!((boolean) Extensions.operIn(y, a)))) { res.add(y); } }
        return res;
    }
    public static <T> List<T> operXor(T[] a, T[] b) {
        var res = new ArrayList<T>();
        for (var x : LangUtil.asIterable(a)) { if (LangUtil.isTruthy(!((boolean) Extensions.operIn(x, b)))) { res.add(x); } }
        for (var y : LangUtil.asIterable(b)) { if (LangUtil.isTruthy(!((boolean) Extensions.operIn(y, a)))) { res.add(y); } }
        return res;
    }
    public static int operAnd(int a, int b) {
        return a & b;
    }
    public static long operAnd(long a, long b) {
        return a & b;
    }
    public static boolean operAnd(boolean a, boolean b) {
        return (LangUtil.isTruthy(a)) ? (b) : (a);
    }
    public static <T> List<T> operAnd(List<T> a, List<T> b) {
        var res = new ArrayList<T>();
        for (var x : LangUtil.asIterable(a)) { if (LangUtil.isTruthy((Extensions.operIn(x, b)))) { res.add(x); } }
        return res;
    }
    public static <T> List<T> operAnd(T[] a, T[] b) {
        var res = new ArrayList<T>();
        for (var x : LangUtil.asIterable(a)) { if (LangUtil.isTruthy((Extensions.operIn(x, b)))) { res.add(x); } }
        return res;
    }
    public static int operBitNot(int a) {
        return ~a;
    }
    public static long operBitNot(long a) {
        return ~a;
    }
    public static boolean operBitNot(boolean a) {
        return !LangUtil.isTruthy(a);
    }
    public static int operUnaryAdd(int a) {
        return a;
    }
    public static long operUnaryAdd(long a) {
        return a;
    }
    public static double operUnaryAdd(double a) {
        return a;
    }
    public static int operUnarySub(int a) {
        return -a;
    }
    public static long operUnarySub(long a) {
        return -a;
    }
    public static double operUnarySub(double a) {
        return -a;
    }
    public static int operAdd(int a, int b) {
        return a + b;
    }
    public static long operAdd(long a, long b) {
        return a + b;
    }
    public static double operAdd(double a, double b) {
        return a + b;
    }
    public static String operAdd(String a, Object b) {
        return a + b;
    }
    public static String operAdd(Object a, String b) {
        return a + b;
    }
    public static String operAdd(String a, String b) {
        return a + b;
    }
    public static <T> ArrayList<T> operAdd(List<T> a, List<T> b) {
        var copy = new ArrayList<>(a);
        copy.addAll(b);
        return copy;
    }
    public static int operSub(int a, int b) {
        return a - b;
    }
    public static long operSub(long a, long b) {
        return a - b;
    }
    public static double operSub(double a, double b) {
        return a - b;
    }
    public static int operMul(int a, int b) {
        return a * b;
    }
    public static long operMul(long a, long b) {
        return a * b;
    }
    public static double operMul(double a, double b) {
        return a * b;
    }
    public static String operMul(String a, int b) {
        if (LangUtil.isTruthy(Extensions.operLt(b, 0))) {
            return new StringBuilder(a).reverse().toString().repeat(Extensions.operUnarySub(b));
        }
        return a.repeat(b);
    }
    public static String operMul(int a, String b) {
        return operMul(b, a);
    }
    public static int operDiv(int a, int b) {
        return a / b;
    }
    public static long operDiv(long a, long b) {
        return a / b;
    }
    public static double operDiv(double a, double b) {
        return a / b;
    }
    public static String operDiv(String a, String b) {
        return "" + Path.of(a).resolve(b);
    }
    public static int operMod(int a, int b) {
        return a % b;
    }
    public static long operMod(long a, long b) {
        return a % b;
    }
    public static double operMod(double a, double b) {
        return a % b;
    }
    public static boolean operMod(String a, String b) {
        if (LangUtil.isTruthy((LangUtil.isTruthy(a == null)) ? (a == null) : (b == null))) { return a == b; }
        return a.matches("(?s)" + Pattern.quote(b).replace("*", "\\E.*\\Q"));
    }
    public static int operShl(int a, int b) {
        return a << b;
    }
    public static long operShl(long a, long b) {
        return a << b;
    }
    public static String operShl(String a, String b) {
        return Extensions.operAdd(a, b);
    }
    public static <T> T[] operShl(T[] arr, T elem) {
        var copy = Arrays.copyOf(arr, Extensions.operAdd(arr.length, 1));
        Extensions.operSetIndex(copy, arr.length, elem);
        return copy;
    }
    public static <T> List<T> operShl(List<T> c, T elem) {
        c.add(elem);
        return c;
    }
    public static <T> T[] operShl(int count, T[] arr) {
        return Arrays.copyOfRange(arr, count, arr.length);
    }
    public static <T> List<T> operShl(int count, List<T> arr) {
        arr.subList(0, count).clear();
        return arr;
    }
    public static int operShr(int a, int b) {
        return a >> b;
    }
    public static long operShr(long a, long b) {
        return a >> b;
    }
    public static String operShr(String a, String b) {
        return Extensions.operAdd(b, a);
    }
    public static <T> T[] operShr(T elem, T[] arr) {
        var copy = Arrays.copyOf(arr, Extensions.operAdd(arr.length, 1));
        Extensions.operSetIndex(copy, 0, elem);
        return copy;
    }
    public static <T> List<T> operShr(T elem, List<T> c) {
        c.add(elem);
        return c;
    }
    public static <T> T[] operShr(T[] arr, int count) {
        return Arrays.copyOf(arr, Extensions.operSub(arr.length, count));
    }
    public static <T> List<T> operShr(List<T> arr, int count) {
        arr.subList(Extensions.operSub(arr.size(), count), arr.size()).clear();
        return arr;
    }
    public static <T> T[] operUshl(T[] arr, int amount) {
        var size = Extensions.len(arr);
        var copy = Arrays.copyOf(arr, size);
        amount = Extensions.operMod(amount, (size));
        _l1:{for (var i : LangUtil.asIterable(LangUtil.range(0, size, null))) {
            Extensions.operSetIndex(copy, i, Extensions.operGetIndex(arr, Extensions.operMod((Extensions.operAdd(i, amount)), size)));
        }}
        return copy;
    }
    public static <T> List<T> operUshl(List<T> arr, int amount) {
        var size = Extensions.len(arr);
        var copy = new ArrayList<T>(arr);
        amount = Extensions.operMod(amount, (size));
        _l1:{for (var i : LangUtil.asIterable(LangUtil.range(0, size, null))) {
            copy.set(i, Extensions.operGetIndex(arr, Extensions.operMod((Extensions.operAdd(i, amount)), size)));
        }}
        return copy;
    }
    public static int operUshr(int a, int b) {
        return a >>> b;
    }
    public static long operUshr(long a, long b) {
        return a >>> b;
    }
    public static <T> T[] operUshr(T[] arr, int amount) {
        var size = Extensions.len(arr);
        var copy = Arrays.copyOf(arr, size);
        amount = Extensions.operMod(amount, (size));
        _l1:{for (var i : LangUtil.asIterable(LangUtil.range(0, size, null))) {
            Extensions.operSetIndex(copy, i, Extensions.operGetIndex(arr, Extensions.operSub(i, amount)));
        }}
        return copy;
    }
    public static <T> List<T> operUshr(List<T> arr, int amount) {
        var size = Extensions.len(arr);
        var copy = new ArrayList<T>(arr);
        amount = Extensions.operMod(amount, (size));
        _l1:{for (var i : LangUtil.asIterable(LangUtil.range(0, size, null))) {
            copy.set(i, Extensions.operGetIndex(arr, Extensions.operSub(i, amount)));
        }}
        return copy;
    }
}

