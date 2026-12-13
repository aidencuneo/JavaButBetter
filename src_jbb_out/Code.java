import java.util.List;
import java.io.*;
import java.util.*;

public class Code {
    public static HashMap<String, Integer> hs = (new HashMap<>(LangUtil.mapOf()));
    public static HashMap<String, Integer> hs2 = (new HashMap<>(LangUtil.mapOf()));
    public static HashMap<String, Integer> hs3 = (new HashMap<>(LangUtil.mapOf()));
    public static HashMap<Boolean, Boolean> hs4 = (new HashMap<>(LangUtil.mapOf()));
    public static HashMap<ArrayList<Boolean>, HashMap<Double, Float>> hs5 = (new HashMap<>(LangUtil.mapOf()));
    public static String getTitle() {
        var v = (new HashMap<>(LangUtil.mapOf(new AbstractMap.SimpleEntry<>(0, "what"), new AbstractMap.SimpleEntry<>(5, null))));
        LangUtil.println(v);
        Extensions.operDel(v, 0);
        LangUtil.println(v);
        Extensions.operDel(v);
        LangUtil.println(v);
        return "nothing";
    }
    public static void main(String[] args) {
        LangUtil.println(getTitle());
        LangUtil.println(Extensions.operGetIndex((new HashMap<>(LangUtil.mapOf(new AbstractMap.SimpleEntry<>(5, (new HashMap<>(LangUtil.mapOf(new AbstractMap.SimpleEntry<>("a", 1), new AbstractMap.SimpleEntry<>("b", 2), new AbstractMap.SimpleEntry<>("c", 3))))), new AbstractMap.SimpleEntry<>(10, (new HashMap<>(LangUtil.mapOf(new AbstractMap.SimpleEntry<>("z", 3), new AbstractMap.SimpleEntry<>("y", 2), new AbstractMap.SimpleEntry<>("x", 1)))))))), 5));
        LangUtil.println("a string");
        var dict = (new HashMap<>(LangUtil.mapOf(new AbstractMap.SimpleEntry<>("a", 1), new AbstractMap.SimpleEntry<>("b", 2), new AbstractMap.SimpleEntry<>("c", 3))));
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

