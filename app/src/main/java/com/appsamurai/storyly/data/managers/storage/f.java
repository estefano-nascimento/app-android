package com.appsamurai.storyly.data.managers.storage;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class f extends e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, String str) {
        super(context, str, 0, 4);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
    }

    public final void a(boolean z) {
        a("seen", Boolean.valueOf(z));
    }

    public final boolean b() {
        Object objA = a("seen");
        Boolean bool = objA instanceof Boolean ? (Boolean) objA : null;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }
}
