/*
 * Project: script
 *
 * Copyright (c) 2023, Prof. Dr. Nikolaus Wulff University of Applied Sciences,
 * Muenster, Germany Lab for computer sciences (Lab4Inf).
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License. You may obtain a copy of
 * the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations under
 * the License.
 *
 */
package de.fh_muenster.blackboard.scripting;

import java.util.List;
import java.util.Stack;

/**
 * Node for a function f(x) = expr.
 */
public class FunctionNode extends AstNode<String> {

    /**
     * @param id   the function name
     * @param parameters   the function parameters
     * @param body the function body
     */
    AST<String> functionName;
    List<AST<String>> parameterList;
    FunctionVisitor fn;

/*    FunctionNode(AST<String> id, AST<String> para, AST<?> body) {
        super(id.toString());
        childs().add(para);
        childs().add(body);
    }*/
    FunctionNode(AST<String> id, List<AST<String>> plist, AST<?> body) {
        super(id.toString());
        childs().add(body);
        functionName = id;
        parameterList = plist;
        fn = new FunctionVisitor();
        this.accept(fn);
    }
    /**
     * (non-Javadoc)
     *
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString() {
        return String.format("%s(%s)=%s", id(), parameters(), body());
    }

    /**
     * Get the left identifier AST.
     *
     * @return
     */
    @SuppressWarnings("unchecked")
    public final String id() {
        return functionName.toString();
    }

    /**
     * Get the right AST with the assignment expression.
     *
     * @return expression AST
     */
    public final AST<?> body() {
        return childs().get(childs().size()-1);
    }

    public final List<AST<String>> parameters(){
        return  parameterList;
    }

    //public final ParameterListNode parameters(){
     //   return (ParameterListNode) childs().get(0);
    //}

    /**
     * (non-Javadoc)
     *
     * @see de.fh_muenster.blackboard.scripting.AST#accept(de.fh_muenster.blackboard.scripting.AstVisitor)
     */
    @Override
    public <V> V accept(AstVisitor<V> visitor) {
        return visitor.visit(this);
    }

}
