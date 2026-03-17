package com.appsamurai.storyly.data.managers.storage;

import android.content.Context;
import com.appsamurai.storyly.util.i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends e {
    public final void a(Long l, com.appsamurai.storyly.data.managers.processing.f fVar, String str) {
        Intrinsics.checkNotNullParameter(fVar, "");
        Intrinsics.checkNotNullParameter(str, "");
        StringBuilder sb = new StringBuilder();
        sb.append(fVar.name());
        sb.append('|');
        sb.append(str);
        a(sb.toString(), l);
    }

    public /* synthetic */ b(Context context, String str, int i) {
        this(context, (i & 2) != 0 ? "stryly-load-completed-event" : null);
    }

    public final boolean a(com.appsamurai.storyly.data.managers.processing.f fVar, String str) {
        Intrinsics.checkNotNullParameter(fVar, "");
        Intrinsics.checkNotNullParameter(str, "");
        StringBuilder sb = new StringBuilder();
        sb.append(fVar.name());
        sb.append('|');
        sb.append(str);
        Object objA = a(sb.toString());
        Long l = objA instanceof Long ? (Long) objA : null;
        if (l == null) {
            return false;
        }
        return i.a(l.longValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, String str) {
        super(context, str, 0, 4);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
    }
}
