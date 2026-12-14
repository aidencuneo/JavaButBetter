import java.io.*;
import java.util.*;
import java.nio.file.*;
import java.nio.file.StandardWatchEventKinds;
import java.net.URISyntaxException;

class JavaBB {
    public static LinkedHashMap<String, String> codeMap = new LinkedHashMap<>();
    public static HashMap<String, CompResult> extensionsRes = (new HashMap<>(LangUtil.mapOf()));
    public static HashMap<String, CompResult> langUtilRes = (new HashMap<>(LangUtil.mapOf()));
    public static boolean writeTo(String path, String text) {
        if (LangUtil.isTruthy((LangUtil.isTruthy(new File(path).getParentFile())) ? (!LangUtil.isTruthy(new File(path).getParentFile().exists())) : (new File(path).getParentFile()))) {
            new File(path).getParentFile().mkdirs();
        }
        try (var writer = new PrintWriter(path)) {
            new File(path).createNewFile();
            writer.println(text);
            return true;
        }
        catch (IOException e) {
            return false;
        }
    }
    public static String readFile(String path) {
        try (var scanner = new Scanner(new File(path))) {
            return scanner.useDelimiter("\\Z").next();
        }
        catch (FileNotFoundException | NoSuchElementException e) {
            return "";
        }
    }
    public static void readAllToMap(String folder) {
        var files = new File(folder).list();
        Arrays.sort(files);
        for (var name : LangUtil.asIterable(files)) {
            var path = Extensions.operDiv(folder, name);
            if (LangUtil.isTruthy(!LangUtil.isTruthy(new File(path).isDirectory()))) {
                Extensions.operSetIndex(codeMap, path, LangUtil.isTruthy(name.endsWith(".jbb")) ? (readFile(path)) : (""));
            }
        }
        for (var name : LangUtil.asIterable(files)) {
            var path = Extensions.operDiv(folder, name);
            if (LangUtil.isTruthy((LangUtil.isTruthy(new File(path).isDirectory())) ? (!((boolean) Extensions.operEq(name, ".jbbmap"))) : (new File(path).isDirectory()))) { readAllToMap(path); }
        }
    }
    public static void precompileAll() {
        Precompiler.reset();
        for (var path : LangUtil.asIterable(codeMap)) {
            if (LangUtil.isTruthy(!LangUtil.isTruthy(path.endsWith(".jbb")))) { continue; }
            var className = Extensions.operGetIndex(path.split("\\."), 0);
            Extensions.operSetIndex(codeMap, path, Precompiler.precompileFile(className, Extensions.operGetIndex(codeMap, path)));
        }
    }
    public static void compileAndWriteAll(String compDir, String outDir) {
        langUtilRes = (new HashMap<>(LangUtil.mapOf()));
        extensionsRes = (new HashMap<>(LangUtil.mapOf()));
        var lastFolder = "";
        for (var path : LangUtil.asIterable(codeMap)) {
            var name = new File(path).getName();
            var barePath = Extensions.operAdd("", Path.of(compDir).relativize(Path.of(path)));
            var barePathNoExt = Extensions.operGetIndex(barePath.split("\\."), 0);
            var className = Extensions.operGetIndex(name.split("\\."), 0);
            var code = Extensions.operGetIndex(codeMap, path);
            if (LangUtil.isTruthy(!LangUtil.isTruthy(name.endsWith(".jbb")))) {
                try {
                    var target = Path.of(Extensions.operDiv(outDir, barePath));
                    Files.createDirectories(target.getParent());
                    Files.copy(Path.of(path), target, StandardCopyOption.REPLACE_EXISTING);
                }
                catch (IOException e) {
                    e.printStackTrace();
                }
                continue;
            }
            var folder = new File(path).getParent();
            if (LangUtil.isTruthy(!((boolean) Extensions.operIn(folder, extensionsRes)))) {
                Extensions.operSetIndex(langUtilRes, folder, LangUtilCode.get());
                Extensions.operSetIndex(extensionsRes, folder, ExtensionsCode.get());
            }
            if (LangUtil.isTruthy((LangUtil.isTruthy(lastFolder)) ? (!((boolean) Extensions.operEq(folder, lastFolder))) : (lastFolder))) {
                writeBuiltins(lastFolder, compDir, outDir);
            }
            lastFolder = folder;
            code = Precompiler.applyRegexRules(code, "jbb");
            var res = Compiler.compileFile(className, code);
            if (LangUtil.isTruthy(Extensions.operIn("Extensions", res.classes))) {
                Extensions.operGetIndex(Extensions.operGetIndex(extensionsRes, folder).classes, "Extensions").code = Extensions.operAdd(Extensions.operGetIndex(Extensions.operGetIndex(extensionsRes, folder).classes, "Extensions").code, (Extensions.operGetIndex(res.classes, "Extensions").code));
                Extensions.operGetIndex(extensionsRes, folder).startTemplate = Extensions.operAdd(Extensions.operGetIndex(extensionsRes, folder).startTemplate, (res.startTemplate));
                res.classes.remove("Extensions");
            }
            code = res.getCompiledCode();
            code = Precompiler.applyRegexRules(code, "java");
            if (LangUtil.isTruthy(res.hasCode())) {
                writeTo(Extensions.operAdd(Extensions.operAdd(Extensions.operAdd(Extensions.operAdd("", (compDir)), "/.jbbmap/"), (barePathNoExt)), ".json"), res.getLineMapJSON());
                writeTo(Extensions.operAdd(Extensions.operAdd(Extensions.operAdd(Extensions.operAdd("", (outDir)), "/"), (barePathNoExt)), ".java"), code);
            }
        }
        if (LangUtil.isTruthy(lastFolder)) { writeBuiltins(lastFolder, compDir, outDir); }
    }
    public static void writeBuiltins(String folder, String compDir, String outDir) {
        var relFolder = Path.of(compDir).relativize(Path.of(folder));
        var outFolder = Extensions.operDiv(outDir, (Extensions.operAdd("", relFolder)));
        var ext = Extensions.operGetIndex(extensionsRes, folder);
        var lang = Extensions.operGetIndex(langUtilRes, folder);
        writeTo(Extensions.operDiv(outFolder, "Extensions.java"), ext.getCompiledCode());
        writeTo(Extensions.operDiv(outFolder, "LangUtil.java"), lang.getCompiledCode());
    }
    public static void writeStdLibModule(String path, String toPath) {
        var res = JavaBB.class.getClassLoader().getResource(path);
        try {
            path = Extensions.operAdd("", Paths.get(res.toURI()));
        }
        catch (URISyntaxException e) {
            return;
        }
        writeTo(toPath, readFile(path));
    }
    public static void writeFullStdLib(String outDir) {
        var dir = Extensions.operDiv(outDir, "jbb/requests");
        writeStdLibModule("lib/requests/Requests.java", Extensions.operDiv(dir, "Requests.java"));
    }
    public static void registerWatchDirs(File dir, WatchService watcher) throws IOException {
        dir.toPath().register(watcher, StandardWatchEventKinds.ENTRY_CREATE, StandardWatchEventKinds.ENTRY_MODIFY, StandardWatchEventKinds.ENTRY_DELETE);
        for (var child : LangUtil.asIterable(dir.listFiles())) {
            if (LangUtil.isTruthy((LangUtil.isTruthy(child.isDirectory())) ? (!((boolean) Extensions.operEq(child.getName(), ".jbbmap"))) : (child.isDirectory()))) {
                registerWatchDirs(child, watcher);
            }
        }
    }
    public static void main(String[] args) {
        var verbose = false;
        var watch = false;
        var argv = new ArrayList<String>();
        for (var arg : LangUtil.asIterable(args)) {
            if (LangUtil.isTruthy(Extensions.operIn(arg, LangUtil.listOf("-v", "--version")))) {
                LangUtil.println(Extensions.operAdd(Extensions.operAdd("JavaButBetter v", ("0.7.11a")), ""));
                LangUtil.exit();
            }
            else if (LangUtil.isTruthy(Extensions.operIn(arg, LangUtil.listOf("-V", "--verbose")))) {
                verbose = true;
            }
            else if (LangUtil.isTruthy(Extensions.operIn(arg, LangUtil.listOf("-W", "--watch")))) {
                watch = true;
            }
            else {
                Extensions.operShl(argv, arg);
            }
        }
        var compDir = LangUtil.isTruthy(argv) ? (Extensions.operGetIndex(argv, 0)) : ("src");
        var outDir = LangUtil.isTruthy(Extensions.operGt(Extensions.len(argv), 1)) ? (Extensions.operGetIndex(argv, 1)) : (Extensions.operAdd(compDir, "_out"));
        if (LangUtil.isTruthy(verbose)) { LangUtil.println(Extensions.operAdd(Extensions.operAdd("--- JavaButBetter v", ("0.7.11a")), " ---")); }
        if (LangUtil.isTruthy(verbose)) { LangUtil.println(Extensions.operAdd(Extensions.operAdd(Extensions.operAdd(Extensions.operAdd("Compiling directory \"", (compDir)), "\" to \""), (outDir)), "\"")); }
        if (LangUtil.isTruthy(!LangUtil.isTruthy(new File(outDir).exists()))) { new File(outDir).mkdirs(); }
        if (LangUtil.isTruthy(verbose)) { LangUtil.println(Extensions.operAdd(Extensions.operAdd("\nReading all files in ", (compDir)), "...")); }
        readAllToMap(compDir);
        if (LangUtil.isTruthy(verbose)) { LangUtil.println("\nPrecompiling all files..."); }
        precompileAll();
        if (LangUtil.isTruthy(verbose)) { LangUtil.println("\nCompiling all files..."); }
        compileAndWriteAll(compDir, outDir);
        if (LangUtil.isTruthy(!LangUtil.isTruthy(watch))) {
            if (LangUtil.isTruthy(verbose)) { LangUtil.println("\nDone."); }
            return;
        }
        while (LangUtil.isTruthy(true)) {
            try {
                var watcher = FileSystems.getDefault().newWatchService();
                registerWatchDirs(new File(compDir), watcher);
                LangUtil.println(Extensions.operAdd(Extensions.operAdd("\nWatching \"", (compDir)), "\"\n"));
                while (LangUtil.isTruthy(true)) {
                    var key = watcher.take();
                    for (var event : LangUtil.asIterable(key.pollEvents())) {
                        var kind = Extensions.operAdd("", event.kind());
                        var context = event.context();
                        if (LangUtil.isTruthy((Extensions.operAdd("", (((Path) context)))).endsWith(".jbbmap"))) { continue; }
                        if (LangUtil.isTruthy(Extensions.operEq(kind, "ENTRY_CREATE"))) {
                            var created = (((Path) key.watchable())).resolve(((Path) context));
                            if (LangUtil.isTruthy(Files.isDirectory(created))) { registerWatchDirs(created.toFile(), watcher); }
                        }
                        LangUtil.println(Extensions.operAdd(Extensions.operAdd(kind, ": "), context));
                        codeMap.clear();
                        readAllToMap(compDir);
                        precompileAll();
                        compileAndWriteAll(compDir, outDir);
                        if (LangUtil.isTruthy(verbose)) { LangUtil.println("Recompiled all"); }
                    }
                    key.reset();
                }
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

