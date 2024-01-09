package de.fh_muenster.blackboard.analysis;

import com.sun.jna.Callback;

import java.util.function.Function;

public interface FunctionJNA extends Callback {
    double callback(double x);

    static FunctionJNA asFct(Function<double[],Double> f) {
        FunctionJNA fct = (z)->f.apply(asArray(z));
        return fct;
    }
    /**
     * Decorate a single double into a double array.
     * @param x
     * @return {x}
     */
    private static double[] asArray(double x) {
        return new double[] {x};
    }
}
