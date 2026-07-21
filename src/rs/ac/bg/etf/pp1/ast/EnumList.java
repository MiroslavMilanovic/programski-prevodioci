// generated with ast extension for cup
// version 0.8
// 21/6/2026 14:29:56


package rs.ac.bg.etf.pp1.ast;

public class EnumList implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private EnumName EnumName;
    private EnumElem EnumElem;
    private EnumElemNext EnumElemNext;

    public EnumList (EnumName EnumName, EnumElem EnumElem, EnumElemNext EnumElemNext) {
        this.EnumName=EnumName;
        if(EnumName!=null) EnumName.setParent(this);
        this.EnumElem=EnumElem;
        if(EnumElem!=null) EnumElem.setParent(this);
        this.EnumElemNext=EnumElemNext;
        if(EnumElemNext!=null) EnumElemNext.setParent(this);
    }

    public EnumName getEnumName() {
        return EnumName;
    }

    public void setEnumName(EnumName EnumName) {
        this.EnumName=EnumName;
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
        if(EnumName!=null) EnumName.accept(visitor);
        if(EnumElem!=null) EnumElem.accept(visitor);
        if(EnumElemNext!=null) EnumElemNext.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(EnumName!=null) EnumName.traverseTopDown(visitor);
        if(EnumElem!=null) EnumElem.traverseTopDown(visitor);
        if(EnumElemNext!=null) EnumElemNext.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(EnumName!=null) EnumName.traverseBottomUp(visitor);
        if(EnumElem!=null) EnumElem.traverseBottomUp(visitor);
        if(EnumElemNext!=null) EnumElemNext.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("EnumList(\n");

        if(EnumName!=null)
            buffer.append(EnumName.toString("  "+tab));
        else
            buffer.append(tab+"  null");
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
