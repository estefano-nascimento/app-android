package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.appcompat.app.ActionBar;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.view.MutableLiveData;
import androidx.view.NavController;
import androidx.view.NavDestination;
import androidx.view.fragment.NavHostFragment;
import br.com.xpinc.finance.financecomponents.otp.OtpHelper;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.R;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.databinding.ActivityToOtherOwnershipDigitalAccountTransferenceBinding;
import br.com.xpinc.finance.transference.ui.components.progress_bar.ProgressbarHelper;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.soma.textfield.SomaXpContactInfoView$$ExternalSyntheticLambda0;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.android.material.textfield.ClearTextEndIconDelegate;
import com.google.common.base.Ascii;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.xpinc.soma.toolbar.SomaProgressBar;
import com.xpinc.soma.toolbar.SomaToolbar;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 !2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003R\u001d\u0010\u0010\u001a\u00020\f8C@BX\u0082\u008c\u0002¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001b\u0010\u000e\u001a\u00020\u00158CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018R\u001b\u0010\u0016\u001a\u00020\u00198CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b\u0016\u0010\u001aR\u001b\u0010\u0012\u001a\u00020\u001b8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u0012\u0010\u001dR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001f"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "ToggleMessage", "WakelockPlusApi", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceViewModel;", "ColorUtils", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/databinding/ActivityToOtherOwnershipDigitalAccountTransferenceBinding;", "IsEnabledMessage", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/databinding/ActivityToOtherOwnershipDigitalAccountTransferenceBinding;", "ColorUtilsCompanion", "Landroidx/navigation/NavController;", "FlutterError", "Lkotlin/Lazy;", "()Landroidx/navigation/NavController;", "Lbr/com/xpinc/finance/financecomponents/otp/OtpHelper;", "()Lbr/com/xpinc/finance/financecomponents/otp/OtpHelper;", "Lbr/com/xpinc/finance/transference/ui/components/progress_bar/ProgressbarHelper;", "Messages_gKt", "()Lbr/com/xpinc/finance/transference/ui/components/progress_bar/ProgressbarHelper;", "Landroidx/navigation/NavController$OnDestinationChangedListener;", "Landroidx/navigation/NavController$OnDestinationChangedListener;", "ToggleMessageCompanion", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ToOtherOwnershipTransferenceActivity extends BaseMvvmActivity {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static long ToggleMessageCompanion;
    private static char[] WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private ActivityToOtherOwnershipDigitalAccountTransferenceBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtils;
    private static final byte[] $$c = {88, ByteSourceJsonBootstrapper.UTF8_BOM_2, -118, -78};
    private static final int $$d = 200;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {42, -110, ByteSourceJsonBootstrapper.UTF8_BOM_1, -87, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 158;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity$$ExternalSyntheticLambda1
        private static int ColorUtils = 1;
        private static int FlutterError;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 53;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity = this.IsEnabledMessage;
            if (i3 == 0) {
                return ToOtherOwnershipTransferenceActivity.ColorUtilsCompanion(toOtherOwnershipTransferenceActivity);
            }
            ToOtherOwnershipTransferenceActivity.ColorUtilsCompanion(toOtherOwnershipTransferenceActivity);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    });

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity$$ExternalSyntheticLambda2
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 99;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity = this.IsEnabledMessageCompanion;
            if (i3 != 0) {
                return ToOtherOwnershipTransferenceActivity.ColorUtils(toOtherOwnershipTransferenceActivity);
            }
            ToOtherOwnershipTransferenceActivity.ColorUtils(toOtherOwnershipTransferenceActivity);
            throw null;
        }
    });

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity$$ExternalSyntheticLambda3
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ProgressbarHelper progressbarHelper;
            int i = 2 % 2;
            int i2 = ColorUtils + 95;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                progressbarHelper = (ProgressbarHelper) ToOtherOwnershipTransferenceActivity.ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 472393941, new Object[]{this.IsEnabledMessage}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -472393938);
                int i3 = 99 / 0;
            } else {
                progressbarHelper = (ProgressbarHelper) ToOtherOwnershipTransferenceActivity.ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 472393941, new Object[]{this.IsEnabledMessage}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -472393938);
            }
            int i4 = ColorUtilsCompanion + 57;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 68 / 0;
            }
            return progressbarHelper;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final NavController.OnDestinationChangedListener ToggleMessageCompanion = new NavController.OnDestinationChangedListener() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity$$ExternalSyntheticLambda4
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        @Override // androidx.navigation.NavController.OnDestinationChangedListener
        public final void IsEnabledMessage(NavController navController, NavDestination navDestination, Bundle bundle) {
            int i = 2 % 2;
            int i2 = FlutterError + 53;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            ToOtherOwnershipTransferenceActivity.ColorUtils(this.ColorUtilsCompanion, navController, navDestination);
            int i4 = FlutterError + 19;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:20:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r6, int r7, short r8) {
        /*
            byte[] r0 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity.$$c
            int r8 = r8 + 4
            int r6 = r6 * 3
            int r6 = r6 + 98
            int r7 = r7 * 3
            int r1 = r7 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r6 = r7
            r3 = r8
            r4 = r2
            goto L2a
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r4 = r3 + 1
            int r8 = r8 + 1
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r3 = r0[r8]
            r5 = r3
            r3 = r8
            r8 = r5
        L2a:
            int r8 = -r8
            int r6 = r6 + r8
            r8 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity.$$e(byte, int, short):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~((~i5) | i6);
        int i8 = (~((~i6) | (~i4))) | i7;
        int i9 = i6 | i4;
        int i10 = i6 + i4 + i3 + ((-39394691) * i) + ((-2104995841) * i2);
        int i11 = i10 * i10;
        int i12 = (i6 * (-1880913482)) + 198443008 + ((-1880913482) * i4) + ((-1126725195) * i7) + (i8 * 1126725195) + (1126725195 * i9) + ((-754188288) * i3) + ((-1529085952) * i) + ((-319553536) * i2) + ((-289079296) * i11);
        int i13 = ((i6 * 1773844906) - 1404835566) + (i4 * 1773844906) + (i7 * (-613)) + (i8 * 613) + (i9 * 613) + (i3 * 1773845519) + (i * 1055723859) + (i2 * 1996616689) + (i11 * (-1450508288));
        int i14 = i12 + (i13 * i13 * (-778371072));
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? IsEnabledMessage(objArr) : ColorUtils(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0024 -> B:23:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, int r7, short r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 * 3
            int r8 = 37 - r8
            int r0 = 25 - r7
            byte[] r1 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity.$$a
            int r6 = r6 * 3
            int r6 = r6 + 67
            byte[] r0 = new byte[r0]
            int r7 = 24 - r7
            r2 = 0
            if (r1 != 0) goto L16
            r3 = r8
            r4 = r2
            goto L2c
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L24:
            int r3 = r3 + 1
            r4 = r1[r8]
            r5 = r3
            r3 = r8
            r8 = r4
            r4 = r5
        L2c:
            int r6 = r6 + r8
            int r8 = r3 + 1
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity.a(int, int, short, java.lang.Object[]):void");
    }

    /* JADX INFO: renamed from: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/content/Intent;", "FlutterError", "(Landroid/content/Context;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        public static Intent FlutterError(Context p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = new Intent(p0, (Class<?>) ToOtherOwnershipTransferenceActivity.class);
            int i2 = ColorUtilsCompanion + 71;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ToOtherOwnershipTransferenceActivity() {
        final ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity = this;
        this.ColorUtils = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(ToOtherOwnershipTransferenceViewModel.class), toOtherOwnershipTransferenceActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = FlutterError + 103;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return toOtherOwnershipTransferenceActivity.getVmFactory();
                }
                int i3 = 22 / 0;
                return toOtherOwnershipTransferenceActivity.getVmFactory();
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 7;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtils = ColorUtils();
                int i4 = ColorUtilsCompanion + 79;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryColorUtils;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    static {
        WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
        ColorUtils();
        ColorUtilsCompanion = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(ToOtherOwnershipTransferenceActivity.class, "vm", "getVm()Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        if (i % 2 == 0) {
            int i2 = 12 / 0;
        }
    }

    private final ToOtherOwnershipTransferenceViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ToOtherOwnershipTransferenceViewModel toOtherOwnershipTransferenceViewModel = (ToOtherOwnershipTransferenceViewModel) this.ColorUtils.FlutterError(this, ColorUtilsCompanion[0]);
        int i4 = WakelockPlusApi + 67;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return toOtherOwnershipTransferenceViewModel;
    }

    private final NavController ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 11;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        NavController navController = (NavController) this.IsEnabledMessageCompanion.getValue();
        int i4 = WakelockPlusApi + 113;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 30 / 0;
        }
        return navController;
    }

    private static final NavController IsEnabledMessage(ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(toOtherOwnershipTransferenceActivity, "");
        Fragment fragmentFindFragmentById = toOtherOwnershipTransferenceActivity.getSupportFragmentManager().findFragmentById(R.id.ICustomTabsCallback);
        Intrinsics.checkNotNull(fragmentFindFragmentById, "");
        NavController navControllerFlutterError = ((NavHostFragment) fragmentFindFragmentById).FlutterError();
        int i4 = WakelockPlusApi + 71;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return navControllerFlutterError;
    }

    private final OtpHelper FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return (OtpHelper) this.FlutterError.getValue();
        }
        throw null;
    }

    private static final OtpHelper ToggleMessageCompanion(ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(toOtherOwnershipTransferenceActivity, "");
        OtpHelper otpHelper = new OtpHelper(toOtherOwnershipTransferenceActivity);
        int i2 = WakelockPlusApi + 63;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return otpHelper;
        }
        throw null;
    }

    private final ProgressbarHelper IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 51;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        ProgressbarHelper progressbarHelper = (ProgressbarHelper) this.IsEnabledMessage.getValue();
        int i3 = WakelockPlusApiCompanioncodec2 + 47;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 42 / 0;
        }
        return progressbarHelper;
    }

    private static final ProgressbarHelper Messages_gKt(ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 25;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(toOtherOwnershipTransferenceActivity, "");
        ActivityToOtherOwnershipDigitalAccountTransferenceBinding activityToOtherOwnershipDigitalAccountTransferenceBinding = toOtherOwnershipTransferenceActivity.ColorUtilsCompanion;
        if (activityToOtherOwnershipDigitalAccountTransferenceBinding == null) {
            int i4 = WakelockPlusApiCompanioncodec2 + 65;
            WakelockPlusApi = i4 % 128;
            Object obj = null;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = WakelockPlusApiCompanioncodec2 + 5;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            activityToOtherOwnershipDigitalAccountTransferenceBinding = null;
        }
        SomaProgressBar somaProgressBar = activityToOtherOwnershipDigitalAccountTransferenceBinding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaProgressBar, "");
        return new ProgressbarHelper(somaProgressBar, toOtherOwnershipTransferenceActivity.ColorUtilsCompanion());
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity = (ToOtherOwnershipTransferenceActivity) objArr[0];
        NavController navController = (NavController) objArr[1];
        NavDestination navDestination = (NavDestination) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 1;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(toOtherOwnershipTransferenceActivity, "");
            Intrinsics.checkNotNullParameter(navController, "");
            Intrinsics.checkNotNullParameter(navDestination, "");
            toOtherOwnershipTransferenceActivity.IsEnabledMessage().ColorUtils(navDestination);
            ActivityToOtherOwnershipDigitalAccountTransferenceBinding activityToOtherOwnershipDigitalAccountTransferenceBinding = toOtherOwnershipTransferenceActivity.ColorUtilsCompanion;
            throw null;
        }
        Intrinsics.checkNotNullParameter(toOtherOwnershipTransferenceActivity, "");
        Intrinsics.checkNotNullParameter(navController, "");
        Intrinsics.checkNotNullParameter(navDestination, "");
        toOtherOwnershipTransferenceActivity.IsEnabledMessage().ColorUtils(navDestination);
        ActivityToOtherOwnershipDigitalAccountTransferenceBinding activityToOtherOwnershipDigitalAccountTransferenceBinding2 = toOtherOwnershipTransferenceActivity.ColorUtilsCompanion;
        if (activityToOtherOwnershipDigitalAccountTransferenceBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityToOtherOwnershipDigitalAccountTransferenceBinding2 = null;
        }
        activityToOtherOwnershipDigitalAccountTransferenceBinding2.ColorUtils.setTitle(navDestination.ToggleMessage);
        int i3 = WakelockPlusApiCompanioncodec2 + 91;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        ActivityToOtherOwnershipDigitalAccountTransferenceBinding activityToOtherOwnershipDigitalAccountTransferenceBinding = (ActivityToOtherOwnershipDigitalAccountTransferenceBinding) DataBindingUtil.setContentView(this, R.layout.FlutterError);
        getLifecycle().addObserver(IsEnabledMessageCompanion());
        activityToOtherOwnershipDigitalAccountTransferenceBinding.setLifecycleOwner(this);
        this.ColorUtilsCompanion = activityToOtherOwnershipDigitalAccountTransferenceBinding;
        ToggleMessage();
        int iIsEnabledMessageCompanion = ClearTextEndIconDelegate.AnonymousClass3.IsEnabledMessageCompanion();
        ColorUtils(ClearTextEndIconDelegate.AnonymousClass3.IsEnabledMessageCompanion(), ClearTextEndIconDelegate.AnonymousClass3.IsEnabledMessageCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -410238645, new Object[]{this}, iIsEnabledMessageCompanion, 410238645);
        ProgressbarHelper.FlutterError(IsEnabledMessage(), this.ToggleMessageCompanion);
        int i4 = WakelockPlusApiCompanioncodec2 + 99;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            super.onDestroy();
            IsEnabledMessage().FlutterError(this.ToggleMessageCompanion);
        } else {
            super.onDestroy();
            IsEnabledMessage().FlutterError(this.ToggleMessageCompanion);
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity = (ToOtherOwnershipTransferenceActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 115;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(toOtherOwnershipTransferenceActivity, "");
        toOtherOwnershipTransferenceActivity.onBackPressed();
        int i4 = WakelockPlusApi + 15;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 30 / 0;
        }
        return null;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 119;
        WakelockPlusApi = i2 % 128;
        ActivityToOtherOwnershipDigitalAccountTransferenceBinding activityToOtherOwnershipDigitalAccountTransferenceBinding = null;
        if (i2 % 2 != 0) {
            activityToOtherOwnershipDigitalAccountTransferenceBinding.hashCode();
            throw null;
        }
        ActivityToOtherOwnershipDigitalAccountTransferenceBinding activityToOtherOwnershipDigitalAccountTransferenceBinding2 = this.ColorUtilsCompanion;
        if (activityToOtherOwnershipDigitalAccountTransferenceBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityToOtherOwnershipDigitalAccountTransferenceBinding = activityToOtherOwnershipDigitalAccountTransferenceBinding2;
        }
        SomaToolbar somaToolbar = activityToOtherOwnershipDigitalAccountTransferenceBinding.ColorUtils;
        setSupportActionBar(somaToolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            int i3 = WakelockPlusApiCompanioncodec2 + 21;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 != 0) {
                supportActionBar.IsEnabledMessage(somaToolbar.getResources().getString(R.string.ICustomTabsServiceStubProxy));
                int i4 = 18 / 0;
            } else {
                supportActionBar.IsEnabledMessage(somaToolbar.getResources().getString(R.string.ICustomTabsServiceStubProxy));
            }
        }
        SomaToolbar.setBackEnabled$default(somaToolbar, this, true, null, 4, null);
        somaToolbar.setNavigationIcon(R.drawable.IsEnabledMessage);
        somaToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = FlutterError + 21;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                ToOtherOwnershipTransferenceActivity.IsEnabledMessage(this.IsEnabledMessageCompanion, view);
                if (i7 != 0) {
                    throw null;
                }
            }
        });
    }

    private static final Unit WakelockPlusApi(ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(toOtherOwnershipTransferenceActivity, "");
        toOtherOwnershipTransferenceActivity.FlutterError().ColorUtils(new ToOtherOwnershipTransferenceActivity$setupObservers$1$1(toOtherOwnershipTransferenceActivity.IsEnabledMessageCompanion()));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApi + 29;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity = (ToOtherOwnershipTransferenceActivity) objArr[0];
        int i = 2 % 2;
        ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity2 = toOtherOwnershipTransferenceActivity;
        toOtherOwnershipTransferenceActivity.IsEnabledMessageCompanion().IsEnabledMessageCompanion().observe(toOtherOwnershipTransferenceActivity2, new ToOtherOwnershipTransferenceActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 107;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = ToOtherOwnershipTransferenceActivity.IsEnabledMessageCompanion(this.IsEnabledMessage);
                int i5 = FlutterError + 29;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }));
        ((MutableLiveData) ToOtherOwnershipTransferenceViewModel.FlutterError(-1433530791, new Object[]{toOtherOwnershipTransferenceActivity.IsEnabledMessageCompanion()}, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 1433530792, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils())).observe(toOtherOwnershipTransferenceActivity2, new ToOtherOwnershipTransferenceActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity$$ExternalSyntheticLambda6
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 45;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = ToOtherOwnershipTransferenceActivity.ColorUtilsCompanion(this.ColorUtilsCompanion, (ToOtherOwnershipTransferenceState) obj);
                int i5 = IsEnabledMessage + 97;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCompanioncodec2 + 33;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessageCompanion(br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity r10, br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 33
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity.WakelockPlusApi = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r2)
            boolean r1 = r11 instanceof br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState.OnThirdPartyTransferSuccess
            r2 = 46
            int r2 = r2 / 0
            r1 = r1 ^ 1
            if (r1 == 0) goto L25
            goto L44
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r2)
            boolean r1 = r11 instanceof br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState.OnThirdPartyTransferSuccess
            if (r1 == 0) goto L44
        L25:
            br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity$Companion_ r1 = br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.INSTANCE
            r1 = r10
            android.content.Context r1 = (android.content.Context) r1
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState$OnThirdPartyTransferSuccess r11 = (br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState.OnThirdPartyTransferSuccess) r11
            br.com.xpinc.financecomponenents.success.model.ReceiptVO r11 = r11.FlutterError()
            android.content.Intent r11 = br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity.Companion.ColorUtilsCompanion(r1, r11)
            r10.startActivity(r11)
            r10.finishAffinity()
            int r10 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity.WakelockPlusApiCompanioncodec2
            int r10 = r10 + 31
            int r11 = r10 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity.WakelockPlusApi = r11
            int r10 = r10 % r0
            goto L8a
        L44:
            boolean r1 = r11 instanceof br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState.OnThirdPartyTransferError
            if (r1 == 0) goto L6e
            int r1 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity.WakelockPlusApi
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity.WakelockPlusApiCompanioncodec2 = r2
            int r1 = r1 % r0
            com.xpinc.soma.alerts.SomaAlert$Companion r1 = com.xpinc.soma.alerts.SomaAlert.INSTANCE
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState$OnThirdPartyTransferError r11 = (br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState.OnThirdPartyTransferError) r11
            java.lang.String r3 = r11.ColorUtils()
            com.xpinc.soma.alerts.SomaAlert$Gravity$Type r5 = com.xpinc.soma.alerts.SomaAlert.Gravity.Type.ColorUtils
            com.xpinc.soma.alerts.SomaAlert$Mode$Type r4 = com.xpinc.soma.alerts.SomaAlert.Mode.Type.ColorUtilsCompanion
            r1 = r10
            android.app.Activity r1 = (android.app.Activity) r1
            r2 = 0
            r6 = 4000(0xfa0, double:1.9763E-320)
            r8 = 0
            r9 = 66
            com.xpinc.soma.alerts.SomaAlert r10 = com.xpinc.soma.alerts.SomaAlert.Companion.IsEnabledMessage(r1, r2, r3, r4, r5, r6, r8, r9)
            r10.show()
            goto L8a
        L6e:
            boolean r1 = r11 instanceof br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState.OnOtpPlaceholder
            if (r1 == 0) goto L96
            br.com.xpinc.finance.financecomponents.otp.OtpHelper r1 = r10.FlutterError()
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState$OnOtpPlaceholder r11 = (br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState.OnOtpPlaceholder) r11
            long r2 = r11.ColorUtilsCompanion()
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity$setupObservers$2$1 r11 = new br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity$setupObservers$2$1
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceViewModel r10 = r10.IsEnabledMessageCompanion()
            r11.<init>(r10)
            kotlin.jvm.functions.Function0 r11 = (kotlin.jvm.functions.Function0) r11
            r1.IsEnabledMessageCompanion(r2, r11)
        L8a:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            int r11 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity.WakelockPlusApi
            int r11 = r11 + 21
            int r1 = r11 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity.WakelockPlusApiCompanioncodec2 = r1
            int r11 = r11 % r0
            return r10
        L96:
            kotlin.NoWhenBranchMatchedException r10 = new kotlin.NoWhenBranchMatchedException
            r10.<init>()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity.IsEnabledMessageCompanion(br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity, br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceState):kotlin.Unit");
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0338  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(int r28, int r29, char r30, java.lang.Object[] r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 833
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity.b(int, int, char, java.lang.Object[]):void");
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c = (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)));
            int iArgb = Color.argb(0, 0, 0, 0) + 872;
            int i4 = 36 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[18]), bArr[15], (byte) (-bArr[34]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c, iArgb, i4, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, (-1) - TextUtils.indexOf((CharSequence) "", '0', 0), (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.use_fingerprint_or_screen_lock_label).substring(0, 2).codePointAt(1) - 93, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
            int touchSlop = 872 - (ViewConfiguration.getTouchSlop() >> 8);
            int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 35;
            Object[] objArr5 = new Object[1];
            a(r16[15], (byte) (-$$a[23]), r16[22], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(minimumFlingVelocity, touchSlop, iResolveOpacity, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char fadingEdgeLength = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
                int mirror = 920 - AndroidCharacter.getMirror('0');
                int absoluteGravity = 35 - Gravity.getAbsoluteGravity(0, 0);
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[8], bArr2[24], bArr2[15], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(fadingEdgeLength, mirror, absoluteGravity, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i7 = 1404280256 + (((~(545340573 | iIdentityHashCode)) | 73302114) * (-140)) + ((~(618642687 | iIdentityHashCode)) * 70) + (((~(iIdentityHashCode | 610249959)) | 81694842) * 70) + 39326071;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_ctrl_shortcut_label).substring(0, 5).codePointAt(4) - 6, (char) (2812 - Process.getGidForName("")), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_period_toggle_description).substring(0, 5).length() + 11, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_function_shortcut_label).substring(0, 9).codePointAt(2) - 57, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_failed).substring(8, 9).codePointAt(0) + 57480), objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-1432263871};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getScrollDefaultDelay() >> 16), TextUtils.getOffsetBefore("", 0) + 1188, 33 - (ViewConfiguration.getWindowTouchSlop() >> 8), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 39326071, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                    int mirror2 = AndroidCharacter.getMirror('0') + 824;
                    int iRed = 35 - Color.red(0);
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[8], bArr3[24], bArr3[15], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, mirror2, iRed, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) View.getDefaultSize(0, 0), 1090 - ExpandableListView.getPackedPositionGroup(0L), 52 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                    int size = 872 - View.MeasureSpec.getSize(0);
                    int i10 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 34;
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr4[8], bArr4[24], bArr4[15], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, size, i10, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 4, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(5) + PaymentManager.ERROR_SESSION_LOCKED, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_navigate_to_year_description).substring(0, 3).codePointAt(0) - 78), objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_paused_for_wifi).substring(0, 10).length() + 5, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 4, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.indeterminate).substring(0, 3).length() - 3), objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
                        int i11 = 873 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                        int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 35;
                        Object[] objArr17 = new Object[1];
                        a(r11[15], (byte) (-$$a[23]), r11[22], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, i11, edgeSlop, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char c2 = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                        int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 872;
                        int i12 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 34;
                        byte[] bArr5 = $$a;
                        Object[] objArr18 = new Object[1];
                        a((byte) (-bArr5[18]), bArr5[15], (byte) (-bArr5[34]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c2, scrollDefaultDelay, i12, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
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
        if (((int[]) objArr[2])[0] == ((int[]) objArr[3])[0]) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i13 = ((int[]) objArr[0])[0];
            int i14 = ((int[]) objArr[2])[0];
            int i15 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i16 = i13 + 1423385130 + (((~(iIdentityHashCode2 | 85686802)) | (-1071611763)) * 305) + (((~((~iIdentityHashCode2) | 85686802)) | (-1069903731)) * 305);
            int i17 = (i16 << 13) ^ i16;
            int i18 = i17 ^ (i17 >>> 17);
            ((int[]) objArr19[0])[0] = i18 ^ (i18 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i19 = WakelockPlusApi + 87;
            WakelockPlusApiCompanioncodec2 = i19 % 128;
            int i20 = i19 % 2;
            for (String str : strArr3) {
                arrayList.add(str);
            }
            throw null;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity = (ToOtherOwnershipTransferenceActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 13;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ProgressbarHelper progressbarHelperMessages_gKt = Messages_gKt(toOtherOwnershipTransferenceActivity);
        int i4 = WakelockPlusApiCompanioncodec2 + 57;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 49 / 0;
        }
        return progressbarHelperMessages_gKt;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity = (ToOtherOwnershipTransferenceActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
                ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1339085164, new Object[]{toOtherOwnershipTransferenceActivity}, iColorUtilsCompanion, -1339085160);
                Callback.onClick_exit();
                int i4 = 32 / 0;
            } else {
                int iColorUtilsCompanion2 = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
                ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1339085164, new Object[]{toOtherOwnershipTransferenceActivity}, iColorUtilsCompanion2, -1339085160);
                Callback.onClick_exit();
            }
            int i5 = WakelockPlusApiCompanioncodec2 + 43;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static void ColorUtils() {
        WakelockPlusApiCompanion = new char[]{13135, 63181, 47184, 25595, 9589, 59526, 37380, 21979, 7977, 49832, 33922, 20082, 29131, 15220, 65260, 40968, 27539, 11568, 53416, 39478, 23625, 2004, 13131, 63183, 47189, 25593, 9577, 59530, 37380, 21927, 7971, 49850, 33984, 20053, 29147, 15210, 65277, 14777, 64575, 45759, 26901, 12233, 57982, 39164, 24422, 5596, 51208, 36354, 17573, 31548, 12686, 62464, 43773, 54255, 5743, 22777, 33615, 50630, 2094, 29372, 46372, 65446, 8722, 25719, 44769, 37209, 56256, 7764, 16544};
        ToggleMessageCompanion = 6952631517596612259L;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 19;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            int i4 = 35 / 0;
        }
        int i5 = WakelockPlusApi + 21;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 39;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            int i4 = 83 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 41;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 72 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 33;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ToggleMessage(ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity) {
        int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
        ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 1339085164, new Object[]{toOtherOwnershipTransferenceActivity}, iColorUtilsCompanion, -1339085160);
    }

    private final void WakelockPlusApi() {
        int iIsEnabledMessageCompanion = ClearTextEndIconDelegate.AnonymousClass3.IsEnabledMessageCompanion();
        ColorUtils(ClearTextEndIconDelegate.AnonymousClass3.IsEnabledMessageCompanion(), ClearTextEndIconDelegate.AnonymousClass3.IsEnabledMessageCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -410238645, new Object[]{this}, iIsEnabledMessageCompanion, 410238645);
    }

    private static final void FlutterError(ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity, NavController navController, NavDestination navDestination) {
        int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
        ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 230293454, new Object[]{toOtherOwnershipTransferenceActivity, navController, navDestination}, iColorUtilsCompanion, -230293453);
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity, View view) {
        int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
        ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1208502121, new Object[]{toOtherOwnershipTransferenceActivity, view}, iColorUtilsCompanion, 1208502123);
    }

    public static /* synthetic */ void IsEnabledMessage(ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
            ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1208502121, new Object[]{toOtherOwnershipTransferenceActivity, view}, iColorUtilsCompanion, 1208502123);
        } else {
            int iColorUtilsCompanion2 = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
            ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1208502121, new Object[]{toOtherOwnershipTransferenceActivity, view}, iColorUtilsCompanion2, 1208502123);
            int i3 = 35 / 0;
        }
    }

    public static /* synthetic */ void ColorUtils(ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity, NavController navController, NavDestination navDestination) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int iColorUtilsCompanion = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
            ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 230293454, new Object[]{toOtherOwnershipTransferenceActivity, navController, navDestination}, iColorUtilsCompanion, -230293453);
        } else {
            int iColorUtilsCompanion2 = SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion();
            ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 230293454, new Object[]{toOtherOwnershipTransferenceActivity, navController, navDestination}, iColorUtilsCompanion2, -230293453);
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 91;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            WakelockPlusApi(toOtherOwnershipTransferenceActivity);
            throw null;
        }
        Unit unitWakelockPlusApi = WakelockPlusApi(toOtherOwnershipTransferenceActivity);
        int i3 = WakelockPlusApi + 31;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            return unitWakelockPlusApi;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ OtpHelper ColorUtils(ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 95;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        OtpHelper otpHelperToggleMessageCompanion = ToggleMessageCompanion(toOtherOwnershipTransferenceActivity);
        int i4 = WakelockPlusApiCompanioncodec2 + 51;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 0 / 0;
        }
        return otpHelperToggleMessageCompanion;
    }

    public static /* synthetic */ NavController ColorUtilsCompanion(ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        NavController navControllerIsEnabledMessage = IsEnabledMessage(toOtherOwnershipTransferenceActivity);
        int i4 = WakelockPlusApiCompanioncodec2 + 121;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return navControllerIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity, ToOtherOwnershipTransferenceState toOtherOwnershipTransferenceState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 99;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(toOtherOwnershipTransferenceActivity, toOtherOwnershipTransferenceState);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(toOtherOwnershipTransferenceActivity, toOtherOwnershipTransferenceState);
        int i3 = WakelockPlusApiCompanioncodec2 + 47;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ ProgressbarHelper FlutterError(ToOtherOwnershipTransferenceActivity toOtherOwnershipTransferenceActivity) {
        return (ProgressbarHelper) ColorUtils(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), 472393941, new Object[]{toOtherOwnershipTransferenceActivity}, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -472393938);
    }
}
