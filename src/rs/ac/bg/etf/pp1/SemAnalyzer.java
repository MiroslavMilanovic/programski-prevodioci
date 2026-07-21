package rs.ac.bg.etf.pp1;

import java.util.HashSet;
import java.util.Set;

import org.apache.log4j.Logger;

import rs.ac.bg.etf.pp1.ast.*;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Struct;

public class SemAnalyzer extends VisitorAdaptor {

	/*POLJA KLASE*/
	private boolean errorDetected = false;
	Logger log = Logger.getLogger(getClass());
	private Obj currentProg;
	private Struct currentType;
	private int constant;
	private Struct constType;
	private Struct boolType = Tab.find("bool").getType();
	private Struct currentEnum;
	private int lastEnumValue;
	private Set<Integer> usedEnumValues = new HashSet<Integer>();
	private boolean mainHappened;
	private Obj currentMethod;
	private int forCount = 0;
	private int switchCount = 0;
	int nVars;


	/* LOG MESSAGES */
	public void report_error(String message, SyntaxNode info) {
		errorDetected  = true;
		StringBuilder msg = new StringBuilder(message);
		int line = (info == null) ? 0: info.getLine();
		if (line != 0)
			msg.append (" na liniji ").append(line);
		log.error(msg.toString());
	}

	public void report_info(String message, SyntaxNode info) {
		StringBuilder msg = new StringBuilder(message);
		int line = (info == null) ? 0: info.getLine();
		if (line != 0)
			msg.append (" na liniji ").append(line);
		log.info(msg.toString());
	}

	public boolean passed() {
		return !errorDetected;
	}
	
	/*PROG VISITS*/
	@Override
	public void visit(Program program) {
		nVars = Tab.currentScope().getnVars();
		Tab.chainLocalSymbols(currentProg);
		Tab.closeScope();
		
		if(!mainHappened) {
			report_error("program program mora imati void main metodu bez formalnih parametara", program);
		}
	}
	
	@Override
	public void visit(ProgramName programName) {
		currentProg = Tab.insert(Obj.Prog, programName.getI1(), Tab.noType);
		Tab.openScope();
	}
	
	/*CONST DECLARATION*/
	@Override
	public void visit(ConstAssign constAssign) {
		Obj constObj = Tab.find(constAssign.getI1());
		if (Tab.currentScope.findSymbol(constAssign.getI1()) != null) {
		    report_error("visestruka definicija konstante " + constAssign.getI1(), constAssign);
		}
		else if(!constType.assignableTo(currentType)) {
			report_error("Neadekvatna dodela konstatni: " + constAssign.getI1(), constAssign);
		}
		else {
			constObj = Tab.insert(Obj.Con, constAssign.getI1(), currentType);
			constObj.setAdr(constant);
		}
	}
	
	@Override
	public void visit(Value_int value_int) {
		constant = value_int.getN1();
		constType = Tab.intType;
	}
	@Override
	public void visit(Value_char value_char) {
		constant = value_char.getC1();
		constType = Tab.charType;
	}
	@Override
	public void visit(Value_bool value_bool) {
		constant = value_bool.getB1();
		constType = boolType;
	}
	
	
	/*VAR DECLARATION*/
	@Override
	public void visit(VarAssign_normal varAssign_normal) {
		Obj varObj = Tab.find(varAssign_normal.getI1());
		if (Tab.currentScope.findSymbol(varAssign_normal.getI1()) != null) {
		    report_error("visestruka definicija promenljive " + varAssign_normal.getI1(), varAssign_normal);
		}
		else {
			varObj = Tab.insert(Obj.Var, varAssign_normal.getI1(), currentType);
		}
	}
	public void visit(VarAssign_array varAssign_array) {
		Obj varObj = Tab.find(varAssign_array.getI1());
		if (Tab.currentScope.findSymbol(varAssign_array.getI1()) != null) {
		    report_error("visestruka definicija promenljive " + varAssign_array.getI1(), varAssign_array);
		}
		else {
			varObj = Tab.insert(Obj.Var, varAssign_array.getI1(), new Struct(Struct.Array, currentType));
		}
	}
	
	
	
