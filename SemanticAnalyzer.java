
import java.util.ArrayList;
import java.util.List;

public class SemanticAnalyzer {

    private SymbolTable symbolTable;
    private List<String> errors;

    public SemanticAnalyzer() {
        symbolTable = new SymbolTable();
        errors = new ArrayList<>();
    }

    public void analyze(ASTNode root) {

        errors.clear();

        analyzeNode(root);

        System.out.println("\n================================");
        System.out.println("       ANALISE SEMANTICA");
        System.out.println("================================");

        if (errors.isEmpty()) {
            System.out.println("Nenhum erro semantico encontrado!");
        } else {
            for (String error : errors) {
                System.out.println("Erro semantico: " + error);
            }
        }

        symbolTable.printTable();
    }

    private void addError(String message, ASTNode node) {

        if (node != null &&
            node.getLine() > 0 &&
            node.getColumn() > 0) {

            errors.add(
                message +
                " (Linha: " + node.getLine() +
                ", Coluna: " + node.getColumn() + ")"
            );

        } else {
            errors.add(message);
        }
    }

    private void analyzeNode(ASTNode node) {

        if (node == null) {
            return;
        }

        switch (node.getLabel()) {

            case "PROGRAM":
            case "STATEMENTS":
                for (ASTNode child : node.getChildren()) {
                    analyzeNode(child);
                }
                break;

            case "DECLARATION":
                analyzeDeclaration(node);
                break;

            case "ASSIGNMENT":
                analyzeAssignment(node);
                break;

            case "BLOCK":
                symbolTable.enterBlock();
                analyzeNode(node.getChildren().get(0));
                symbolTable.exitScope();
                break;

            case "IF":
            case "IF_ELSE":
                analyzeCondition(node.getChildren().get(0), node);
                analyzeNode(node.getChildren().get(1));

                if (node.getChildren().size() > 2) {
                    analyzeNode(node.getChildren().get(2));
                }
                break;

            case "WHILE":
                analyzeCondition(node.getChildren().get(0), node);
                analyzeNode(node.getChildren().get(1));
                break;

            case "PRINT":
                analyzeExpression(node.getChildren().get(0));
                break;

            default:
                analyzeExpression(node);
                break;
        }
    }

    private void analyzeDeclaration(ASTNode node) {

        String type = node.getChildren().get(0).getValue();
        ASTNode idNode = node.getChildren().get(1);
        String name = idNode.getValue();

        boolean declared = symbolTable.declare(name, type);

        if (!declared) {
            addError(
                "Variavel '" + name +
                "' ja foi declarada neste escopo.",
                idNode
            );
        }
    }

    private void analyzeAssignment(ASTNode node) {

        ASTNode idNode = node.getChildren().get(0);
        String name = idNode.getValue();

        SymbolTable.SymbolInfo variable =
            symbolTable.lookup(name);

        if (variable == null) {
            addError(
                "Variavel '" + name +
                "' nao foi declarada.",
                idNode
            );

            analyzeExpression(node.getChildren().get(1));
            return;
        }

        String variableType = variable.type;

        String expressionType = analyzeExpression(
            node.getChildren().get(1)
        );

        if (expressionType != null &&
            !variableType.equals(expressionType)) {

            addError(
                "Tipo incompativel na atribuicao de '" +
                name + "'. Esperado: " + variableType +
                ", recebido: " + expressionType + ".",
                idNode
            );
        }
    }

    private void analyzeCondition(ASTNode expression, ASTNode command) {

        String type = analyzeExpression(expression);

        if (type != null && !type.equals("bool")) {
            addError(
                "A condicao deve ser do tipo bool, mas recebeu int.",
                command
            );
        }
    }

    private String analyzeExpression(ASTNode node) {

        if (node == null) {
            return null;
        }

        String label = node.getLabel();
        List<ASTNode> children = node.getChildren();

        switch (label) {

            case "NUMBER":
                return "int";

            case "BOOLEAN":
                return "bool";

            case "ID": {

                String name = node.getValue();

                SymbolTable.SymbolInfo variable =
                    symbolTable.lookup(name);

                if (variable == null) {
                    addError(
                        "Variavel '" + name +
                        "' nao foi declarada.",
                        node
                    );

                    return null;
                }

                return variable.type;
            }

            case "ADD":
            case "SUBTRACT":
            case "MULTIPLY":
            case "DIVIDE": {

                String left = analyzeExpression(children.get(0));
                String right = analyzeExpression(children.get(1));

                if (left != null && !left.equals("int")) {
                    addError(
                        "Operacao aritmetica exige valores int.",
                        node
                    );
                }

                if (right != null && !right.equals("int")) {
                    addError(
                        "Operacao aritmetica exige valores int.",
                        node
                    );
                }

                return "int";
            }

            case "GREATER":
            case "LESS":
            case "GREATER_EQUAL":
            case "LESS_EQUAL": {

                String left = analyzeExpression(children.get(0));
                String right = analyzeExpression(children.get(1));

                if (left != null && !left.equals("int")) {
                    addError(
                        "Comparacao exige valores int.",
                        node
                    );
                }

                if (right != null && !right.equals("int")) {
                    addError(
                        "Comparacao exige valores int.",
                        node
                    );
                }

                return "bool";
            }

            case "EQUAL":
            case "NOT_EQUAL": {

                String left = analyzeExpression(children.get(0));
                String right = analyzeExpression(children.get(1));

                if (left != null && right != null &&
                    !left.equals(right)) {

                    addError(
                        "Comparacao exige valores do mesmo tipo.",
                        node
                    );
                }

                return "bool";
            }

            case "AND":
            case "OR": {

                String left = analyzeExpression(children.get(0));
                String right = analyzeExpression(children.get(1));

                if (left != null && !left.equals("bool")) {
                    addError(
                        "Operacao logica exige valores bool.",
                        node
                    );
                }

                if (right != null && !right.equals("bool")) {
                    addError(
                        "Operacao logica exige valores bool.",
                        node
                    );
                }

                return "bool";
            }

            case "NOT": {

                String type = analyzeExpression(children.get(0));

                if (type != null && !type.equals("bool")) {
                    addError(
                        "Operador ! exige um valor bool.",
                        node
                    );
                }

                return "bool";
            }

            case "NEGATE": {

                String type = analyzeExpression(children.get(0));

                if (type != null && !type.equals("int")) {
                    addError(
                        "Operador negativo exige um valor int.",
                        node
                    );
                }

                return "int";
            }

            default:
                return null;
        }
    }
}
