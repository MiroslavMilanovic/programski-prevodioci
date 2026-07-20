package rs.ac.bg.etf.pp1;

import rs.ac.bg.etf.pp1.ast.*;
import rs.etf.pp1.mj.runtime.Code;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;

public class CodeGenerator extends VisitorAdaptor {

	private int mainPc;
	public int getmainPc() {
		return this.mainPc;
	}
	
	
	//generisanje metode
	@Override
	public void visit(MetodRetName_return metodRetName_return) {
		metodRetName_return.obj.setAdr(Code.pc);
		Code.put(Code.enter);
		Code.put(metodRetName_return.obj.getLevel());
		Code.put(metodRetName_return.obj.getLocalSymbols().size());
	}
	
	@Override
	public void visit(MetodRetName_void metodRetName_void) {
	    if (metodRetName_void.obj.getName().equals("main")) {
	        mainPc = Code.pc;
	    }
	    metodRetName_void.obj.setAdr(Code.pc);
		Code.put(Code.enter);
		Code.put(metodRetName_void.obj.getLevel());
		Code.put(metodRetName_void.obj.getLocalSymbols().size());
	}
	
	@Override
	public void visit(MetodDecl metodDecl) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	
	//operacije	
	@Override
	public void visit(AddopTermList_add addopTermList_add) {
		if(addopTermList_add.getAddOp() instanceof AddOp_plus)
			Code.put(Code.add);
		else if(addopTermList_add.getAddOp() instanceof AddOp_minus)
			Code.put(Code.sub);
	}
	
	@Override
	public void visit(MulopFactorList_mul mulopFactorList_mul) {
		if(mulopFactorList_mul.getMulOp() instanceof MulOp_mul)
			Code.put(Code.mul);
		else if(mulopFactorList_mul.getMulOp() instanceof MulOp_div)
			Code.put(Code.div);
		else if(mulopFactorList_mul.getMulOp() instanceof MulOp_rem)
			Code.put(Code.rem);
	}
	
	@Override
	public void visit(FactorSub_num factorSub_num) {
		Code.loadConst(factorSub_num.getN1());
	}
	
	@Override
	public void visit(FactorSub_char factorSub_char) {
		Code.loadConst(factorSub_char.getC1());
	}
	
	@Override
	public void visit(FactorSub_bool factorSub_bool) {
		Code.loadConst(factorSub_bool.getB1());
	}
	
	@Override
	public void visit(FactorSub_var factorSub_var) {
	    if (!(factorSub_var.getDesignator() instanceof Designator_len)) {
	        Code.load(factorSub_var.getDesignator().obj);
	    }
	}
	
	@Override
	public void visit(DesignatorName designatorName) {
	    if (designatorName.obj.getKind() == Obj.Var) {
	        Code.load(designatorName.obj);
	    }
	}
	
	//Dodela
	@Override
	public void visit(DesignatorStatement_assign designatorStatement_assign) {
		Code.store(designatorStatement_assign.getDesignator().obj);
	}
	
	@Override
	public void visit(Factor factor) {
		if(factor.getUnary() instanceof Unary_m)
			Code.put(Code.neg);
	}
	
	//Dohvatanje niza
	@Override
	public void visit(Designator_len designator_len) {
	    Code.put(Code.arraylength);
	}
	
	@Override
	public void visit(FactorSub_new_arr factorSub_new_arr) {
	    Code.put(Code.newarray);
	    if(factorSub_new_arr.getType().struct.equals(Tab.charType))
	    	Code.put(0);
	    else
	    	Code.put(1);
	}
	
	//INC I DEC
	@Override
	public void visit(DesignatorStatement_inc designatorStatement_inc) {
		if(designatorStatement_inc.getDesignator().obj.getKind() == Obj.Elem) {
			Code.put(Code.dup2);
		}
		Code.load(designatorStatement_inc.getDesignator().obj);
		Code.loadConst(1);
		Code.put(Code.add);
		Code.store(designatorStatement_inc.getDesignator().obj);
	}
	
	@Override
	public void visit(DesignatorStatement_dec designatorStatement_dec) {
		if(designatorStatement_dec.getDesignator().obj.getKind() == Obj.Elem) {
			Code.put(Code.dup2);
		}
		Code.load(designatorStatement_dec.getDesignator().obj);
		Code.loadConst(1);
		Code.put(Code.sub);
		Code.store(designatorStatement_dec.getDesignator().obj);
	}
	
	//READ i PRINT
	@Override
	public void visit(SingleStatement_read singleStatement_read) {
		if(singleStatement_read.getDesignator().obj.getType().equals(Tab.charType)) {
			Code.put(Code.bread);
		}
		else Code.put(Code.read);
		Code.store(singleStatement_read.getDesignator().obj);
	}
	
	@Override
	public void visit(SingleStatement_print1 singleStatement_print1) {
		Code.loadConst(0);
		if(singleStatement_print1.getExpression().struct.equals(Tab.charType))
			Code.put(Code.bprint);
		else Code.put(Code.print);
	}
	
	@Override
	public void visit(SingleStatement_print2 singleStatement_print2) {
		Code.loadConst(singleStatement_print2.getN2());
		if(singleStatement_print2.getExpression().struct.equals(Tab.charType))
			Code.put(Code.bprint);
		else Code.put(Code.print);
	}
	
	//POZIV I RETURN IZ FUNKCIJE
	@Override
	public void visit(FactorSub_call factorSub_call) {
		int offset =  factorSub_call.getDesignator().obj.getAdr() - Code.pc;
		Code.put(Code.call);
		Code.put2(offset);
	}
	
	@Override
	public void visit(DesignatorStatement_call designatorStatement_call) {
		int offset =  designatorStatement_call.getDesignator().obj.getAdr() - Code.pc;
		Code.put(Code.call);
		Code.put2(offset);
		if(!designatorStatement_call.getDesignator().obj.getType().equals(Tab.noType))
			Code.put(Code.pop);
	}
	
	@Override
	public void visit(SingleStatement_return1 singleStatement_return1) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	
	@Override
	public void visit(SingleStatement_return2 singleStatement_return2) {
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	
	@Override
	public void visit(SingleStatement_return1_cond singleStatement_return1_cond) {
		Code.put(Code.exit);
		Code.put(Code.return_);	
	}
}
