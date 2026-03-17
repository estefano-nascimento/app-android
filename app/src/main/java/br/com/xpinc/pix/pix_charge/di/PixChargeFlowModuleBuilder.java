package br.com.xpinc.pix.pix_charge.di;

import br.com.xpinc.deeplinkhandler.XpFinanceDeepLink;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolverKey;
import br.com.xpinc.pix.pix_charge.deeplink.PixChargeDeeplink;
import br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowActivity;
import br.com.xpinc.pix.pix_charge.nokeys.presentation.PixChargeEmptyKeysErrorActivity;
import br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeActivity;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.android.ContributesAndroidInjector;
import dagger.multibindings.IntoMap;
import dagger.multibindings.IntoSet;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H!¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H!¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH!¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/di/PixChargeFlowModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowActivity;", "ColorUtils", "()Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowActivity;", "Lbr/com/xpinc/pix/pix_charge/nokeys/presentation/PixChargeEmptyKeysErrorActivity;", "ColorUtilsCompanion", "()Lbr/com/xpinc/pix/pix_charge/nokeys/presentation/PixChargeEmptyKeysErrorActivity;", "Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeActivity;", "IsEnabledMessage", "()Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeActivity;", "Lbr/com/xpinc/pix/pix_charge/deeplink/PixChargeDeeplink;", "p0", "Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/pix/pix_charge/deeplink/PixChargeDeeplink;)Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PixChargeFlowModuleBuilder {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;

    @ContributesAndroidInjector
    @ActivityScope
    public abstract PixChargeFlowActivity ColorUtils();

    @ContributesAndroidInjector
    public abstract PixChargeEmptyKeysErrorActivity ColorUtilsCompanion();

    @ContributesAndroidInjector
    public abstract PixChargeQrCodeActivity IsEnabledMessage();

    @Binds
    @IntoSet
    public abstract XpFinanceDeepLink IsEnabledMessageCompanion(PixChargeDeeplink p0);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/di/PixChargeFlowModuleBuilder$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "IsEnabledMessage", "()Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @IntoMap
        @IntentResolverKey
        public final IntentResolver<?> IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 25;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                PixChargeFlowActivity.Companion companion = PixChargeFlowActivity.INSTANCE;
                throw null;
            }
            PixChargeFlowActivity.Companion companion2 = PixChargeFlowActivity.INSTANCE;
            int i3 = ColorUtilsCompanion + 25;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 45 / 0;
            }
            return companion2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @IntoMap
    @IntentResolverKey
    public static final IntentResolver<?> FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.IsEnabledMessage();
        }
        companion.IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 41;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
