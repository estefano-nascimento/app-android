package com.appsamurai.storyly.data.managers.storage;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    public final Lazy a;

    public e(Context context, String str, int i) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.a = LazyKt.lazy(new a(context, str, i));
    }

    public final SharedPreferences a() {
        return (SharedPreferences) this.a.getValue();
    }

    public final void a(String str, Object obj) {
        Intrinsics.checkNotNullParameter(str, "");
        SharedPreferences sharedPreferencesA = a();
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesA, "");
        SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
        Intrinsics.checkExpressionValueIsNotNull(editorEdit, "");
        if (obj instanceof String) {
            editorEdit.putString(str, (String) obj);
        } else if (obj instanceof Long) {
            editorEdit.putLong(str, ((Number) obj).longValue());
        } else if (obj instanceof Integer) {
            editorEdit.putInt(str, ((Number) obj).intValue());
        } else if (obj instanceof Boolean) {
            editorEdit.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Float) {
            editorEdit.putFloat(str, ((Number) obj).floatValue());
        }
        editorEdit.apply();
    }

    public /* synthetic */ e(Context context, String str, int i, int i2) {
        this(context, str, (i2 & 4) != 0 ? 0 : i);
    }

    public final Object a(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return a().getAll().get(str);
    }

    public static final class a extends Lambda implements Function0<SharedPreferences> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;
        public final /* synthetic */ int c;

        @Override // kotlin.jvm.functions.Function0
        public final SharedPreferences invoke() {
            return this.a.getSharedPreferences(this.b, this.c);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, String str, int i) {
            super(0);
            this.a = context;
            this.b = str;
            this.c = i;
        }
    }
}
