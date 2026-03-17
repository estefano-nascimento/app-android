package br.com.xpinc.plugin.xpcipher;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/plugin/xpcipher/XPCipherValidatorImpl;", "Lbr/com/xpinc/plugin/xpcipher/XPCipherValidator;", "<init>", "()V", "Lio/flutter/plugin/common/MethodCall;", "p0", "", "IsEnabledMessage", "(Lio/flutter/plugin/common/MethodCall;)Z"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class XPCipherValidatorImpl implements XPCipherValidator {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    @Override // br.com.xpinc.plugin.xpcipher.XPCipherValidator
    public final boolean IsEnabledMessage(MethodCall p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"algorithm", Constants.KEY, "value"});
        if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
            int i2 = ColorUtils + 115;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 51;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        Iterator it = listListOf.iterator();
        int i7 = IsEnabledMessageCompanion + 123;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        while (it.hasNext()) {
            if (!p0.hasArgument((String) it.next())) {
                return true;
            }
        }
        return false;
    }
}
