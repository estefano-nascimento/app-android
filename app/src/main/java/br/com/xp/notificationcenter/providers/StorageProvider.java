package br.com.xp.notificationcenter.providers;

import android.content.Context;
import android.content.SharedPreferences;
import br.com.xp.notificationcenter.repository.IStorage;
import br.com.xp.notificationcenter.repository.SharedPrefsStorage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/notificationcenter/providers/StorageProvider;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lbr/com/xp/notificationcenter/repository/IStorage;", "ColorUtils", "(Landroid/content/Context;)Lbr/com/xp/notificationcenter/repository/IStorage;"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class StorageProvider {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    public static final StorageProvider INSTANCE = new StorageProvider();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    private StorageProvider() {
    }

    public static IStorage ColorUtils(Context p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String packageName = p0.getPackageName();
        StringBuilder sb = new StringBuilder();
        sb.append(packageName);
        sb.append("_preferences");
        SharedPreferences sharedPreferences = p0.getSharedPreferences(sb.toString(), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "");
        SharedPrefsStorage sharedPrefsStorage = new SharedPrefsStorage(sharedPreferences);
        int i2 = ColorUtilsCompanion + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return sharedPrefsStorage;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
