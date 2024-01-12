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
        double result = 0;
        try {
             result = this.library.integrate(fJNA, a, b, accuracy);;
        }catch (UnsatisfiedLinkError error){
            throw new IllegalArgumentException("Integrate Function not implemented in c");
        }

        String error = errors.errors();
        if (!error.isEmpty()){
            throw new IllegalArgumentException(error);
        }
    return result;
    }
}