	/*ENUM DECLARATION*/
	@Override
	public void visit(EnumName enumName) {
		if (Tab.currentScope.findSymbol(enumName.getI1()) != null) {
			report_error("visestruka definicija imena " + enumName.getI1(), enumName);
			currentEnum = new Struct(Struct.Enum); // "prazna" da sledeci visit-ovi ne puknu
		} else {
			currentEnum = new Struct(Struct.Enum);
			Tab.insert(Obj.Type, enumName.getI1(), currentEnum);
		}
		Tab.openScope();
		lastEnumValue = -1;
		usedEnumValues.clear();
	}

	@Override
	public void visit(EnumElem_normal e) {
		insertEnumConst(e.getI1(), lastEnumValue + 1, e);
	}

	@Override
	public void visit(EnumElem_int e) {
		insertEnumConst(e.getI1(), e.getN2(), e);
	}

	private void insertEnumConst(String name, int value, SyntaxNode info) {
		if (Tab.currentScope.findSymbol(name) != null) {
			report_error("visestruka definicija konstante nabrajanja " + name, info);
			return;
		}
		if (usedEnumValues.contains(value)) {
			report_error("vrednost " + value + " se ponavlja u nabrajanju za konstantu " + name, info);
			return;
		}
		Obj enumConst = Tab.insert(Obj.Con, name, Tab.intType);
		enumConst.setAdr(value);
		usedEnumValues.add(value);
		lastEnumValue = value;
	}

	@Override
	public void visit(EnumList enumList) {
		Tab.chainLocalSymbols(currentEnum);
		Tab.closeScope();
	}

	@Override
	public void visit(Type type) {
		Obj typeObj = Tab.find(type.getI1());
		if (typeObj == Tab.noObj) {
			report_error("nepostojeci tip podatka:" + type.getI1(), type);
			type.struct = currentType = Tab.noType;
		}
		else if(typeObj.getKind() != Obj.Type) {
			report_error("neadekvatan tip podatka" + type.getI1(), type);
			type.struct = currentType = Tab.noType;
		}
		else 
			type.struct = currentType = typeObj.getType();
	}
	
	/*METOD DECLARATION*/
	@Override
	public void visit(MetodRetName_void metodRetName_void) {
		if (Tab.currentScope.findSymbol(metodRetName_void.getI1()) != null) {
			report_error("visestruka definicija metode " + metodRetName_void.getI1(), metodRetName_void);
		}
		if(metodRetName_void.getI1().equals("main")) {
			mainHappened = true;
		}
		metodRetName_void.obj = currentMethod = Tab.insert(Obj.Meth, metodRetName_void.getI1(), Tab.noType);
		Tab.openScope();
	}

	@Override
	public void visit(MetodRetName_return metodRetName_return) {
		if (Tab.currentScope.findSymbol(metodRetName_return.getI2()) != null) {
			report_error("visestruka definicija metode " + metodRetName_return.getI2(), metodRetName_return);
		}
		metodRetName_return.obj = currentMethod = Tab.insert(Obj.Meth, metodRetName_return.getI2(), currentType);
		Tab.openScope();
	}
	
	@Override
	public void visit(MetodDecl metodDecl) {
		Tab.chainLocalSymbols(currentMethod);
		Tab.closeScope();
		currentMethod = null;
	}
	
	/*FORMAL PARAMETERS DECLARATION*/
	@Override
	public void visit(FormPar_normal formPar_normal) {
		if(currentMethod.getName().equals("main")) mainHappened = false;
		if (Tab.currentScope.findSymbol(formPar_normal.getI2()) != null) {
		    report_error("visestruka definicija formalnog parametra " + formPar_normal.getI2(), formPar_normal);
		}
		else {
			Obj varObj = Tab.insert(Obj.Var, formPar_normal.getI2(), currentType);
		    varObj.setFpPos(1);
		    currentMethod.setLevel(currentMethod.getLevel() + 1);
		}
	}

	@Override
	public void visit(FormPar_array formPar_array) {
		if(currentMethod.getName().equals("main")) mainHappened = false;
		if (Tab.currentScope.findSymbol(formPar_array.getI2()) != null) {
		    report_error("visestruka definicija formalnog parametra " + formPar_array.getI2(), formPar_array);
		}
		else {
			Obj varObj = Tab.insert(Obj.Var, formPar_array.getI2(), new Struct(Struct.Array, currentType));
		    varObj.setFpPos(1);
		    currentMethod.setLevel(currentMethod.getLevel() + 1);
		}
	}
	
