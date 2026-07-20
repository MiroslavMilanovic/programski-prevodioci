// generated with ast extension for cup
// version 0.8
// 20/6/2026 23:20:22


package rs.ac.bg.etf.pp1.ast;

public class CaseStatementList implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private CaseStatement CaseStatement;
    private CaseStatementMore CaseStatementMore;

    public CaseStatementList (CaseStatement CaseStatement, CaseStatementMore CaseStatementMore) {
        this.CaseStatement=CaseStatement;
        if(CaseStatement!=null) CaseStatement.setParent(this);
        this.CaseStatementMore=CaseStatementMore;
        if(CaseStatementMore!=null) CaseStatementMore.setParent(this);
    }

    public CaseStatement getCaseStatement() {
        return CaseStatement;
    }

    public void setCaseStatement(CaseStatement CaseStatement) {
        this.CaseStatement=CaseStatement;
    }

    public CaseStatementMore getCaseStatementMore() {
        return CaseStatementMore;
    }

    public void setCaseStatementMore(CaseStatementMore CaseStatementMore) {
        this.CaseStatementMore=CaseStatementMore;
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
        if(CaseStatement!=null) CaseStatement.accept(visitor);
        if(CaseStatementMore!=null) CaseStatementMore.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(CaseStatement!=null) CaseStatement.traverseTopDown(visitor);
        if(CaseStatementMore!=null) CaseStatementMore.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(CaseStatement!=null) CaseStatement.traverseBottomUp(visitor);
        if(CaseStatementMore!=null) CaseStatementMore.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("CaseStatementList(\n");

        if(CaseStatement!=null)
            buffer.append(CaseStatement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(CaseStatementMore!=null)
            buffer.append(CaseStatementMore.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [CaseStatementList]");
        return buffer.toString();
    }
}
