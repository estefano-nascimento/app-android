package br.com.xpinc.login.tokenlegacy.storage.di;

import br.com.xpinc.login.sharedpreferenceslegacy.data.ObscuredSharedPreferences;
import br.com.xpinc.login.tokenlegacy.storage.data.XpDeviceRepositoryImpl;
import br.com.xpinc.login.tokenlegacy.storage.data.cache.XpTokenStorage;
import br.com.xpinc.login.tokenlegacy.storage.data.cache.XpTokenStorageImpl;
import br.com.xpinc.login.tokenlegacy.storage.domain.XpDeviceRepository;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\f"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/storage/di/LocalStorageInjector;", "", "Lbr/com/xpinc/login/sharedpreferenceslegacy/data/ObscuredSharedPreferences;", "p0", "<init>", "(Lbr/com/xpinc/login/sharedpreferenceslegacy/data/ObscuredSharedPreferences;)V", "Lbr/com/xpinc/login/tokenlegacy/storage/data/cache/XpTokenStorage;", "FlutterError", "()Lbr/com/xpinc/login/tokenlegacy/storage/data/cache/XpTokenStorage;", "Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpDeviceRepository;", "IsEnabledMessage", "()Lbr/com/xpinc/login/tokenlegacy/storage/domain/XpDeviceRepository;", "Lbr/com/xpinc/login/sharedpreferenceslegacy/data/ObscuredSharedPreferences;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LocalStorageInjector {
    public static int ColorUtils = 0;
    public static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final ObscuredSharedPreferences FlutterError;

    public LocalStorageInjector(ObscuredSharedPreferences obscuredSharedPreferences) {
        Intrinsics.checkNotNullParameter(obscuredSharedPreferences, "");
        this.FlutterError = obscuredSharedPreferences;
    }

    public final XpTokenStorage FlutterError() {
        int i = 2 % 2;
        XpTokenStorageImpl xpTokenStorageImpl = new XpTokenStorageImpl(this.FlutterError);
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return xpTokenStorageImpl;
        }
        throw null;
    }

    public final XpDeviceRepository IsEnabledMessage() {
        int i = 2 % 2;
        XpDeviceRepositoryImpl xpDeviceRepositoryImpl = new XpDeviceRepositoryImpl(this.FlutterError);
        int i2 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return xpDeviceRepositoryImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static int ColorUtilsCompanion() {
        int i = ColorUtils;
        int i2 = i % 8297162;
        ColorUtils = i + 1;
        if (i2 != 0) {
            return ColorUtilsCompanion;
        }
        int iNextInt = new Random().nextInt(949936779);
        ColorUtilsCompanion = iNextInt;
        return iNextInt;
    }
}
