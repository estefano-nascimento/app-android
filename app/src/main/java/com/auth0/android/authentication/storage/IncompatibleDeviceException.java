package com.auth0.android.authentication.storage;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/auth0/android/authentication/storage/IncompatibleDeviceException;", "Lcom/auth0/android/authentication/storage/CryptoException;", "", "p0", "<init>", "(Ljava/lang/Throwable;)V"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class IncompatibleDeviceException extends CryptoException {
    public IncompatibleDeviceException(Throwable th) {
        super("The device is not compatible with the CryptoUtil class.", th);
    }
}
