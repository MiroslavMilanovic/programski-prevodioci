// generated with ast extension for cup
// version 0.8
// 20/6/2026 23:20:22


package rs.ac.bg.etf.pp1.ast;

public class Designator_arr_index extends Designator {

    private DesignatorName DesignatorName;
    private Expression Expression;
    private DesignatorIndexMore DesignatorIndexMore;

    public Designator_arr_index (DesignatorName DesignatorName, Expression Expression, DesignatorIndexMore DesignatorIndexMore) {
        this.DesignatorName=DesignatorName;
        if(DesignatorName!=null) DesignatorName.setParent(this);
        this.Expression=Expression;
        if(Expression!=null) Expression.setParent(this);
        this.DesignatorIndexMore=DesignatorIndexMore;
        if(DesignatorIndexMore!=null) DesignatorIndexMore.setParent(this);
    }

    public DesignatorName getDesignatorName() {
        return DesignatorName;
    }

    public void setDesignatorName(DesignatorName DesignatorName) {
        this.DesignatorName=DesignatorName;
    }

    public Expression getExpression() {
        return Expression;
    }

    public void setExpression(Expression Expression) {
        this.Expression=Expression;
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
        if(Expression!=null) Expression.accept(visitor);
        if(DesignatorIndexMore!=null) DesignatorIndexMore.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DesignatorName!=null) DesignatorName.traverseTopDown(visitor);
        if(Expression!=null) Expression.traverseTopDown(visitor);
        if(DesignatorIndexMore!=null) DesignatorIndexMore.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DesignatorName!=null) DesignatorName.traverseBottomUp(visitor);
        if(Expression!=null) Expression.traverseBottomUp(visitor);
        if(DesignatorIndexMore!=null) DesignatorIndexMore.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Designator_arr_index(\n");

        if(DesignatorName!=null)
            buffer.append(DesignatorName.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Expression!=null)
            buffer.append(Expression.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(DesignatorIndexMore!=null)
            buffer.append(DesignatorIndexMore.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Designator_arr_index]");
        return buffer.toString();
    }
}
