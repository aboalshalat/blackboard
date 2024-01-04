package de.fh_muenster.blackboard.analysis;

import com.sun.jna.Callback;

public interface FunctionJNA extends Callback {
    double callback(double x);
}
