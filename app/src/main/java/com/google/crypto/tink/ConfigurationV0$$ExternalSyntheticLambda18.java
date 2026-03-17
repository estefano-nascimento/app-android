package com.google.crypto.tink;

import com.google.crypto.tink.hybrid.HpkePrivateKey;
import com.google.crypto.tink.hybrid.internal.HpkeDecrypt;
import com.google.crypto.tink.internal.PrimitiveConstructor;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class ConfigurationV0$$ExternalSyntheticLambda18 implements PrimitiveConstructor.PrimitiveConstructionFunction {
    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public final Object constructPrimitive(Key key) {
        return HpkeDecrypt.create((HpkePrivateKey) key);
    }
}
