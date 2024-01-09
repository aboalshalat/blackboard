package de.fh_muenster.blackboard.analysis;

import java.util.function.Function;

public class Integrator {
    JNA library;
    Errors errors;
    public Integrator(){
        library = JNA.Library;
        errors = new Errors();
    }
    double integrate(Function<double[], Double> f, double a, double b, double accuracy) {
        FunctionJNA fJNA = FunctionJNA.asFct(f);
        double result = this.library.integrate(fJNA, a, b, accuracy);;
        String error = errors.errors();
        if (!error.isEmpty()){
            throw new IllegalArgumentException(error);
        }
    return result;
    }
}
