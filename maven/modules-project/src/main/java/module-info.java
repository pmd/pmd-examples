module net.sourceforge.pmd.examples.maven.modules {
    // Note: this uses the file-name based module name
    // Change this, once PMD provides stable module names
    requires pmd.core;
    requires pmd.java;

    // PMD creates copies of the rule via reflection, so the package with the rule
    // must be accessible to PMD.
    exports net.sourceforge.pmd.examples.maven.modules;
}
