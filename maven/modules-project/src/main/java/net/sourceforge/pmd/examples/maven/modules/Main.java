package net.sourceforge.pmd.examples.maven.modules;

import java.nio.file.Paths;
import java.util.IntSummaryStatistics;
import java.util.Locale;

import net.sourceforge.pmd.PMDConfiguration;
import net.sourceforge.pmd.PmdAnalysis;
import net.sourceforge.pmd.lang.rule.RuleSet;
import net.sourceforge.pmd.reporting.Report;

public class Main {

    static void main(String[] args) {
        PMDConfiguration config = new PMDConfiguration();
        config.setIgnoreIncrementalAnalysis(true);
        for (String arg : args) {
            config.addInputPath(Paths.get(arg));
        }
        
        try (PmdAnalysis pmd = PmdAnalysis.create(config)) {
            pmd.addRuleSet(RuleSet.forSingleRule(new MethodCountRule()));
            Report report = pmd.performAnalysisAndCollectReport();
            
            if (pmd.getReporter().numErrors() > 0) {
                System.err.println("PMD reported errors, see the log above.");
                System.exit(1);
            }

            IntSummaryStatistics stats = report.getViolations().stream()
                    .mapToInt(v -> Integer.parseInt(v.getDescription()))
                    .summaryStatistics();
            System.out.printf(Locale.ROOT, "%d classes, on average %.1f methods per class (max: %d)%n",
                    stats.getCount(), stats.getAverage(), stats.getMax());
        }
    }
}
