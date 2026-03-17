package br.com.xp.repository.innerapp;

import android.app.Application;
import android.content.ContentResolver;
import android.content.pm.PackageManager;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u0006*\u00020\t0\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xp/repository/innerapp/InnerAppModule;", "", "<init>", "()V", "Landroid/app/Application;", "p0", "Landroid/content/ContentResolver;", "IsEnabledMessageCompanion", "(Landroid/app/Application;)Landroid/content/ContentResolver;", "Landroid/content/pm/PackageManager;", "FlutterError", "(Landroid/app/Application;)Landroid/content/pm/PackageManager;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class InnerAppModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    @Provides
    public final ContentResolver IsEnabledMessageCompanion(Application p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ContentResolver contentResolver = p0.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "");
        int i4 = ColorUtilsCompanion + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return contentResolver;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @Singleton
    public final PackageManager FlutterError(Application p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        PackageManager packageManager = p0.getPackageManager();
        int i4 = ColorUtilsCompanion + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return packageManager;
        }
        throw null;
    }
}
