// generated with ast extension for cup
// version 0.8
// 21/6/2026 16:40:43


package rs.ac.bg.etf.pp1.ast;

public class SingleStatement_print2_cond extends SingleStatement {

    private ExprCond ExprCond;
    private Integer N2;

    public SingleStatement_print2_cond (ExprCond ExprCond, Integer N2) {
        this.ExprCond=ExprCond;
        if(ExprCond!=null) ExprCond.setParent(this);
        this.N2=N2;
    }

    public ExprCond getExprCond() {
        return ExprCond;
    }

    public void setExprCond(ExprCond ExprCond) {
        this.ExprCond=ExprCond;
    }

    public Integer getN2() {
        return N2;
    }

    public void setN2(Integer N2) {
        this.N2=N2;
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
        buffer.append("SingleStatement_print2_cond(\n");

        if(ExprCond!=null)
            buffer.append(ExprCond.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(" "+tab+N2);
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [SingleStatement_print2_cond]");
        return buffer.toString();
    }
}