	/*CONTEXT CONDITIONS*/
	@Override
	public void visit(FactorSub_char factorSub_char) {
		factorSub_char.struct = Tab.charType;
	}
	@Override
	public void visit(FactorSub_num factorSub_num) {
		factorSub_num.struct = Tab.intType;
	}
	@Override
	public void visit(FactorSub_bool factorSub_bool) {
		factorSub_bool.struct = boolType;
	}
	@Override
	public void visit(Designator_var designator_var) {
	    Obj obj = Tab.find(designator_var.getI1());
	    if (obj == Tab.noObj) {
	        report_error("nepostojece ime: " + designator_var.getI1(), designator_var);
	    }
	    designator_var.obj = obj;
	}

	@Override
	public void visit(FactorSub_var factorSub_var) {
	    factorSub_var.struct = factorSub_var.getDesignator().obj.getType();
	}
	@Override
	public void visit(FactorSub_expr factorSub_expr) {
		factorSub_expr.struct = factorSub_expr.getExpression().struct;
	}
	@Override
	public void visit(FactorSub_new_arr factorSub_new_arr) {
	    if (!factorSub_new_arr.getExpression().struct.equals(Tab.intType)) {
	        report_error("Velicina niza mora biti tipa int", factorSub_new_arr);
	    }
	    factorSub_new_arr.struct = new Struct(Struct.Array, currentType);
	}
	
	@Override
	public void visit(Factor factor) {
		if(factor.getUnary() instanceof Unary_m) {
			if(factor.getFactorSub().struct.equals(Tab.intType)) {
				factor.struct = Tab.intType;
			}
			else {
				report_error("Negacija ne int tipa", factor);
				factor.struct = Tab.noType;
			}
		}
		else factor.struct = factor.getFactorSub().struct;
	}
	
	@Override
	public void visit(MulopFactorList_fact mulopFactorList_fact) {
		mulopFactorList_fact.struct = mulopFactorList_fact.getFactor().struct;
	}

	@Override
	public void visit(MulopFactorList_mul mulopFactorList_mul) {
	    if (mulopFactorList_mul.getMulopFactorList().struct.equals(Tab.intType)
	            && mulopFactorList_mul.getFactor().struct.equals(Tab.intType)) {
	        mulopFactorList_mul.struct = Tab.intType;
	    } else {
	        report_error("Operandi mnozenja/deljenja moraju biti int", mulopFactorList_mul);
	        mulopFactorList_mul.struct = Tab.noType;
	    }
	}

	@Override
	public void visit(Term term) {
	    term.struct = term.getMulopFactorList().struct;
	}

	@Override
	public void visit(AddopTermList_term addopTermList_term) {
	    addopTermList_term.struct = addopTermList_term.getTerm().struct;
	}

	@Override
	public void visit(AddopTermList_add addopTermList_add) {
	    if (addopTermList_add.getAddopTermList().struct.equals(Tab.intType)
	            && addopTermList_add.getTerm().struct.equals(Tab.intType)) {
	        addopTermList_add.struct = Tab.intType;
	    } else {
	        report_error("Operandi sabiranja/oduzimanja moraju biti int", addopTermList_add);
	        addopTermList_add.struct = Tab.noType;
	    }
	}

	@Override
	public void visit(Expression expression) {
	    expression.struct = expression.getAddopTermList().struct;
	}
	
