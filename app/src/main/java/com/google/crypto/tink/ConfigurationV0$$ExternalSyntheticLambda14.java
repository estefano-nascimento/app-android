package com.google.crypto.tink;

import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingKey;
import com.google.crypto.tink.subtle.AesGcmHkdfStreaming;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ConfigurationV0$$ExternalSyntheticLambda14 implements PrimitiveConstructor.PrimitiveConstructionFunction {
    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public final Object constructPrimitive(Key key) {
        return AesGcmHkdfStreaming.create((AesGcmHkdfStreamingKey) key);
    }
}
