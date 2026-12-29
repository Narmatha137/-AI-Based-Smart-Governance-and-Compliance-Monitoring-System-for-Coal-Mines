package com.coal;
import java.util.Random;
import org.springframework.stereotype.Service;

/** Logistic regression trained at startup on SYNTHETIC data (demo only). */
@Service
public class RiskModel {
    private final double[] w = new double[5];

    public RiskModel() {
        Random r = new Random(42);
        double[][] x = new double[2000][];
        int[] y = new int[2000];
        for (int i = 0; i < x.length; i++) {
            double m = r.nextDouble() * 2.5, c = r.nextDouble() * 100,
                   d = r.nextDouble() * 6, t = 20 + r.nextDouble() * 25;
            x[i] = features(m, c, d, t);
            // demo labelling rule, not a legal limit
            y[i] = (m / 1.25 + c / 50 + d / 3 + (t - 20) / 14) > 2.6 ? 1 : 0;
        }
        for (int epoch = 0; epoch < 1500; epoch++) {
            double[] g = new double[5];
            for (int i = 0; i < x.length; i++) {
                double err = predict(x[i]) - y[i];
                for (int j = 0; j < 5; j++) g[j] += err * x[i][j];
            }
            for (int j = 0; j < 5; j++) w[j] -= 1.0 * g[j] / x.length;
        }
    }

    private double[] features(double m, double c, double d, double t) {
        return new double[] {1, m / 2.5, c / 100, d / 6, (t - 20) / 25};
    }

    private double predict(double[] f) {
        double z = 0;
        for (int j = 0; j < 5; j++) z += w[j] * f[j];
        return 1 / (1 + Math.exp(-z));
    }

    public double score(Reading r) {
        return Math.round(predict(features(r.methane, r.co, r.dust, r.temperature)) * 100);
    }
}
