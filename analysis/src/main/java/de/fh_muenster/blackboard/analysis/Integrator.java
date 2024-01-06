package de.fh_muenster.blackboard.analysis;

public class Integrator {
    JNA library;
    Errors errors;
    public Integrator(){
        library = JNA.Library;
        errors = new Errors();
    }
    public void testPath(){
        System.out.println(library.s);
    }
    double integrate(Fct f, double a, double b, double accuracy) {
        double result = this.library.integrate(f, a, b, accuracy);;
        String error = errors.errors();
        if (!error.isEmpty()){
            throw new IllegalArgumentException(error);
        }
    return result;
    }
}
