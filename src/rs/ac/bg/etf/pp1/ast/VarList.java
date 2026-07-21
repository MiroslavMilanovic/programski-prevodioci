// generated with ast extension for cup
// version 0.8
// 21/6/2026 14:29:56


package rs.ac.bg.etf.pp1.ast;

public class VarList implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private Type Type;
    private VarAssign VarAssign;
    private VarAssignMore VarAssignMore;

    public VarList (Type Type, VarAssign VarAssign, VarAssignMore VarAssignMore) {
        this.Type=Type;
        if(Type!=null) Type.setParent(this);
        this.VarAssign=VarAssign;
        if(VarAssign!=null) VarAssign.setParent(this);
        this.VarAssignMore=VarAssignMore;
        if(VarAssignMore!=null) VarAssignMore.setParent(this);
    }

    public Type getType() {
        return Type;
    }

    public void setType(Type Type) {
        this.Type=Type;
    }

    public VarAssign getVarAssign() {
        return VarAssign;
    }

    public void setVarAssign(VarAssign VarAssign) {
        this.VarAssign=VarAssign;
    }

    public VarAssignMore getVarAssignMore() {
        return VarAssignMore;
    }

    public void setVarAssignMore(VarAssignMore VarAssignMore) {
        this.VarAssignMore=VarAssignMore;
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
        if(VarAssign!=null) VarAssign.accept(visitor);
        if(VarAssignMore!=null) VarAssignMore.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Type!=null) Type.traverseTopDown(visitor);
        if(VarAssign!=null) VarAssign.traverseTopDown(visitor);
        if(VarAssignMore!=null) VarAssignMore.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Type!=null) Type.traverseBottomUp(visitor);
        if(VarAssign!=null) VarAssign.traverseBottomUp(visitor);
        if(VarAssignMore!=null) VarAssignMore.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("VarList(\n");

        if(Type!=null)
            buffer.append(Type.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(VarAssign!=null)
            buffer.append(VarAssign.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(VarAssignMore!=null)
            buffer.append(VarAssignMore.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [VarList]");
        return buffer.toString();
    }
}
