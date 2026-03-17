package com.appsamurai.storyly.data.managers.storage;

import android.content.Context;
import com.appsamurai.storyly.util.i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends e {
    public final boolean b(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        Object objA = a(str);
        Long l = objA instanceof Long ? (Long) objA : null;
        if (l == null) {
            return false;
        }
        return i.a(l.longValue());
    }

    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        a(str, Long.valueOf(System.currentTimeMillis()));
    }

    public /* synthetic */ c(Context context, String str, int i) {
        this(context, (i & 2) != 0 ? "stryly-on-screen-event" : null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, String str) {
        super(context, str, 0, 4);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
    }
}
