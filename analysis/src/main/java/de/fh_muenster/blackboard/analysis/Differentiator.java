package de.fh_muenster.blackboard.analysis;

import de.fh_muenster.blackboard.Blackboard;

public class Differentiator {
    JNA library;
    Errors errors;

    public Differentiator(){
        library = JNA.Library;
        errors = new Errors();
    }
    double differentiate(Fct f, double x, double accuracy){
        double result = this.library.differentiate(f,x,accuracy);
        String error = errors.errors();
        if (!error.isEmpty()){
            throw new IllegalArgumentException(error);
        }
        return result;
    }
}
