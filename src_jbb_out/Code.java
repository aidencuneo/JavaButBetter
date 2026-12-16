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
        _l1:{for (var __ : LangUtil.asIterable(3)) {
            if (LangUtil.isTruthy(Extensions.operLt(LangUtil.random(), 0.33f))) {
                LangUtil.println("broke ...");
                break _l1;
            }
        }
            LangUtil.println("didn't break!");
        }
        _l1:{for (var __ : LangUtil.asIterable(0)) {
            
        }
            LangUtil.println("something");
        }
        _l1:{for (var p : LangUtil.asIterable(LangUtil.listOf(0, 1, 2, 3))) {
            if (!LangUtil.isTruthy(p)) continue;
            LangUtil.println(p);
        }}
    }
}

