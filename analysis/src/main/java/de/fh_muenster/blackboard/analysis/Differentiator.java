package de.fh_muenster.blackboard.analysis;

public class Differentiator {
    JNA library;

    public Differentiator(){
        library = JNA.Library;
    }
    double differentiate(Function f, double x, double accuracy){
        return this.library.differentiate(f,x,accuracy);
    }
}
