package org.bouncycastle.jcajce.provider.util;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;

/* JADX INFO: loaded from: classes11.dex */
public abstract class AsymmetricAlgorithmProvider extends AlgorithmProvider {
    protected void registerOidAlgorithmParameters(ConfigurableProvider configurableProvider, ASN1ObjectIdentifier aSN1ObjectIdentifier, String str) {
        StringBuilder sb = new StringBuilder("Alg.Alias.AlgorithmParameters.");
        sb.append(aSN1ObjectIdentifier);
        configurableProvider.addAlgorithm(sb.toString(), str);
    }

    protected void registerOidAlgorithmParameterGenerator(ConfigurableProvider configurableProvider, ASN1ObjectIdentifier aSN1ObjectIdentifier, String str) {
        StringBuilder sb = new StringBuilder("Alg.Alias.AlgorithmParameterGenerator.");
        sb.append(aSN1ObjectIdentifier);
        configurableProvider.addAlgorithm(sb.toString(), str);
        StringBuilder sb2 = new StringBuilder("Alg.Alias.AlgorithmParameters.");
        sb2.append(aSN1ObjectIdentifier);
        configurableProvider.addAlgorithm(sb2.toString(), str);
    }

    protected void registerOid(ConfigurableProvider configurableProvider, ASN1ObjectIdentifier aSN1ObjectIdentifier, String str, AsymmetricKeyInfoConverter asymmetricKeyInfoConverter) {
        StringBuilder sb = new StringBuilder("Alg.Alias.KeyFactory.");
        sb.append(aSN1ObjectIdentifier);
        configurableProvider.addAlgorithm(sb.toString(), str);
        StringBuilder sb2 = new StringBuilder("Alg.Alias.KeyPairGenerator.");
        sb2.append(aSN1ObjectIdentifier);
        configurableProvider.addAlgorithm(sb2.toString(), str);
        configurableProvider.addKeyInfoConverter(aSN1ObjectIdentifier, asymmetricKeyInfoConverter);
    }

    protected void addSignatureAlgorithm(ConfigurableProvider configurableProvider, String str, String str2, ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        StringBuilder sb = new StringBuilder("Signature.");
        sb.append(str);
        configurableProvider.addAlgorithm(sb.toString(), str2);
        StringBuilder sb2 = new StringBuilder("Alg.Alias.Signature.");
        sb2.append(aSN1ObjectIdentifier);
        configurableProvider.addAlgorithm(sb2.toString(), str);
        StringBuilder sb3 = new StringBuilder("Alg.Alias.Signature.OID.");
        sb3.append(aSN1ObjectIdentifier);
        configurableProvider.addAlgorithm(sb3.toString(), str);
    }

    protected void addSignatureAlgorithm(ConfigurableProvider configurableProvider, String str, String str2, String str3, ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("WITH");
        sb.append(str2);
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(JsonPOJOBuilder.DEFAULT_WITH_PREFIX);
        sb2.append(str2);
        String string2 = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str);
        sb3.append("With");
        sb3.append(str2);
        String string3 = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        sb4.append(str);
        sb4.append("/");
        sb4.append(str2);
        String string4 = sb4.toString();
        StringBuilder sb5 = new StringBuilder("Signature.");
        sb5.append(string);
        configurableProvider.addAlgorithm(sb5.toString(), str3);
        StringBuilder sb6 = new StringBuilder("Alg.Alias.Signature.");
        sb6.append(string2);
        configurableProvider.addAlgorithm(sb6.toString(), string);
        StringBuilder sb7 = new StringBuilder("Alg.Alias.Signature.");
        sb7.append(string3);
        configurableProvider.addAlgorithm(sb7.toString(), string);
        StringBuilder sb8 = new StringBuilder("Alg.Alias.Signature.");
        sb8.append(string4);
        configurableProvider.addAlgorithm(sb8.toString(), string);
        if (aSN1ObjectIdentifier != null) {
            StringBuilder sb9 = new StringBuilder("Alg.Alias.Signature.");
            sb9.append(aSN1ObjectIdentifier);
            configurableProvider.addAlgorithm(sb9.toString(), string);
            StringBuilder sb10 = new StringBuilder("Alg.Alias.Signature.OID.");
            sb10.append(aSN1ObjectIdentifier);
            configurableProvider.addAlgorithm(sb10.toString(), string);
        }
    }

    protected void addSignatureAlgorithm(ConfigurableProvider configurableProvider, String str, String str2, String str3) {
        addSignatureAlgorithm(configurableProvider, str, str2, str3, null);
    }
}
