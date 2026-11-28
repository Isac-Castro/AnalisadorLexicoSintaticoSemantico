
import java.util.ArrayList;
import java.util.List;

public class ASTNode {

    private String label;
    private String value;
    private List<ASTNode> children;

    private int line;
    private int column;

    public ASTNode(String label) {
        this.label = label;
        this.children = new ArrayList<>();
        this.line = -1;
        this.column = -1;
    }

    public ASTNode(String label, String value) {
        this.label = label;
        this.value = value;
        this.children = new ArrayList<>();
        this.line = -1;
        this.column = -1;
    }

    public ASTNode(String label, ASTNode... children) {
        this.label = label;
        this.children = new ArrayList<>();

        for (ASTNode child : children) {
            if (child != null) {
                this.children.add(child);
            }
        }

        this.line = -1;
        this.column = -1;
    }

    public void addChild(ASTNode child) {
        if (child != null) {
            children.add(child);
        }
    }

    public String getLabel() {
        return label;
    }

    public String getValue() {
        return value;
    }

    public List<ASTNode> getChildren() {
        return children;
    }

    public int getLine() {
        return line;
    }

    public int getColumn() {
        return column;
    }

    public void setPosition(int line, int column) {
        this.line = line;
        this.column = column;
    }

    public void print(String prefix, boolean last) {
        System.out.println(
            prefix + (last ? "└── " : "├── ") +
            label + (value != null ? ": " + value : "")
        );

        for (int i = 0; i < children.size(); i++) {
            children.get(i).print(
                prefix + (last ? "    " : "│   "),
                i == children.size() - 1
            );
        }
    }

    public void print() {
        System.out.println(label);

        for (int i = 0; i < children.size(); i++) {
            children.get(i).print(
                "",
                i == children.size() - 1
            );
        }
    }
}
