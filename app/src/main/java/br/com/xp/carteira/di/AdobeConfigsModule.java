package br.com.xp.carteira.di;

import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/carteira/di/AdobeConfigsModule;", "", "<init>", "()V", "", "IsEnabledMessageCompanion", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class AdobeConfigsModule {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    @Provides
    public final String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return "eac4ab49a2fa/f082eb7a7b3b/launch-9ebef41c3a43";
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
