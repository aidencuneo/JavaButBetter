import java.io.*;
import java.util.*;

public class Token {
    public enum Type {
        BLANK ,
        INDENT ,
        ID ,
        SCOPE ,
        SYMBOL ,
        EXPR ,
        SQUARE_EXPR ,
        BRACE_EXPR ,
        OPTION ,
        NULL ,
        TRUE ,
        FALSE ,
        NUM ,
        STRING ,
        CHAR ,
        TEMPLATE_STRING ,
        UNARY_OPER ,
        BIN_OPER ,
        ASSIGN ,
        COMP_ASSIGN ,
        DOT ,
        COMMA ,
        RANGE ,
        LAMBDA ,
        ARROW ,
        NULL_CHECK ,
        GET_SET ,
        INCREMENT ,
        DECREMENT ,
        INLINE ,
        RETURN ,
        DEL ,
        BREAK ,
        CONTINUE ,
        PASS ,
        IF ,
        ELIF ,
        ELSE ,
        UNLESS ,
        ONLY ,
        WHILE ,
        UNTIL ,
        FOR ,
        TRY ,
        CATCH ,
        THROW ,
        DEFAULT ,
        ACCESS_MOD ,
        STATIC ,
        INSTANCE ,
        PACKAGE ,
        IMPORT ,
        GLOBAL ,
        CLASS ,
        ENUM ,
        ALIAS ,
        REGEX ,
    }
    public Type type;
    public String value;
    public Token(Type type, String value) {
        this.type = type;
        this.value = value;
    }
    public Token() {
        this.type = Type.BLANK;
        this.value = "";
    }
    public static Token fromString(String v, Token . Type lastToken) {
        if (LangUtil.isTruthy(!LangUtil.isTruthy(v))) { return new Token(Type.BLANK, v); }
        Type t = Type.BLANK;
        char f = v.charAt(0);
        char l = v.charAt(Extensions.operSub(v.length(), 1));
        if (LangUtil.isTruthy(Extensions.operEq(v.length(), 0))) {
            t = Type.BLANK;
        }
        else if (LangUtil.isTruthy((LangUtil.isTruthy(Extensions.operGt(v.length(), 0))) ? (v.isBlank()) : (Extensions.operGt(v.length(), 0)))) {
            t = Type.INDENT;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, ":"))) {
            t = Type.SCOPE;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "option"))) {
            t = Type.OPTION;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "null"))) {
            t = Type.NULL;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "true"))) {
            t = Type.TRUE;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "false"))) {
            t = Type.FALSE;
        }
        else if (LangUtil.isTruthy((LangUtil.isTruthy(Extensions.operEq(f, '"'))) ? (Extensions.operEq(l, '"')) : (Extensions.operEq(f, '"')))) {
            t = Type.STRING;
        }
        else if (LangUtil.isTruthy((LangUtil.isTruthy(v.startsWith("'''"))) ? (v.endsWith("'''")) : (v.startsWith("'''")))) {
            String vNoQuotes = v.substring(3, Extensions.operSub(v.length(), 3));
            String realStr = StringParser.unescapeString(vNoQuotes);
            if (LangUtil.isTruthy(!((boolean) Extensions.operEq(realStr.length(), 1)))) {
                t = Type.STRING;
                v = Extensions.operAdd(Extensions.operAdd("\"\"\"", vNoQuotes), "\"\"\"");
            }
            else {
                t = Type.CHAR;
            }
        }
        else if (LangUtil.isTruthy((LangUtil.isTruthy(Extensions.operEq(f, '\''))) ? (Extensions.operEq(l, '\'')) : (Extensions.operEq(f, '\'')))) {
            String vNoQuotes = v.substring(1, Extensions.operSub(v.length(), 1));
            String realStr = StringParser.unescapeString(vNoQuotes);
            if (LangUtil.isTruthy(!((boolean) Extensions.operEq(realStr.length(), 1)))) {
                t = Type.STRING;
                v = Extensions.operAdd(Extensions.operAdd('"', StringParser.escapeDoubleQuotes(vNoQuotes)), '"');
            }
            else {
                t = Type.CHAR;
            }
        }
        else if (LangUtil.isTruthy((LangUtil.isTruthy(Extensions.operEq(f, '`'))) ? (Extensions.operEq(l, '`')) : (Extensions.operEq(f, '`')))) {
            t = Type.TEMPLATE_STRING;
        }
        else if (LangUtil.isTruthy((LangUtil.isTruthy(Extensions.operEq(f, '('))) ? (Extensions.operEq(l, ')')) : (Extensions.operEq(f, '(')))) {
            t = Type.EXPR;
        }
        else if (LangUtil.isTruthy((LangUtil.isTruthy(Extensions.operEq(f, '['))) ? (Extensions.operEq(l, ']')) : (Extensions.operEq(f, '[')))) {
            t = Type.SQUARE_EXPR;
        }
        else if (LangUtil.isTruthy((LangUtil.isTruthy(Extensions.operEq(f, '{'))) ? (Extensions.operEq(l, '}')) : (Extensions.operEq(f, '{')))) {
            t = Type.BRACE_EXPR;
        }
        else if (LangUtil.isTruthy(Extensions.operIn(v, LangUtil.listOf("+", "-", "*", "/", "%", "&", "|", "and", "or", "xor", "nor", "&&", "||", "^", "<<", ">>", "<<<", ">>>", ">", "<", ">=", "<=", "==", "!=", "is", "isnt", "isnot", "as", "in", "inside", "notin", "outside")))) {
            if (LangUtil.isTruthy((LangUtil.isTruthy(((LangUtil.isTruthy(Extensions.operEq(v, "+"))) ? (Extensions.operEq(v, "+")) : (Extensions.operEq(v, "-"))))) ? (Extensions.operIn(lastToken, LangUtil.listOf(Type.BIN_OPER, Type.BLANK))) : (((LangUtil.isTruthy(Extensions.operEq(v, "+"))) ? (Extensions.operEq(v, "+")) : (Extensions.operEq(v, "-")))))) {
                t = Type.UNARY_OPER;
            }
            else {
                t = Type.BIN_OPER;
            }
        }
        else if (LangUtil.isTruthy(Extensions.operIn(v, LangUtil.listOf("!", "~", "not")))) {
            t = Type.UNARY_OPER;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "="))) {
            t = Type.ASSIGN;
        }
        else if (LangUtil.isTruthy(v.endsWith("="))) {
            t = Type.COMP_ASSIGN;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "."))) {
            t = Type.DOT;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, ","))) {
            t = Type.COMMA;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, ".."))) {
            t = Type.RANGE;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "=>"))) {
            t = Type.LAMBDA;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "->"))) {
            t = Type.ARROW;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "?."))) {
            t = Type.NULL_CHECK;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "$"))) {
            t = Type.GET_SET;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "++"))) {
            t = Type.INCREMENT;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "--"))) {
            t = Type.DECREMENT;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "inline"))) {
            t = Type.INLINE;
        }
        else if (LangUtil.isTruthy((LangUtil.isTruthy(Extensions.operEq(v, "ret"))) ? (Extensions.operEq(v, "ret")) : (Extensions.operEq(v, "return")))) {
            t = Type.RETURN;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "del"))) {
            t = Type.DEL;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "break"))) {
            t = Type.BREAK;
        }
        else if (LangUtil.isTruthy((LangUtil.isTruthy(Extensions.operEq(v, "continue"))) ? (Extensions.operEq(v, "continue")) : (Extensions.operEq(v, "next")))) {
            t = Type.CONTINUE;
        }
        else if (LangUtil.isTruthy((LangUtil.isTruthy(Extensions.operEq(v, "pass"))) ? (Extensions.operEq(v, "pass")) : (Extensions.operEq(v, "...")))) {
            t = Type.PASS;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "if"))) {
            t = Type.IF;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "elif"))) {
            t = Type.ELIF;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "else"))) {
            t = Type.ELSE;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "unless"))) {
            t = Type.UNLESS;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "only"))) {
            t = Type.ONLY;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "while"))) {
            t = Type.WHILE;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "until"))) {
            t = Type.UNTIL;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "for"))) {
            t = Type.FOR;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "try"))) {
            t = Type.TRY;
        }
        else if (LangUtil.isTruthy((LangUtil.isTruthy(Extensions.operEq(v, "catch"))) ? (Extensions.operEq(v, "catch")) : (Extensions.operEq(v, "except")))) {
            t = Type.CATCH;
        }
        else if (LangUtil.isTruthy((LangUtil.isTruthy(Extensions.operEq(v, "throw"))) ? (Extensions.operEq(v, "throw")) : (Extensions.operEq(v, "raise")))) {
            t = Type.THROW;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "default"))) {
            t = Type.DEFAULT;
        }
        else if (LangUtil.isTruthy((LangUtil.isTruthy(Extensions.operEq(v, "public"))) ? (Extensions.operEq(v, "public")) : ((LangUtil.isTruthy(Extensions.operEq(v, "private"))) ? (Extensions.operEq(v, "private")) : ((LangUtil.isTruthy(Extensions.operEq(v, "protected"))) ? (Extensions.operEq(v, "protected")) : (Extensions.operEq(v, "internal")))))) {
            t = Type.ACCESS_MOD;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "static"))) {
            t = Type.STATIC;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "instance"))) {
            t = Type.INSTANCE;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "package"))) {
            t = Type.PACKAGE;
        }
        else if (LangUtil.isTruthy((LangUtil.isTruthy(Extensions.operEq(v, "import"))) ? (Extensions.operEq(v, "import")) : ((LangUtil.isTruthy(Extensions.operEq(v, "include"))) ? (Extensions.operEq(v, "include")) : ((LangUtil.isTruthy(Extensions.operEq(v, "require"))) ? (Extensions.operEq(v, "require")) : (Extensions.operEq(v, "use")))))) {
            t = Type.IMPORT;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "global"))) {
            t = Type.GLOBAL;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "class"))) {
            t = Type.CLASS;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "enum"))) {
            t = Type.ENUM;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "alias"))) {
            t = Type.ALIAS;
        }
        else if (LangUtil.isTruthy(Extensions.operEq(v, "regex"))) {
            t = Type.REGEX;
        }
        else if (LangUtil.isTruthy(isAlpha(v))) {
            t = Type.ID;
        }
        else if (LangUtil.isTruthy(isNum(v))) {
            if (LangUtil.isTruthy((LangUtil.isTruthy(v.contains("."))) ? (!LangUtil.isTruthy(((LangUtil.isTruthy(v.endsWith("f"))) ? (v.endsWith("f")) : (v.endsWith("d"))))) : (v.contains(".")))) {
                v = Extensions.operAdd(v, (Options.defaultDecimal));
            }
            t = Type.NUM;
        }
        else {
            t = Type.SYMBOL;
        }
        return new Token(t, v);
    }
    public static Token fromString(String v) {
        return fromString(v, Type.BLANK);
    }
    public static boolean isAlpha(String s) {
        return s.matches("^[a-zA-Z_][a-zA-Z0-9_]*$");
    }
    public static boolean isNum(String s) {
        return s.matches("^[0-9]*\\.?[0-9]*(f|d)?$");
    }
    public static String joinTokens(ArrayList < Token > tok, String delim) {
        var joined = "";
        for (var i : LangUtil.asIterable(Extensions.len(tok))) {
            joined = Extensions.operAdd(joined, (Extensions.operGetIndex(tok, i).value));
            if (LangUtil.isTruthy(Extensions.operLt(i, Extensions.operSub(Extensions.len(tok), 1)))) { joined = Extensions.operAdd(joined, (delim)); }
        }
        return joined;
    }
    public static String joinTokens(ArrayList < Token > tok) {
        return joinTokens(tok, " ");
    }
    public String toString() {
        return Extensions.operAdd(Extensions.operAdd(type, ":"), value);
    }
}

