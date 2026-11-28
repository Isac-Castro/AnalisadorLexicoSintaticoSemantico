
import java.util.*;

public class SymbolTable {

    public static class SymbolInfo {
        public String name;
        public String type;
        public String scope;

        public SymbolInfo(String name, String type, String scope) {
            this.name = name;
            this.type = type;
            this.scope = scope;
        }
    }

    private static class Scope {
        String name;
        Map<String, SymbolInfo> symbols = new LinkedHashMap<>();

        Scope(String name) {
            this.name = name;
        }
    }

    private Stack<Scope> scopes = new Stack<>();
    private List<SymbolInfo> allSymbols = new ArrayList<>();
    private int blockCounter = 0;

    public SymbolTable() {
        enterScope("Global");
    }

    public void enterScope(String name) {
        scopes.push(new Scope(name));
    }

    public void enterBlock() {
        blockCounter++;
        enterScope("Bloco " + blockCounter);
    }

    public void exitScope() {
        if (scopes.size() > 1) {
            scopes.pop();
        }
    }

    public boolean declare(String name, String type) {
        Scope current = scopes.peek();

        if (current.symbols.containsKey(name)) {
            return false;
        }

        SymbolInfo info = new SymbolInfo(
            name,
            type,
            current.name
        );

        current.symbols.put(name, info);
        allSymbols.add(info);

        return true;
    }

    public SymbolInfo lookup(String name) {
        for (int i = scopes.size() - 1; i >= 0; i--) {
            Scope scope = scopes.get(i);

            if (scope.symbols.containsKey(name)) {
                return scope.symbols.get(name);
            }
        }

        return null;
    }

    public void printTable() {
        System.out.println("\n================================");
        System.out.println("       TABELA DE SIMBOLOS");
        System.out.println("================================");

        if (allSymbols.isEmpty()) {
            System.out.println("Nenhuma variavel declarada.");
            return;
        }

        System.out.printf("%-15s %-10s %-15s%n",
            "NOME", "TIPO", "ESCOPO");

        for (SymbolInfo info : allSymbols) {
            System.out.printf("%-15s %-10s %-15s%n",
                info.name,
                info.type,
                info.scope
            );
        }
    }
}
