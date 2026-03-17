package br.com.xpinc.finance.activation.termsandcondition.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.CompoundButton;
import br.com.rico.mobile.R;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.finance.activation.databinding.ActivityDigitalAccountTermsAndConditionsBinding;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.Activate;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.DigitalAccountActivationResultVO;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.DigitalAccountTermsAndConditionsViewModelState;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.Interaction;
import br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermActionVO;
import br.com.xpinc.finance.activation.termsandcondition.presentation.recycler.adapter.DigitalAccountTermsAndConditionsAdapter;
import br.com.xpinc.finance.financecomponents.otp.OtpHelper;
import br.com.xpinc.finance.navigations.model.activation.ToDigitalAccountActivationFeedback;
import br.com.xpinc.finance.navigations.model.activation.ToDigitalAccountActivationNavDirection;
import br.com.xpinc.financecomponenents.DebounceClickListener;
import br.com.xpinc.financecomponenents.FinanceButtonState;
import br.com.xpinc.financecomponenents.bottomsheet.termbottomsheet.TermBottomSheetDialogFragment;
import br.com.xpinc.financecomponenents.extensions.ToolbarExtKt;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import com.google.android.gms.wallet.LineItem;
import com.google.common.base.Ascii;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o.ToggleMessage;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 42\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\r\u0010\u0011J\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u000f\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0015\u0010\u0018J\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u000f\u0010\u001aJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u000f\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0003R\"\u0010 \u001a\u00020\u001f8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001d\u0010\u0015\u001a\u00020&8C@BX\u0083\u008c\u0002¢\u0006\f\n\u0004\b\u000f\u0010'\u001a\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020*8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\r\u0010+R\u0018\u0010\u000f\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010.R\u001b\u0010\r\u001a\u00020/8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b(\u00100\u001a\u0004\b,\u00101R\u001b\u0010(\u001a\u0002028CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b,\u00100\u001a\u0004\b\u0015\u00103"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/DigitalAccountTermsAndConditionsActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "WakelockPlusApi", "WakelockPlusApiCompanion", "", "IsEnabledMessage", "(J)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/Activate;", "(Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/Activate;)V", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermActionVO;", "(Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermActionVO;)V", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountActivationResultVO;", "ColorUtils", "(Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountActivationResultVO;)V", "", "(Z)V", "Lbr/com/xpinc/financecomponenents/FinanceButtonState;", "(Lbr/com/xpinc/financecomponenents/FinanceButtonState;)V", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountTermsAndConditionsViewModelState;", "(Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountTermsAndConditionsViewModelState;)V", "ToggleMessageCompanion", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "navigator", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "getNavigator", "()Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "setNavigator", "(Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;)V", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/DigitalAccountTermsAndConditionsViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "FlutterError", "()Lbr/com/xpinc/finance/activation/termsandcondition/presentation/DigitalAccountTermsAndConditionsViewModel;", "Lbr/com/xpinc/finance/activation/databinding/ActivityDigitalAccountTermsAndConditionsBinding;", "Lbr/com/xpinc/finance/activation/databinding/ActivityDigitalAccountTermsAndConditionsBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/financecomponenents/bottomsheet/termbottomsheet/TermBottomSheetDialogFragment;", "Lbr/com/xpinc/financecomponenents/bottomsheet/termbottomsheet/TermBottomSheetDialogFragment;", "Lbr/com/xpinc/finance/financecomponents/otp/OtpHelper;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/finance/financecomponents/otp/OtpHelper;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/recycler/adapter/DigitalAccountTermsAndConditionsAdapter;", "()Lbr/com/xpinc/finance/activation/termsandcondition/presentation/recycler/adapter/DigitalAccountTermsAndConditionsAdapter;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountTermsAndConditionsActivity extends BaseMvvmActivity {
    static final /* synthetic */ KProperty<Object>[] ColorUtils;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int ToggleMessage;
    private static long ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private ActivityDigitalAccountTermsAndConditionsBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private TermBottomSheetDialogFragment IsEnabledMessageCompanion;

    @Inject
    public Navigator navigator;
    private static final byte[] $$c = {66, -19, -32, -78};
    private static final int $$d = 207;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {46, 4, -30, -61, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 72;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity$$ExternalSyntheticLambda4
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 7;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                DigitalAccountTermsAndConditionsActivity.IsEnabledMessageCompanion(this.IsEnabledMessage);
                throw null;
            }
            OtpHelper otpHelperIsEnabledMessageCompanion = DigitalAccountTermsAndConditionsActivity.IsEnabledMessageCompanion(this.IsEnabledMessage);
            int i3 = IsEnabledMessageCompanion + 89;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return otpHelperIsEnabledMessageCompanion;
        }
    });

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity$$ExternalSyntheticLambda5
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 125;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            DigitalAccountTermsAndConditionsAdapter digitalAccountTermsAndConditionsAdapterIsEnabledMessage = DigitalAccountTermsAndConditionsActivity.IsEnabledMessage(this.IsEnabledMessageCompanion);
            int i4 = ColorUtils + 41;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return digitalAccountTermsAndConditionsAdapterIsEnabledMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    });

    /* JADX WARN: Removed duplicated region for block: B:20:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r6, short r7, short r8) {
        /*
            int r8 = r8 * 4
            int r8 = 113 - r8
            int r7 = r7 * 2
            int r7 = 4 - r7
            byte[] r0 = br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity.$$c
            int r6 = r6 * 3
            int r6 = 1 - r6
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L17
            r8 = r6
            r3 = r7
            r4 = r2
            goto L27
        L17:
            r3 = r2
        L18:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r3 = r0[r7]
        L27:
            int r7 = r7 + 1
            int r8 = r8 + r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity.$$e(byte, short, short):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i5;
        int i9 = ~i6;
        int i10 = (~(i7 | i8 | i9)) | (~(i4 | i5));
        int i11 = ~(i6 | i5);
        int i12 = i10 | i11;
        int i13 = ~(i7 | i5);
        int i14 = i11 | i7 | (~(i8 | i9));
        int i15 = i4 + i5 + i3 + (1349231875 * i) + (1735201104 * i2);
        int i16 = i15 * i15;
        int i17 = ((-413510627) * i4) + 1558183936 + (237349861 * i5) + (i12 * 325430244) + (325430244 * i13) + ((-325430244) * i14) + ((-88080384) * i3) + ((-1337982976) * i) + (469762048 * i2) + (1272971264 * i16);
        int i18 = ((i4 * 236314795) - 374860141) + (i5 * 236313123) + (i12 * (-836)) + (i13 * (-836)) + (i14 * 836) + (i3 * 236313959) + (i * (-66979019)) + (i2 * (-1872492752)) + (i16 * (-417333248));
        switch (i17 + (i18 * i18 * 639631360)) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return IsEnabledMessage(objArr);
            case 4:
                return ColorUtilsCompanion(objArr);
            case 5:
                return ToggleMessage(objArr);
            case 6:
                return ToggleMessageCompanion(objArr);
            case 7:
                return WakelockPlusApiCompanion(objArr);
            case 8:
                return WakelockPlusApi(objArr);
            default:
                return ColorUtils(objArr);
        }
    }

    private static void a(byte b, short s, short s2, Object[] objArr) {
        int i = 36 - (s * 3);
        int i2 = (b * 3) + 67;
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[s2 + 10];
        int i3 = s2 + 9;
        int i4 = -1;
        if (bArr == null) {
            i2 += i;
            i = i;
            i4 = -1;
        }
        while (true) {
            int i5 = i4 + 1;
            int i6 = i + 1;
            bArr2[i5] = (byte) i2;
            if (i5 == i3) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                i2 += bArr[i6];
                i = i6;
                i4 = i5;
            }
        }
    }

    public DigitalAccountTermsAndConditionsActivity() {
        final DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity = this;
        this.ColorUtils = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(DigitalAccountTermsAndConditionsViewModel.class), digitalAccountTermsAndConditionsActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity$special$$inlined$appViewModel$1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 103;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    digitalAccountTermsAndConditionsActivity.getVmFactory();
                    throw null;
                }
                DaggerViewModelFactory vmFactory = digitalAccountTermsAndConditionsActivity.getVmFactory();
                int i3 = FlutterError + 123;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 89;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    return ColorUtils();
                }
                ColorUtils();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    public static final /* synthetic */ void ColorUtils(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity, DigitalAccountActivationResultVO digitalAccountActivationResultVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountTermsAndConditionsActivity.ColorUtils(digitalAccountActivationResultVO);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity = (DigitalAccountTermsAndConditionsActivity) objArr[0];
        DigitalAccountTermsAndConditionsViewModelState digitalAccountTermsAndConditionsViewModelState = (DigitalAccountTermsAndConditionsViewModelState) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountTermsAndConditionsActivity.IsEnabledMessageCompanion(digitalAccountTermsAndConditionsViewModelState);
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    public static final /* synthetic */ void FlutterError(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity, Activate activate) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountTermsAndConditionsActivity.IsEnabledMessage(activate);
        int i4 = Messages_gKt + 53;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 3 / 0;
        }
    }

    public static final /* synthetic */ void IsEnabledMessage(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity, FinanceButtonState financeButtonState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 87;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountTermsAndConditionsActivity.IsEnabledMessageCompanion(financeButtonState);
        if (i3 == 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity, long j) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        digitalAccountTermsAndConditionsActivity.IsEnabledMessage(j);
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApi + 53;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ ActivityDigitalAccountTermsAndConditionsBinding ToggleMessage(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        ActivityDigitalAccountTermsAndConditionsBinding activityDigitalAccountTermsAndConditionsBinding = digitalAccountTermsAndConditionsActivity.ColorUtilsCompanion;
        int i5 = i3 + 73;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return activityDigitalAccountTermsAndConditionsBinding;
        }
        throw null;
    }

    public static final /* synthetic */ DigitalAccountTermsAndConditionsViewModel WakelockPlusApi(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel = (DigitalAccountTermsAndConditionsViewModel) IsEnabledMessageCompanion(DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), 1404634248, new Object[]{digitalAccountTermsAndConditionsActivity}, -1404634245, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_suffix).substring(0, 10).codePointAt(3) + 672733442);
        int i4 = Messages_gKt + 113;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
        return digitalAccountTermsAndConditionsViewModel;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity = (DigitalAccountTermsAndConditionsActivity) objArr[0];
        TermActionVO termActionVO = (TermActionVO) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        digitalAccountTermsAndConditionsActivity.IsEnabledMessageCompanion(termActionVO);
        if (i3 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/DigitalAccountTermsAndConditionsActivity$Companion_;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "Lbr/com/xpinc/finance/navigations/model/activation/ToDigitalAccountActivationNavDirection;", "<init>", "()V", "Landroid/content/Context;", "p0", "p1", "Landroid/content/Intent;", "ColorUtilsCompanion", "(Landroid/content/Context;Lbr/com/xpinc/finance/navigations/model/activation/ToDigitalAccountActivationNavDirection;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion implements IntentResolver<ToDigitalAccountActivationNavDirection> {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        @Override // br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver
        public final /* bridge */ /* synthetic */ Intent ColorUtilsCompanion(Context context, NavDirection navDirection) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 125;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intent intentColorUtilsCompanion = ColorUtilsCompanion(context, (ToDigitalAccountActivationNavDirection) navDirection);
            if (i3 != 0) {
                int i4 = 57 / 0;
            }
            return intentColorUtilsCompanion;
        }

        private static Intent ColorUtilsCompanion(Context p0, ToDigitalAccountActivationNavDirection p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intent = new Intent(p0, (Class<?>) DigitalAccountTermsAndConditionsActivity.class);
            int i2 = ColorUtils + 69;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return intent;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final Navigator getNavigator() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 85;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 73;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return navigator;
    }

    static {
        ToggleMessage = 0;
        IsEnabledMessage();
        ColorUtils = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(DigitalAccountTermsAndConditionsActivity.class, "featureVM", "getFeatureVM()Lbr/com/xpinc/finance/activation/termsandcondition/presentation/DigitalAccountTermsAndConditionsViewModel;", 0))};
        Object obj = null;
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 57;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity = (DigitalAccountTermsAndConditionsActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        WakelockPlusApi = i2 % 128;
        DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel = (DigitalAccountTermsAndConditionsViewModel) (i2 % 2 == 0 ? digitalAccountTermsAndConditionsActivity.ColorUtils.FlutterError(digitalAccountTermsAndConditionsActivity, ColorUtils[1]) : digitalAccountTermsAndConditionsActivity.ColorUtils.FlutterError(digitalAccountTermsAndConditionsActivity, ColorUtils[0]));
        int i3 = WakelockPlusApi + 11;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return digitalAccountTermsAndConditionsViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity = (DigitalAccountTermsAndConditionsActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        OtpHelper otpHelper = (OtpHelper) digitalAccountTermsAndConditionsActivity.IsEnabledMessage.getValue();
        int i4 = WakelockPlusApi + 77;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return otpHelper;
    }

    private static final OtpHelper WakelockPlusApiCodec(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsActivity, "");
        OtpHelper otpHelper = new OtpHelper(digitalAccountTermsAndConditionsActivity);
        int i2 = Messages_gKt + 111;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 4 / 0;
        }
        return otpHelper;
    }

    private final DigitalAccountTermsAndConditionsAdapter ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 111;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountTermsAndConditionsAdapter digitalAccountTermsAndConditionsAdapter = (DigitalAccountTermsAndConditionsAdapter) this.FlutterError.getValue();
        int i4 = Messages_gKt + 49;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountTermsAndConditionsAdapter;
    }

    private static final DigitalAccountTermsAndConditionsAdapter Messages_gKt(final DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsActivity, "");
        DigitalAccountTermsAndConditionsAdapter digitalAccountTermsAndConditionsAdapter = new DigitalAccountTermsAndConditionsAdapter(new Interaction() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity$adapter$2$1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            /* JADX WARN: Removed duplicated region for block: B:9:0x0037 A[PHI: r1
              0x0037: PHI (r1v6 br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel) = 
              (r1v5 br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel)
              (r1v10 br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel)
             binds: [B:8:0x0035, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // br.com.xpinc.finance.activation.termsandcondition.presentation.model.Interaction
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void FlutterError(br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermAndConditionVO r6) {
                /*
                    r5 = this;
                    r0 = 2
                    int r1 = r0 % r0
                    int r1 = br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity$adapter$2$1.IsEnabledMessageCompanion
                    int r1 = r1 + 19
                    int r2 = r1 % 128
                    br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity$adapter$2$1.IsEnabledMessage = r2
                    int r1 = r1 % r0
                    java.lang.String r2 = ""
                    if (r1 != 0) goto L26
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
                    br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity r1 = r5.FlutterError
                    br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel r1 = br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity.WakelockPlusApi(r1)
                    br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity r3 = r5.FlutterError
                    br.com.xpinc.finance.activation.databinding.ActivityDigitalAccountTermsAndConditionsBinding r3 = br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity.ToggleMessage(r3)
                    r4 = 39
                    int r4 = r4 / 0
                    if (r3 != 0) goto L4f
                    goto L37
                L26:
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
                    br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity r1 = r5.FlutterError
                    br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsViewModel r1 = br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity.WakelockPlusApi(r1)
                    br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity r3 = r5.FlutterError
                    br.com.xpinc.finance.activation.databinding.ActivityDigitalAccountTermsAndConditionsBinding r3 = br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity.ToggleMessage(r3)
                    if (r3 != 0) goto L4f
                L37:
                    int r3 = br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity$adapter$2$1.IsEnabledMessage
                    int r3 = r3 + 91
                    int r4 = r3 % 128
                    br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity$adapter$2$1.IsEnabledMessageCompanion = r4
                    int r3 = r3 % r0
                    r4 = 0
                    if (r3 == 0) goto L4b
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                    r2 = 81
                    int r2 = r2 / 0
                    goto L4e
                L4b:
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
                L4e:
                    r3 = r4
                L4f:
                    com.xpinc.soma.toggles.SomaCheckBox r2 = r3.FlutterError
                    boolean r2 = r2.isChecked()
                    r1.FlutterError(r6, r2)
                    int r6 = br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity$adapter$2$1.IsEnabledMessageCompanion
                    int r6 = r6 + 79
                    int r1 = r6 % 128
                    br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity$adapter$2$1.IsEnabledMessage = r1
                    int r6 = r6 % r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity$adapter$2$1.FlutterError(br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermAndConditionVO):void");
            }
        });
        int i2 = WakelockPlusApi + 43;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return digitalAccountTermsAndConditionsAdapter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        ToggleMessage toggleMessage = new ToggleMessage();
        toggleMessage.IsEnabledMessage = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            int i3 = $11 + 73;
            $10 = i3 % 128;
            int i4 = i3 % 2;
            int i5 = toggleMessage.IsEnabledMessageCompanion;
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[toggleMessage.IsEnabledMessageCompanion]), toggleMessage, toggleMessage};
                Object objColorUtils = ICustomTabsService.ColorUtils(1141310207);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = b;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((-16720921) - Color.rgb(0, 0, 0)), 1480 - (ViewConfiguration.getJumpTapTimeout() >> 16), (ViewConfiguration.getTouchSlop() >> 8) + 36, -1078681797, false, $$e(b, b2, (byte) (b2 + 1)), new Class[]{Integer.TYPE, Object.class, Object.class});
                }
                jArr[i5] = ((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue() ^ (ToggleMessageCompanion ^ (-6171705376137800136L));
                try {
                    Object[] objArr3 = {toggleMessage, toggleMessage};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-77753429);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-16777216) - Color.rgb(0, 0, 0)), 703 - Color.alpha(0), 35 - View.resolveSizeAndState(0, 0, 0), 15601263, false, $$e(b3, b4, b4), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils2).invoke(null, objArr3);
                    int i6 = $10 + 11;
                    $11 = i6 % 128;
                    int i7 = i6 % 2;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            } catch (Throwable th2) {
                Throwable cause2 = th2.getCause();
                if (cause2 == null) {
                    throw th2;
                }
                throw cause2;
            }
        }
        char[] cArr2 = new char[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            cArr2[toggleMessage.IsEnabledMessageCompanion] = (char) jArr[toggleMessage.IsEnabledMessageCompanion];
            try {
                Object[] objArr4 = {toggleMessage, toggleMessage};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-77753429);
                if (objColorUtils3 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = b5;
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getOffsetBefore("", 0), 703 - (ViewConfiguration.getTouchSlop() >> 8), 35 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 15601263, false, $$e(b5, b6, b6), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
            } catch (Throwable th3) {
                Throwable cause3 = th3.getCause();
                if (cause3 == null) {
                    throw th3;
                }
                throw cause3;
            }
        }
        objArr[0] = new String(cArr2);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        ActivityDigitalAccountTermsAndConditionsBinding activityDigitalAccountTermsAndConditionsBindingIsEnabledMessageCompanion = ActivityDigitalAccountTermsAndConditionsBinding.IsEnabledMessageCompanion(getLayoutInflater());
        this.ColorUtilsCompanion = activityDigitalAccountTermsAndConditionsBindingIsEnabledMessageCompanion;
        Object obj = null;
        if (activityDigitalAccountTermsAndConditionsBindingIsEnabledMessageCompanion == null) {
            int i2 = Messages_gKt + 73;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = Messages_gKt + 1;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            activityDigitalAccountTermsAndConditionsBindingIsEnabledMessageCompanion = null;
        }
        setContentView(activityDigitalAccountTermsAndConditionsBindingIsEnabledMessageCompanion.ColorUtils());
        ToggleMessageCompanion();
        Messages_gKt();
        IsEnabledMessageCompanion(DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1264326919, -79605951, new Object[]{this}, 79605959, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 2002012381);
        WakelockPlusApiCompanion();
        int i5 = WakelockPlusApi + 55;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion = null;
            super.onDestroy();
            int i3 = 22 / 0;
        } else {
            this.IsEnabledMessageCompanion = null;
            super.onDestroy();
        }
        int i4 = WakelockPlusApi + 71;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity = (DigitalAccountTermsAndConditionsActivity) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsActivity, "");
        ((DigitalAccountTermsAndConditionsViewModel) IsEnabledMessageCompanion(DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), 1404634248, new Object[]{digitalAccountTermsAndConditionsActivity}, -1404634245, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_suffix).substring(0, 10).codePointAt(3) + 672733442)).ColorUtilsCompanion(zBooleanValue);
        int i4 = WakelockPlusApi + 13;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 78 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity = (DigitalAccountTermsAndConditionsActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsActivity, "");
            int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_suffix).substring(0, 10).codePointAt(3) + 672733442;
            ((DigitalAccountTermsAndConditionsViewModel) IsEnabledMessageCompanion(DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), 1404634248, new Object[]{digitalAccountTermsAndConditionsActivity}, -1404634245, iCodePointAt)).WakelockPlusApiCompanionExternalSyntheticLambda1();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsActivity, "");
        ((DigitalAccountTermsAndConditionsViewModel) IsEnabledMessageCompanion(DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), 1404634248, new Object[]{digitalAccountTermsAndConditionsActivity}, -1404634245, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_suffix).substring(0, 10).codePointAt(3) + 672733442)).WakelockPlusApiCompanionExternalSyntheticLambda1();
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        final DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity = (DigitalAccountTermsAndConditionsActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            ActivityDigitalAccountTermsAndConditionsBinding activityDigitalAccountTermsAndConditionsBinding = digitalAccountTermsAndConditionsActivity.ColorUtilsCompanion;
            throw null;
        }
        ActivityDigitalAccountTermsAndConditionsBinding activityDigitalAccountTermsAndConditionsBinding2 = digitalAccountTermsAndConditionsActivity.ColorUtilsCompanion;
        if (activityDigitalAccountTermsAndConditionsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = Messages_gKt + 9;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            activityDigitalAccountTermsAndConditionsBinding2 = null;
        }
        activityDigitalAccountTermsAndConditionsBinding2.FlutterError.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i5 = 2 % 2;
                int i6 = FlutterError + 23;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    DigitalAccountTermsAndConditionsActivity.IsEnabledMessageCompanion(this.ColorUtilsCompanion, z);
                    int i7 = 7 / 0;
                } else {
                    DigitalAccountTermsAndConditionsActivity.IsEnabledMessageCompanion(this.ColorUtilsCompanion, z);
                }
                int i8 = IsEnabledMessageCompanion + 111;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
            }
        });
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        ActivityDigitalAccountTermsAndConditionsBinding activityDigitalAccountTermsAndConditionsBinding3 = digitalAccountTermsAndConditionsActivity.ColorUtilsCompanion;
        if (activityDigitalAccountTermsAndConditionsBinding3 == null) {
            int i5 = WakelockPlusApi + 17;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 != 0) {
                int i7 = 18 / 0;
            }
            activityDigitalAccountTermsAndConditionsBinding3 = null;
        }
        SomaLoadingButton somaLoadingButton = activityDigitalAccountTermsAndConditionsBinding3.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(somaLoadingButton, "");
        DebounceClickListener.Companion.IsEnabledMessage(somaLoadingButton, new Function0() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessageCompanion + 81;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                Unit unitToggleMessageCompanion = DigitalAccountTermsAndConditionsActivity.ToggleMessageCompanion(this.ColorUtilsCompanion);
                int i11 = IsEnabledMessage + 69;
                IsEnabledMessageCompanion = i11 % 128;
                int i12 = i11 % 2;
                return unitToggleMessageCompanion;
            }
        });
        return null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity = (DigitalAccountTermsAndConditionsActivity) objArr[0];
        Unit unit = (Unit) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsActivity, "");
            Intrinsics.checkNotNullParameter(unit, "");
            digitalAccountTermsAndConditionsActivity.IsEnabledMessageCompanion();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsActivity, "");
        Intrinsics.checkNotNullParameter(unit, "");
        digitalAccountTermsAndConditionsActivity.IsEnabledMessageCompanion();
        Unit unit2 = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        Object obj = null;
        DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity = this;
        ((DigitalAccountTermsAndConditionsViewModel) IsEnabledMessageCompanion(DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), 1404634248, new Object[]{this}, -1404634245, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_suffix).substring(0, 10).codePointAt(3) + 672733442)).WakelockPlusApiCompanionExternalSyntheticLambda0().observe(digitalAccountTermsAndConditionsActivity, new DigitalAccountTermsAndConditionsActivity$sam$androidx_lifecycle_Observer$0(new DigitalAccountTermsAndConditionsActivity$setupObservers$1(this)));
        ((DigitalAccountTermsAndConditionsViewModel) IsEnabledMessageCompanion(DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), 1404634248, new Object[]{this}, -1404634245, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_suffix).substring(0, 10).codePointAt(3) + 672733442)).ArtificialStackFrames().observe(digitalAccountTermsAndConditionsActivity, new DigitalAccountTermsAndConditionsActivity$sam$androidx_lifecycle_Observer$0(new DigitalAccountTermsAndConditionsActivity$setupObservers$2(this)));
        ((DigitalAccountTermsAndConditionsViewModel) IsEnabledMessageCompanion(DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), 1404634248, new Object[]{this}, -1404634245, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_suffix).substring(0, 10).codePointAt(3) + 672733442)).WakelockPlusApiCompanioncodec2().observe(digitalAccountTermsAndConditionsActivity, new DigitalAccountTermsAndConditionsActivity$sam$androidx_lifecycle_Observer$0(new DigitalAccountTermsAndConditionsActivity$setupObservers$3(this)));
        ((DigitalAccountTermsAndConditionsViewModel) IsEnabledMessageCompanion(DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), 1404634248, new Object[]{this}, -1404634245, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_suffix).substring(0, 10).codePointAt(3) + 672733442)).ToggleMessage().observe(digitalAccountTermsAndConditionsActivity, new DigitalAccountTermsAndConditionsActivity$sam$androidx_lifecycle_Observer$0(new DigitalAccountTermsAndConditionsActivity$setupObservers$4(this)));
        ((DigitalAccountTermsAndConditionsViewModel) IsEnabledMessageCompanion(DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), 1404634248, new Object[]{this}, -1404634245, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_suffix).substring(0, 10).codePointAt(3) + 672733442)).Messages_gKt().observe(digitalAccountTermsAndConditionsActivity, new DigitalAccountTermsAndConditionsActivity$sam$androidx_lifecycle_Observer$0(new DigitalAccountTermsAndConditionsActivity$setupObservers$5(this)));
        ((DigitalAccountTermsAndConditionsViewModel) IsEnabledMessageCompanion(DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), 1404634248, new Object[]{this}, -1404634245, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_suffix).substring(0, 10).codePointAt(3) + 672733442)).ToggleMessageCompanion().observe(digitalAccountTermsAndConditionsActivity, new DigitalAccountTermsAndConditionsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity$$ExternalSyntheticLambda7
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 45;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    DigitalAccountTermsAndConditionsActivity.ColorUtilsCompanion(this.ColorUtils, (Unit) obj2);
                    Object obj3 = null;
                    obj3.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = DigitalAccountTermsAndConditionsActivity.ColorUtilsCompanion(this.ColorUtils, (Unit) obj2);
                int i4 = IsEnabledMessageCompanion + 93;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtilsCompanion;
            }
        }));
        ((DigitalAccountTermsAndConditionsViewModel) IsEnabledMessageCompanion(DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), 1404634248, new Object[]{this}, -1404634245, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_suffix).substring(0, 10).codePointAt(3) + 672733442)).WakelockPlusApiCodec().observe(digitalAccountTermsAndConditionsActivity, new DigitalAccountTermsAndConditionsActivity$sam$androidx_lifecycle_Observer$0(new DigitalAccountTermsAndConditionsActivity$setupObservers$7(this)));
        ((DigitalAccountTermsAndConditionsViewModel) IsEnabledMessageCompanion(DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), 1404634248, new Object[]{this}, -1404634245, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_suffix).substring(0, 10).codePointAt(3) + 672733442)).WakelockPlusApiCompanion().observe(digitalAccountTermsAndConditionsActivity, new DigitalAccountTermsAndConditionsActivity$sam$androidx_lifecycle_Observer$0(new DigitalAccountTermsAndConditionsActivity$setupObservers$8(this)));
        int i2 = WakelockPlusApi + 15;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(long p0) {
        int i = 2 % 2;
        int iColorUtilsCompanion = DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion();
        ((OtpHelper) IsEnabledMessageCompanion(LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), -1601782078, new Object[]{this}, 1601782084, iColorUtilsCompanion)).IsEnabledMessageCompanion(p0, new Function0() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 65;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = DigitalAccountTermsAndConditionsActivity.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                int i5 = IsEnabledMessage + 41;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = Messages_gKt + 13;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 87 / 0;
        }
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 79;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsActivity, "");
            int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_suffix).substring(0, 10).codePointAt(3) + 672733442;
            ((DigitalAccountTermsAndConditionsViewModel) IsEnabledMessageCompanion(DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), 1404634248, new Object[]{digitalAccountTermsAndConditionsActivity}, -1404634245, iCodePointAt))._BOUNDARY();
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsActivity, "");
        int iCodePointAt2 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_suffix).substring(0, 10).codePointAt(3) + 672733442;
        ((DigitalAccountTermsAndConditionsViewModel) IsEnabledMessageCompanion(DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), 1404634248, new Object[]{digitalAccountTermsAndConditionsActivity}, -1404634245, iCodePointAt2))._BOUNDARY();
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApi + 51;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int iColorUtilsCompanion = DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion();
        ((OtpHelper) IsEnabledMessageCompanion(LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), -1601782078, new Object[]{this}, 1601782084, iColorUtilsCompanion)).ColorUtils(new Function0() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 79;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    DigitalAccountTermsAndConditionsActivity.WakelockPlusApiCompanion(this.FlutterError);
                    throw null;
                }
                Unit unitWakelockPlusApiCompanion = DigitalAccountTermsAndConditionsActivity.WakelockPlusApiCompanion(this.FlutterError);
                int i4 = IsEnabledMessageCompanion + 59;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitWakelockPlusApiCompanion;
            }
        });
        int i2 = Messages_gKt + 115;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 79 / 0;
        }
    }

    private static final Unit WakelockPlusApiCompanioncodec2(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsActivity, "");
        ((DigitalAccountTermsAndConditionsViewModel) IsEnabledMessageCompanion(DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), 1404634248, new Object[]{digitalAccountTermsAndConditionsActivity}, -1404634245, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_suffix).substring(0, 10).codePointAt(3) + 672733442))._BOUNDARY();
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 115;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 37 / 0;
        }
        return unit;
    }

    private final void IsEnabledMessage(Activate p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        if (Intrinsics.areEqual(p0, Activate.UsingOTP.INSTANCE)) {
            int iColorUtilsCompanion = DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion();
            ((OtpHelper) IsEnabledMessageCompanion(LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), -1601782078, new Object[]{this}, 1601782084, iColorUtilsCompanion)).ColorUtils(new Function0() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity$$ExternalSyntheticLambda0
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 71;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        DigitalAccountTermsAndConditionsActivity.ColorUtils(this.FlutterError);
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    Unit unitColorUtils = DigitalAccountTermsAndConditionsActivity.ColorUtils(this.FlutterError);
                    int i6 = IsEnabledMessageCompanion + 55;
                    IsEnabledMessage = i6 % 128;
                    if (i6 % 2 == 0) {
                        int i7 = 29 / 0;
                    }
                    return unitColorUtils;
                }
            });
            int i4 = Messages_gKt + 99;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 / 0;
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(p0, Activate.UsingAntiFraud.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        int i6 = Messages_gKt + 79;
        WakelockPlusApi = i6 % 128;
        int i7 = i6 % 2;
        int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_suffix).substring(0, 10).codePointAt(3) + 672733442;
        ((DigitalAccountTermsAndConditionsViewModel) IsEnabledMessageCompanion(DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), 1404634248, new Object[]{this}, -1404634245, iCodePointAt))._CREATION();
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda1(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsActivity, "");
        ((DigitalAccountTermsAndConditionsViewModel) IsEnabledMessageCompanion(DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), 1404634248, new Object[]{digitalAccountTermsAndConditionsActivity}, -1404634245, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_suffix).substring(0, 10).codePointAt(3) + 672733442))._BOUNDARY();
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 31;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x001a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5, br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermActionVO.ReOpenLastShownTerm.INSTANCE) != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0023, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5, br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermActionVO.ReOpenLastShownTerm.INSTANCE) != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0025, code lost:
    
        r5 = r4.IsEnabledMessageCompanion;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0027, code lost:
    
        if (r5 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0029, code lost:
    
        r0 = getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "");
        r5.ColorUtils(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0033, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0036, code lost:
    
        if ((r5 instanceof br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermActionVO.ShowTerm) == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0038, code lost:
    
        r1 = br.com.xpinc.financecomponenents.bottomsheet.termbottomsheet.TermBottomSheetDialogFragment.INSTANCE;
        r1 = (br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermActionVO.ShowTerm) r5;
        r5 = br.com.xpinc.financecomponenents.bottomsheet.termbottomsheet.TermBottomSheetDialogFragment.Companion.IsEnabledMessage(r1.getContent(), r1.getId()).ColorUtils(new br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity$$ExternalSyntheticLambda6(r4, r5));
        r1 = getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "");
        r5.ColorUtils(r1);
        r4.IsEnabledMessageCompanion = r5;
        r5 = br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity.Messages_gKt + 9;
        br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity.WakelockPlusApi = r5 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0067, code lost:
    
        if ((r5 % 2) != 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0069, code lost:
    
        r0 = 2 % 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0071, code lost:
    
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion(final br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermActionVO r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity.Messages_gKt
            int r1 = r1 + 93
            int r2 = r1 % 128
            br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity.WakelockPlusApi = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1d
            br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermActionVO$ReOpenLastShownTerm r1 = br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermActionVO.ReOpenLastShownTerm.INSTANCE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            r3 = 50
            int r3 = r3 / 0
            if (r1 == 0) goto L34
            goto L25
        L1d:
            br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermActionVO$ReOpenLastShownTerm r1 = br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermActionVO.ReOpenLastShownTerm.INSTANCE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r1 == 0) goto L34
        L25:
            br.com.xpinc.financecomponenents.bottomsheet.termbottomsheet.TermBottomSheetDialogFragment r5 = r4.IsEnabledMessageCompanion
            if (r5 == 0) goto L6b
            androidx.fragment.app.FragmentManager r0 = r4.getSupportFragmentManager()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r5.ColorUtils(r0)
            return
        L34:
            boolean r1 = r5 instanceof br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermActionVO.ShowTerm
            if (r1 == 0) goto L6c
            br.com.xpinc.financecomponenents.bottomsheet.termbottomsheet.TermBottomSheetDialogFragment$Companion r1 = br.com.xpinc.financecomponenents.bottomsheet.termbottomsheet.TermBottomSheetDialogFragment.INSTANCE
            r1 = r5
            br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermActionVO$ShowTerm r1 = (br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermActionVO.ShowTerm) r1
            java.lang.String r3 = r1.getContent()
            java.lang.String r1 = r1.getId()
            br.com.xpinc.financecomponenents.bottomsheet.termbottomsheet.TermBottomSheetDialogFragment r1 = br.com.xpinc.financecomponenents.bottomsheet.termbottomsheet.TermBottomSheetDialogFragment.Companion.IsEnabledMessage(r3, r1)
            br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity$$ExternalSyntheticLambda6 r3 = new br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity$$ExternalSyntheticLambda6
            r3.<init>()
            br.com.xpinc.financecomponenents.bottomsheet.termbottomsheet.TermBottomSheetDialogFragment r5 = r1.ColorUtils(r3)
            androidx.fragment.app.FragmentManager r1 = r4.getSupportFragmentManager()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r5.ColorUtils(r1)
            r4.IsEnabledMessageCompanion = r5
            int r5 = br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity.Messages_gKt
            int r5 = r5 + 9
            int r1 = r5 % 128
            br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity.WakelockPlusApi = r1
            int r5 = r5 % r0
            if (r5 != 0) goto L6b
            int r0 = r0 % 5
        L6b:
            return
        L6c:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity.IsEnabledMessageCompanion(br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermActionVO):void");
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity = (DigitalAccountTermsAndConditionsActivity) objArr[0];
        TermActionVO termActionVO = (TermActionVO) objArr[1];
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        Messages_gKt = i2 % 128;
        ActivityDigitalAccountTermsAndConditionsBinding activityDigitalAccountTermsAndConditionsBinding = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsActivity, "");
            Intrinsics.checkNotNullParameter(termActionVO, "");
            int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_suffix).substring(0, 10).codePointAt(3) + 672733442;
            ((TermActionVO.ShowTerm) termActionVO).getId();
            ActivityDigitalAccountTermsAndConditionsBinding activityDigitalAccountTermsAndConditionsBinding2 = digitalAccountTermsAndConditionsActivity.ColorUtilsCompanion;
            activityDigitalAccountTermsAndConditionsBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsActivity, "");
        Intrinsics.checkNotNullParameter(termActionVO, "");
        int iCodePointAt2 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_suffix).substring(0, 10).codePointAt(3) + 672733442;
        DigitalAccountTermsAndConditionsViewModel digitalAccountTermsAndConditionsViewModel = (DigitalAccountTermsAndConditionsViewModel) IsEnabledMessageCompanion(DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), 1404634248, new Object[]{digitalAccountTermsAndConditionsActivity}, -1404634245, iCodePointAt2);
        String id = ((TermActionVO.ShowTerm) termActionVO).getId();
        ActivityDigitalAccountTermsAndConditionsBinding activityDigitalAccountTermsAndConditionsBinding3 = digitalAccountTermsAndConditionsActivity.ColorUtilsCompanion;
        if (activityDigitalAccountTermsAndConditionsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = WakelockPlusApi + 71;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
        } else {
            activityDigitalAccountTermsAndConditionsBinding = activityDigitalAccountTermsAndConditionsBinding3;
        }
        digitalAccountTermsAndConditionsViewModel.FlutterError(id, zBooleanValue, activityDigitalAccountTermsAndConditionsBinding.FlutterError.isChecked());
        return Unit.INSTANCE;
    }

    private final void ColorUtils(DigitalAccountActivationResultVO p0) {
        int i = 2 % 2;
        Intent intentIsEnabledMessageCompanion = getNavigator().IsEnabledMessageCompanion(this, new ToDigitalAccountActivationFeedback(p0.getFeedbackVO()));
        ColorUtils(p0.isSuccess());
        startActivity(intentIsEnabledMessageCompanion);
        finish();
        int i2 = WakelockPlusApi + 89;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtils(boolean p0) {
        int i = 2 % 2;
        if (!p0) {
            setResult(0);
            return;
        }
        int i2 = WakelockPlusApi + 97;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        setResult(-1);
        int i4 = WakelockPlusApi + 115;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 75 / 0;
        }
    }

    private final void IsEnabledMessageCompanion(FinanceButtonState p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ActivityDigitalAccountTermsAndConditionsBinding activityDigitalAccountTermsAndConditionsBinding = this.ColorUtilsCompanion;
        String string = null;
        if (activityDigitalAccountTermsAndConditionsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityDigitalAccountTermsAndConditionsBinding = null;
        }
        SomaLoadingButton somaLoadingButton = activityDigitalAccountTermsAndConditionsBinding.IsEnabledMessage;
        somaLoadingButton.setLoading(p0.ColorUtilsCompanion());
        somaLoadingButton.setEnabled(p0.IsEnabledMessageCompanion());
        if (p0.ColorUtilsCompanion()) {
            int i4 = Messages_gKt + 119;
            int i5 = i4 % 128;
            WakelockPlusApi = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 1;
            Messages_gKt = i7 % 128;
            int i8 = i7 % 2;
        } else {
            string = getString(p0.FlutterError());
        }
        somaLoadingButton.setText(string);
    }

    private final void IsEnabledMessageCompanion(DigitalAccountTermsAndConditionsViewModelState p0) {
        int i = 2 % 2;
        ActivityDigitalAccountTermsAndConditionsBinding activityDigitalAccountTermsAndConditionsBinding = null;
        if (!(p0 instanceof DigitalAccountTermsAndConditionsViewModelState.OnError)) {
            if (Intrinsics.areEqual(p0, DigitalAccountTermsAndConditionsViewModelState.OnLoading.INSTANCE)) {
                int i2 = Messages_gKt + 71;
                WakelockPlusApi = i2 % 128;
                int i3 = i2 % 2;
                ActivityDigitalAccountTermsAndConditionsBinding activityDigitalAccountTermsAndConditionsBinding2 = this.ColorUtilsCompanion;
                if (activityDigitalAccountTermsAndConditionsBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    activityDigitalAccountTermsAndConditionsBinding = activityDigitalAccountTermsAndConditionsBinding2;
                }
                activityDigitalAccountTermsAndConditionsBinding.ToggleMessage.setDisplayedChild(1);
                return;
            }
            if (!(p0 instanceof DigitalAccountTermsAndConditionsViewModelState.OnUI)) {
                throw new NoWhenBranchMatchedException();
            }
            DigitalAccountTermsAndConditionsViewModelState.OnUI onUI = (DigitalAccountTermsAndConditionsViewModelState.OnUI) p0;
            ColorUtils().ColorUtilsCompanion(onUI.getTerms());
            ActivityDigitalAccountTermsAndConditionsBinding activityDigitalAccountTermsAndConditionsBinding3 = this.ColorUtilsCompanion;
            if (activityDigitalAccountTermsAndConditionsBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i4 = Messages_gKt + 109;
                WakelockPlusApi = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 3 / 3;
                }
            } else {
                activityDigitalAccountTermsAndConditionsBinding = activityDigitalAccountTermsAndConditionsBinding3;
            }
            activityDigitalAccountTermsAndConditionsBinding.IsEnabledMessage.setEnabled(onUI.isButtonEnabled());
            activityDigitalAccountTermsAndConditionsBinding.IsEnabledMessage.setText(getString(onUI.getButtonMessage()));
            activityDigitalAccountTermsAndConditionsBinding.FlutterError.setText(getString(onUI.getCheckBoxMessage()));
            activityDigitalAccountTermsAndConditionsBinding.ToggleMessage.setDisplayedChild(0);
            return;
        }
        int i6 = Messages_gKt + 39;
        WakelockPlusApi = i6 % 128;
        if (i6 % 2 == 0) {
            activityDigitalAccountTermsAndConditionsBinding.hashCode();
            throw null;
        }
        ActivityDigitalAccountTermsAndConditionsBinding activityDigitalAccountTermsAndConditionsBinding4 = this.ColorUtilsCompanion;
        if (activityDigitalAccountTermsAndConditionsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityDigitalAccountTermsAndConditionsBinding4 = null;
        }
        DigitalAccountTermsAndConditionsViewModelState.OnError onError = (DigitalAccountTermsAndConditionsViewModelState.OnError) p0;
        activityDigitalAccountTermsAndConditionsBinding4.IsEnabledMessageCompanion.setTitle(getString(onError.getTitle()));
        ActivityDigitalAccountTermsAndConditionsBinding activityDigitalAccountTermsAndConditionsBinding5 = this.ColorUtilsCompanion;
        if (activityDigitalAccountTermsAndConditionsBinding5 == null) {
            int i7 = Messages_gKt + 97;
            WakelockPlusApi = i7 % 128;
            if (i7 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityDigitalAccountTermsAndConditionsBinding.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i8 = WakelockPlusApi + 55;
            Messages_gKt = i8 % 128;
            int i9 = i8 % 2;
            activityDigitalAccountTermsAndConditionsBinding5 = null;
        }
        activityDigitalAccountTermsAndConditionsBinding5.IsEnabledMessageCompanion.setSubtitle(getString(onError.getSubTitle()));
        ActivityDigitalAccountTermsAndConditionsBinding activityDigitalAccountTermsAndConditionsBinding6 = this.ColorUtilsCompanion;
        if (activityDigitalAccountTermsAndConditionsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityDigitalAccountTermsAndConditionsBinding = activityDigitalAccountTermsAndConditionsBinding6;
        }
        activityDigitalAccountTermsAndConditionsBinding.ToggleMessage.setDisplayedChild(2);
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 5;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        ActivityDigitalAccountTermsAndConditionsBinding activityDigitalAccountTermsAndConditionsBinding = this.ColorUtilsCompanion;
        if (activityDigitalAccountTermsAndConditionsBinding == null) {
            int i5 = i2 + 65;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            activityDigitalAccountTermsAndConditionsBinding = null;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 != 0) {
                throw null;
            }
        }
        SomaToolbar somaToolbar = activityDigitalAccountTermsAndConditionsBinding.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        ToolbarExtKt.ColorUtilsCompanion(somaToolbar, this, getString(br.com.xpinc.finance.activation.R.string.ToggleMessageCompanion), true, Integer.valueOf(br.com.xpinc.finance.activation.R.drawable.ColorUtils), new Function0() { // from class: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessage + 41;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity = this.ColorUtils;
                if (i9 == 0) {
                    return DigitalAccountTermsAndConditionsActivity.FlutterError(digitalAccountTermsAndConditionsActivity);
                }
                DigitalAccountTermsAndConditionsActivity.FlutterError(digitalAccountTermsAndConditionsActivity);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static final Unit _BOUNDARY(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsActivity, "");
        super.onBackPressed();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 103;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void Messages_gKt() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity.WakelockPlusApi
            int r1 = r1 + 21
            int r2 = r1 % 128
            br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity.Messages_gKt = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L18
            br.com.xpinc.finance.activation.databinding.ActivityDigitalAccountTermsAndConditionsBinding r1 = r5.ColorUtilsCompanion
            r3 = 74
            int r3 = r3 / 0
            if (r1 != 0) goto L22
            goto L1c
        L18:
            br.com.xpinc.finance.activation.databinding.ActivityDigitalAccountTermsAndConditionsBinding r1 = r5.ColorUtilsCompanion
            if (r1 != 0) goto L22
        L1c:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = r2
        L22:
            androidx.recyclerview.widget.RecyclerView r1 = r1.ColorUtilsCompanion
            br.com.xpinc.finance.activation.termsandcondition.presentation.recycler.adapter.DigitalAccountTermsAndConditionsAdapter r3 = r5.ColorUtils()
            androidx.recyclerview.widget.RecyclerView$Adapter r3 = (androidx.recyclerview.widget.RecyclerView.Adapter) r3
            r1.setAdapter(r3)
            br.com.xpinc.finance.activation.termsandcondition.presentation.recycler.decoration.MarginItemDecoration r3 = new br.com.xpinc.finance.activation.termsandcondition.presentation.recycler.decoration.MarginItemDecoration
            r4 = r5
            android.content.Context r4 = (android.content.Context) r4
            r3.<init>(r4)
            androidx.recyclerview.widget.RecyclerView$ItemDecoration r3 = (androidx.recyclerview.widget.RecyclerView.ItemDecoration) r3
            r1.addItemDecoration(r3)
            int r1 = br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity.Messages_gKt
            int r1 = r1 + 57
            int r3 = r1 % 128
            br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity.WakelockPlusApi = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L46
            return
        L46:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.activation.termsandcondition.presentation.DigitalAccountTermsAndConditionsActivity.Messages_gKt():void");
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
            int i2 = 873 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
            int pressedStateDuration = 35 - (ViewConfiguration.getPressedStateDuration() >> 16);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[18]), (byte) (-bArr[34]), (byte) (-bArr[23]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, i2, pressedStateDuration, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(TextUtils.indexOf((CharSequence) "", '0') + 13538, new char[]{23302, 28648, 12993, 50614, 34956, 21355, 26181, 10606, 64512, 33021, 19331, 7839, 8594, 62585, 48989, 16941, 5402, 55765, 60633, 47035, 31376, 3449}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 2276, new char[]{23298, 21004, 18696, 16386, 32520, 30241, 27945, 25604, 4922, 2617, 333, 14430, 14170, 11857, 9568}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c2 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
            int minimumFlingVelocity = 872 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
            int maximumFlingVelocity = 35 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
            byte b = $$a[15];
            Object[] objArr5 = new Object[1];
            a(b, r16[22], b, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c2, minimumFlingVelocity, maximumFlingVelocity, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                int iNormalizeMetaState = 872 - KeyEvent.normalizeMetaState(0);
                int iKeyCodeFromString = 35 - KeyEvent.keyCodeFromString("");
                Object[] objArr6 = new Object[1];
                a(r2[8], r2[15], (byte) (-$$a[18]), objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, iNormalizeMetaState, iKeyCodeFromString, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i3 = ((int[]) objArr7[2])[0];
            int i4 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iNextInt = new Random().nextInt(1331801514);
            int i5 = ~iNextInt;
            int i6 = (((1003284300 + (((~(866336689 | i5)) | 289253843) * (-328))) + ((iNextInt | 289253843) * 164)) + ((((~(iNextInt | (-866336690))) | 287386001) | (~(i5 | 868204531))) * 164)) - 314462100;
            int i7 = (i6 << 13) ^ i6;
            int i8 = i7 ^ (i7 >>> 17);
            ((int[]) objArr[0])[0] = i8 ^ (i8 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_enter_shortcut_label).substring(0, 5).length() + 12596, new char[]{23309, 27199, 14691, 51373, 40877, 44310, 31824, 902, 53960, 57416, 46862, 18029, 5560, 9462, 59932, 47453}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 43256, new char[]{23310, 61976, 2356, 41048, 65407, 5769, 44465, 50339, 5111, 43765, 49178, 7974, 46688, 52567, 25721, 45975}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {998451865};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) Gravity.getAbsoluteGravity(0, 0), 1188 - Drawable.resolveOpacity(0, 0), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -314462100, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cRed = (char) Color.red(0);
                    int iLastIndexOf = 871 - TextUtils.lastIndexOf("", '0', 0);
                    int trimmedLength = TextUtils.getTrimmedLength("") + 35;
                    Object[] objArr12 = new Object[1];
                    a(r12[8], r12[15], (byte) (-$$a[18]), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cRed, iLastIndexOf, trimmedLength, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.getCapsMode("", 0, 0), View.combineMeasuredStates(0, 0) + 1090, 52 - (Process.myTid() >> 22)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                    int iIndexOf = TextUtils.indexOf("", "", 0) + 872;
                    int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 35;
                    Object[] objArr14 = new Object[1];
                    a(r10[8], r10[15], (byte) (-$$a[18]), objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(modifierMetaStateMask, iIndexOf, scrollBarSize, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(TextUtils.getOffsetAfter("", 0) + 13537, new char[]{23302, 28648, 12993, 50614, 34956, 21355, 26181, 10606, 64512, 33021, 19331, 7839, 8594, 62585, 48989, 16941, 5402, 55765, 60633, 47035, 31376, 3449}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 2276, new char[]{23298, 21004, 18696, 16386, 32520, 30241, 27945, 25604, 4922, 2617, 333, 14430, 14170, 11857, 9568}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char pressedStateDuration2 = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                        int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 872;
                        int threadPriority2 = ((Process.getThreadPriority(0) + 20) >> 6) + 35;
                        byte b2 = $$a[15];
                        Object[] objArr17 = new Object[1];
                        a(b2, r13[22], b2, objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration2, iResolveOpacity, threadPriority2, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                        int iResolveSize = 872 - View.resolveSize(0, 0);
                        int iIndexOf2 = 34 - TextUtils.indexOf((CharSequence) "", '0', 0);
                        byte[] bArr2 = $$a;
                        Object[] objArr18 = new Object[1];
                        a((byte) (-bArr2[18]), (byte) (-bArr2[34]), (byte) (-bArr2[23]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cCombineMeasuredStates, iResolveSize, iIndexOf2, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
                    c = 3;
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
        if (((int[]) objArr[2])[0] != ((int[]) objArr[c])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i9 = Messages_gKt + 59;
                WakelockPlusApi = i9 % 128;
                int i10 = i9 % 2;
                for (String str : strArr2) {
                    arrayList.add(str);
                }
                throw null;
            }
            throw null;
        }
        int i11 = Messages_gKt + 59;
        WakelockPlusApi = i11 % 128;
        int i12 = i11 % 2;
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i13 = ((int[]) objArr[0])[0];
        int i14 = ((int[]) objArr[2])[0];
        int i15 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int length = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.indeterminate).substring(0, 3).length() - 499341588;
        int i16 = ~length;
        int i17 = 673190192 + (((~(701203082 | i16)) | 303326320) * (-1188));
        int i18 = (~(length | (-701203083))) | 303326320;
        int i19 = ~(454387450 | i16);
        int i20 = i13 + i17 + ((i18 | i19) * 594) + (((~((-701203083) | i16)) | 550141952 | i19) * 594);
        int i21 = (i20 << 13) ^ i20;
        int i22 = i21 ^ (i21 >>> 17);
        ((int[]) objArr19[0])[0] = i22 ^ (i22 << 5);
    }

    static void IsEnabledMessage() {
        ToggleMessageCompanion = 8848383873222200671L;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = Messages_gKt + 99;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = Messages_gKt + 113;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = WakelockPlusApi + 35;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setNavigator(Navigator navigator) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(navigator, "");
        this.navigator = navigator;
        int i4 = WakelockPlusApi + 31;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity, Unit unit) {
        return (Unit) IsEnabledMessageCompanion(LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), 1681309984, new Object[]{digitalAccountTermsAndConditionsActivity, unit}, -1681309979, LineItem.Builder.ColorUtils());
    }

    private static final Unit ArtificialStackFrames(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity) {
        return (Unit) IsEnabledMessageCompanion(LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), -1508815583, new Object[]{digitalAccountTermsAndConditionsActivity}, 1508815587, LineItem.Builder.ColorUtils());
    }

    private static final void ColorUtils(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity, boolean z) {
        IsEnabledMessageCompanion(LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), -673551062, new Object[]{digitalAccountTermsAndConditionsActivity, Boolean.valueOf(z)}, 673551062, LineItem.Builder.ColorUtils());
    }

    private final void WakelockPlusApi() {
        IsEnabledMessageCompanion(DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1264326919, -79605951, new Object[]{this}, 79605959, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 2002012381);
    }

    private static final Unit FlutterError(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity, TermActionVO termActionVO, boolean z) {
        return (Unit) IsEnabledMessageCompanion(LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), -1920578533, new Object[]{digitalAccountTermsAndConditionsActivity, termActionVO, Boolean.valueOf(z)}, 1920578534, LineItem.Builder.ColorUtils());
    }

    private final OtpHelper ColorUtilsCompanion() {
        return (OtpHelper) IsEnabledMessageCompanion(LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), -1601782078, new Object[]{this}, 1601782084, DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion());
    }

    private final DigitalAccountTermsAndConditionsViewModel FlutterError() {
        return (DigitalAccountTermsAndConditionsViewModel) IsEnabledMessageCompanion(DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), LineItem.Builder.ColorUtils(), DaggerAppComponent.AcquisitionFlowActivitySubcomponentImpl.QuantitySelectorFragmentSubcomponentFactoryIA.ColorUtilsCompanion(), 1404634248, new Object[]{this}, -1404634245, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_suffix).substring(0, 10).codePointAt(3) + 672733442);
    }

    public static final /* synthetic */ void FlutterError(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity, DigitalAccountTermsAndConditionsViewModelState digitalAccountTermsAndConditionsViewModelState) {
        int iColorUtils = LineItem.Builder.ColorUtils();
        IsEnabledMessageCompanion(LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), 904178186, new Object[]{digitalAccountTermsAndConditionsActivity, digitalAccountTermsAndConditionsViewModelState}, -904178184, iColorUtils);
    }

    public static final /* synthetic */ void ColorUtils(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity, TermActionVO termActionVO) {
        int iColorUtils = LineItem.Builder.ColorUtils();
        IsEnabledMessageCompanion(LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), -1404510285, new Object[]{digitalAccountTermsAndConditionsActivity, termActionVO}, 1404510292, iColorUtils);
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), -673551062, new Object[]{digitalAccountTermsAndConditionsActivity, Boolean.valueOf(z)}, 673551062, LineItem.Builder.ColorUtils());
        int i4 = WakelockPlusApi + 123;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(digitalAccountTermsAndConditionsActivity);
        int i4 = WakelockPlusApi + 85;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 61 / 0;
        }
        return unitWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = LineItem.Builder.ColorUtils();
        Unit unit = (Unit) IsEnabledMessageCompanion(LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), -1508815583, new Object[]{digitalAccountTermsAndConditionsActivity}, 1508815587, iColorUtils);
        int i4 = Messages_gKt + 21;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit ColorUtils(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(digitalAccountTermsAndConditionsActivity);
        int i4 = WakelockPlusApi + 117;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unitWakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return _BOUNDARY(digitalAccountTermsAndConditionsActivity);
        }
        _BOUNDARY(digitalAccountTermsAndConditionsActivity);
        throw null;
    }

    public static /* synthetic */ DigitalAccountTermsAndConditionsAdapter IsEnabledMessage(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountTermsAndConditionsAdapter digitalAccountTermsAndConditionsAdapterMessages_gKt = Messages_gKt(digitalAccountTermsAndConditionsActivity);
        int i4 = Messages_gKt + 53;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountTermsAndConditionsAdapterMessages_gKt;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCompanionExternalSyntheticLambda0(digitalAccountTermsAndConditionsActivity);
            throw null;
        }
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(digitalAccountTermsAndConditionsActivity);
        int i3 = WakelockPlusApi + 75;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return unitWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity, Unit unit) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        Messages_gKt = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = digitalAccountTermsAndConditionsActivity;
            objArr[1] = unit;
            int iColorUtils = LineItem.Builder.ColorUtils();
            throw null;
        }
        objArr[0] = digitalAccountTermsAndConditionsActivity;
        objArr[1] = unit;
        int iColorUtils2 = LineItem.Builder.ColorUtils();
        Unit unit2 = (Unit) IsEnabledMessageCompanion(LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), 1681309984, objArr, -1681309979, iColorUtils2);
        int i3 = WakelockPlusApi + 9;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity, TermActionVO termActionVO, boolean z) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolValueOf = Boolean.valueOf(z);
        Object[] objArr = new Object[3];
        if (i3 != 0) {
            objArr[0] = digitalAccountTermsAndConditionsActivity;
            objArr[1] = termActionVO;
            objArr[2] = boolValueOf;
            int iColorUtils = LineItem.Builder.ColorUtils();
            return (Unit) IsEnabledMessageCompanion(LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), -1920578533, objArr, 1920578534, iColorUtils);
        }
        objArr[0] = digitalAccountTermsAndConditionsActivity;
        objArr[1] = termActionVO;
        objArr[2] = boolValueOf;
        int iColorUtils2 = LineItem.Builder.ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ OtpHelper IsEnabledMessageCompanion(DigitalAccountTermsAndConditionsActivity digitalAccountTermsAndConditionsActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        OtpHelper otpHelperWakelockPlusApiCodec = WakelockPlusApiCodec(digitalAccountTermsAndConditionsActivity);
        int i4 = Messages_gKt + 67;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return otpHelperWakelockPlusApiCodec;
    }
}
