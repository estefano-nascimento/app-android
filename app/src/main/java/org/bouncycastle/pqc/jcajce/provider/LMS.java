package org.bouncycastle.pqc.jcajce.provider;

import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;

/* JADX INFO: loaded from: classes11.dex */
public class LMS {
    private static final String PREFIX = "org.bouncycastle.pqc.jcajce.provider.lms.";

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider) {
            configurableProvider.addAlgorithm("KeyFactory.LMS", "org.bouncycastle.pqc.jcajce.provider.lms.LMSKeyFactorySpi");
            StringBuilder sb = new StringBuilder("Alg.Alias.KeyFactory.");
            sb.append(PKCSObjectIdentifiers.id_alg_hss_lms_hashsig);
            configurableProvider.addAlgorithm(sb.toString(), "LMS");
            configurableProvider.addAlgorithm("KeyPairGenerator.LMS", "org.bouncycastle.pqc.jcajce.provider.lms.LMSKeyPairGeneratorSpi");
            StringBuilder sb2 = new StringBuilder("Alg.Alias.KeyPairGenerator.");
            sb2.append(PKCSObjectIdentifiers.id_alg_hss_lms_hashsig);
            configurableProvider.addAlgorithm(sb2.toString(), "LMS");
            configurableProvider.addAlgorithm("Signature.LMS", "org.bouncycastle.pqc.jcajce.provider.lms.LMSSignatureSpi$generic");
            StringBuilder sb3 = new StringBuilder("Alg.Alias.Signature.");
            sb3.append(PKCSObjectIdentifiers.id_alg_hss_lms_hashsig);
            configurableProvider.addAlgorithm(sb3.toString(), "LMS");
        }
    }
}
