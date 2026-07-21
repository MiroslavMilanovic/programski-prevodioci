// generated with ast extension for cup
// version 0.8
// 21/6/2026 16:40:43


package rs.ac.bg.etf.pp1.ast;

public class SingleStatement_return1_cond extends SingleStatement {

    private ExprCond ExprCond;

    public SingleStatement_return1_cond (ExprCond ExprCond) {
        this.ExprCond=ExprCond;
        if(ExprCond!=null) ExprCond.setParent(this);
    }

    public ExprCond getExprCond() {
        return ExprCond;
    }

    public void setExprCond(ExprCond ExprCond) {
        this.ExprCond=ExprCond;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ExprCond!=null) ExprCond.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ExprCond!=null) ExprCond.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ExprCond!=null) ExprCond.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("SingleStatement_return1_cond(\n");

        if(ExprCond!=null)
            buffer.append(ExprCond.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [SingleStatement_return1_cond]");
        return buffer.toString();
    }
}
