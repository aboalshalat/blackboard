package de.fh_muenster.blackboard.analysis;

import com.sun.jna.Function;
import com.sun.jna.Library;
import com.sun.jna.Native;

import java.nio.file.Path;
import java.nio.file.Paths;

public interface JNA extends Library {
    //${buildDir}/libs..
    // jna library path muss noch richtig gesetzt werden
    static final String PATH = "jna.library.path";
    static final String LIBNAME = "analysis";
    Path currentRelativePath = Paths.get("");
    String s = currentRelativePath.toAbsolutePath().toString();

    static JNA Library = Native.load(s+"/build/libs/analysis/shared/libanalysis.so",JNA.class);
    //static JNA Library = Native.load("${buildDir}/analysis/build/libs/analysis/shared/libanalysis.dylib",JNA.class);
    //static JNA Library = Native.loadLibrary("analysis", JNA.class);
         double integrate(FunctionJNA f, double a, double b, double accuracy);
         double differentiate(FunctionJNA f, double x, double accuracy);
         String errors();
}
