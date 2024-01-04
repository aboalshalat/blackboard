package de.fh_muenster.blackboard.analysis;

import com.sun.jna.Library;
import com.sun.jna.Native;

public interface JNA extends Library {
    //${buildDir}/libs..
    // jna library path muss noch richtig gesetzt werden
    static JNA Library = Native.load("/Users/martin/IdeaProjects/blackboard10/analysis/build/libs/analysis/shared/libanalysis.dylib",JNA.class);
    //static JNA Library = Native.load("${buildDir}/analysis/build/libs/analysis/shared/libanalysis.dylib",JNA.class);

         double integrate(Function f, double a, double b, double accuracy);
        double differentiate(Function f , double x, double accuracy);
}
