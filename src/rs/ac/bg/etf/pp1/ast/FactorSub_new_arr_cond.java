// generated with ast extension for cup
// version 0.8
// 20/6/2026 23:20:22


package rs.ac.bg.etf.pp1.ast;

public class FactorSub_new_arr_cond extends FactorSub {

    private Type Type;
    private ExprCond ExprCond;

    public FactorSub_new_arr_cond (Type Type, ExprCond ExprCond) {
        this.Type=Type;
        if(Type!=null) Type.setParent(this);
        this.ExprCond=ExprCond;
        if(ExprCond!=null) ExprCond.setParent(this);
    }

    public Type getType() {
        return Type;
    }

    public void setType(Type Type) {
        this.Type=Type;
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
        if(Type!=null) Type.accept(visitor);
        if(ExprCond!=null) ExprCond.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(Type!=null) Type.traverseTopDown(visitor);
        if(ExprCond!=null) ExprCond.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(Type!=null) Type.traverseBottomUp(visitor);
        if(ExprCond!=null) ExprCond.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("FactorSub_new_arr_cond(\n");

        if(Type!=null)
            buffer.append(Type.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ExprCond!=null)
            buffer.append(ExprCond.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [FactorSub_new_arr_cond]");
        return buffer.toString();
    }
}
