package br.com.xpinc.finance.digitalaccount.flutter;

import android.os.Bundle;
import androidx.view.NavArgsLazy;
import br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.android.TransparencyMode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\r\u001a\u00020\b8\u0017X\u0097D¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\t\u001a\u00020\u000e8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00128\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0006R\u001b\u0010\u001a\u001a\u00020\b8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\r\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/flutter/FinanceFlutterHomeFragment;", "Lbr/com/xpinc/mobile/commons/flutter/host/CommonsFlutterFragment;", "<init>", "()V", "", "getEngineId", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "", "IsEnabledMessage", "Z", "getShouldAttachEngineToActivity", "()Z", "ColorUtilsCompanion", "Lio/flutter/embedding/android/RenderMode;", "Lio/flutter/embedding/android/RenderMode;", "getEngineRenderMode", "()Lio/flutter/embedding/android/RenderMode;", "Lio/flutter/embedding/android/TransparencyMode;", "Lio/flutter/embedding/android/TransparencyMode;", "getTransparency", "()Lio/flutter/embedding/android/TransparencyMode;", "ColorUtils", "getXpInitialRoute", "FlutterError", "Lkotlin/Lazy;", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinanceFlutterHomeFragment extends CommonsFlutterFragment {
    private static int ColorUtils = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion = true;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RenderMode IsEnabledMessage = RenderMode.surface;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final TransparencyMode ColorUtils = TransparencyMode.opaque;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.digitalaccount.flutter.FinanceFlutterHomeFragment$$ExternalSyntheticLambda0
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 107;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Boolean boolValueOf = Boolean.valueOf(FinanceFlutterHomeFragment.IsEnabledMessageCompanion(this.ColorUtils));
            int i4 = FlutterError + 125;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return boolValueOf;
            }
            throw null;
        }
    });

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final String getEngineId() {
        int i = 2 % 2;
        if (ColorUtilsCompanion()) {
            int i2 = ToggleMessageCompanion + 109;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return "conta-global-engine";
        }
        int i4 = ToggleMessageCompanion + 123;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return "conta-engine";
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final String getXpInitialRoute() {
        int i = 2 % 2;
        boolean zColorUtilsCompanion = ColorUtilsCompanion();
        StringBuilder sb = new StringBuilder("/finance/checking_account/home?hasToToggleToInternationalAccount=");
        sb.append(zColorUtilsCompanion);
        String string = sb.toString();
        int i2 = ToggleMessageCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    private final boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean zBooleanValue = ((Boolean) this.Messages_gKt.getValue()).booleanValue();
        int i4 = ColorUtils + 83;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 33 / 0;
        }
        return zBooleanValue;
    }

    private static final boolean ColorUtilsCompanion(FinanceFlutterHomeFragment financeFlutterHomeFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(financeFlutterHomeFragment, "");
        final FinanceFlutterHomeFragment financeFlutterHomeFragment2 = financeFlutterHomeFragment;
        boolean zFlutterError = ((FinanceFlutterHomeFragmentArgs) new NavArgsLazy(Reflection.getOrCreateKotlinClass(FinanceFlutterHomeFragmentArgs.class), new Function0<Bundle>() { // from class: br.com.xpinc.finance.digitalaccount.flutter.FinanceFlutterHomeFragment$hasToToggleToInternationalAccount_delegate$lambda$0$$inlined$navArgs$1
            private static int $ColorUtils = 0;
            private static int $IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Bundle invoke() {
                int i2 = 2 % 2;
                int i3 = $ColorUtils + 67;
                $IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Bundle bundleFlutterError = FlutterError();
                int i5 = $IsEnabledMessageCompanion + 19;
                $ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return bundleFlutterError;
                }
                throw null;
            }

            public final Bundle FlutterError() {
                int i2 = 2 % 2;
                int i3 = $ColorUtils + 105;
                $IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    financeFlutterHomeFragment2.getArguments();
                    throw null;
                }
                Bundle arguments = financeFlutterHomeFragment2.getArguments();
                if (arguments != null) {
                    int i4 = $ColorUtils + 121;
                    $IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    return arguments;
                }
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(financeFlutterHomeFragment2);
                sb.append(" has null arguments");
                throw new IllegalStateException(sb.toString());
            }

            {
                super(0);
            }
        }).getValue()).FlutterError();
        int i2 = ToggleMessageCompanion + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return zFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final TransparencyMode getTransparency() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final boolean getShouldAttachEngineToActivity() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final RenderMode getEngineRenderMode() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 3;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        RenderMode renderMode = this.IsEnabledMessage;
        int i4 = i2 + 87;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 99 / 0;
        }
        return renderMode;
    }

    public static /* synthetic */ boolean IsEnabledMessageCompanion(FinanceFlutterHomeFragment financeFlutterHomeFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(financeFlutterHomeFragment);
        }
        ColorUtilsCompanion(financeFlutterHomeFragment);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
