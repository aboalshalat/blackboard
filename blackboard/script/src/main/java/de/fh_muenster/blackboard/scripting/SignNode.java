package de.fh_muenster.blackboard.scripting;

public class SignNode extends AbstractBinaryNode<String> {
	SignNode(AST<?> value, String s) {
			super(value, s);
	}
	
	/**
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return String.format("%s", data());
	}


	@Override
	public <V> V accept(AstVisitor<V> visitor) {
		return visitor.visit(this);
	}

}
