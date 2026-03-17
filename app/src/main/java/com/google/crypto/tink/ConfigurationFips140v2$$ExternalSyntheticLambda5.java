package com.google.crypto.tink;

import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.signature.EcdsaPrivateKey;
import com.google.crypto.tink.subtle.EcdsaSignJce;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class ConfigurationFips140v2$$ExternalSyntheticLambda5 implements PrimitiveConstructor.PrimitiveConstructionFunction {
    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public final Object constructPrimitive(Key key) {
        return EcdsaSignJce.create((EcdsaPrivateKey) key);
    }
}
