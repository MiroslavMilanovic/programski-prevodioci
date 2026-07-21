// generated with ast extension for cup
// version 0.8
// 21/6/2026 16:40:43


package rs.ac.bg.etf.pp1.ast;

public class ConstList implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private Type Type;
    private ConstAssign ConstAssign;
    private ConstAssignMore ConstAssignMore;

    public ConstList (Type Type, ConstAssign ConstAssign, ConstAssignMore ConstAssignMore) {
        this.Type=Type;
        if(Type!=null) Type.setParent(this);
        this.ConstAssign=ConstAssign;
        if(ConstAssign!=null) ConstAssign.setParent(this);
        this.ConstAssignMore=ConstAssignMore;
        if(ConstAssignMore!=null) ConstAssignMore.setParent(this);
    }

    public Type getType() {
        return Type;
    }

    public void setType(Type Type) {
        this.Type=Type;
    }

    public ConstAssign getConstAssign() {
        return ConstAssign;
    }

    public void setConstAssign(ConstAssign ConstAssign) {
        this.ConstAssign=ConstAssign;
    }

    public ConstAssignMore getConstAssignMore() {
        return ConstAssignMore;
    }

    public void setConstAssignMore(ConstAssignMore ConstAssignMore) {
        this.ConstAssignMore=ConstAssignMore;
    }

    public SyntaxNode getParent() {
        return parent;
    }

    public void setParent(SyntaxNode parent) {
        this.parent=parent;
    }

    public int getLine() {
        return line;
    }

    public void setLine(int line) {
        this.line=line;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(Type!=null) Type.accept(visitor);
        if(ConstAssign!=null) ConstAssign.accept(visitor);
        if(ConstAssignMore!=null) ConstAssignMore.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Type!=null) Type.traverseTopDown(visitor);
        if(ConstAssign!=null) ConstAssign.traverseTopDown(visitor);
        if(ConstAssignMore!=null) ConstAssignMore.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Type!=null) Type.traverseBottomUp(visitor);
        if(ConstAssign!=null) ConstAssign.traverseBottomUp(visitor);
        if(ConstAssignMore!=null) ConstAssignMore.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ConstList(\n");

        if(Type!=null)
            buffer.append(Type.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ConstAssign!=null)
            buffer.append(ConstAssign.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ConstAssignMore!=null)
            buffer.append(ConstAssignMore.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ConstList]");
        return buffer.toString();
    }
}
