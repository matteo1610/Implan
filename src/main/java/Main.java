import ast.ImpLanBaseVisitorImpl;
import ast.Node;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import parser.gen.ImpLanLexer;
import parser.gen.ImpLanParser;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        testExecution();
    }

    private static void testExecution() throws IOException {
        CharStream input = CharStreams.fromFileName("testBase.implan");
        ImpLanLexer lexer = new ImpLanLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        ImpLanParser parser = new ImpLanParser(tokens);

        // Parsing
        ParseTree tree = parser.prog();
        System.out.println(" --- Parsing --- ");
        System.out.println(tree.toStringTree(parser));

        // AST Construction
        ImpLanBaseVisitorImpl visitor = new ImpLanBaseVisitorImpl();
        Node ast = visitor.visit(tree);
        System.out.println(" --- AST --- ");
        System.out.println(ast.toPrint(""));
    }
}
