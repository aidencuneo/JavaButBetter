import java.util.List;
import java.io.*;
import java.util.*;

public class Code {
    public static HashMap<String, Integer> hs = (new HashMap<>(Map.ofEntries()));
    public static HashMap<String, Integer> hs2 = (new HashMap<>(Map.ofEntries()));
    public static HashMap<String, Integer> hs3 = (new HashMap<>(Map.ofEntries()));
    public static HashMap<Boolean, Boolean> hs4 = (new HashMap<>(Map.ofEntries()));
    public static HashMap<ArrayList<Boolean>, HashMap<Double, Float>> hs5 = (new HashMap<>(Map.ofEntries()));
    public static String getTitle() {
        var v = (new HashMap<>(Map.ofEntries(Map.entry(0, "what"), Map.entry(5, null))));
        LangUtil.println(v);
        Extensions.operDel(v, 0);
        LangUtil.println(v);
        Extensions.operDel(v);
        LangUtil.println(v);
        return "nothing";
    }
    public static void main(String[] args) {
        LangUtil.println(getTitle());
        LangUtil.println(Extensions.operGetIndex((new HashMap<>(Map.ofEntries(Map.entry(5, (new HashMap<>(Map.ofEntries(Map.entry("a", 1), Map.entry("b", 2), Map.entry("c", 3))))), Map.entry(10, (new HashMap<>(Map.ofEntries(Map.entry("z", 3), Map.entry("y", 2), Map.entry("x", 1)))))))), 5));
        LangUtil.println("a string");
        var dict = (new HashMap<>(Map.ofEntries(Map.entry("a", 1), Map.entry("b", 2), Map.entry("c", 3))));
        LangUtil.println(dict);
        Extensions.operSetIndex(dict, "d", 4);
        LangUtil.println(Extensions.operGetIndex(dict, "d"));
        LangUtil.println(dict);
        var c = LangUtil.listOf(1, 2, 3);
        Extensions.operSetIndex(c, 0, 5);
        LangUtil.println(c);
        var a = 5;
        var b = 7;
        var ccc = Extensions.operAdd(a, b);
        LangUtil.println(Extensions.operAdd(Extensions.operAdd(Extensions.operAdd(Extensions.operAdd(Extensions.operAdd(Extensions.operAdd("Hello, world! I'm {}", (a)), " + "), (b)), ". "), (ccc)), "!"));
        LangUtil.println(Extensions.operShl(Extensions.operShl("aiden", "blishen"), "cuneo"));
    }
}

