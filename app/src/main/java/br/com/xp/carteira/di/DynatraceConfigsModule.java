package br.com.xp.carteira.di;

import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\b"}, d2 = {"Lbr/com/xp/carteira/di/DynatraceConfigsModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "p0", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;)Ljava/lang/String;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class DynatraceConfigsModule {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Provides
    public final String IsEnabledMessage(SelectedFlavor p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 83;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return "https://bf44217qei.bf.dynatrace.com/mbeacon";
    }

    @Provides
    public final String IsEnabledMessageCompanion(SelectedFlavor p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = FlutterError + 81;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return "1bd097b3-e145-422e-bff5-2a4cbe646191";
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
