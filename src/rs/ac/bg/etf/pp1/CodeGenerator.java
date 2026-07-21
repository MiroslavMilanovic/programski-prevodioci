package rs.ac.bg.etf.pp1;

import java.util.Stack;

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
	    if (!(factorSub_var.getDesignator() instanceof Designator_len)
	            && !(factorSub_var.getDesignator() instanceof Designator_map)) {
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
	    Obj obj = factorSub_call.getDesignator().obj;
	    String name = obj.getName();
	    if (name.equals("chr") || name.equals("ord")) {
	        return; 
	    }
	    if (name.equals("len")) {
	        Code.put(Code.arraylength);
	        return;
	    }
		int offset =  obj.getAdr() - Code.pc;
		Code.put(Code.call);
		Code.put2(offset);
	}
	
	    @Override
	    public void visit(DesignatorStatement_call designatorStatement_call) {
	        Obj obj = designatorStatement_call.getDesignator().obj;
	        String name = obj.getName();
	        if (name.equals("chr") || name.equals("ord")) {
	            Code.put(Code.pop);
	            return;
	        }
	        if (name.equals("len")) {
	            Code.put(Code.arraylength);
	            Code.put(Code.pop);
	            return;
	        }
	        int offset = obj.getAdr() - Code.pc;
	        Code.put(Code.call);
	        Code.put2(offset);
	        if (!obj.getType().equals(Tab.noType))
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
	
	
	//CONDITION
	private Stack<Integer> skipCondFact = new Stack<>();
	private Stack<Integer> skipCondition = new Stack<>();
	private Stack<Integer> skipThen = new Stack<>();
	private Stack<Integer> skipElse = new Stack<>();
	
	private int returnRelOp(RelOp relop) {
		if(relop instanceof Relop_eq)
			return Code.eq;
		else if(relop instanceof Relop_ne)
			return Code.ne;
		else if(relop instanceof Relop_ge)
			return Code.ge;
		else if(relop instanceof Relop_gt)
			return Code.gt;
		else if(relop instanceof Relop_le)
			return Code.le;
		else
			return Code.lt;
	}

	@Override
	public void visit(CondFact_expr condFact_expr) {
		Code.loadConst(0);
		Code.putFalseJump(Code.ne, 0);
		skipCondFact.push(Code.pc - 2);
	}
	
	@Override
	public void visit(CondFact_expr_relop_expr condFact_expr_relop_expr) {
		Code.putFalseJump(returnRelOp(condFact_expr_relop_expr.getRelOp()), 0);
		skipCondFact.push(Code.pc - 2);
	}
	
	@Override
	public void visit(CondTerm condTerm) {
		Code.putJump(0);
		skipCondition.push(Code.pc - 2);
		while(!skipCondFact.isEmpty()) {
			Code.fixup(skipCondFact.pop());
		}
	}
	
	@Override
	public void visit(Condition condition) {
		Code.putJump(0);
		skipThen.push(Code.pc - 2); 
		while(!skipCondition.isEmpty())
			Code.fixup(skipCondition.pop());
	}
	
	@Override
	public void visit(ElseStatement_no elseStatement_no) {
		Code.fixup(skipThen.pop());
	}
	
	@Override
	public void visit(Else else_yes) {
		Code.putJump(0);
		skipElse.push(Code.pc - 2);
		Code.fixup(skipThen.pop());
	}
	
	public void visit(ElseStatement_yes elseStatement_yes) {
		Code.fixup(skipElse.pop());
	}
	
	//TERNARNI CONDITION
	@Override
	public void visit(TernaryElse ternaryElse) {
	    Code.putJump(0);
	    skipElse.push(Code.pc - 2);
	    Code.fixup(skipThen.pop());
	}

	@Override
	public void visit(Expression_cond expression_cond) {
	    Code.fixup(skipElse.pop());
	}
	
	@Override
	public void visit(DesignatorStatement_assign_cond designatorStatement_assign_cond) {
	    Code.store(designatorStatement_assign_cond.getDesignator().obj);
	}

	@Override
	public void visit(FactorSub_new_arr_cond factorSub_new_arr_cond) {
	    Code.put(Code.newarray);
	    if (factorSub_new_arr_cond.getType().struct.equals(Tab.charType))
	        Code.put(0);
	    else
	        Code.put(1);
	}

	@Override
	public void visit(SingleStatement_print1_cond singleStatement_print1_cond) {
	    Code.loadConst(0);
	    if (singleStatement_print1_cond.getExprCond().struct.equals(Tab.charType))
	        Code.put(Code.bprint);
	    else
	        Code.put(Code.print);
	}

	@Override
	public void visit(SingleStatement_print2_cond singleStatement_print2_cond) {
	    Code.loadConst(singleStatement_print2_cond.getN2());
	    if (singleStatement_print2_cond.getExprCond().struct.equals(Tab.charType))
	        Code.put(Code.bprint);
	    else
	        Code.put(Code.print);
	}
	
	//FOR PETLJA SA BREAK I CONTINUE
	private Stack<Integer> forCondAddr = new Stack<>();
	private Stack<Integer> forUpdateAddr = new Stack<>();
	private Stack<Integer> forSkipUpdate = new Stack<>();

	@Override
	public void visit(ForConditionStart forConditionStart) {
	    forCondAddr.push(Code.pc);
	    breakAddrs.push(new Stack<Integer>());
	}

	@Override
	public void visit(ForCondition_yes forCondition_yes) {
	    Code.putJump(0);
	    forSkipUpdate.push(Code.pc - 2);
	    forUpdateAddr.push(Code.pc);
	}

	@Override
	public void visit(ForCondition_no forCondition_no) {
	    Code.putJump(0);
	    forSkipUpdate.push(Code.pc - 2);
	    forUpdateAddr.push(Code.pc);
	}

	@Override
	public void visit(ForBodyStart forBodyStart) {
	    Code.putJump(forCondAddr.pop());
	    Code.fixup(forSkipUpdate.pop());
	}

	@Override
	public void visit(SingleStatement_for singleStatement_for) {
	    Code.putJump(forUpdateAddr.pop());
	    if (singleStatement_for.getForCondition() instanceof ForCondition_yes) {
	        Code.fixup(skipThen.pop());
	    }
	    Stack<Integer> breaks = breakAddrs.pop();
	    while (!breaks.isEmpty()) {
	        Code.fixup(breaks.pop());
	    }
	}
	
	//Break Continue
	private Stack<Stack<Integer>> breakAddrs = new Stack<>();

	@Override
	public void visit(SingleStatement_break singleStatement_break) {
	    Code.putJump(0);
	    breakAddrs.peek().push(Code.pc - 2);
	}

	@Override
	public void visit(SingleStatement_continue singleStatement_continue) {
	    Code.putJump(forUpdateAddr.peek());
	}
	
	
	//MAP PETLJA
	private int mapSkipAddr;
	private int mapExprAddr;
	
	@Override
	public void visit(MapStart mapStart) {
	    Code.put(Code.pop);
	    Code.putJump(0);
	    mapSkipAddr = Code.pc - 2;
	}
	
	@Override
	public void visit(MapExprStart mapExprStart) {
	    mapExprAddr = Code.pc;
	}
	
	@Override
	public void visit(Designator_map designatorMap) {
	    Obj arr1 = designatorMap.getDesignatorName().obj;
	    Obj identObj = designatorMap.getDesignatorName1().obj;
	    Obj counterObj = designatorMap.getMapStart().obj;
	    Obj arrResultObj = designatorMap.getMapExprStart().obj;

	    boolean srcIsChar = arr1.getType().getElemType().equals(Tab.charType);
	    boolean dstIsChar = designatorMap.getExpression().struct.equals(Tab.charType);

	    Code.put(dstIsChar ? Code.bastore : Code.astore);

	    Code.load(counterObj);
	    Code.loadConst(1);
	    Code.put(Code.add);
	    Code.store(counterObj);

	    Code.load(counterObj);
	    Code.load(arr1);
	    Code.put(Code.arraylength);
	    Code.putFalseJump(Code.lt, 0);
	    int doneAddr = Code.pc - 2;

	    Code.putJump(0);
	    int continueAddr = Code.pc - 2;

	    Code.fixup(mapSkipAddr);

	    Code.load(arr1);
	    Code.put(Code.arraylength);
	    Code.put(Code.newarray);
	    Code.put(dstIsChar ? 0 : 1);
	    Code.store(arrResultObj);

	    Code.loadConst(0);
	    Code.store(counterObj);

	    int reloadAddr = Code.pc;
	    Code.fixup(continueAddr);

	    Code.load(arr1);
	    Code.load(counterObj);
	    Code.put(srcIsChar ? Code.baload : Code.aload);
	    Code.store(identObj);

	    Code.load(arrResultObj);
	    Code.load(counterObj);
	    Code.putJump(mapExprAddr);

	    Code.fixup(doneAddr);
	    Code.load(arrResultObj);
	}
	
}
