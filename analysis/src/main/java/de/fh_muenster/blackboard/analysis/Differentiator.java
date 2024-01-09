package de.fh_muenster.blackboard.analysis;

import de.fh_muenster.blackboard.Blackboard;

import java.util.function.Function;

public class Differentiator {
    JNA library;
    Errors errors;

    public Differentiator(){
        library = JNA.Library;
        errors = new Errors();
    }
    double differentiate(Function<double[], Double> f, double x, double accuracy){
        FunctionJNA fJNA =  FunctionJNA.asFct(f);
        double result = this.library.differentiate(fJNA,x,accuracy);
        String error = errors.errors();
        if (!error.isEmpty()){
            throw new IllegalArgumentException(error);
        }
        return result;
    }
}
