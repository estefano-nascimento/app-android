package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.SecretKeyAccess;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class MutableKeyDerivationRegistry {
    private static final MutableKeyDerivationRegistry globalInstance = new MutableKeyDerivationRegistry();
    private final Map<Class<? extends Parameters>, InsecureKeyCreator<? extends Parameters>> creators = new HashMap();

    public interface InsecureKeyCreator<ParametersT extends Parameters> {
        Key createKeyFromRandomness(ParametersT parameterst, InputStream inputStream, @Nullable Integer num, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException;
    }

    public final <ParametersT extends Parameters> void add(InsecureKeyCreator<ParametersT> insecureKeyCreator, Class<ParametersT> cls) throws GeneralSecurityException {
        synchronized (this) {
            InsecureKeyCreator<? extends Parameters> insecureKeyCreator2 = this.creators.get(cls);
            if (insecureKeyCreator2 != null && !insecureKeyCreator2.equals(insecureKeyCreator)) {
                throw new GeneralSecurityException("Different key creator for parameters class already inserted");
            }
            this.creators.put(cls, insecureKeyCreator);
        }
    }

    public final Key createKeyFromRandomness(Parameters parameters, InputStream inputStream, @Nullable Integer num, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        return createKeyFromRandomnessTyped(parameters, inputStream, num, secretKeyAccess);
    }

    private <ParametersT extends Parameters> Key createKeyFromRandomnessTyped(ParametersT parameterst, InputStream inputStream, @Nullable Integer num, SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        Key keyCreateKeyFromRandomness;
        synchronized (this) {
            InsecureKeyCreator<? extends Parameters> insecureKeyCreator = this.creators.get(parameterst.getClass());
            if (insecureKeyCreator == null) {
                StringBuilder sb = new StringBuilder("Cannot use key derivation to derive key for parameters ");
                sb.append(parameterst);
                sb.append(": no key creator for this class was registered.");
                throw new GeneralSecurityException(sb.toString());
            }
            keyCreateKeyFromRandomness = insecureKeyCreator.createKeyFromRandomness(parameterst, inputStream, num, secretKeyAccess);
        }
        return keyCreateKeyFromRandomness;
    }

    public static MutableKeyDerivationRegistry globalInstance() {
        return globalInstance;
    }
}
