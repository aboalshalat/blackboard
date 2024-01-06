package de.fh_muenster.blackboard.analysis;

import de.fh_muenster.blackboard.Blackboard;
import de.fh_muenster.blackboard.scripting.JavaccParser;
import de.fh_muenster.blackboard.scripting.Parser;
import de.fh_muenster.blackboard.scripting.ValueVisitor;

abstract class AbstractNumericTest {
    Blackboard blackboard = Blackboard.getInstance();
    ValueVisitor visitor = new ValueVisitor();
    Parser parser = new JavaccParser();
    double expected, returned, delta = 1e-6;
    String task;
}
