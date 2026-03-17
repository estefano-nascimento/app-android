package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;

/* JADX INFO: loaded from: classes11.dex */
abstract class SymmetricAlgorithmProvider extends AlgorithmProvider {
    protected void addPoly1305Algorithm(ConfigurableProvider configurableProvider, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder("Mac.POLY1305-");
        sb.append(str);
        configurableProvider.addAlgorithm(sb.toString(), str2);
        StringBuilder sb2 = new StringBuilder("Alg.Alias.Mac.POLY1305");
        sb2.append(str);
        String string = sb2.toString();
        StringBuilder sb3 = new StringBuilder("POLY1305-");
        sb3.append(str);
        configurableProvider.addAlgorithm(string, sb3.toString());
        StringBuilder sb4 = new StringBuilder("KeyGenerator.POLY1305-");
        sb4.append(str);
        configurableProvider.addAlgorithm(sb4.toString(), str3);
        StringBuilder sb5 = new StringBuilder("Alg.Alias.KeyGenerator.POLY1305");
        sb5.append(str);
        String string2 = sb5.toString();
        StringBuilder sb6 = new StringBuilder("POLY1305-");
        sb6.append(str);
        configurableProvider.addAlgorithm(string2, sb6.toString());
    }

    protected void addGMacAlgorithm(ConfigurableProvider configurableProvider, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder("Mac.");
        sb.append(str);
        sb.append("-GMAC");
        configurableProvider.addAlgorithm(sb.toString(), str2);
        StringBuilder sb2 = new StringBuilder("Alg.Alias.Mac.");
        sb2.append(str);
        sb2.append("GMAC");
        String string = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str);
        sb3.append("-GMAC");
        configurableProvider.addAlgorithm(string, sb3.toString());
        StringBuilder sb4 = new StringBuilder("KeyGenerator.");
        sb4.append(str);
        sb4.append("-GMAC");
        configurableProvider.addAlgorithm(sb4.toString(), str3);
        StringBuilder sb5 = new StringBuilder("Alg.Alias.KeyGenerator.");
        sb5.append(str);
        sb5.append("GMAC");
        String string2 = sb5.toString();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append("-GMAC");
        configurableProvider.addAlgorithm(string2, sb6.toString());
    }

    protected void addCMacAlgorithm(ConfigurableProvider configurableProvider, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder("Mac.");
        sb.append(str);
        sb.append("-CMAC");
        configurableProvider.addAlgorithm(sb.toString(), str2);
        StringBuilder sb2 = new StringBuilder("Alg.Alias.Mac.");
        sb2.append(str);
        sb2.append("CMAC");
        String string = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str);
        sb3.append("-CMAC");
        configurableProvider.addAlgorithm(string, sb3.toString());
        StringBuilder sb4 = new StringBuilder("KeyGenerator.");
        sb4.append(str);
        sb4.append("-CMAC");
        configurableProvider.addAlgorithm(sb4.toString(), str3);
        StringBuilder sb5 = new StringBuilder("Alg.Alias.KeyGenerator.");
        sb5.append(str);
        sb5.append("CMAC");
        String string2 = sb5.toString();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append("-CMAC");
        configurableProvider.addAlgorithm(string2, sb6.toString());
    }

    SymmetricAlgorithmProvider() {
    }
}
