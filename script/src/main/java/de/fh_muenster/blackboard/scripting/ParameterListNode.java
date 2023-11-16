package de.fh_muenster.blackboard.scripting;

import java.util.List;

public class ParameterListNode extends AstNode<List<String>>{
    public ParameterListNode(List<String> parameters){
        super(parameters);
    }

    @Override
    public String toString() {
        return String.format("%s",data());
    }

    public List<String> parameters(){
        return data();
    }
    @Override
    public <V> V accept(AstVisitor<V> visitor) {
        throw new IllegalArgumentException("Not Implemented Yet");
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
