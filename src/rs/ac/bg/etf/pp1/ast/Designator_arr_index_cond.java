// generated with ast extension for cup
// version 0.8
// 21/6/2026 14:29:56


package rs.ac.bg.etf.pp1.ast;

public class Designator_arr_index_cond extends Designator {

    private DesignatorName DesignatorName;
    private ExprCond ExprCond;
    private DesignatorIndexMore DesignatorIndexMore;

    public Designator_arr_index_cond (DesignatorName DesignatorName, ExprCond ExprCond, DesignatorIndexMore DesignatorIndexMore) {
        this.DesignatorName=DesignatorName;
        if(DesignatorName!=null) DesignatorName.setParent(this);
        this.ExprCond=ExprCond;
        if(ExprCond!=null) ExprCond.setParent(this);
        this.DesignatorIndexMore=DesignatorIndexMore;
        if(DesignatorIndexMore!=null) DesignatorIndexMore.setParent(this);
    }

    public DesignatorName getDesignatorName() {
        return DesignatorName;
    }

    public void setDesignatorName(DesignatorName DesignatorName) {
        this.DesignatorName=DesignatorName;
    }

    public ExprCond getExprCond() {
        return ExprCond;
    }

    public void setExprCond(ExprCond ExprCond) {
        this.ExprCond=ExprCond;
    }

    public DesignatorIndexMore getDesignatorIndexMore() {
        return DesignatorIndexMore;
    }

    public void setDesignatorIndexMore(DesignatorIndexMore DesignatorIndexMore) {
        this.DesignatorIndexMore=DesignatorIndexMore;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(DesignatorName!=null) DesignatorName.accept(visitor);
        if(ExprCond!=null) ExprCond.accept(visitor);
        if(DesignatorIndexMore!=null) DesignatorIndexMore.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DesignatorName!=null) DesignatorName.traverseTopDown(visitor);
        if(ExprCond!=null) ExprCond.traverseTopDown(visitor);
        if(DesignatorIndexMore!=null) DesignatorIndexMore.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DesignatorName!=null) DesignatorName.traverseBottomUp(visitor);
        if(ExprCond!=null) ExprCond.traverseBottomUp(visitor);
        if(DesignatorIndexMore!=null) DesignatorIndexMore.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Designator_arr_index_cond(\n");

        if(DesignatorName!=null)
            buffer.append(DesignatorName.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ExprCond!=null)
            buffer.append(ExprCond.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(DesignatorIndexMore!=null)
            buffer.append(DesignatorIndexMore.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Designator_arr_index_cond]");
        return buffer.toString();
    }
}
