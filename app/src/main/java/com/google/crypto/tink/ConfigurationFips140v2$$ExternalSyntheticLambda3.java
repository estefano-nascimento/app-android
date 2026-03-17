package com.google.crypto.tink;

import com.google.crypto.tink.aead.AesGcmKey;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.subtle.AesGcmJce;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ConfigurationFips140v2$$ExternalSyntheticLambda3 implements PrimitiveConstructor.PrimitiveConstructionFunction {
    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public final Object constructPrimitive(Key key) {
        return AesGcmJce.create((AesGcmKey) key);
    }
}
