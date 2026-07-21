// generated with ast extension for cup
// version 0.8
// 21/6/2026 14:29:56


package rs.ac.bg.etf.pp1.ast;

public class MulOp_mul extends MulOp {

    public MulOp_mul () {
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("MulOp_mul(\n");

        buffer.append(tab);
        buffer.append(") [MulOp_mul]");
        return buffer.toString();
    }
}
