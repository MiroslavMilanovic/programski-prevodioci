// generated with ast extension for cup
// version 0.8
// 21/6/2026 16:40:43


package rs.ac.bg.etf.pp1.ast;

public class VarAssignMore_comma extends VarAssignMore {

    private VarAssign VarAssign;
    private VarAssignMore VarAssignMore;

    public VarAssignMore_comma (VarAssign VarAssign, VarAssignMore VarAssignMore) {
        this.VarAssign=VarAssign;
        if(VarAssign!=null) VarAssign.setParent(this);
        this.VarAssignMore=VarAssignMore;
        if(VarAssignMore!=null) VarAssignMore.setParent(this);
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

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(VarAssign!=null) VarAssign.accept(visitor);
        if(VarAssignMore!=null) VarAssignMore.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(VarAssign!=null) VarAssign.traverseTopDown(visitor);
        if(VarAssignMore!=null) VarAssignMore.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(VarAssign!=null) VarAssign.traverseBottomUp(visitor);
        if(VarAssignMore!=null) VarAssignMore.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("VarAssignMore_comma(\n");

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
        buffer.append(") [VarAssignMore_comma]");
        return buffer.toString();
    }
}
