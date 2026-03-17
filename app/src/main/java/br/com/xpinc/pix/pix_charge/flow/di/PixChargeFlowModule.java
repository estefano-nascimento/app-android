package br.com.xpinc.pix.pix_charge.flow.di;

import androidx.view.ViewModel;
import br.com.xpinc.finance.navigations.model.pix.PixChargeVO;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.pix.pix_charge.flow.data.IPixChargeFlowRepository;
import br.com.xpinc.pix.pix_charge.flow.data.PixChargeFlowRepository;
import br.com.xpinc.pix.pix_charge.flow.domain.IPixChargeFlowInteractor;
import br.com.xpinc.pix.pix_charge.flow.domain.PixChargeFlowInteractor;
import br.com.xpinc.pix.pix_charge.flow.domain.model.GenerateQrCodeRequest;
import br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowActivity;
import br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModel;
import br.com.xpinc.pix.pix_charge.flow.presentation.analytics.IPixChargeFlowAnalytics;
import br.com.xpinc.pix.pix_charge.flow.presentation.analytics.PixChargeFlowAnalytics;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import javax.annotation.Nullable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u000b\u0010\u0013"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/flow/di/PixChargeFlowModule;", "", "<init>", "()V", "Lbr/com/xpinc/pix/pix_charge/flow/domain/PixChargeFlowInteractor;", "p0", "Lbr/com/xpinc/pix/pix_charge/flow/domain/IPixChargeFlowInteractor;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/pix/pix_charge/flow/domain/PixChargeFlowInteractor;)Lbr/com/xpinc/pix/pix_charge/flow/domain/IPixChargeFlowInteractor;", "Lbr/com/xpinc/pix/pix_charge/flow/data/PixChargeFlowRepository;", "Lbr/com/xpinc/pix/pix_charge/flow/data/IPixChargeFlowRepository;", "FlutterError", "(Lbr/com/xpinc/pix/pix_charge/flow/data/PixChargeFlowRepository;)Lbr/com/xpinc/pix/pix_charge/flow/data/IPixChargeFlowRepository;", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/analytics/PixChargeFlowAnalytics;", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/analytics/IPixChargeFlowAnalytics;", "IsEnabledMessage", "(Lbr/com/xpinc/pix/pix_charge/flow/presentation/analytics/PixChargeFlowAnalytics;)Lbr/com/xpinc/pix/pix_charge/flow/presentation/analytics/IPixChargeFlowAnalytics;", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModel;", "Landroidx/lifecycle/ViewModel;", "(Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PixChargeFlowModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel FlutterError(PixChargeFlowViewModel p0);

    @Binds
    public abstract IPixChargeFlowRepository FlutterError(PixChargeFlowRepository p0);

    @Binds
    public abstract IPixChargeFlowAnalytics IsEnabledMessage(PixChargeFlowAnalytics p0);

    @Binds
    public abstract IPixChargeFlowInteractor IsEnabledMessageCompanion(PixChargeFlowInteractor p0);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/flow/di/PixChargeFlowModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/pix/pix_charge/flow/domain/model/GenerateQrCodeRequest;", "FlutterError", "()Lbr/com/xpinc/pix/pix_charge/flow/domain/model/GenerateQrCodeRequest;", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowActivity;", "p0", "Lbr/com/xpinc/finance/navigations/model/pix/PixChargeVO;", "ColorUtils", "(Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowActivity;)Lbr/com/xpinc/finance/navigations/model/pix/PixChargeVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final GenerateQrCodeRequest FlutterError() {
            int i = 2 % 2;
            GenerateQrCodeRequest generateQrCodeRequest = new GenerateQrCodeRequest(null, null, null, null, 15, null);
            int i2 = FlutterError + 25;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 22 / 0;
            }
            return generateQrCodeRequest;
        }

        @Provides
        @JvmStatic
        @Nullable
        @ActivityScope
        public final PixChargeVO ColorUtils(PixChargeFlowActivity p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 101;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                return (PixChargeVO) p0.getIntent().getParcelableExtra("PIX_CHARGE_FLOW_VO");
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @Nullable
    @ActivityScope
    public static final PixChargeVO ColorUtils(PixChargeFlowActivity pixChargeFlowActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PixChargeVO pixChargeVOColorUtils = INSTANCE.ColorUtils(pixChargeFlowActivity);
        int i4 = IsEnabledMessageCompanion + 71;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 90 / 0;
        }
        return pixChargeVOColorUtils;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final GenerateQrCodeRequest IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.FlutterError();
        }
        companion.FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 59;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
