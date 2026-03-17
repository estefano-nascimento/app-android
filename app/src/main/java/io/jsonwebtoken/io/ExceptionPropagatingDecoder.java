package io.jsonwebtoken.io;

import io.jsonwebtoken.lang.Assert;

/* JADX INFO: loaded from: classes10.dex */
class ExceptionPropagatingDecoder<T, R> implements Decoder<T, R> {
    private final Decoder<T, R> IsEnabledMessage;

    ExceptionPropagatingDecoder(Decoder<T, R> decoder) {
        Assert.IsEnabledMessageCompanion(decoder, "Decoder cannot be null.");
        this.IsEnabledMessage = decoder;
    }
}
