package com.google.crypto.tink.util;

import android.os.Process;
import com.google.crypto.tink.SecretKeyAccess;
import com.google.crypto.tink.subtle.Random;
import com.google.errorprone.annotations.Immutable;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public final class SecretBytes {
    public static int FlutterError;
    public static int IsEnabledMessage;
    private final Bytes bytes;

    private SecretBytes(Bytes bytes) {
        this.bytes = bytes;
    }

    public static SecretBytes copyFrom(byte[] bArr, SecretKeyAccess secretKeyAccess) {
        if (secretKeyAccess == null) {
            throw new NullPointerException("SecretKeyAccess required");
        }
        return new SecretBytes(Bytes.copyFrom(bArr));
    }

    public static SecretBytes randomBytes(int i) {
        return new SecretBytes(Bytes.copyFrom(Random.randBytes(i)));
    }

    public final byte[] toByteArray(SecretKeyAccess secretKeyAccess) {
        if (secretKeyAccess == null) {
            throw new NullPointerException("SecretKeyAccess required");
        }
        return this.bytes.toByteArray();
    }

    public final int size() {
        return this.bytes.size();
    }

    public final boolean equalsSecretBytes(SecretBytes secretBytes) {
        return MessageDigest.isEqual(this.bytes.toByteArray(), secretBytes.bytes.toByteArray());
    }

    public static int ColorUtils() {
        int i = FlutterError;
        int i2 = i % 5669987;
        FlutterError = i + 1;
        if (i2 != 0) {
            return IsEnabledMessage;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        IsEnabledMessage = elapsedCpuTime;
        return elapsedCpuTime;
    }
}
