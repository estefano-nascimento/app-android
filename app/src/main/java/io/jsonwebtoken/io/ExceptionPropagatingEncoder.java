package io.jsonwebtoken.io;

import io.jsonwebtoken.lang.Assert;

/* JADX INFO: loaded from: classes10.dex */
class ExceptionPropagatingEncoder<T, R> implements Encoder<T, R> {
    private final Encoder<T, R> ColorUtilsCompanion;

    ExceptionPropagatingEncoder(Encoder<T, R> encoder) {
        Assert.IsEnabledMessageCompanion(encoder, "Encoder cannot be null.");
        this.ColorUtilsCompanion = encoder;
    }
}
