package br.com.xpinc.commons.di;

import android.app.Application;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/commons/di/MonitorModule;", "", "<init>", "()V", "Landroid/app/Application;", "p0", "", "ColorUtils", "(Landroid/app/Application;)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class MonitorModule {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    @Provides
    public final boolean ColorUtils(Application p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        boolean zAreEqual = Intrinsics.areEqual(p0.getPackageName(), "br.com.xp.carteira");
        int i4 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return zAreEqual;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
