import java.io.*;
import java.util.*;

public class Precompiler {
    public static ArrayList<RegexRule> regexRules = new ArrayList<>();
    public static HashMap<String, Alias> aliases = (new HashMap<>(LangUtil.mapOf()));
    public static String globalImports = "";
    public static void reset() {
        regexRules = new ArrayList<>();
        aliases = (new HashMap<>(LangUtil.mapOf()));
        globalImports = "";
    }
    public static String precompileFile(String className, String code) {
        var lines = Tokeniser.splitFile(code);
        for (var i : LangUtil.asIterable(Extensions.len(lines))) {
            var tok = Tokeniser.tokLine(Extensions.operGetIndex(lines, i), true);
            if (LangUtil.isTruthy(!LangUtil.isTruthy(tok))) { continue; }
            tok.remove(0);
            var keep = precompileStatement(tok);
            if (LangUtil.isTruthy(!LangUtil.isTruthy(keep))) { lines.set(i, ""); }
        }
        return String.join("\n", lines);
    }
    public static boolean precompileStatement(ArrayList<Token> tok) {
        if (LangUtil.isTruthy(!LangUtil.isTruthy(tok))) { return false; }
        var types = Tokeniser.getTokenTypes(tok);
        var startTok = Extensions.operGetIndex(types, 0);
        var endTok = Extensions.operGetIndex(types, Extensions.operUnarySub(1));
        var f = Extensions.operUnarySub(1);
        var f2 = Extensions.operUnarySub(1);
        if (LangUtil.isTruthy(Extensions.operEq(startTok, Token.Type.REGEX))) {
            if (LangUtil.isTruthy(Extensions.operLt(Extensions.len(tok), 2))) {
                return false;
            }
            var stage = "jbb";
            if (LangUtil.isTruthy(Extensions.operEq(Extensions.operGetIndex(tok, 1).type, Token.Type.ID))) {
                stage = Extensions.operGetIndex(tok, 1).value;
            }
            if (LangUtil.isTruthy(Extensions.operEq(((f = Compiler.findTokenType(tok, Token.Type.EXPR))), Extensions.operUnarySub(1)))) {
                return false;
            }
            var pair = LangUtil.slice(Extensions.operGetIndex(tok, f).value, 1, Extensions.operUnarySub(1), 1);
            var pairTok = Tokeniser.tokLine(pair);
            if (LangUtil.isTruthy(Extensions.operLt(Extensions.len(pairTok), 2))) {
                return false;
            }
            var find = LangUtil.slice(Extensions.operGetIndex(pairTok, 0).value, 1, Extensions.operUnarySub(1), 1);
            var replace = LangUtil.slice(Extensions.operGetIndex(pairTok, 1).value, 1, Extensions.operUnarySub(1), 1);
            regexRules.add(new RegexRule(find, replace, stage));
            return false;
        }
        return true;
    }
    public static String applyRegexRules(String code, String stage, int attempts) {
        for (var rule : LangUtil.asIterable(regexRules)) {
            if (LangUtil.isTruthy(!((boolean) Extensions.operEq(rule.stage, stage)))) { continue; }
            for (var i : LangUtil.asIterable(attempts)) {
                if (LangUtil.isTruthy(!LangUtil.isTruthy(rule.find(code)))) { break; }
                code = rule.apply(code);
            }
        }
        return code;
    }
    public static String applyRegexRules(String code, String stage) {
        return applyRegexRules(code, stage, 10000);
    }
    public static String applyRegexRules(String code) {
        return applyRegexRules(code, "jbb", 10000);
    }
}

