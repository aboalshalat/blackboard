package de.fh_muenster.blackboard.scripting;


import java.util.ArrayList;
import java.util.List;

public class FunctionCallNode extends AstNode<String>{
    private AST<String> functionname;
    private List<AST<?>> values;
    public FunctionCallNode(AST<String> fname, List<AST<?>> values){
        super(fname.toString());
        this.functionname = fname;
        this.values = values;
    }

    @Override
    public <V> V accept(AstVisitor<V> visitor) {
        return visitor.visit(this);
    }
    public String functionName(){
        return functionname.toString();
    }
    public List<AST<?>> values(){
        return values;
    }

    @Override
    public String toString() {
        return String.format("%s(%s)",functionname,values);
    }

    @Override
    public boolean isRoot() {
        return super.isRoot();
    }

    @Override
    public boolean isLeaf() {
        return super.isLeaf();
    }

}
