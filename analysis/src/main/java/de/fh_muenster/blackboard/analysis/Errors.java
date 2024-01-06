package de.fh_muenster.blackboard.analysis;

public class Errors {
    JNA library;
    public Errors(){
        library = JNA.Library;
    }
    String errors() {
        return this.library.errors();
    }
}
