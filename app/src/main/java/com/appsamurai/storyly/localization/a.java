package com.appsamurai.storyly.localization;

import android.content.Context;
import android.content.res.Configuration;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final Context a;
    public String b;
    public Configuration c;

    public a(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.a = context;
    }

    public final void a(String str) {
        if (str == null) {
            return;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        this.b = lowerCase;
        Configuration configuration = new Configuration(this.a.getResources().getConfiguration());
        String str2 = this.b;
        if (str2 != null) {
            configuration.setLocale(new Locale(str2));
        }
        this.c = configuration;
    }

    public final String a(int i, Object... objArr) {
        Intrinsics.checkNotNullParameter(objArr, "");
        Configuration configuration = this.c;
        if (configuration == null) {
            String string = this.a.getResources().getString(i, Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(string, "");
            return string;
        }
        String string2 = this.a.createConfigurationContext(configuration).getResources().getString(i, Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(string2, "");
        return string2;
    }
}
