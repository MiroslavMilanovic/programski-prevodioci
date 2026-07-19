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
			currentType = Tab.noType;
		}
		else if(typeObj.getKind() != Obj.Type) {
			report_error("neadekvatan tip podatka" + type.getI1(), type);
			currentType = Tab.noType;
		}
		else 
			currentType = typeObj.getType();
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
		currentMethod = Tab.insert(Obj.Meth, metodRetName_void.getI1(), Tab.noType);
		Tab.openScope();
	}

	@Override
	public void visit(MetodRetName_return metodRetName_return) {
		if (Tab.currentScope.findSymbol(metodRetName_return.getI2()) != null) {
			report_error("visestruka definicija metode " + metodRetName_return.getI2(), metodRetName_return);
		}
		currentMethod = Tab.insert(Obj.Meth, metodRetName_return.getI2(), currentType);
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
}








