package br.com.xp.shared.repositories.auth.data;

import android.content.SharedPreferences;
import br.com.xp.shared.repositories.auth.data.source.XpAccountDataSource;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class LoginAuthRepositoryImpl_Factory implements Factory<LoginAuthRepositoryImpl> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Provider<SharedPreferences> ColorUtilsCompanion;
    private final Provider<Moshi> IsEnabledMessage;
    private final Provider<XpAccountDataSource> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        LoginAuthRepositoryImpl loginAuthRepositoryImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtils + 47;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return loginAuthRepositoryImplIsEnabledMessageCompanion;
        }
        throw null;
    }

    private LoginAuthRepositoryImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        LoginAuthRepositoryImpl loginAuthRepositoryImpl = new LoginAuthRepositoryImpl(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return loginAuthRepositoryImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
