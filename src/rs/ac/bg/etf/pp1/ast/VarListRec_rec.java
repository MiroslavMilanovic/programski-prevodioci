// generated with ast extension for cup
// version 0.8
// 21/6/2026 16:40:43


package rs.ac.bg.etf.pp1.ast;

public class VarListRec_rec extends VarListRec {

    private VarList VarList;
    private VarListRec VarListRec;

    public VarListRec_rec (VarList VarList, VarListRec VarListRec) {
        this.VarList=VarList;
        if(VarList!=null) VarList.setParent(this);
        this.VarListRec=VarListRec;
        if(VarListRec!=null) VarListRec.setParent(this);
    }

    public VarList getVarList() {
        return VarList;
    }

    public void setVarList(VarList VarList) {
        this.VarList=VarList;
    }

    public VarListRec getVarListRec() {
        return VarListRec;
    }

    public void setVarListRec(VarListRec VarListRec) {
        this.VarListRec=VarListRec;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(VarList!=null) VarList.accept(visitor);
        if(VarListRec!=null) VarListRec.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(VarList!=null) VarList.traverseTopDown(visitor);
        if(VarListRec!=null) VarListRec.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(VarList!=null) VarList.traverseBottomUp(visitor);
        if(VarListRec!=null) VarListRec.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("VarListRec_rec(\n");

        if(VarList!=null)
            buffer.append(VarList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(VarListRec!=null)
            buffer.append(VarListRec.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [VarListRec_rec]");
        return buffer.toString();
    }
}
