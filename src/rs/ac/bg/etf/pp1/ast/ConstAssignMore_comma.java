// generated with ast extension for cup
// version 0.8
// 21/6/2026 16:40:43


package rs.ac.bg.etf.pp1.ast;

public class ConstAssignMore_comma extends ConstAssignMore {

    private ConstAssign ConstAssign;
    private ConstAssignMore ConstAssignMore;

    public ConstAssignMore_comma (ConstAssign ConstAssign, ConstAssignMore ConstAssignMore) {
        this.ConstAssign=ConstAssign;
        if(ConstAssign!=null) ConstAssign.setParent(this);
        this.ConstAssignMore=ConstAssignMore;
        if(ConstAssignMore!=null) ConstAssignMore.setParent(this);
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

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ConstAssign!=null) ConstAssign.accept(visitor);
        if(ConstAssignMore!=null) ConstAssignMore.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ConstAssign!=null) ConstAssign.traverseTopDown(visitor);
        if(ConstAssignMore!=null) ConstAssignMore.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ConstAssign!=null) ConstAssign.traverseBottomUp(visitor);
        if(ConstAssignMore!=null) ConstAssignMore.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ConstAssignMore_comma(\n");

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
        buffer.append(") [ConstAssignMore_comma]");
        return buffer.toString();
    }
}
