// generated with ast extension for cup
// version 0.8
// 20/6/2026 23:20:22


package rs.ac.bg.etf.pp1.ast;

public class EnumElemNext_comma extends EnumElemNext {

    private EnumElem EnumElem;
    private EnumElemNext EnumElemNext;

    public EnumElemNext_comma (EnumElem EnumElem, EnumElemNext EnumElemNext) {
        this.EnumElem=EnumElem;
        if(EnumElem!=null) EnumElem.setParent(this);
        this.EnumElemNext=EnumElemNext;
        if(EnumElemNext!=null) EnumElemNext.setParent(this);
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
        buffer.append("EnumElemNext_comma(\n");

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
        buffer.append(") [EnumElemNext_comma]");
        return buffer.toString();
    }
}
