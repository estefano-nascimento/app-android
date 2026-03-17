package br.com.xpinc.security.antifraud;

import br.com.xpinc.antifraud.AntifraudSDK;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.security.antifraud.AntifraudProvider;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/security/antifraud/AntifraudRegisterModule;", "", "<init>", "()V", "Lbr/com/xpinc/security/antifraud/AntifraudProvider;", "p0", "Lbr/com/xpinc/antifraud/AntifraudSDK;", "FlutterError", "(Lbr/com/xpinc/security/antifraud/AntifraudProvider;)Lbr/com/xpinc/antifraud/AntifraudSDK;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class AntifraudRegisterModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    @Provides
    @ActivityScope
    public final AntifraudSDK FlutterError(AntifraudProvider p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        AntifraudSDK antifraudSDKIsEnabledMessageCompanion = AntifraudProvider.DefaultImpls.IsEnabledMessageCompanion(p0, "faceRegister");
        int i4 = ColorUtilsCompanion + 121;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return antifraudSDKIsEnabledMessageCompanion;
    }
}