	/*NAREDBE DODELE*/
	@Override
	public void visit(DesignatorStatement_assign designatorStatement_assign) {
	    Obj obj = designatorStatement_assign.getDesignator().obj;
	    if (obj.getKind() != Obj.Var && obj.getKind() != Obj.Elem && obj.getKind() != Obj.Fld) {
	        report_error("Designator mora oznacavati promenljivu, element niza ili polje", designatorStatement_assign);
	    }
	    else if (!designatorStatement_assign.getExpression().struct.assignableTo(obj.getType())) {
	        report_error("Tip izraza nije kompatibilan sa tipom dodele", designatorStatement_assign);
	    }
	}
	@Override
	public void visit(DesignatorStatement_inc designatorStatement_inc) {
	    Obj obj = designatorStatement_inc.getDesignator().obj;
	    if (obj.getKind() != Obj.Var && obj.getKind() != Obj.Elem && obj.getKind() != Obj.Fld) {
	        report_error("Designator mora oznacavati promenljivu, element niza ili polje", designatorStatement_inc);
	    }
	    else if (!obj.getType().equals(Tab.intType)) {
	        report_error("Designator za ++ mora biti tipa int", designatorStatement_inc);
	    }
	}
	@Override
	public void visit(DesignatorStatement_dec designatorStatement_dec) {
	    Obj obj = designatorStatement_dec.getDesignator().obj;
	    if (obj.getKind() != Obj.Var && obj.getKind() != Obj.Elem && obj.getKind() != Obj.Fld) {
	        report_error("Designator mora oznacavati promenljivu, element niza ili polje", designatorStatement_dec);
	    }
	    else if (!obj.getType().equals(Tab.intType)) {
	        report_error("Designator za -- mora biti tipa int", designatorStatement_dec);
	    }
	}
	/*NAREDBE UPITA*/
	@Override
	public void visit(CondFact_expr condFact_expr) {
	    if (!condFact_expr.getExpression().struct.equals(boolType)) {
	        report_error("Uslov mora biti tipa bool", condFact_expr);
	        condFact_expr.struct = Tab.noType;
	    } else {
	        condFact_expr.struct = boolType;
	    }
	}
	@Override
	public void visit(CondFact_expr_relop_expr condFact_expr_relop_expr) {
	    Struct left = condFact_expr_relop_expr.getExpression().struct;
	    Struct right = condFact_expr_relop_expr.getExpression1().struct;
	    if (!left.compatibleWith(right)) {
	        report_error("Tipovi u poredjenju nisu kompatibilni", condFact_expr_relop_expr);
	        condFact_expr_relop_expr.struct = Tab.noType;
	    } else {
	        condFact_expr_relop_expr.struct = boolType;
	    }
	}
	@Override
	public void visit(CondFactList_cf condFactList_cf) {
	    condFactList_cf.struct = condFactList_cf.getCondFact().struct;
	}
	@Override
	public void visit(CondFactList_and condFactList_and) {
	    if (condFactList_and.getCondFactList().struct.equals(boolType)
	            && condFactList_and.getCondFact().struct.equals(boolType)) {
	        condFactList_and.struct = boolType;
	    } else {
	        report_error("Operandi && moraju biti tipa bool", condFactList_and);
	        condFactList_and.struct = Tab.noType;
	    }
	}
	@Override
	public void visit(CondTerm condTerm) {
	    condTerm.struct = condTerm.getCondFactList().struct;
	}
	@Override
	public void visit(CondTermList_ct condTermList_ct) {
	    condTermList_ct.struct = condTermList_ct.getCondTerm().struct;
	}
	@Override
	public void visit(CondTermList_or condTermList_or) {
	    if (condTermList_or.getCondTermList().struct.equals(boolType)
	            && condTermList_or.getCondTerm().struct.equals(boolType)) {
	        condTermList_or.struct = boolType;
	    } else {
	        report_error("Operandi || moraju biti tipa bool", condTermList_or);
	        condTermList_or.struct = Tab.noType;
	    }
	}
	@Override
	public void visit(Condition condition) {
	    condition.struct = condition.getCondTermList().struct;
	}
	
	/*UPITI I DODELE SA TERNARNIM OPERATOROM*/
	@Override
	public void visit(Expression_cond expression_cond) {
	    Struct left = expression_cond.getExpression().struct;
	    Struct right = expression_cond.getExpression1().struct;
	    if (!left.equals(right)) {
	        report_error("Grane ternarnog operatora moraju biti istog tipa", expression_cond);
	        expression_cond.struct = Tab.noType;
	    } else {
	        expression_cond.struct = left;
	    }
	}
	@Override
	public void visit(DesignatorStatement_assign_cond designatorStatement_assign_cond) {
	    Obj obj = designatorStatement_assign_cond.getDesignator().obj;
	    if (obj.getKind() != Obj.Var && obj.getKind() != Obj.Elem && obj.getKind() != Obj.Fld) {
	        report_error("Designator mora oznacavati promenljivu, element niza ili polje", designatorStatement_assign_cond);
	    }
	    else if (!designatorStatement_assign_cond.getExprCond().struct.assignableTo(obj.getType())) {
	        report_error("Tip izraza nije kompatibilan sa tipom dodele", designatorStatement_assign_cond);
	    }
	}
	@Override
	public void visit(FactorSub_expr_cond factorSub_expr_cond) {
	    factorSub_expr_cond.struct = factorSub_expr_cond.getExprCond().struct;
	}
	@Override
	public void visit(FactorSub_new_arr_cond factorSub_new_arr_cond) {
	    if (!factorSub_new_arr_cond.getExprCond().struct.equals(Tab.intType)) {
	        report_error("Velicina niza mora biti tipa int", factorSub_new_arr_cond);
	    }
	    factorSub_new_arr_cond.struct = new Struct(Struct.Array, currentType);
	}
	
