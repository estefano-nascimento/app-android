package com.adobe.marketing.mobile.internal.util;

import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "input", "", "computeFnv1aHash", "(Ljava/lang/String;)I", "", "fnv1a32", "(Ljava/lang/String;)J"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class StringExtensionsKt {
    private static final int computeFnv1aHash(String str) {
        if (str == null) {
            return 0;
        }
        int i = StringsKt.trim((CharSequence) str).toString().length() == 0 ? 0 : -2128831035;
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        for (byte b : bytes) {
            i = (i ^ (b & 255)) * 16777619;
        }
        return i;
    }

    public static final long fnv1a32(String str) {
        return ((long) UInt.m1971constructorimpl(computeFnv1aHash(str))) & KeyboardMap.kValueMask;
    }
}
