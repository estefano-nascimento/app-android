package io.ktor.util;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "encodedString", "", "decodeBase64", "(Ljava/lang/String;)[B", "bytes", "encodeBase64", "([B)Ljava/lang/String;"}, k = 2, mv = {1, 4, 1})
public final class Base64JvmKt {
    @Deprecated(level = DeprecationLevel.ERROR, message = "USe decodeBase64Bytes instead", replaceWith = @ReplaceWith(expression = "encodedString.decodeBase64Bytes()", imports = {}))
    @InternalAPI
    public static final byte[] decodeBase64(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return Base64Kt.decodeBase64Bytes(str);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use encodeBase64 extension instead", replaceWith = @ReplaceWith(expression = "bytes.encodeBase64()", imports = {}))
    @InternalAPI
    public static final String encodeBase64(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "");
        return Base64Kt.encodeBase64(bArr);
    }
}