	/*IZRAZI SA NIZOVIMA I LENGTH*/
	@Override
	public void visit(DesignatorName designatorName) {
	    Obj obj = Tab.find(designatorName.getI1());
	    if (obj == Tab.noObj) {
	        report_error("nepostojece ime: " + designatorName.getI1(), designatorName);
	    }
	    designatorName.obj = obj;
	}
	@Override
	public void visit(Designator_len designator_len) {
	    Obj baseObj = designator_len.getDesignatorName().obj;
	    if (baseObj.getType().getKind() != Struct.Array) {
	        report_error("'.length' se moze koristiti samo nad nizom", designator_len);
	        designator_len.obj = new Obj(Obj.Con, "len", Tab.noType);
	    } else {
	        designator_len.obj = new Obj(Obj.Con, "len", Tab.intType);
	    }
	}
	@Override
	public void visit(Designator_arr_index designator_arr_index) {
	    Obj baseObj = designator_arr_index.getDesignatorName().obj;
	    if (baseObj.getType().getKind() != Struct.Array) {
	        report_error("Designator mora biti niz da bi se indeksirao", designator_arr_index);
	        designator_arr_index.obj = new Obj(Obj.Elem, "elem", Tab.noType);
	    }
	    else if (!designator_arr_index.getExpression().struct.equals(Tab.intType)) {
	        report_error("Indeks niza mora biti tipa int", designator_arr_index);
	        designator_arr_index.obj = new Obj(Obj.Elem, "elem", Tab.noType);
	    }
	    else {
	        designator_arr_index.obj = new Obj(Obj.Elem, "elem", baseObj.getType().getElemType());
	    }
	}

	@Override
	public void visit(Designator_arr_index_cond designator_arr_index_cond) {
	    Obj baseObj = designator_arr_index_cond.getDesignatorName().obj;
	    if (baseObj.getType().getKind() != Struct.Array) {
	        report_error("Designator mora biti niz da bi se indeksirao", designator_arr_index_cond);
	        designator_arr_index_cond.obj = new Obj(Obj.Elem, "elem", Tab.noType);
	    }
	    else if (!designator_arr_index_cond.getExprCond().struct.equals(Tab.intType)) {
	        report_error("Indeks niza mora biti tipa int", designator_arr_index_cond);
	        designator_arr_index_cond.obj = new Obj(Obj.Elem, "elem", Tab.noType);
	    }
	    else {
	        designator_arr_index_cond.obj = new Obj(Obj.Elem, "elem", baseObj.getType().getElemType());
	    }
	}
	
	/*IZRAZI SA ENUM*/
	@Override
	public void visit(Designator_ident designator_ident) {
	    Obj baseObj = designator_ident.getDesignatorName().obj;
	    if (baseObj.getKind() != Obj.Type || baseObj.getType().getKind() != Struct.Enum) {
	        report_error("Designator mora biti nabrajanje za pristup preko tacke", designator_ident);
	        designator_ident.obj = new Obj(Obj.Con, "ident", Tab.noType);
	        return;
	    }
	    Obj found = null;
	    for (Obj member : baseObj.getType().getMembers()) {
	        if (member.getName().equals(designator_ident.getI2())) {
	            found = member;
	            break;
	        }
	    }
	    if (found == null) {
	        report_error("Konstanta " + designator_ident.getI2() + " ne postoji u nabrajanju " + baseObj.getName(), designator_ident);
	        designator_ident.obj = new Obj(Obj.Con, "ident", Tab.noType);
	    } else {
	        designator_ident.obj = found;
	    }
	}
	
