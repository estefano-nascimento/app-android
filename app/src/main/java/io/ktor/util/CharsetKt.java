package io.ktor.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0010\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0019\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "isLowerCase", "(C)Z", "", "", "toCharArray", "(Ljava/lang/String;)[C"}, k = 2, mv = {1, 4, 1})
public final class CharsetKt {
    @InternalAPI
    public static final boolean isLowerCase(char c) {
        return Character.toLowerCase(c) == c;
    }

    @InternalAPI
    public static final char[] toCharArray(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        int length = str.length();
        char[] cArr = new char[length];
        for (int i = 0; i < length; i++) {
            cArr[i] = str.charAt(i);
        }
        return cArr;
    }
}
