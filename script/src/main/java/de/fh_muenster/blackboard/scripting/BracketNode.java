package de.fh_muenster.blackboard.scripting;

public class BracketNode extends AbstractBinaryNode<String> {
	BracketNode(AST<?> value) {
			super(value, "()");
	}
	
	/**
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return String.format("(%s)", left());
	}


	@Override
	public <V> V accept(AstVisitor<V> visitor) {
		return visitor.visit(this);
	}

}
