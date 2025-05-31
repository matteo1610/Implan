import ast.ImpLanVisitorImpl;
import ast.Node;
import ast.type.ErrorType;
import org.antlr.v4.runtime.ANTLRInputStream;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import parser.gen.ImpLanLexer;
import parser.gen.ImpLanParser;
import semanticAnalysis.SemanticError;
import semanticAnalysis.SymbolTable;
import vm.ExecuteVM;
import vm.SVMVisitorImpl;
import vm.gen.SVMLexer;
import vm.gen.SVMParser;

import java.io.*;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        testExecution();

    }

    private static void testExecution() throws IOException {
//        String filame = "test.implan";
        String filename = "testBase.implan";
        CharStream input = CharStreams.fromFileName(filename);
        ImpLanLexer lexer = new ImpLanLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        ImpLanParser parser = new ImpLanParser(tokens);

        // Parsing
        ParseTree tree = parser.prog();
        System.out.println(" --- Parsing --- ");
        System.out.println(tree.toStringTree(parser));

        // AST Construction
        ImpLanVisitorImpl visitor = new ImpLanVisitorImpl();
        Node ast = visitor.visit(tree);
        System.out.println("\n --- AST --- ");
        System.out.println(ast.toPrint(""));

        // Check Semantics
        SymbolTable symbolTable = new SymbolTable();
        System.out.println("\n --- Semantic Analysis --- ");
        List<SemanticError> errors = ast.checkSemantics(symbolTable, 1);
        for (SemanticError error : errors) {
            System.out.println(error);
        }

        if (!errors.isEmpty()) return;

        // Type Checking
        System.out.println("\n --- Type Checking --- ");
        var result = ast.typeCheck();

        //System.out.println("\n --- AST --- ");
        System.out.println(result.toPrint(""));

        if(result instanceof ErrorType) return;

        //codegen
        String code = ast.codeGeneration();
        String fileOut = "test.asm";
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(fileOut));
        bufferedWriter.write(code);
        bufferedWriter.close();

        testCodeGeneration();
    }

    private static void testCodeGeneration() throws IOException {
        // Code Generation
        System.out.println("\n --- Code Generation --- ");
        String fileName = "test.asm";
        CharStream input = CharStreams.fromFileName(fileName);
        SVMLexer lexer = new SVMLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        SVMParser parser = new SVMParser(tokens);

        SVMVisitorImpl visitorSVM = new SVMVisitorImpl();
        visitorSVM.visit(parser.assembly());

        ExecuteVM vm = new ExecuteVM(visitorSVM.code);
        vm.cpu();
    }
}
