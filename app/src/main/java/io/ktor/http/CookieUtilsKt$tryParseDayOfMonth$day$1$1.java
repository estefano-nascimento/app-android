package io.ktor.http;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "invoke", "(C)Z"}, k = 3, mv = {1, 4, 1})
public final class CookieUtilsKt$tryParseDayOfMonth$day$1$1 extends Lambda implements Function1<Character, Boolean> {
    public static final CookieUtilsKt$tryParseDayOfMonth$day$1$1 INSTANCE = new CookieUtilsKt$tryParseDayOfMonth$day$1$1();

    public final boolean invoke(char c) {
        return CookieUtilsKt.isDigit(c);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Boolean invoke(Character ch) {
        return Boolean.valueOf(invoke(ch.charValue()));
    }

    public CookieUtilsKt$tryParseDayOfMonth$day$1$1() {
        super(1);
    }
}
