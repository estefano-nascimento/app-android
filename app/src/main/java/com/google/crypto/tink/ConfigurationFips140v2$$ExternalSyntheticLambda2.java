package com.google.crypto.tink;

import com.google.crypto.tink.aead.AesCtrHmacAeadKey;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.subtle.EncryptThenAuthenticate;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ConfigurationFips140v2$$ExternalSyntheticLambda2 implements PrimitiveConstructor.PrimitiveConstructionFunction {
    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public final Object constructPrimitive(Key key) {
        return EncryptThenAuthenticate.create((AesCtrHmacAeadKey) key);
    }
}
