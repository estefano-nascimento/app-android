package br.com.xpinc.pix.pix_charge.flow.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.view.NavController;
import androidx.view.NavDestination;
import androidx.view.NavGraph;
import androidx.view.fragment.NavHostFragment;
import br.com.topaz.t.f;
import br.com.xpinc.credit.servicecore.R;
import br.com.xpinc.finance.navigations.model.pix.ToPixChargeNavDirection;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import br.com.xpinc.pix.pix_charge.databinding.ActivityPixChargeFlowBinding;
import br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModelState;
import br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeActivity;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.alerts.SomaAlert;
import com.xpinc.soma.toolbar.SomaProgressBar;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ArtificialStackFrames;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003R\u001d\u0010\u0012\u001a\u00020\u000f8C@BX\u0082\u008c\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001b\u0010\t\u001a\u00020\u00178CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u000b\u0010\u001aR\u001b\u0010\u000b\u001a\u00020\u001b8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0019\u001a\u0004\b\u0015\u0010\u001cR\u0014\u0010\u0018\u001a\u00020\u001d8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001eR\u0016\u0010!\u001a\u00020\u001f8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\t\u0010 "}, d2 = {"Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "IsEnabledMessage", "Landroidx/navigation/NavDestination;", "ColorUtilsCompanion", "(Landroidx/navigation/NavDestination;)V", "WakelockPlusApiCompanion", "onDestroy", "Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModel;", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModel;", "Lbr/com/xpinc/pix/pix_charge/databinding/ActivityPixChargeFlowBinding;", "ColorUtils", "Lbr/com/xpinc/pix/pix_charge/databinding/ActivityPixChargeFlowBinding;", "Landroidx/navigation/NavController;", "FlutterError", "Lkotlin/Lazy;", "()Landroidx/navigation/NavController;", "Landroidx/navigation/NavGraph;", "()Landroidx/navigation/NavGraph;", "Landroidx/navigation/NavController$OnDestinationChangedListener;", "Landroidx/navigation/NavController$OnDestinationChangedListener;", "", "I", "ToggleMessage", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixChargeFlowActivity extends BaseMvvmActivity {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static long ToggleMessage;
    private static char[] ToggleMessageCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private ActivityPixChargeFlowBinding ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public int ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final ViewModelDelegate IsEnabledMessageCompanion;
    private static final byte[] $$c = {3, 73, -7, 50};
    private static final int $$d = 226;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {97, Ascii.DC4, Ascii.DC2, -95, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 84;
    private static int ArtificialStackFrames = 0;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowActivity$$ExternalSyntheticLambda0
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            NavController navController;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 45;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Object[] objArr = {this.FlutterError};
                navController = (NavController) PixChargeFlowActivity.FlutterError(-4686420, 4686421, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), objArr, R.raw.IsEnabledMessage());
                int i3 = 3 / 0;
            } else {
                Object[] objArr2 = {this.FlutterError};
                navController = (NavController) PixChargeFlowActivity.FlutterError(-4686420, 4686421, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), objArr2, R.raw.IsEnabledMessage());
            }
            int i4 = ColorUtils + 19;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return navController;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowActivity$$ExternalSyntheticLambda1
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 17;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Object[] objArr = {this.ColorUtilsCompanion};
            NavGraph navGraph = (NavGraph) PixChargeFlowActivity.FlutterError(334045387, -334045387, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), objArr, R.raw.IsEnabledMessage());
            int i4 = IsEnabledMessageCompanion + 59;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return navGraph;
        }
    });

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final NavController.OnDestinationChangedListener FlutterError = new NavController.OnDestinationChangedListener() { // from class: br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowActivity$$ExternalSyntheticLambda2
        private static int ColorUtils = 1;
        private static int FlutterError;

        @Override // androidx.navigation.NavController.OnDestinationChangedListener
        public final void IsEnabledMessage(NavController navController, NavDestination navDestination, Bundle bundle) {
            int i = 2 % 2;
            int i2 = FlutterError + 53;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            PixChargeFlowActivity.ColorUtils(this.ColorUtilsCompanion, navController, navDestination);
            if (i3 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:20:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0023 -> B:23:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r6, int r7, byte r8) {
        /*
            byte[] r0 = br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowActivity.$$c
            int r6 = r6 * 3
            int r1 = r6 + 1
            int r7 = r7 * 4
            int r7 = 4 - r7
            int r8 = r8 * 3
            int r8 = 101 - r8
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r8
            r4 = r2
            r8 = r7
            goto L2c
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r6) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2c:
            int r7 = -r7
            int r8 = r8 + 1
            int r7 = r7 + r3
            r3 = r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowActivity.$$e(byte, int, byte):java.lang.String");
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i2;
        int i8 = ~i3;
        int i9 = (~(i7 | i8)) | (~(i2 | i3)) | (~(i | i3));
        int i10 = ~i;
        int i11 = (~(i10 | i3)) | i2;
        int i12 = (~(i3 | i2 | i)) | (~(i8 | i10));
        int i13 = i2 + i + i6 + ((-373584967) * i5) + ((-1711780345) * i4);
        int i14 = i13 * i13;
        int i15 = (i2 * 1075882953) + 1902575616 + (1075882953 * i) + ((-462509112) * i9) + (925018224 * i11) + (462509112 * i12) + (1538392064 * i6) + ((-375259136) * i5) + ((-1109524480) * i4) + (585564160 * i14);
        int i16 = ((i2 * 235012993) - 778813113) + (i * 235012993) + (i9 * (-632)) + (i11 * 1264) + (i12 * 632) + (i6 * 235013625) + (i5 * 915899377) + (i4 * (-1709701169)) + (i14 * 1974403072);
        int i17 = i15 + (i16 * i16 * (-848756736));
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? FlutterError(objArr) : ColorUtils(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0028 -> B:23:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 * 3
            int r8 = r8 + 4
            int r6 = r6 + 10
            byte[] r0 = br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowActivity.$$a
            int r7 = r7 * 3
            int r7 = r7 + 67
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r6
            r7 = r8
            r3 = r2
            goto L2d
        L15:
            r3 = r2
        L16:
            r5 = r8
            r8 = r7
            r7 = r5
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L28:
            r4 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r5
        L2d:
            int r8 = r8 + 1
            int r7 = r7 + r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowActivity.a(short, int, byte, java.lang.Object[]):void");
    }

    public PixChargeFlowActivity() {
        final PixChargeFlowActivity pixChargeFlowActivity = this;
        this.IsEnabledMessageCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(PixChargeFlowViewModel.class), pixChargeFlowActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowActivity$special$$inlined$appViewModel$1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 7;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = pixChargeFlowActivity.getVmFactory();
                int i4 = FlutterError + 21;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 89 / 0;
                }
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 87;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    IsEnabledMessageCompanion();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i3 = FlutterError + 125;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return daggerViewModelFactoryIsEnabledMessageCompanion;
            }
        });
    }

    /* JADX INFO: renamed from: br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowActivity$Companion_;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "Lbr/com/xpinc/finance/navigations/model/pix/ToPixChargeNavDirection;", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/content/Intent;", "IsEnabledMessageCompanion", "(Landroid/content/Context;)Landroid/content/Intent;", "p1", "FlutterError", "(Landroid/content/Context;Lbr/com/xpinc/finance/navigations/model/pix/ToPixChargeNavDirection;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion implements IntentResolver<ToPixChargeNavDirection> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Override // br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver
        public final /* synthetic */ Intent ColorUtilsCompanion(Context context, NavDirection navDirection) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 67;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intent intentFlutterError = FlutterError(context, (ToPixChargeNavDirection) navDirection);
            if (i3 != 0) {
                int i4 = 58 / 0;
            }
            return intentFlutterError;
        }

        public static Intent IsEnabledMessageCompanion(Context p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = new Intent(p0, (Class<?>) PixChargeFlowActivity.class);
            int i2 = IsEnabledMessageCompanion + 95;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return intent;
        }

        private static Intent FlutterError(Context p0, ToPixChargeNavDirection p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intent = new Intent(p0, (Class<?>) PixChargeFlowActivity.class);
            intent.putExtra("PIX_CHARGE_FLOW_VO", p1.getVo());
            int i2 = IsEnabledMessageCompanion + 49;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
        FlutterError();
        ColorUtilsCompanion = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(PixChargeFlowActivity.class, "vm", "getVm()Lbr/com/xpinc/pix/pix_charge/flow/presentation/PixChargeFlowViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = ArtificialStackFrames + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }

    private final PixChargeFlowViewModel IsEnabledMessageCompanion() {
        ViewModelDelegate viewModelDelegate;
        PixChargeFlowActivity pixChargeFlowActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 7;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            viewModelDelegate = this.IsEnabledMessageCompanion;
            pixChargeFlowActivity = this;
            kProperty = ColorUtilsCompanion[1];
        } else {
            viewModelDelegate = this.IsEnabledMessageCompanion;
            pixChargeFlowActivity = this;
            kProperty = ColorUtilsCompanion[0];
        }
        PixChargeFlowViewModel pixChargeFlowViewModel = (PixChargeFlowViewModel) viewModelDelegate.FlutterError(pixChargeFlowActivity, kProperty);
        int i3 = Messages_gKt + 33;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return pixChargeFlowViewModel;
    }

    private final NavController ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return (NavController) this.IsEnabledMessage.getValue();
        }
        throw null;
    }

    private static final NavController IsEnabledMessage(PixChargeFlowActivity pixChargeFlowActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 85;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pixChargeFlowActivity, "");
            Fragment fragmentFindFragmentById = pixChargeFlowActivity.getSupportFragmentManager().findFragmentById(br.com.xpinc.pix.pix_charge.R.id.ToggleMessage);
            Intrinsics.checkNotNull(fragmentFindFragmentById, "");
            ((NavHostFragment) fragmentFindFragmentById).FlutterError();
            throw null;
        }
        Intrinsics.checkNotNullParameter(pixChargeFlowActivity, "");
        Fragment fragmentFindFragmentById2 = pixChargeFlowActivity.getSupportFragmentManager().findFragmentById(br.com.xpinc.pix.pix_charge.R.id.ToggleMessage);
        Intrinsics.checkNotNull(fragmentFindFragmentById2, "");
        NavController navControllerFlutterError = ((NavHostFragment) fragmentFindFragmentById2).FlutterError();
        int i3 = Messages_gKt + 75;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 3 / 0;
        }
        return navControllerFlutterError;
    }

    private final NavGraph ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        NavGraph navGraph = (NavGraph) this.ColorUtilsCompanion.getValue();
        int i4 = WakelockPlusApiCompanioncodec2 + 63;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return navGraph;
    }

    private static final NavGraph ColorUtils(PixChargeFlowActivity pixChargeFlowActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 1;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pixChargeFlowActivity, "");
            pixChargeFlowActivity.ColorUtilsCompanion().ToggleMessage();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(pixChargeFlowActivity, "");
        NavGraph navGraphToggleMessage = pixChargeFlowActivity.ColorUtilsCompanion().ToggleMessage();
        int i3 = WakelockPlusApiCompanioncodec2 + 97;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return navGraphToggleMessage;
        }
        throw null;
    }

    private static final void FlutterError(PixChargeFlowActivity pixChargeFlowActivity, NavController navController, NavDestination navDestination) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 121;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        ActivityPixChargeFlowBinding activityPixChargeFlowBinding = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pixChargeFlowActivity, "");
            Intrinsics.checkNotNullParameter(navController, "");
            Intrinsics.checkNotNullParameter(navDestination, "");
            pixChargeFlowActivity.ColorUtilsCompanion(navDestination);
            ActivityPixChargeFlowBinding activityPixChargeFlowBinding2 = pixChargeFlowActivity.ColorUtils;
            activityPixChargeFlowBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(pixChargeFlowActivity, "");
        Intrinsics.checkNotNullParameter(navController, "");
        Intrinsics.checkNotNullParameter(navDestination, "");
        pixChargeFlowActivity.ColorUtilsCompanion(navDestination);
        ActivityPixChargeFlowBinding activityPixChargeFlowBinding3 = pixChargeFlowActivity.ColorUtils;
        if (activityPixChargeFlowBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityPixChargeFlowBinding = activityPixChargeFlowBinding3;
        }
        activityPixChargeFlowBinding.IsEnabledMessageCompanion.setTitle(navDestination.ToggleMessage);
        int i3 = WakelockPlusApiCompanioncodec2 + 115;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 22 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        PixChargeFlowActivity pixChargeFlowActivity = (PixChargeFlowActivity) objArr[0];
        Bundle bundle = (Bundle) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 29;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(bundle);
        pixChargeFlowActivity.ColorUtils = (ActivityPixChargeFlowBinding) DataBindingUtil.setContentView(pixChargeFlowActivity, br.com.xpinc.pix.pix_charge.R.layout.FlutterError);
        pixChargeFlowActivity.getLifecycle().addObserver(pixChargeFlowActivity.IsEnabledMessageCompanion());
        ActivityPixChargeFlowBinding activityPixChargeFlowBinding = pixChargeFlowActivity.ColorUtils;
        if (activityPixChargeFlowBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityPixChargeFlowBinding = null;
        }
        activityPixChargeFlowBinding.setLifecycleOwner(pixChargeFlowActivity);
        ActivityPixChargeFlowBinding activityPixChargeFlowBinding2 = pixChargeFlowActivity.ColorUtils;
        if (activityPixChargeFlowBinding2 == null) {
            int i4 = WakelockPlusApiCompanioncodec2 + 81;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = 58 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            activityPixChargeFlowBinding2 = null;
        }
        activityPixChargeFlowBinding2.IsEnabledMessageCompanion(pixChargeFlowActivity.IsEnabledMessageCompanion());
        pixChargeFlowActivity.ColorUtilsCompanion().ColorUtilsCompanion(pixChargeFlowActivity.FlutterError);
        pixChargeFlowActivity.WakelockPlusApiCompanion();
        pixChargeFlowActivity.IsEnabledMessage();
        int i6 = WakelockPlusApiCompanioncodec2 + 11;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
        return null;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        IsEnabledMessageCompanion().IsEnabledMessageCompanion().observe(this, new PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowActivity$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 123;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                PixChargeFlowActivity pixChargeFlowActivity = this.FlutterError;
                PixChargeFlowViewModelState pixChargeFlowViewModelState = (PixChargeFlowViewModelState) obj;
                if (i4 != 0) {
                    return PixChargeFlowActivity.IsEnabledMessageCompanion(pixChargeFlowActivity, pixChargeFlowViewModelState);
                }
                PixChargeFlowActivity.IsEnabledMessageCompanion(pixChargeFlowActivity, pixChargeFlowViewModelState);
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCompanioncodec2 + 43;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage(PixChargeFlowActivity pixChargeFlowActivity, PixChargeFlowViewModelState pixChargeFlowViewModelState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pixChargeFlowActivity, "");
        if (pixChargeFlowViewModelState instanceof PixChargeFlowViewModelState.OnGenerateQrCodeSuccess) {
            PixChargeQrCodeActivity.Companion companion = PixChargeQrCodeActivity.INSTANCE;
            pixChargeFlowActivity.startActivity(PixChargeQrCodeActivity.Companion.ColorUtilsCompanion(pixChargeFlowActivity, ((PixChargeFlowViewModelState.OnGenerateQrCodeSuccess) pixChargeFlowViewModelState).FlutterError()));
            pixChargeFlowActivity.finish();
        } else if (pixChargeFlowViewModelState instanceof PixChargeFlowViewModelState.OnGenerateQrCodeError) {
            SomaAlert.Companion companion2 = SomaAlert.INSTANCE;
            String string = pixChargeFlowActivity.getString(br.com.xpinc.pix.pix_charge.R.string.IsEnabledMessage);
            Intrinsics.checkNotNullExpressionValue(string, "");
            PixChargeFlowActivity pixChargeFlowActivity2 = pixChargeFlowActivity;
            SomaAlert.Companion.IsEnabledMessage(pixChargeFlowActivity2, null, string, SomaAlert.Mode.Type.ColorUtilsCompanion, SomaAlert.Gravity.Type.ColorUtils, 4000L, false, 66).show();
        } else {
            ActivityPixChargeFlowBinding activityPixChargeFlowBinding = null;
            if (Intrinsics.areEqual(pixChargeFlowViewModelState, PixChargeFlowViewModelState.OnGoToSummary.INSTANCE)) {
                pixChargeFlowActivity.ColorUtilsCompanion().IsEnabledMessageCompanion(br.com.xpinc.pix.pix_charge.R.id.ColorUtilsCompanion, null, null);
            } else if (pixChargeFlowViewModelState instanceof PixChargeFlowViewModelState.OnChangeToolbarTitle) {
                ActivityPixChargeFlowBinding activityPixChargeFlowBinding2 = pixChargeFlowActivity.ColorUtils;
                if (activityPixChargeFlowBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    activityPixChargeFlowBinding = activityPixChargeFlowBinding2;
                }
                activityPixChargeFlowBinding.IsEnabledMessageCompanion.setTitle(((PixChargeFlowViewModelState.OnChangeToolbarTitle) pixChargeFlowViewModelState).ColorUtils());
            }
        }
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 73;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ColorUtilsCompanion(NavDestination p0) {
        int i = 2 % 2;
        ActivityPixChargeFlowBinding activityPixChargeFlowBinding = null;
        if (p0.Messages_gKt <= this.ToggleMessage) {
            ActivityPixChargeFlowBinding activityPixChargeFlowBinding2 = this.ColorUtils;
            if (activityPixChargeFlowBinding2 == null) {
                int i2 = Messages_gKt + 51;
                WakelockPlusApiCompanioncodec2 = i2 % 128;
                if (i2 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i3 = 79 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
            } else {
                activityPixChargeFlowBinding = activityPixChargeFlowBinding2;
            }
            activityPixChargeFlowBinding.FlutterError.FlutterError(r0.getProgress() - 10);
        } else {
            ActivityPixChargeFlowBinding activityPixChargeFlowBinding3 = this.ColorUtils;
            if (activityPixChargeFlowBinding3 == null) {
                int i4 = Messages_gKt + 5;
                WakelockPlusApiCompanioncodec2 = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityPixChargeFlowBinding = activityPixChargeFlowBinding3;
            }
            SomaProgressBar somaProgressBar = activityPixChargeFlowBinding.FlutterError;
            somaProgressBar.FlutterError(somaProgressBar.getProgress() + 10);
        }
        this.ToggleMessage = p0.Messages_gKt;
    }

    private static void b(int i, int i2, char c, Object[] objArr) throws Throwable {
        int i3 = 2 % 2;
        ArtificialStackFrames artificialStackFrames = new ArtificialStackFrames();
        long[] jArr = new long[i];
        artificialStackFrames.IsEnabledMessage = 0;
        while (artificialStackFrames.IsEnabledMessage < i) {
            int i4 = artificialStackFrames.IsEnabledMessage;
            try {
                Object[] objArr2 = {Integer.valueOf(ToggleMessageCompanion[i2 + i4])};
                Object objColorUtils = ICustomTabsService.ColorUtils(749395485);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = b;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (View.MeasureSpec.getSize(0) + 46918), 1682 - (ViewConfiguration.getScrollBarSize() >> 8), KeyEvent.getDeadChar(0, 0) + 33, -686210087, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                }
                Object[] objArr3 = {Long.valueOf(((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue()), Long.valueOf(i4), Long.valueOf(ToggleMessage), Integer.valueOf(c)};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1912295340);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), 2639 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), Color.green(0) + 42, -1974939032, false, $$e(b3, b4, (byte) (b4 + 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i4] = ((Long) ((Method) objColorUtils2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {artificialStackFrames, artificialStackFrames};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(1612511129);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), TextUtils.indexOf("", "", 0) + 5125, 78 - TextUtils.indexOf((CharSequence) "", '0', 0), -1683002787, false, "d", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        char[] cArr = new char[i];
        artificialStackFrames.IsEnabledMessage = 0;
        int i5 = $11 + 99;
        $10 = i5 % 128;
        int i6 = i5 % 2;
        while (artificialStackFrames.IsEnabledMessage < i) {
            int i7 = $10 + 89;
            $11 = i7 % 128;
            if (i7 % 2 == 0) {
                cArr[artificialStackFrames.IsEnabledMessage] = (char) jArr[artificialStackFrames.IsEnabledMessage];
                Object[] objArr5 = {artificialStackFrames, artificialStackFrames};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(1612511129);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 5125 - (ViewConfiguration.getTapTimeout() >> 16), Color.rgb(0, 0, 0) + 16777295, -1683002787, false, "d", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
                throw null;
            }
            cArr[artificialStackFrames.IsEnabledMessage] = (char) jArr[artificialStackFrames.IsEnabledMessage];
            try {
                Object[] objArr6 = {artificialStackFrames, artificialStackFrames};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(1612511129);
                if (objColorUtils5 == null) {
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0')), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 5125, TextUtils.lastIndexOf("", '0', 0, 0) + 80, -1683002787, false, "d", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils5).invoke(null, objArr6);
            } catch (Throwable th2) {
                Throwable cause2 = th2.getCause();
                if (cause2 == null) {
                    throw th2;
                }
                throw cause2;
            }
        }
        objArr[0] = new String(cArr);
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        PixChargeFlowActivity pixChargeFlowActivity = (PixChargeFlowActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 29;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pixChargeFlowActivity, "");
        pixChargeFlowActivity.onBackPressed();
        int i4 = WakelockPlusApiCompanioncodec2 + 79;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 60 / 0;
        }
        return null;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 57;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        ActivityPixChargeFlowBinding activityPixChargeFlowBinding = this.ColorUtils;
        ActivityPixChargeFlowBinding activityPixChargeFlowBinding2 = null;
        if (activityPixChargeFlowBinding == null) {
            int i5 = i2 + 71;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityPixChargeFlowBinding = null;
        }
        setSupportActionBar(activityPixChargeFlowBinding.IsEnabledMessageCompanion);
        ActivityPixChargeFlowBinding activityPixChargeFlowBinding3 = this.ColorUtils;
        if (activityPixChargeFlowBinding3 == null) {
            int i7 = Messages_gKt + 67;
            WakelockPlusApiCompanioncodec2 = i7 % 128;
            int i8 = i7 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityPixChargeFlowBinding3 = null;
        }
        activityPixChargeFlowBinding3.IsEnabledMessageCompanion.setBackEnabled(this, true, ContextCompat.getDrawable(this, br.com.xpinc.pix.pix_charge.R.drawable.IsEnabledMessageCompanion));
        ActivityPixChargeFlowBinding activityPixChargeFlowBinding4 = this.ColorUtils;
        if (activityPixChargeFlowBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityPixChargeFlowBinding4 = null;
        }
        activityPixChargeFlowBinding4.IsEnabledMessageCompanion.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowActivity$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i9 = 2 % 2;
                int i10 = IsEnabledMessage + 121;
                ColorUtils = i10 % 128;
                int i11 = i10 % 2;
                PixChargeFlowActivity.IsEnabledMessage(this.IsEnabledMessageCompanion, view);
                int i12 = ColorUtils + 115;
                IsEnabledMessage = i12 % 128;
                int i13 = i12 % 2;
            }
        });
        ActivityPixChargeFlowBinding activityPixChargeFlowBinding5 = this.ColorUtils;
        if (activityPixChargeFlowBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i9 = Messages_gKt + 113;
            WakelockPlusApiCompanioncodec2 = i9 % 128;
            int i10 = i9 % 2;
        } else {
            activityPixChargeFlowBinding2 = activityPixChargeFlowBinding5;
        }
        activityPixChargeFlowBinding2.FlutterError.setMax(CollectionsKt.count(ColorUtils()) + 1);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroy();
        NavController navControllerColorUtilsCompanion = ColorUtilsCompanion();
        NavController.OnDestinationChangedListener onDestinationChangedListener = this.FlutterError;
        Intrinsics.checkNotNullParameter(onDestinationChangedListener, "");
        navControllerColorUtilsCompanion.ArtificialStackFrames.remove(onDestinationChangedListener);
        int i4 = Messages_gKt + 115;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
            int iGreen = Color.green(0) + 872;
            int maximumFlingVelocity = 35 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[23]), (byte) (-bArr[18]), bArr[15], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(maxKeyCode, iGreen, maximumFlingVelocity, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.confirm_device_credential_password).substring(0, 2).codePointAt(0) - 63, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(0) - 98, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_scroll_to_earlier_years).substring(6, 8).length() + 61352), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_switch_to_calendar_mode).substring(6, 7).codePointAt(0) - 17, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_range_picker_scroll_to_next_month).substring(6, 8).codePointAt(1) - 94, (char) (204 - TextUtils.getCapsMode("", 0, 0)), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cRed = (char) Color.red(0);
            int edgeSlop = 872 - (ViewConfiguration.getEdgeSlop() >> 16);
            int i4 = 35 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
            byte b = $$a[15];
            byte b2 = b;
            Object[] objArr5 = new Object[1];
            a(b, b2, (byte) (b2 | 8), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cRed, edgeSlop, i4, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i5 = WakelockPlusApiCompanioncodec2 + 75;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                int i7 = 872 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0) + 36;
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a((byte) (-bArr2[18]), bArr2[8], (byte) (-bArr2[34]), objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, i7, iIndexOf, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i8 = ((int[]) objArr7[2])[0];
            int i9 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i10 = ~(((int) Runtime.getRuntime().freeMemory()) | 231781501);
            int i11 = ((146833528 | i10) * (-196)) + 400257424 + ((i10 | 84947973) * 196) + 79829388;
            int i12 = (i11 << 13) ^ i11;
            int i13 = i12 ^ (i12 >>> 17);
            ((int[]) objArr[0])[0] = i13 ^ (i13 << 5);
            c = 2;
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(0) - 61, (char) (25123 - Drawable.resolveOpacity(0, 0)), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 16, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(6) + 7, (char) (ExpandableListView.getPackedPositionChild(0L) + 25149), objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1666517571};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) View.combineMeasuredStates(0, 0), 1189 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 33 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 79829388, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c2 = (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)));
                    int iIndexOf2 = TextUtils.indexOf("", "", 0, 0) + 872;
                    int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 35;
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a((byte) (-bArr3[18]), bArr3[8], (byte) (-bArr3[34]), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c2, iIndexOf2, fadingEdgeLength, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ExpandableListView.getPackedPositionGroup(0L), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1089, Color.blue(0) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
                    int iResolveSizeAndState = 872 - View.resolveSizeAndState(0, 0, 0);
                    int iRgb = Color.rgb(0, 0, 0) + 16777251;
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a((byte) (-bArr4[18]), bArr4[8], (byte) (-bArr4[34]), objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, iResolveSizeAndState, iRgb, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_pm).substring(0, 2).length() + 20, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_dialog_touch_sensor).substring(0, 2).length() - 2, (char) (61355 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_minute_text_field).substring(1, 9).length() + 7, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.not_selected).substring(3, 9).codePointAt(5) + 105), objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                        int scrollBarSize2 = 872 - (ViewConfiguration.getScrollBarSize() >> 8);
                        int pressedStateDuration2 = (ViewConfiguration.getPressedStateDuration() >> 16) + 35;
                        byte b3 = $$a[15];
                        byte b4 = b3;
                        Object[] objArr16 = new Object[1];
                        a(b3, b4, (byte) (b4 | 8), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarSize, scrollBarSize2, pressedStateDuration2, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0'));
                        int threadPriority = 872 - ((Process.getThreadPriority(0) + 20) >> 6);
                        int fadingEdgeLength2 = (ViewConfiguration.getFadingEdgeLength() >> 16) + 35;
                        byte[] bArr5 = $$a;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-bArr5[23]), (byte) (-bArr5[18]), bArr5[15], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, threadPriority, fadingEdgeLength2, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i14 = Messages_gKt + 17;
                    WakelockPlusApiCompanioncodec2 = i14 % 128;
                    c = 2;
                    int i15 = i14 % 2;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        int i16 = ((int[]) objArr[3])[0];
        int i17 = ((int[]) objArr[c])[0];
        if (i17 == i16) {
            Object[] objArr18 = new Object[4];
            objArr18[0] = new int[1];
            objArr18[c] = new int[]{i};
            objArr18[3] = new int[]{i};
            int i18 = ((int[]) objArr[0])[0];
            int i19 = ((int[]) objArr[c])[0];
            int i20 = ((int[]) objArr[3])[0];
            objArr18[1] = (String[]) objArr[1];
            int i21 = i18 + ((((~((-590832999) | r1)) | 35021152) * (-566)) - 497273916) + ((~(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().uiMode | (-555811847))) * 566);
            int i22 = (i21 << 13) ^ i21;
            int i23 = i22 ^ (i22 >>> 17);
            ((int[]) objArr18[0])[0] = i23 ^ (i23 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr2 = (String[]) objArr[1];
        if (strArr2 != null) {
            int i24 = WakelockPlusApiCompanioncodec2 + 29;
            Messages_gKt = i24 % 128;
            int i25 = i24 % 2 == 0 ? 0 : 1;
            while (i25 < strArr2.length) {
                int i26 = Messages_gKt + 23;
                WakelockPlusApiCompanioncodec2 = i26 % 128;
                if (i26 % 2 == 0) {
                    arrayList.add(strArr2[i25]);
                    i25 += 83;
                } else {
                    arrayList.add(strArr2[i25]);
                    i25++;
                }
            }
        }
        throw new RuntimeException(String.valueOf(i17));
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        PixChargeFlowActivity pixChargeFlowActivity = (PixChargeFlowActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        NavController navControllerIsEnabledMessage = IsEnabledMessage(pixChargeFlowActivity);
        if (i3 != 0) {
            int i4 = 84 / 0;
        }
        return navControllerIsEnabledMessage;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        PixChargeFlowActivity pixChargeFlowActivity = (PixChargeFlowActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 67;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(pixChargeFlowActivity);
        }
        ColorUtils(pixChargeFlowActivity);
        throw null;
    }

    static void FlutterError() {
        ToggleMessageCompanion = new char[]{56549, 20827, 51074, 30181, 59951, 6296, 36550, 893, 45411, 10190, 21568, 51788, 30897, 60682, 25438, 37310, 2041, 46086, 10906, 22728, 52531, 17258, 13191, 48703, 10465, 39553, 1365, 63474, 24992, 60519, 24079, 51386, 47972, 9485, 38855, 626, 35881, 20839, 56541, 18969, 63615, 26599, 38164, 842, 36532, 15586, 43546, 55732, 18415, 62770, 24708, 61126, 7231, 20859, 56519, 18965, 63599, 26530, 38158, 832, 36540, 15570, 43594, 55691, 18401, 62749, 24704, 61144, 7208};
        ToggleMessage = -2421608577500463457L;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onPause();
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 11;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = WakelockPlusApiCompanioncodec2 + 125;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 5;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_pm).substring(0, 2).codePointAt(0) + 1848749815;
        FlutterError(-1828542683, 1828542685, iCodePointAt, f.ColorUtilsCompanion(), f.ColorUtilsCompanion(), new Object[]{this, p0}, f.ColorUtilsCompanion());
    }

    private static final void IsEnabledMessageCompanion(PixChargeFlowActivity pixChargeFlowActivity) {
        int iIsEnabledMessage = R.raw.IsEnabledMessage();
        int iIsEnabledMessage2 = R.raw.IsEnabledMessage();
        FlutterError(626258510, -626258507, iIsEnabledMessage, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), new Object[]{pixChargeFlowActivity}, iIsEnabledMessage2);
    }

    private static /* synthetic */ void ColorUtils(PixChargeFlowActivity pixChargeFlowActivity, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            int iIsEnabledMessage = R.raw.IsEnabledMessage();
            int iIsEnabledMessage2 = R.raw.IsEnabledMessage();
            FlutterError(626258510, -626258507, iIsEnabledMessage, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), new Object[]{pixChargeFlowActivity}, iIsEnabledMessage2);
            Callback.onClick_exit();
            int i4 = Messages_gKt + 33;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(PixChargeFlowActivity pixChargeFlowActivity, PixChargeFlowViewModelState pixChargeFlowViewModelState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(pixChargeFlowActivity, pixChargeFlowViewModelState);
        int i4 = Messages_gKt + 33;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ NavGraph ColorUtilsCompanion(PixChargeFlowActivity pixChargeFlowActivity) {
        Object[] objArr = {pixChargeFlowActivity};
        return (NavGraph) FlutterError(334045387, -334045387, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), objArr, R.raw.IsEnabledMessage());
    }

    public static /* synthetic */ void IsEnabledMessage(PixChargeFlowActivity pixChargeFlowActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 5;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(pixChargeFlowActivity, view);
        int i4 = Messages_gKt + 107;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ NavController FlutterError(PixChargeFlowActivity pixChargeFlowActivity) {
        Object[] objArr = {pixChargeFlowActivity};
        return (NavController) FlutterError(-4686420, 4686421, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), objArr, R.raw.IsEnabledMessage());
    }

    public static /* synthetic */ void ColorUtils(PixChargeFlowActivity pixChargeFlowActivity, NavController navController, NavDestination navDestination) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(pixChargeFlowActivity, navController, navDestination);
        int i4 = WakelockPlusApiCompanioncodec2 + 25;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }
}
