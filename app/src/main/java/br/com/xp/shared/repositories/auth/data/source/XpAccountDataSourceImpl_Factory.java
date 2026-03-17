package br.com.xp.shared.repositories.auth.data.source;

import android.content.SharedPreferences;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class XpAccountDataSourceImpl_Factory implements Factory<XpAccountDataSourceImpl> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<SharedPreferences> ColorUtilsCompanion;
    private final Provider<Moshi> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        XpAccountDataSourceImpl xpAccountDataSourceImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return xpAccountDataSourceImplColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private XpAccountDataSourceImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        XpAccountDataSourceImpl xpAccountDataSourceImpl = new XpAccountDataSourceImpl(this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return xpAccountDataSourceImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
