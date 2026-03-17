package com.appsamurai.storyly.data.managers.storage;

import android.content.Context;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.data.m0;
import com.dynatrace.android.agent.Global;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, String str) {
        super(context, str, 0, 4);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
    }

    public final void a(List<i0> list) {
        if (list != null) {
            for (i0 i0Var : list) {
                String str = (String) i0Var.B.getValue();
                String strStringPlus = str == null ? null : Intrinsics.stringPlus(Global.UNDERSCORE, str);
                for (m0 m0Var : i0Var.f) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(i0Var.a);
                    sb.append('_');
                    sb.append(m0Var.a);
                    String string = sb.toString();
                    if (strStringPlus != null) {
                        string = Intrinsics.stringPlus(string, strStringPlus);
                    }
                    if (m0Var.p) {
                        Intrinsics.checkNotNullParameter(string, "");
                        if (!a().contains(string)) {
                            a(string, Boolean.TRUE);
                        }
                    }
                }
            }
        }
    }

    public /* synthetic */ d(Context context, String str, int i) {
        this(context, (i & 2) != 0 ? "stryly-seen-state" : null);
    }
}
