package br.com.xpinc.mobile.commons.flavor.di;

import br.com.xpinc.mobile.commons.flavor.Flavor;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/flavor/di/CommonsSelectedFlavorModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "ColorUtilsCompanion", "()Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class CommonsSelectedFlavorModule {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Provides
    @Singleton
    public final SelectedFlavor ColorUtilsCompanion() {
        int i = 2 % 2;
        SelectedFlavor selectedFlavor = new SelectedFlavor(Flavor.WakelockPlusApiCompanioncodec2);
        int i2 = FlutterError + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return selectedFlavor;
    }
}