	/*READ, PRINT I RETURN PROVERE*/
	/*READ*/
	@Override
	public void visit(SingleStatement_read singleStatement_read) {
	    Obj obj = singleStatement_read.getDesignator().obj;
	    if (obj.getKind() != Obj.Var && obj.getKind() != Obj.Elem && obj.getKind() != Obj.Fld) {
	        report_error("Designator za read mora oznacavati promenljivu, element niza ili polje", singleStatement_read);
	    }
	    else if (!obj.getType().equals(Tab.intType) && !obj.getType().equals(Tab.charType) && !obj.getType().equals(boolType)) {
	        report_error("Designator za read mora biti tipa int, char ili bool", singleStatement_read);
	    }
	}
	/*PRINT*/
	@Override
	public void visit(SingleStatement_print1 singleStatement_print1) {
	    Struct type = singleStatement_print1.getExpression().struct;
	    if (!type.equals(Tab.intType) && !type.equals(Tab.charType) && !type.equals(boolType)) {
	        report_error("Izraz u print mora biti tipa int, char ili bool", singleStatement_print1);
	    }
	}

	@Override
	public void visit(SingleStatement_print2 singleStatement_print2) {
	    Struct type = singleStatement_print2.getExpression().struct;
	    if (!type.equals(Tab.intType) && !type.equals(Tab.charType) && !type.equals(boolType)) {
	        report_error("Izraz u print mora biti tipa int, char ili bool", singleStatement_print2);
	    }
	}
	@Override
	public void visit(SingleStatement_print1_cond singleStatement_print1_cond) {
	    Struct type = singleStatement_print1_cond.getExprCond().struct;
	    if (!type.equals(Tab.intType) && !type.equals(Tab.charType) && !type.equals(boolType)) {
	        report_error("Izraz u print mora biti tipa int, char ili bool", singleStatement_print1_cond);
	    }
	}

	@Override
	public void visit(SingleStatement_print2_cond singleStatement_print2_cond) {
	    Struct type = singleStatement_print2_cond.getExprCond().struct;
	    if (!type.equals(Tab.intType) && !type.equals(Tab.charType) && !type.equals(boolType)) {
	        report_error("Izraz u print mora biti tipa int, char ili bool", singleStatement_print2_cond);
	    }
	}
	/*RETURN*/
	@Override
	public void visit(SingleStatement_return1 singleStatement_return1) {
	    if (!singleStatement_return1.getExpression().struct.equals(currentMethod.getType())) {
	        report_error("Tip povratne vrednosti se ne poklapa sa povratnim tipom metode", singleStatement_return1);
	    }
	}

	@Override
	public void visit(SingleStatement_return1_cond singleStatement_return1_cond) {
	    if (!singleStatement_return1_cond.getExprCond().struct.equals(currentMethod.getType())) {
	        report_error("Tip povratne vrednosti se ne poklapa sa povratnim tipom metode", singleStatement_return1_cond);
	    }
	}

	@Override
	public void visit(SingleStatement_return2 singleStatement_return2) {
	    if (!currentMethod.getType().equals(Tab.noType)) {
	        report_error("Metoda mora vratiti vrednost (nije void)", singleStatement_return2);
	    }
	}
	
	/*PROVERA POZIVA FUNKCIJE*/
	private void checkCall(Obj methodObj, ActParList actParList, SyntaxNode info) {
	    if (methodObj.getKind() != Obj.Meth) {
	        report_error("Designator mora oznacavati metodu", info);
	        return;
	    }
	    java.util.List<Struct> actual = new java.util.ArrayList<Struct>();
	    if (actParList instanceof ActParList_rec) {
	        ActParList_rec rec = (ActParList_rec) actParList;
	        actual.add(rec.getActPar().struct);
	        ActParMore more = rec.getActParMore();
	        while (more instanceof ActParMore_comma) {
	            ActParMore_comma comma = (ActParMore_comma) more;
	            actual.add(comma.getActPar().struct);
	            more = comma.getActParMore();
	        }
	    }
	    java.util.List<Obj> allLocals = new java.util.ArrayList<Obj>(methodObj.getLocalSymbols());
	    int paramCount = methodObj.getLevel();
	    if (actual.size() != paramCount) {
	        report_error("Broj argumenata se ne poklapa sa brojem formalnih parametara", info);
	        return;
	    }
	    for (int i = 0; i < actual.size(); i++) {
	        if (!actual.get(i).assignableTo(allLocals.get(i).getType())) {
	            report_error("Tip argumenta " + (i + 1) + " nije kompatibilan sa formalnim parametrom", info);
	        }
	    }
	}
	
	@Override
	public void visit(ActPar_expr actPar_expr) {
	    actPar_expr.struct = actPar_expr.getExpression().struct;
	}

