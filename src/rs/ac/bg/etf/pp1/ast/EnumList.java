// generated with ast extension for cup
// version 0.8
// 5/2/2026 18:16:50


package rs.ac.bg.etf.pp1.ast;

public class EnumList implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private String I1;
    private EnumElem EnumElem;
    private EnumElemNext EnumElemNext;

    public EnumList (String I1, EnumElem EnumElem, EnumElemNext EnumElemNext) {
        this.I1=I1;
        this.EnumElem=EnumElem;
        if(EnumElem!=null) EnumElem.setParent(this);
        this.EnumElemNext=EnumElemNext;
        if(EnumElemNext!=null) EnumElemNext.setParent(this);
    }

    public String getI1() {
        return I1;
    }

    public void setI1(String I1) {
        this.I1=I1;
    }

    public EnumElem getEnumElem() {
        return EnumElem;
    }

    public void setEnumElem(EnumElem EnumElem) {
        this.EnumElem=EnumElem;
    }

    public EnumElemNext getEnumElemNext() {
        return EnumElemNext;
    }

    public void setEnumElemNext(EnumElemNext EnumElemNext) {
        this.EnumElemNext=EnumElemNext;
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
        if(EnumElem!=null) EnumElem.accept(visitor);
        if(EnumElemNext!=null) EnumElemNext.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(EnumElem!=null) EnumElem.traverseTopDown(visitor);
        if(EnumElemNext!=null) EnumElemNext.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(EnumElem!=null) EnumElem.traverseBottomUp(visitor);
        if(EnumElemNext!=null) EnumElemNext.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("EnumList(\n");

        buffer.append(" "+tab+I1);
        buffer.append("\n");

        if(EnumElem!=null)
            buffer.append(EnumElem.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(EnumElemNext!=null)
            buffer.append(EnumElemNext.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [EnumList]");
        return buffer.toString();
    }
}
