package br.com.xpinc.finance.activation.advertisement.data.cache;

import android.content.SharedPreferences;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R$\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/data/cache/DigitalAccountAdvertisementBottomSheetCache;", "Lbr/com/xpinc/finance/activation/advertisement/data/cache/IDigitalAccountAdvertisementBottomSheetCache;", "Landroid/content/SharedPreferences;", "p0", "<init>", "(Landroid/content/SharedPreferences;)V", "ColorUtils", "Landroid/content/SharedPreferences;", "IsEnabledMessage", "", "IsEnabledMessageCompanion", "()Z", "FlutterError", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountAdvertisementBottomSheetCache implements IDigitalAccountAdvertisementBottomSheetCache {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SharedPreferences IsEnabledMessage;

    @Inject
    public DigitalAccountAdvertisementBottomSheetCache(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        this.IsEnabledMessage = sharedPreferences;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/data/cache/DigitalAccountAdvertisementBottomSheetCache$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.activation.advertisement.data.cache.IDigitalAccountAdvertisementBottomSheetCache
    public final boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.IsEnabledMessage.getBoolean("Finance_DigitalAccountAdvertisementBottomSheetSeen", false);
        int i4 = FlutterError + 65;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.data.cache.IDigitalAccountAdvertisementBottomSheetCache
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ColorUtilsCompanion = i2 % 128;
        (i2 % 2 == 0 ? this.IsEnabledMessage : this.IsEnabledMessage).edit().putBoolean("Finance_DigitalAccountAdvertisementBottomSheetSeen", true).apply();
        int i3 = FlutterError + 21;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