	@Override
	public void visit(ActPar_cond actPar_cond) {
	    actPar_cond.struct = actPar_cond.getExprCond().struct;
	}
	
	@Override
	public void visit(FactorSub_call factorSub_call) {
	    Obj obj = factorSub_call.getDesignator().obj;
	    checkCall(obj, factorSub_call.getActParList(), factorSub_call);
	    factorSub_call.struct = (obj.getKind() == Obj.Meth) ? obj.getType() : Tab.noType;
	}

	@Override
	public void visit(DesignatorStatement_call designatorStatement_call) {
	    Obj obj = designatorStatement_call.getDesignator().obj;
	    checkCall(obj, designatorStatement_call.getActParList(), designatorStatement_call);
	}
	
	/*BREAK I CONTINUE*/
	@Override
	public void visit(ForCondition_yes forCondition_yes) {
	    forCount++;
	}
	@Override
	public void visit(ForCondition_no forCondition_no) {
	    forCount++;
	}

	@Override
	public void visit(SingleStatement_for singleStatement_for) {
	    forCount--;
	}

	@Override
	public void visit(SwitchOpen switchOpen) {
	    switchCount++;
	}

	@Override
	public void visit(SingleStatement_switch singleStatement_switch) {
	    switchCount--;
	    if (!singleStatement_switch.getExpression().struct.equals(Tab.intType)) {
	        report_error("Izraz u switch mora biti tipa int", singleStatement_switch);
	    }
	    java.util.Set<Integer> values = new java.util.HashSet<Integer>();
	    CaseStatementList list = singleStatement_switch.getCaseStatementList();
	    checkCaseValue(list.getCaseStatement(), values);
	    CaseStatementMore more = list.getCaseStatementMore();
	    while (more instanceof CaseStatementMore_rec) {
	        CaseStatementMore_rec rec = (CaseStatementMore_rec) more;
	        checkCaseValue(rec.getCaseStatement(), values);
	        more = rec.getCaseStatementMore();
	    }
	}

	private void checkCaseValue(CaseStatement caseStatement, java.util.Set<Integer> values) {
	    int value = caseStatement.getN1();
	    if (!values.add(value)) {
	        report_error("Duplirana vrednost case grane: " + value, caseStatement);
	    }
	}

	@Override
	public void visit(SingleStatement_break singleStatement_break) {
	    if (forCount == 0 && switchCount == 0) {
	        report_error("break se moze koristiti samo unutar for petlje ili switch-a", singleStatement_break);
	    }
	}

	@Override
	public void visit(SingleStatement_continue singleStatement_continue) {
	    if (forCount == 0) {
	        report_error("continue se moze koristiti samo unutar for petlje", singleStatement_continue);
	    }
	}
	
	//MAP
	private int mapCount = 0;
	@Override
	public void visit(Designator_map designatorMap) {
	    Obj arr1 = designatorMap.getDesignatorName().obj; // niz1
	    Obj identObj = designatorMap.getDesignatorName1().obj; // i
	    Struct exprType = designatorMap.getExpression().struct;

	    if (arr1.getType().getKind() != Struct.Array
	            || !(arr1.getType().getElemType().equals(Tab.intType)
	              || arr1.getType().getElemType().equals(Tab.find("char").getType())
	              || arr1.getType().getElemType().equals(boolType))) {
	        report_error("Designator u map() mora oznacavati jednodimenzionalni niz ugradjenog tipa", designatorMap);
	        designatorMap.obj = Tab.noObj;
	        return;
	    }

	    Struct arrElemType = arr1.getType().getElemType();
	    if (identObj == Tab.noObj || identObj.getKind() != Obj.Var || !identObj.getType().equals(arrElemType)) {
	        report_error("ident u map() mora biti promenljiva istog tipa kao elementi niza", designatorMap);
	        designatorMap.obj = Tab.noObj;
	        return;
	    }

	    designatorMap.obj = new Obj(Obj.Con, "map", new Struct(Struct.Array, exprType));
	}

	@Override
	public void visit(MapStart mapStart) {
	    mapStart.obj = Tab.insert(Obj.Var, "$mapI" + mapCount, Tab.intType);
	}

	@Override
	public void visit(MapExprStart mapExprStart) {
	    mapExprStart.obj = Tab.insert(Obj.Var, "$mapArr" + mapCount, new Struct(Struct.Array, Tab.intType));
	    mapCount++;
	}
}








