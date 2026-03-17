package com.appsamurai.storyly.data.managers.network;

import android.content.Context;
import com.appsamurai.storyly.BaseInit;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    public final Context a;
    public final BaseInit b;
    public final int c;
    public final String d;
    public final com.appsamurai.storyly.data.managers.processing.f e;
    public final com.appsamurai.storyly.data.managers.processing.a f;

    public c(Context context, BaseInit baseInit, int i, String str, com.appsamurai.storyly.data.managers.processing.f fVar, com.appsamurai.storyly.data.managers.processing.a aVar) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(baseInit, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(fVar, "");
        this.a = context;
        this.b = baseInit;
        this.c = i;
        this.d = str;
        this.e = fVar;
        this.f = aVar;
    }

    public String b() {
        return null;
    }

    public com.appsamurai.storyly.data.managers.processing.a d() {
        return null;
    }

    public /* synthetic */ c(Context context, BaseInit baseInit, int i, String str, com.appsamurai.storyly.data.managers.processing.f fVar, com.appsamurai.storyly.data.managers.processing.a aVar, int i2) {
        this(context, baseInit, i, str, fVar, null);
    }

    public Map<String, String> c() {
        throw null;
    }

    public Map<String, Object> a() {
        throw null;
    }
}
