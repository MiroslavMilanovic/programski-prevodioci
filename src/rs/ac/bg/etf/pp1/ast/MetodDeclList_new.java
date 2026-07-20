// generated with ast extension for cup
// version 0.8
// 20/6/2026 23:20:22


package rs.ac.bg.etf.pp1.ast;

public class MetodDeclList_new extends MetodDeclList {

    private MetodDeclList MetodDeclList;
    private MetodDecl MetodDecl;

    public MetodDeclList_new (MetodDeclList MetodDeclList, MetodDecl MetodDecl) {
        this.MetodDeclList=MetodDeclList;
        if(MetodDeclList!=null) MetodDeclList.setParent(this);
        this.MetodDecl=MetodDecl;
        if(MetodDecl!=null) MetodDecl.setParent(this);
    }

    public MetodDeclList getMetodDeclList() {
        return MetodDeclList;
    }

    public void setMetodDeclList(MetodDeclList MetodDeclList) {
        this.MetodDeclList=MetodDeclList;
    }

    public MetodDecl getMetodDecl() {
        return MetodDecl;
    }

    public void setMetodDecl(MetodDecl MetodDecl) {
        this.MetodDecl=MetodDecl;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(MetodDeclList!=null) MetodDeclList.accept(visitor);
        if(MetodDecl!=null) MetodDecl.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(MetodDeclList!=null) MetodDeclList.traverseTopDown(visitor);
        if(MetodDecl!=null) MetodDecl.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(MetodDeclList!=null) MetodDeclList.traverseBottomUp(visitor);
        if(MetodDecl!=null) MetodDecl.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("MetodDeclList_new(\n");

        if(MetodDeclList!=null)
            buffer.append(MetodDeclList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(MetodDecl!=null)
            buffer.append(MetodDecl.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [MetodDeclList_new]");
        return buffer.toString();
    }
}
