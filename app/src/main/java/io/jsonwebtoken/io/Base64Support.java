package io.jsonwebtoken.io;

import io.jsonwebtoken.lang.Assert;

/* JADX INFO: loaded from: classes10.dex */
class Base64Support {
    protected final Base64 ColorUtilsCompanion;

    Base64Support(Base64 base64) {
        Assert.IsEnabledMessageCompanion(base64, "Base64 argument cannot be null");
        this.ColorUtilsCompanion = base64;
    }
}
