// generated with ast extension for cup
// version 0.8
// 21/6/2026 16:40:43


package rs.ac.bg.etf.pp1.ast;

public class Designator_map extends Designator {

    private DesignatorName DesignatorName;
    private MapStart MapStart;
    private DesignatorName DesignatorName1;
    private MapExprStart MapExprStart;
    private Expression Expression;

    public Designator_map (DesignatorName DesignatorName, MapStart MapStart, DesignatorName DesignatorName1, MapExprStart MapExprStart, Expression Expression) {
        this.DesignatorName=DesignatorName;
        if(DesignatorName!=null) DesignatorName.setParent(this);
        this.MapStart=MapStart;
        if(MapStart!=null) MapStart.setParent(this);
        this.DesignatorName1=DesignatorName1;
        if(DesignatorName1!=null) DesignatorName1.setParent(this);
        this.MapExprStart=MapExprStart;
        if(MapExprStart!=null) MapExprStart.setParent(this);
        this.Expression=Expression;
        if(Expression!=null) Expression.setParent(this);
    }

    public DesignatorName getDesignatorName() {
        return DesignatorName;
    }

    public void setDesignatorName(DesignatorName DesignatorName) {
        this.DesignatorName=DesignatorName;
    }

    public MapStart getMapStart() {
        return MapStart;
    }

    public void setMapStart(MapStart MapStart) {
        this.MapStart=MapStart;
    }

    public DesignatorName getDesignatorName1() {
        return DesignatorName1;
    }

    public void setDesignatorName1(DesignatorName DesignatorName1) {
        this.DesignatorName1=DesignatorName1;
    }

    public MapExprStart getMapExprStart() {
        return MapExprStart;
    }

    public void setMapExprStart(MapExprStart MapExprStart) {
        this.MapExprStart=MapExprStart;
    }

    public Expression getExpression() {
        return Expression;
    }

    public void setExpression(Expression Expression) {
        this.Expression=Expression;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(DesignatorName!=null) DesignatorName.accept(visitor);
        if(MapStart!=null) MapStart.accept(visitor);
        if(DesignatorName1!=null) DesignatorName1.accept(visitor);
        if(MapExprStart!=null) MapExprStart.accept(visitor);
        if(Expression!=null) Expression.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(DesignatorName!=null) DesignatorName.traverseTopDown(visitor);
        if(MapStart!=null) MapStart.traverseTopDown(visitor);
        if(DesignatorName1!=null) DesignatorName1.traverseTopDown(visitor);
        if(MapExprStart!=null) MapExprStart.traverseTopDown(visitor);
        if(Expression!=null) Expression.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(DesignatorName!=null) DesignatorName.traverseBottomUp(visitor);
        if(MapStart!=null) MapStart.traverseBottomUp(visitor);
        if(DesignatorName1!=null) DesignatorName1.traverseBottomUp(visitor);
        if(MapExprStart!=null) MapExprStart.traverseBottomUp(visitor);
        if(Expression!=null) Expression.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Designator_map(\n");

        if(DesignatorName!=null)
            buffer.append(DesignatorName.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(MapStart!=null)
            buffer.append(MapStart.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(DesignatorName1!=null)
            buffer.append(DesignatorName1.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(MapExprStart!=null)
            buffer.append(MapExprStart.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Expression!=null)
            buffer.append(Expression.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Designator_map]");
        return buffer.toString();
    }
}
