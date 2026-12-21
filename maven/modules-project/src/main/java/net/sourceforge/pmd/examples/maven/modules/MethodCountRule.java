package net.sourceforge.pmd.examples.maven.modules;

import net.sourceforge.pmd.lang.LanguageRegistry;
import net.sourceforge.pmd.lang.java.ast.ASTClassDeclaration;
import net.sourceforge.pmd.lang.java.ast.ASTMethodDeclaration;
import net.sourceforge.pmd.lang.java.rule.AbstractJavaRulechainRule;
import net.sourceforge.pmd.reporting.RuleContext;

/**
 * Not a real rule: it reports every class with the number of its methods,
 * so that {@link Main} can compute some statistics.
 */
public class MethodCountRule extends AbstractJavaRulechainRule {
    public MethodCountRule() {
        super(ASTClassDeclaration.class);
        setName("MethodCountRule");
        setMessage("{0}");
        setLanguage(LanguageRegistry.PMD.getLanguageById("java"));
    }

    @Override
    public Object visit(ASTClassDeclaration node, Object data) {
        RuleContext ctx = (RuleContext) data;
        
        int methods = node.getDeclarations(ASTMethodDeclaration.class).count();
        ctx.addViolation(node, methods);
        return null;
    }
}
