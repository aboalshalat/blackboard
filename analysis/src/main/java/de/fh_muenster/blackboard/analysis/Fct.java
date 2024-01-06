package de.fh_muenster.blackboard.analysis;

public class Fct implements FunctionJNA {
    java.util.function.Function<Double,Double> function;
    public Fct(java.util.function.Function<Double,Double> function){
        this.function = function;
    }

    @Override
    public double callback(double x){
        return this.function.apply(x);
    }
}
