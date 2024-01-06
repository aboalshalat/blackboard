package de.fh_muenster.blackboard.analysis;

public class Integrator {
    JNA library;

    public Integrator(){
        library = JNA.Library;
    }
    double integrate(Function f, double a, double b, double accuracy) {
        return this.library.integrate(f, a, b, accuracy);
    }
}
