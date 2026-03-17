package org.bouncycastle.jcajce.provider.digest;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;

/* JADX INFO: loaded from: classes11.dex */
abstract class DigestAlgorithmProvider extends AlgorithmProvider {
    protected void addHMACAlias(ConfigurableProvider configurableProvider, String str, ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        StringBuilder sb = new StringBuilder("HMAC");
        sb.append(str);
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder("Alg.Alias.Mac.");
        sb2.append(aSN1ObjectIdentifier);
        configurableProvider.addAlgorithm(sb2.toString(), string);
        StringBuilder sb3 = new StringBuilder("Alg.Alias.KeyGenerator.");
        sb3.append(aSN1ObjectIdentifier);
        configurableProvider.addAlgorithm(sb3.toString(), string);
    }

    protected void addHMACAlgorithm(ConfigurableProvider configurableProvider, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder("HMAC");
        sb.append(str);
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder("Mac.");
        sb2.append(string);
        configurableProvider.addAlgorithm(sb2.toString(), str2);
        StringBuilder sb3 = new StringBuilder("Alg.Alias.Mac.HMAC-");
        sb3.append(str);
        configurableProvider.addAlgorithm(sb3.toString(), string);
        StringBuilder sb4 = new StringBuilder("Alg.Alias.Mac.HMAC/");
        sb4.append(str);
        configurableProvider.addAlgorithm(sb4.toString(), string);
        StringBuilder sb5 = new StringBuilder("KeyGenerator.");
        sb5.append(string);
        configurableProvider.addAlgorithm(sb5.toString(), str3);
        StringBuilder sb6 = new StringBuilder("Alg.Alias.KeyGenerator.HMAC-");
        sb6.append(str);
        configurableProvider.addAlgorithm(sb6.toString(), string);
        StringBuilder sb7 = new StringBuilder("Alg.Alias.KeyGenerator.HMAC/");
        sb7.append(str);
        configurableProvider.addAlgorithm(sb7.toString(), string);
    }

    DigestAlgorithmProvider() {
    }
}
