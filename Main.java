
import java.io.*;
import java_cup.runtime.*;

public class Main {

    public static void main(String[] args) {

        try {
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(System.in)
            );

            System.out.println("================================");
            System.out.println("       MINILANG COMPILER");
            System.out.println("================================");
            System.out.println("Digite seu programa abaixo.");
            System.out.println("Digite END em uma linha separada para finalizar.");
            System.out.println();

            StringBuilder sourceCode = new StringBuilder();
            String line;

            while (true) {
                System.out.print("> ");
                line = reader.readLine();

                if (line == null || line.equalsIgnoreCase("END")) {
                    break;
                }

                if (line.equalsIgnoreCase("exit")) {
                    return;
                }

                sourceCode.append(line).append("\n");
            }

            // Inicializa o analisador lexico
            scanner scanner = new scanner(
                new StringReader(sourceCode.toString())
            );

            // Inicializa o analisador sintatico
            parser parser = new parser(scanner);

            System.out.println();
            System.out.println("Iniciando analise...");
            System.out.println();

            // Executa a analise sintatica
            Symbol result = parser.parse();

            // Verifica se a arvore sintatica foi gerada
            if (result != null && result.value instanceof ASTNode) {

                ASTNode tree = (ASTNode) result.value;

                System.out.println("================================");
                System.out.println("       ARVORE SINTATICA");
                System.out.println("================================");

                tree.print();

                System.out.println();
                System.out.println("Analise sintatica concluida!");

                // Executa a analise semantica
                SemanticAnalyzer semanticAnalyzer =
                    new SemanticAnalyzer();

                semanticAnalyzer.analyze(tree);
            }

        } catch (Exception e) {

            System.err.println();
            System.err.println("Erro durante a analise:");
            e.printStackTrace();
        }
    }
}
