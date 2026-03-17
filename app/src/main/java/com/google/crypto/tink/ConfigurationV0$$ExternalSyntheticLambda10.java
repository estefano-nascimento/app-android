package com.google.crypto.tink;

import com.google.crypto.tink.aead.AesGcmSivKey;
import com.google.crypto.tink.aead.subtle.AesGcmSiv;
import com.google.crypto.tink.internal.PrimitiveConstructor;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ConfigurationV0$$ExternalSyntheticLambda10 implements PrimitiveConstructor.PrimitiveConstructionFunction {
    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public final Object constructPrimitive(Key key) {
        return AesGcmSiv.create((AesGcmSivKey) key);
    }
}
