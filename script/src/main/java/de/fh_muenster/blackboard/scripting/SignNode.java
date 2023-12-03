package de.fh_muenster.blackboard.scripting;

public class SignNode extends OperationNode {
	private Operation o;
	SignNode(AST<?> value, Operation o) {
			super(value, o);
			this.o = o;
	}
	public Operation getOperation() {
		return o;
	}
	
	/**
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return String.format("%s%s", data(), childs().get(0).data());
	}


	@Override
	public <V> V accept(AstVisitor<V> visitor) {
		return visitor.visit(this);
	}

}
