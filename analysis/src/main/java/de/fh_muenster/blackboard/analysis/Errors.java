package de.fh_muenster.blackboard.analysis;

public class Errors {
    JNA library;
    public Errors(){
        library = JNA.Library;
    }
    String errors() {
        String error = "";
        try {
            error = this.library.errors();
        }catch (UnsatisfiedLinkError e){
            throw new IllegalArgumentException("errors function not implemented in C");
        }
        return error;
    }
}
