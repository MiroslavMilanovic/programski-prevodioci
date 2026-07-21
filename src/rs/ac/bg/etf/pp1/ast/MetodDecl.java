// generated with ast extension for cup
// version 0.8
// 21/6/2026 16:40:43


package rs.ac.bg.etf.pp1.ast;

public class MetodDecl implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private MetodRetName MetodRetName;
    private FormParList FormParList;
    private VarListRec VarListRec;
    private StatementList StatementList;

    public MetodDecl (MetodRetName MetodRetName, FormParList FormParList, VarListRec VarListRec, StatementList StatementList) {
        this.MetodRetName=MetodRetName;
        if(MetodRetName!=null) MetodRetName.setParent(this);
        this.FormParList=FormParList;
        if(FormParList!=null) FormParList.setParent(this);
        this.VarListRec=VarListRec;
        if(VarListRec!=null) VarListRec.setParent(this);
        this.StatementList=StatementList;
        if(StatementList!=null) StatementList.setParent(this);
    }

    public MetodRetName getMetodRetName() {
        return MetodRetName;
    }

    public void setMetodRetName(MetodRetName MetodRetName) {
        this.MetodRetName=MetodRetName;
    }

    public FormParList getFormParList() {
        return FormParList;
    }

    public void setFormParList(FormParList FormParList) {
        this.FormParList=FormParList;
    }

    public VarListRec getVarListRec() {
        return VarListRec;
    }

    public void setVarListRec(VarListRec VarListRec) {
        this.VarListRec=VarListRec;
    }

    public StatementList getStatementList() {
        return StatementList;
    }

    public void setStatementList(StatementList StatementList) {
        this.StatementList=StatementList;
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
        if(MetodRetName!=null) MetodRetName.accept(visitor);
        if(FormParList!=null) FormParList.accept(visitor);
        if(VarListRec!=null) VarListRec.accept(visitor);
        if(StatementList!=null) StatementList.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(MetodRetName!=null) MetodRetName.traverseTopDown(visitor);
        if(FormParList!=null) FormParList.traverseTopDown(visitor);
        if(VarListRec!=null) VarListRec.traverseTopDown(visitor);
        if(StatementList!=null) StatementList.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(MetodRetName!=null) MetodRetName.traverseBottomUp(visitor);
        if(FormParList!=null) FormParList.traverseBottomUp(visitor);
        if(VarListRec!=null) VarListRec.traverseBottomUp(visitor);
        if(StatementList!=null) StatementList.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("MetodDecl(\n");

        if(MetodRetName!=null)
            buffer.append(MetodRetName.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(FormParList!=null)
            buffer.append(FormParList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(VarListRec!=null)
            buffer.append(VarListRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(StatementList!=null)
            buffer.append(StatementList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [MetodDecl]");
        return buffer.toString();
    }
}
