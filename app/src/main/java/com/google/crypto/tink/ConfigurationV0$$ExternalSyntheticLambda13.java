package com.google.crypto.tink;

import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.streamingaead.AesCtrHmacStreamingKey;
import com.google.crypto.tink.subtle.AesCtrHmacStreaming;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class ConfigurationV0$$ExternalSyntheticLambda13 implements PrimitiveConstructor.PrimitiveConstructionFunction {
    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public final Object constructPrimitive(Key key) {
        return AesCtrHmacStreaming.create((AesCtrHmacStreamingKey) key);
    }
}
