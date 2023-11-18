package de.fh_muenster.blackboard.scripting;


import java.util.ArrayList;
import java.util.List;

public class FunctionCallNode extends AstNode<String>{
    private String functionname;
    private List<AST<?>> values;
    public FunctionCallNode(AST<String> fname, List<AST<?>> values){
        super(fname.toString());
        this.values = values;
    }

    @Override
    public <V> V accept(AstVisitor<V> visitor) {
        return null;
    }
    public String functionName(){
        return functionname;
    }
    public List<AST<?>> values(){
        return values;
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
