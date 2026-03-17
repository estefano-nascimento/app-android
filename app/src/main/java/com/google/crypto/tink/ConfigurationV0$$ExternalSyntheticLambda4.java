package com.google.crypto.tink;

import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.signature.RsaSsaPkcs1PublicKey;
import com.google.crypto.tink.subtle.RsaSsaPkcs1VerifyJce;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class ConfigurationV0$$ExternalSyntheticLambda4 implements PrimitiveConstructor.PrimitiveConstructionFunction {
    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public final Object constructPrimitive(Key key) {
        return RsaSsaPkcs1VerifyJce.create((RsaSsaPkcs1PublicKey) key);
    }
}
