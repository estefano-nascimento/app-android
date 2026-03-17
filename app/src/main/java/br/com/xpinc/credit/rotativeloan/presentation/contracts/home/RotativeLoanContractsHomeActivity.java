package br.com.xpinc.credit.rotativeloan.presentation.contracts.home;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.core.content.ContextCompat;
import br.com.xpinc.credit.rotativeloan.R;
import br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomeBinding;
import br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeViewAction;
import br.com.xpinc.credit.rotativeloan.presentation.contracts.home.pager.RotativeLoanContractsHomePagerAdapter;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.tabs.TabLayout;
import com.google.common.base.Ascii;
import com.qualtrics.digital.SamplingUtil;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.xpinc.soma.inputs.R;
import com.xpinc.soma.toolbar.SomaToolbar;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o.WakelockPlusApiCodec;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\r\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u001b\u0010\u000f\u001a\u00020\u00158CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0014\u0010\u0017R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001aR\u001b\u0010\u001c\u001a\u00020\u001b8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/RotativeLoanContractsHomeActivity;", "Lbr/com/xpinc/mobile/commons/linkhandler/base/BaseMvvmActivityWithLinkHandler;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "WakelockPlusApi", "IsEnabledMessage", "Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/RotativeLoanContractsHomeViewState;", "ColorUtilsCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/RotativeLoanContractsHomeViewState;)V", "ColorUtils", "", "(Ljava/lang/String;)V", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanContractsHomeBinding;", "Lbr/com/xpinc/credit/rotativeloan/databinding/RotativeLoanContractsHomeBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/RotativeLoanContractsHomeViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/RotativeLoanContractsHomeViewModel;", "", "", "Ljava/util/List;", "Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/pager/RotativeLoanContractsHomePagerAdapter;", "FlutterError", "Lkotlin/Lazy;", "()Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/pager/RotativeLoanContractsHomePagerAdapter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanContractsHomeActivity extends BaseMvvmActivityWithLinkHandler {
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage;
    private static short[] Messages_gKt;
    private static int ToggleMessage;
    private static int ToggleMessageCompanion;
    private static int WakelockPlusApi;
    private static byte[] WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private RotativeLoanContractsHomeBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtils;
    private static final byte[] $$c = {90, -72, 38, -96};
    private static final int $$f = 143;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {10, 16, -20, 93, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 161;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCodec = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final List<Integer> ColorUtilsCompanion = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.string.WakelockPlusApiCompanioncodec2), Integer.valueOf(R.string.WakelockPlusApiCompanionExternalSyntheticLambda1)});
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeActivity$$ExternalSyntheticLambda5
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 115;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            RotativeLoanContractsHomePagerAdapter rotativeLoanContractsHomePagerAdapterColorUtils = RotativeLoanContractsHomeActivity.ColorUtils(this.ColorUtilsCompanion);
            int i4 = IsEnabledMessageCompanion + 31;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return rotativeLoanContractsHomePagerAdapterColorUtils;
        }
    });

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$i(short r6, byte r7, int r8) {
        /*
            int r7 = r7 * 4
            int r7 = 3 - r7
            int r8 = r8 * 4
            int r0 = 1 - r8
            int r6 = r6 + 114
            byte[] r1 = br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeActivity.$$c
            byte[] r0 = new byte[r0]
            r2 = 0
            int r8 = 0 - r8
            if (r1 != 0) goto L17
            r6 = r7
            r4 = r8
            r3 = r2
            goto L2c
        L17:
            r3 = r2
            r5 = r7
            r7 = r6
            r6 = r5
        L1b:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r6 = r6 + 1
            if (r3 != r8) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L28:
            int r3 = r3 + 1
            r4 = r1[r6]
        L2c:
            int r4 = -r4
            int r7 = r7 + r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeActivity.$$i(short, byte, int):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i;
        int i8 = (~(i7 | i5)) | (~(i7 | i6)) | (~(i5 | i6));
        int i9 = (~(i | i6)) | i5;
        int i10 = (~(i6 | i | i5)) | (~(i7 | (~i5) | (~i6)));
        int i11 = i + i5 + i4 + (862446602 * i3) + (395103901 * i2);
        int i12 = i11 * i11;
        int i13 = (((-1892237052) * i) - 438566912) + ((-683246085) * i5) + (i8 * 402996989) + ((-805993978) * i9) + (402996989 * i10) + ((-1489240064) * i4) + ((-128450560) * i3) + ((-674496512) * i2) + ((-1108934656) * i12);
        int i14 = (i * 1384179468) + 550727958 + (i5 * 1384180977) + (i8 * 503) + (i9 * (-1006)) + (i10 * 503) + (i4 * 1384179971) + (i3 * 1640285726) + (i2 * 120803543) + (i12 * 2025127936);
        int i15 = i13 + (i14 * i14 * (-275709952));
        if (i15 == 1) {
            return ColorUtils(objArr);
        }
        if (i15 == 2) {
            return FlutterError(objArr);
        }
        if (i15 == 3) {
            return ColorUtilsCompanion(objArr);
        }
        if (i15 == 4) {
            return IsEnabledMessage(objArr);
        }
        final RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity = (RotativeLoanContractsHomeActivity) objArr[0];
        int i16 = 2 % 2;
        RotativeLoanContractsHomeViewModel rotativeLoanContractsHomeViewModelIsEnabledMessageCompanion = rotativeLoanContractsHomeActivity.IsEnabledMessageCompanion();
        RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity2 = rotativeLoanContractsHomeActivity;
        rotativeLoanContractsHomeViewModelIsEnabledMessageCompanion.IsEnabledMessage().observe(rotativeLoanContractsHomeActivity2, new RotativeLoanContractsHomeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeActivity$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i17 = 2 % 2;
                int i18 = FlutterError + 25;
                ColorUtils = i18 % 128;
                int i19 = i18 % 2;
                Unit unitIsEnabledMessageCompanion = RotativeLoanContractsHomeActivity.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (RotativeLoanContractsHomeViewState) obj);
                int i20 = FlutterError + 61;
                ColorUtils = i20 % 128;
                int i21 = i20 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }));
        rotativeLoanContractsHomeViewModelIsEnabledMessageCompanion.ColorUtilsCompanion().observe(rotativeLoanContractsHomeActivity2, new RotativeLoanContractsHomeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeActivity$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i17 = 2 % 2;
                int i18 = IsEnabledMessage + 99;
                FlutterError = i18 % 128;
                int i19 = i18 % 2;
                RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity3 = this.ColorUtils;
                RotativeLoanContractsHomeViewAction rotativeLoanContractsHomeViewAction = (RotativeLoanContractsHomeViewAction) obj;
                if (i19 == 0) {
                    return RotativeLoanContractsHomeActivity.FlutterError(rotativeLoanContractsHomeActivity3, rotativeLoanContractsHomeViewAction);
                }
                RotativeLoanContractsHomeActivity.FlutterError(rotativeLoanContractsHomeActivity3, rotativeLoanContractsHomeViewAction);
                throw null;
            }
        }));
        int i17 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        WakelockPlusApiCodec = i17 % 128;
        int i18 = i17 % 2;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 3
            int r7 = r7 + 67
            int r0 = r6 + 10
            byte[] r1 = br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeActivity.$$a
            int r8 = r8 * 3
            int r8 = r8 + 4
            byte[] r0 = new byte[r0]
            int r6 = r6 + 9
            r2 = 0
            if (r1 != 0) goto L17
            r3 = r8
            r4 = r2
            r8 = r6
            goto L2e
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L25:
            int r3 = r3 + 1
            r4 = r1[r8]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2e:
            int r7 = -r7
            int r7 = r7 + r8
            int r8 = r3 + 1
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeActivity.a(short, short, int, java.lang.Object[]):void");
    }

    public RotativeLoanContractsHomeActivity() {
        final RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity = this;
        this.ColorUtils = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(RotativeLoanContractsHomeViewModel.class), rotativeLoanContractsHomeActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 69;
                ColorUtils = i2 % 128;
                Object obj = null;
                if (i2 % 2 == 0) {
                    rotativeLoanContractsHomeActivity.getVmFactory();
                    obj.hashCode();
                    throw null;
                }
                DaggerViewModelFactory vmFactory = rotativeLoanContractsHomeActivity.getVmFactory();
                int i3 = IsEnabledMessage + 25;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    return vmFactory;
                }
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 69;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                int i4 = ColorUtils + 91;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryColorUtilsCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    static {
        WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
        ColorUtilsCompanion();
        IsEnabledMessage = new KProperty[]{Reflection.property1(new PropertyReference1Impl(RotativeLoanContractsHomeActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/RotativeLoanContractsHomeViewModel;", 0))};
        int i = WakelockPlusApiCompanioncodec2 + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }

    private final RotativeLoanContractsHomeViewModel IsEnabledMessageCompanion() {
        ViewModelDelegate viewModelDelegate;
        RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            viewModelDelegate = this.ColorUtils;
            rotativeLoanContractsHomeActivity = this;
            kProperty = IsEnabledMessage[1];
        } else {
            viewModelDelegate = this.ColorUtils;
            rotativeLoanContractsHomeActivity = this;
            kProperty = IsEnabledMessage[0];
        }
        RotativeLoanContractsHomeViewModel rotativeLoanContractsHomeViewModel = (RotativeLoanContractsHomeViewModel) viewModelDelegate.FlutterError(rotativeLoanContractsHomeActivity, kProperty);
        int i3 = WakelockPlusApiCodec + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            return rotativeLoanContractsHomeViewModel;
        }
        throw null;
    }

    private final RotativeLoanContractsHomePagerAdapter FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanContractsHomePagerAdapter rotativeLoanContractsHomePagerAdapter = (RotativeLoanContractsHomePagerAdapter) this.FlutterError.getValue();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 75 / 0;
        }
        return rotativeLoanContractsHomePagerAdapter;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity = (RotativeLoanContractsHomeActivity) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanContractsHomeActivity, "");
        RotativeLoanContractsHomePagerAdapter rotativeLoanContractsHomePagerAdapter = new RotativeLoanContractsHomePagerAdapter(rotativeLoanContractsHomeActivity, new Function0() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeActivity$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unitFlutterError;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 107;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    unitFlutterError = RotativeLoanContractsHomeActivity.FlutterError(this.FlutterError);
                    int i4 = 67 / 0;
                } else {
                    unitFlutterError = RotativeLoanContractsHomeActivity.FlutterError(this.FlutterError);
                }
                int i5 = ColorUtilsCompanion + 21;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitFlutterError;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }, new Function2() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeActivity$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit unitFlutterError;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 103;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    unitFlutterError = RotativeLoanContractsHomeActivity.FlutterError(this.FlutterError, (String) obj, ((Integer) obj2).intValue());
                    int i4 = 61 / 0;
                } else {
                    unitFlutterError = RotativeLoanContractsHomeActivity.FlutterError(this.FlutterError, (String) obj, ((Integer) obj2).intValue());
                }
                int i5 = ColorUtils + 43;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        });
        int i2 = WakelockPlusApiCodec + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return rotativeLoanContractsHomePagerAdapter;
        }
        throw null;
    }

    private static final Unit ColorUtilsCompanion(RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanContractsHomeActivity, "");
        rotativeLoanContractsHomeActivity.IsEnabledMessageCompanion().ColorUtils();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessage(RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity, String str, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanContractsHomeActivity, "");
        Intrinsics.checkNotNullParameter(str, "");
        RotativeLoanContractsHomeViewModel rotativeLoanContractsHomeViewModelIsEnabledMessageCompanion = rotativeLoanContractsHomeActivity.IsEnabledMessageCompanion();
        String string = rotativeLoanContractsHomeActivity.getString(rotativeLoanContractsHomeActivity.ColorUtilsCompanion.get(i).intValue());
        Intrinsics.checkNotNullExpressionValue(string, "");
        rotativeLoanContractsHomeViewModelIsEnabledMessageCompanion.IsEnabledMessageCompanion(str, string);
        Unit unit = Unit.INSTANCE;
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        RotativeLoanContractsHomeBinding rotativeLoanContractsHomeBindingColorUtilsCompanion = RotativeLoanContractsHomeBinding.ColorUtilsCompanion(getLayoutInflater());
        this.IsEnabledMessageCompanion = rotativeLoanContractsHomeBindingColorUtilsCompanion;
        if (rotativeLoanContractsHomeBindingColorUtilsCompanion == null) {
            int i4 = WakelockPlusApiCodec + 117;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            Object obj = null;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            rotativeLoanContractsHomeBindingColorUtilsCompanion = null;
        }
        setContentView(rotativeLoanContractsHomeBindingColorUtilsCompanion.FlutterError());
        WakelockPlusApi();
        int iIsEnabledMessageCompanion = R.id.IsEnabledMessageCompanion();
        ColorUtils(1588549183, R.id.IsEnabledMessageCompanion(), R.id.IsEnabledMessageCompanion(), R.id.IsEnabledMessageCompanion(), -1588549183, new Object[]{this}, iIsEnabledMessageCompanion);
        ColorUtils();
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        RotativeLoanContractsHomeViewModel rotativeLoanContractsHomeViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        String simpleName = rotativeLoanContractsHomeViewModelIsEnabledMessageCompanion.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "");
        rotativeLoanContractsHomeViewModelIsEnabledMessageCompanion.ColorUtils(simpleName);
        rotativeLoanContractsHomeViewModelIsEnabledMessageCompanion.IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCodec + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 5;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        RotativeLoanContractsHomeBinding rotativeLoanContractsHomeBinding = this.IsEnabledMessageCompanion;
        if (rotativeLoanContractsHomeBinding == null) {
            int i5 = i2 + 17;
            WakelockPlusApiCodec = i5 % 128;
            if (i5 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i6 = 88 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            rotativeLoanContractsHomeBinding = null;
        }
        SomaToolbar somaToolbar = rotativeLoanContractsHomeBinding.ColorUtilsCompanion;
        somaToolbar.setTitle(getString(br.com.xpinc.credit.rotativeloan.R.string.ICustomTabsCallbackDefault));
        setSupportActionBar(somaToolbar);
        somaToolbar.setBackEnabled(this, true, ContextCompat.getDrawable(this, br.com.xpinc.credit.rotativeloan.R.drawable.IsEnabledMessage));
        somaToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = 2 % 2;
                int i8 = ColorUtilsCompanion + 43;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                RotativeLoanContractsHomeActivity.ColorUtilsCompanion(this.ColorUtils, view);
                int i10 = ColorUtilsCompanion + 3;
                FlutterError = i10 % 128;
                int i11 = i10 % 2;
            }
        });
    }

    private static final void IsEnabledMessage(RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanContractsHomeActivity, "");
            rotativeLoanContractsHomeActivity.onBackPressed();
            int i3 = 23 / 0;
        } else {
            Intrinsics.checkNotNullParameter(rotativeLoanContractsHomeActivity, "");
            rotativeLoanContractsHomeActivity.onBackPressed();
        }
        int i4 = WakelockPlusApiCodec + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 62 / 0;
        }
    }

    private static final Unit ColorUtils(RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity, RotativeLoanContractsHomeViewState rotativeLoanContractsHomeViewState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanContractsHomeActivity, "");
            Intrinsics.checkNotNull(rotativeLoanContractsHomeViewState);
            rotativeLoanContractsHomeActivity.ColorUtilsCompanion(rotativeLoanContractsHomeViewState);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanContractsHomeActivity, "");
        Intrinsics.checkNotNull(rotativeLoanContractsHomeViewState);
        rotativeLoanContractsHomeActivity.ColorUtilsCompanion(rotativeLoanContractsHomeViewState);
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCodec + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final Unit ColorUtilsCompanion(RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity, RotativeLoanContractsHomeViewAction rotativeLoanContractsHomeViewAction) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanContractsHomeActivity, "");
        if (!(rotativeLoanContractsHomeViewAction instanceof RotativeLoanContractsHomeViewAction.NavigateDeeplink)) {
            throw new NoWhenBranchMatchedException();
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        rotativeLoanContractsHomeActivity.ColorUtilsCompanion(((RotativeLoanContractsHomeViewAction.NavigateDeeplink) rotativeLoanContractsHomeViewAction).FlutterError());
        return Unit.INSTANCE;
    }

    private final void ColorUtilsCompanion(RotativeLoanContractsHomeViewState p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        FlutterError().ColorUtils(p0.FlutterError(), p0.IsEnabledMessage());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity = (RotativeLoanContractsHomeActivity) objArr[0];
        TabLayout.Tab tab = (TabLayout.Tab) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanContractsHomeActivity, "");
            Intrinsics.checkNotNullParameter(tab, "");
            tab.setText(rotativeLoanContractsHomeActivity.getString(rotativeLoanContractsHomeActivity.ColorUtilsCompanion.get(iIntValue).intValue()));
            return null;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanContractsHomeActivity, "");
        Intrinsics.checkNotNullParameter(tab, "");
        tab.setText(rotativeLoanContractsHomeActivity.getString(rotativeLoanContractsHomeActivity.ColorUtilsCompanion.get(iIntValue).intValue()));
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtils() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeActivity.WakelockPlusApiCodec
            r2 = 73
            int r1 = r1 + r2
            int r3 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeActivity.WakelockPlusApiCompanionExternalSyntheticLambda0 = r3
            int r1 = r1 % r0
            r3 = 0
            java.lang.String r4 = ""
            if (r1 == 0) goto L1b
            br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomeBinding r1 = r6.IsEnabledMessageCompanion
            r5 = 74
            int r5 = r5 / 0
            if (r1 != 0) goto L23
            goto L1f
        L1b:
            br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomeBinding r1 = r6.IsEnabledMessageCompanion
            if (r1 != 0) goto L23
        L1f:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r1 = r3
        L23:
            androidx.viewpager2.widget.ViewPager2 r1 = r1.FlutterError
            br.com.xpinc.credit.rotativeloan.presentation.contracts.home.pager.RotativeLoanContractsHomePagerAdapter r5 = r6.FlutterError()
            androidx.recyclerview.widget.RecyclerView$Adapter r5 = (androidx.recyclerview.widget.RecyclerView.Adapter) r5
            r1.setAdapter(r5)
            br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomeBinding r1 = r6.IsEnabledMessageCompanion
            if (r1 != 0) goto L36
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r1 = r3
        L36:
            com.xpinc.soma.tablayout.SomaTabLayout r1 = r1.ColorUtils
            com.google.android.material.tabs.TabLayout r1 = (com.google.android.material.tabs.TabLayout) r1
            br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanContractsHomeBinding r5 = r6.IsEnabledMessageCompanion
            if (r5 != 0) goto L42
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            goto L43
        L42:
            r3 = r5
        L43:
            androidx.viewpager2.widget.ViewPager2 r3 = r3.FlutterError
            br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeActivity$$ExternalSyntheticLambda6 r4 = new br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeActivity$$ExternalSyntheticLambda6
            r4.<init>()
            com.google.android.material.tabs.TabLayoutMediator r5 = new com.google.android.material.tabs.TabLayoutMediator
            r5.<init>(r1, r3, r4)
            r5.attach()
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeActivity.WakelockPlusApiCodec
            int r1 = r1 + 31
            int r3 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeActivity.WakelockPlusApiCompanionExternalSyntheticLambda0 = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L5f
            int r2 = r2 / 0
        L5f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.contracts.home.RotativeLoanContractsHomeActivity.ColorUtils():void");
    }

    private final void ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(p0)), this);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    private static void b(short s, int i, byte b, int i2, int i3, Object[] objArr) throws Throwable {
        boolean z;
        int i4;
        int i5 = 2;
        int i6 = 2 % 2;
        WakelockPlusApiCodec wakelockPlusApiCodec = new WakelockPlusApiCodec();
        StringBuilder sb = new StringBuilder();
        try {
            Object[] objArr2 = {Integer.valueOf(i2), Integer.valueOf(ToggleMessage)};
            Object objColorUtils = ICustomTabsService.ColorUtils(-61397787);
            if (objColorUtils == null) {
                char c = (char) (35025 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                int i7 = 944 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                int fadingEdgeLength = 37 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                byte b2 = (byte) ($$f & 2);
                byte b3 = (byte) (b2 - 2);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c, i7, fadingEdgeLength, 132430113, false, $$i(b2, b3, b3), new Class[]{Integer.TYPE, Integer.TYPE});
            }
            int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
            int i8 = iIntValue == -1 ? 1 : 0;
            if (i8 != 0) {
                int i9 = $11 + 33;
                int i10 = i9 % 128;
                $10 = i10;
                if (i9 % 2 != 0) {
                    throw null;
                }
                byte[] bArr = WakelockPlusApiCompanion;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i11 = i10 + 125;
                    $11 = i11 % 128;
                    int i12 = i11 % 2;
                    int i13 = 0;
                    while (i13 < length) {
                        int i14 = $10 + 39;
                        $11 = i14 % 128;
                        int i15 = i14 % i5;
                        Object[] objArr3 = {Integer.valueOf(bArr[i13])};
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(1960703134);
                        if (objColorUtils2 == null) {
                            char cAxisFromString = (char) (MotionEvent.axisFromString("") + 1);
                            int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 3296;
                            int iLastIndexOf = TextUtils.lastIndexOf("", '0') + 35;
                            byte b4 = (byte) ($$f & 1);
                            byte b5 = (byte) (b4 - 1);
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, tapTimeout, iLastIndexOf, -1888589478, false, $$i(b4, b5, b5), new Class[]{Integer.TYPE});
                        }
                        bArr2[i13] = ((Byte) ((Method) objColorUtils2).invoke(null, objArr3)).byteValue();
                        i13++;
                        i5 = 2;
                    }
                    bArr = bArr2;
                }
                if (bArr != null) {
                    byte[] bArr3 = WakelockPlusApiCompanion;
                    try {
                        Object[] objArr4 = {Integer.valueOf(i3), Integer.valueOf(WakelockPlusApi)};
                        Object objColorUtils3 = ICustomTabsService.ColorUtils(-61397787);
                        if (objColorUtils3 == null) {
                            char maxKeyCode = (char) (35024 - (KeyEvent.getMaxKeyCode() >> 16));
                            int i16 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 943;
                            int doubleTapTimeout = 37 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                            byte b6 = (byte) ($$f & 2);
                            byte b7 = (byte) (b6 - 2);
                            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(maxKeyCode, i16, doubleTapTimeout, 132430113, false, $$i(b6, b7, b7), new Class[]{Integer.TYPE, Integer.TYPE});
                        }
                        iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue()]) ^ (-5252869659652478536L))) + ((int) (((long) ToggleMessage) ^ (-5252869659652478536L))));
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } else {
                    iIntValue = (short) (((short) (((long) Messages_gKt[i3 + ((int) (((long) WakelockPlusApi) ^ (-5252869659652478536L)))]) ^ (-5252869659652478536L))) + ((int) (((long) ToggleMessage) ^ (-5252869659652478536L))));
                }
            }
            if (iIntValue > 0) {
                wakelockPlusApiCodec.IsEnabledMessage = ((i3 + iIntValue) - 2) + ((int) (((long) WakelockPlusApi) ^ (-5252869659652478536L))) + i8;
                Object[] objArr5 = {wakelockPlusApiCodec, Integer.valueOf(i), Integer.valueOf(ToggleMessageCompanion), sb};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(232379972);
                if (objColorUtils4 == null) {
                    byte b8 = (byte) 0;
                    byte b9 = b8;
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), (Process.myPid() >> 22) + 907, 37 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), -160806016, false, $$i(b8, b9, b9), new Class[]{Object.class, Integer.TYPE, Integer.TYPE, Object.class});
                }
                ((StringBuilder) ((Method) objColorUtils4).invoke(null, objArr5)).append(wakelockPlusApiCodec.FlutterError);
                wakelockPlusApiCodec.ColorUtilsCompanion = wakelockPlusApiCodec.FlutterError;
                byte[] bArr4 = WakelockPlusApiCompanion;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    int i17 = 0;
                    while (i17 < length2) {
                        int i18 = $11 + 9;
                        $10 = i18 % 128;
                        if (i18 % 2 != 0) {
                            bArr5[i17] = (byte) (((long) bArr4[i17]) - 5252869659652478536L);
                        } else {
                            bArr5[i17] = (byte) (((long) bArr4[i17]) ^ (-5252869659652478536L));
                            i17++;
                        }
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    int i19 = $10 + 91;
                    $11 = i19 % 128;
                    int i20 = i19 % 2;
                    z = true;
                } else {
                    z = false;
                }
                wakelockPlusApiCodec.ColorUtils = 1;
                while (wakelockPlusApiCodec.ColorUtils < iIntValue) {
                    if (z) {
                        int i21 = $10 + 17;
                        $11 = i21 % 128;
                        if (i21 % 2 == 0) {
                            byte[] bArr6 = WakelockPlusApiCompanion;
                            wakelockPlusApiCodec.IsEnabledMessage = wakelockPlusApiCodec.IsEnabledMessage;
                            i4 = wakelockPlusApiCodec.ColorUtilsCompanion - (((byte) (((byte) (((long) bArr6[r8]) | (-5252869659652478536L))) - s)) ^ b);
                        } else {
                            byte[] bArr7 = WakelockPlusApiCompanion;
                            wakelockPlusApiCodec.IsEnabledMessage = wakelockPlusApiCodec.IsEnabledMessage - 1;
                            i4 = wakelockPlusApiCodec.ColorUtilsCompanion + (((byte) (((byte) (((long) bArr7[r8]) ^ (-5252869659652478536L))) + s)) ^ b);
                        }
                        wakelockPlusApiCodec.FlutterError = (char) i4;
                    } else {
                        short[] sArr = Messages_gKt;
                        wakelockPlusApiCodec.IsEnabledMessage = wakelockPlusApiCodec.IsEnabledMessage - 1;
                        wakelockPlusApiCodec.FlutterError = (char) (wakelockPlusApiCodec.ColorUtilsCompanion + (((short) (((short) (((long) sArr[r8]) ^ (-5252869659652478536L))) + s)) ^ b));
                    }
                    sb.append(wakelockPlusApiCodec.FlutterError);
                    wakelockPlusApiCodec.ColorUtilsCompanion = wakelockPlusApiCodec.FlutterError;
                    wakelockPlusApiCodec.ColorUtils++;
                }
            }
            objArr[0] = sb.toString();
        } catch (Throwable th2) {
            Throwable cause2 = th2.getCause();
            if (cause2 == null) {
                throw th2;
            }
            throw cause2;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) throws Throwable {
        Object[] objArr2;
        char c;
        int i = 0;
        RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity = (RotativeLoanContractsHomeActivity) objArr[0];
        Context context = (Context) objArr[1];
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char capsMode = (char) TextUtils.getCapsMode("", 0, 0);
            int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 872;
            int iRed = 35 - Color.red(0);
            byte[] bArr = $$a;
            Object[] objArr3 = new Object[1];
            a(bArr[23], bArr[18], bArr[15], objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(capsMode, absoluteGravity, iRed, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b((short) ((ViewConfiguration.getTapTimeout() >> 16) - 35), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_alt_shortcut_label).substring(0, 4).length() - 1960306466, (byte) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.generic_error_no_device_credential).substring(0, 1).length() - 95, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1146124367, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b((short) (19 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), ExpandableListView.getPackedPositionChild(0L) - 1960306457, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_input_invalid_year_range).substring(11, 12).length() - 95, (-1146124311) - Process.getGidForName(""), objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cAxisFromString = (char) ((-1) - MotionEvent.axisFromString(""));
            int i5 = 873 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
            int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 35;
            byte b = $$a[15];
            byte b2 = b;
            Object[] objArr6 = new Object[1];
            a(b, b2, (byte) (b2 | 8), objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, i5, jumpTapTimeout, -1719256914, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
                int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 872;
                int packedPositionGroup2 = ExpandableListView.getPackedPositionGroup(0L) + 35;
                byte[] bArr2 = $$a;
                Object[] objArr7 = new Object[1];
                a(bArr2[18], bArr2[11], bArr2[34], objArr7);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup, maxKeyCode, packedPositionGroup2, 1224434860, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr8[2])[0];
            int i7 = ((int[]) objArr8[3])[0];
            String[] strArr = (String[]) objArr8[1];
            int i8 = ~((int) Process.getElapsedCpuTime());
            int i9 = (-1392078172) + (((-593) | i8) * 184) + (((~(i8 | 850978223)) | (-546367099)) * 184) + 846733313;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr2[0])[0] = i11 ^ (i11 << 5);
            int i12 = WakelockPlusApiCodec + 29;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i12 % 128;
            int i13 = i12 % 2;
            c = 2;
        } else {
            Object[] objArr9 = new Object[1];
            b((short) ((-3) - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), (-1960306458) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_minute_selection).substring(0, 5).length(), (byte) (ViewConfiguration.getTapTimeout() >> 16), View.MeasureSpec.makeMeasureSpec(0, 0) - 94, (-1146124295) - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 60), (-1960306454) - (ViewConfiguration.getPressedStateDuration() >> 16), (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.copy).substring(0, 3).codePointAt(1) + PaymentManager.ERROR_BILLING_ADDRESS_NOT_EXIST, Process.getGidForName("") - 1146124278, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, rotativeLoanContractsHomeActivity)).intValue();
            try {
                Object[] objArr11 = {403160725};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), View.resolveSizeAndState(0, 0, 0) + 1188, 33 - (ViewConfiguration.getTapTimeout() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, 846733313, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0'));
                    int i14 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 872;
                    int iRgb = (-16777181) - Color.rgb(0, 0, 0);
                    byte[] bArr3 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr3[18], bArr3[11], bArr3[34], objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, i14, iRgb, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) Color.argb(0, 0, 0, 0), 1090 - TextUtils.getOffsetBefore("", 0), 51 - TextUtils.lastIndexOf("", '0')), Boolean.TYPE});
                }
                objArr2 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char offsetBefore = (char) TextUtils.getOffsetBefore("", 0);
                    int modifierMetaStateMask = 871 - ((byte) KeyEvent.getModifierMetaStateMask());
                    int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0) + 36;
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr4[18], bArr4[11], bArr4[34], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(offsetBefore, modifierMetaStateMask, iLastIndexOf, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr2);
                try {
                    Object[] objArr15 = new Object[1];
                    b((short) ((ViewConfiguration.getTapTimeout() >> 16) - 35), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) - 1960306462, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_error_hw_not_present).substring(4, 6).length() - 2), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 129, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(8) - 1146124437, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b((short) ('B' - AndroidCharacter.getMirror('0')), (-1960306458) - TextUtils.getCapsMode("", 0, 0), (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_range_picker_title).substring(0, 5).codePointAt(3) - 101), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) - 93, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(16) - 1146124418, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char c2 = (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)));
                        int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 873;
                        int iLastIndexOf2 = 34 - TextUtils.lastIndexOf("", '0', 0, 0);
                        byte b3 = $$a[15];
                        byte b4 = b3;
                        Object[] objArr17 = new Object[1];
                        a(b3, b4, (byte) (b4 | 8), objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c2, bitsPerPixel, iLastIndexOf2, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0));
                        int offsetAfter = TextUtils.getOffsetAfter("", 0) + 872;
                        int i15 = 35 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                        byte[] bArr5 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr5[23], bArr5[18], bArr5[15], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, offsetAfter, i15, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i16 = WakelockPlusApiCodec + 13;
                    WakelockPlusApiCompanionExternalSyntheticLambda0 = i16 % 128;
                    c = 2;
                    int i17 = i16 % 2;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        if (((int[]) objArr2[c])[0] == ((int[]) objArr2[3])[0]) {
            Object[] objArr19 = new Object[4];
            objArr19[0] = new int[1];
            objArr19[c] = new int[]{i};
            objArr19[3] = new int[]{i};
            int i18 = ((int[]) objArr2[0])[0];
            int i19 = ((int[]) objArr2[c])[0];
            int i20 = ((int[]) objArr2[3])[0];
            objArr19[1] = (String[]) objArr2[1];
            int i21 = ~new Random().nextInt();
            int i22 = i18 + 1682933045 + (((~((-460887361) | i21)) | (-694703173)) * (-983)) + (((~(i21 | (-694703173))) | 536887300) * 983);
            int i23 = (i22 << 13) ^ i22;
            int i24 = i23 ^ (i23 >>> 17);
            ((int[]) objArr19[0])[0] = i24 ^ (i24 << 5);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr2 = (String[]) objArr2[1];
        if (strArr2 != null) {
            int i25 = WakelockPlusApiCompanionExternalSyntheticLambda0;
            int i26 = i25 + 51;
            WakelockPlusApiCodec = i26 % 128;
            int i27 = i26 % 2;
            int i28 = i25 + 37;
            WakelockPlusApiCodec = i28 % 128;
            int i29 = i28 % 2;
            while (i < strArr2.length) {
                int i30 = WakelockPlusApiCodec + 45;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i30 % 128;
                if (i30 % 2 != 0) {
                    arrayList.add(strArr2[i]);
                    i += 43;
                } else {
                    arrayList.add(strArr2[i]);
                    i++;
                }
            }
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity = (RotativeLoanContractsHomeActivity) objArr[0];
        TabLayout.Tab tab = (TabLayout.Tab) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Integer numValueOf = Integer.valueOf(iIntValue);
        Object[] objArr2 = new Object[3];
        if (i3 != 0) {
            objArr2[0] = rotativeLoanContractsHomeActivity;
            objArr2[1] = tab;
            objArr2[2] = numValueOf;
            int iIsEnabledMessage = SamplingUtil.IsEnabledMessage();
            int iIsEnabledMessage2 = SamplingUtil.IsEnabledMessage();
            ColorUtils(928236104, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), iIsEnabledMessage2, -928236100, objArr2, iIsEnabledMessage);
            obj.hashCode();
            throw null;
        }
        objArr2[0] = rotativeLoanContractsHomeActivity;
        objArr2[1] = tab;
        objArr2[2] = numValueOf;
        int iIsEnabledMessage3 = SamplingUtil.IsEnabledMessage();
        int iIsEnabledMessage4 = SamplingUtil.IsEnabledMessage();
        ColorUtils(928236104, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), iIsEnabledMessage4, -928236100, objArr2, iIsEnabledMessage3);
        int i4 = WakelockPlusApiCodec + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 33 / 0;
        }
        return null;
    }

    static void ColorUtilsCompanion() {
        WakelockPlusApi = 1487720852;
        ToggleMessage = 486320613;
        ToggleMessageCompanion = 1747668679;
        WakelockPlusApiCompanion = new byte[]{1, -109, -81, -98, -12, 65, -109, -84, -100, -91, -15, -16, 102, -97, -36, 85, -90, -91, -104, -119, -95, -120, 10, 94, 74, 91, 78, 65, 82, -71, 100, 85, 88, 73, 69, 91, 77, Ascii.VT, -76, 77, -67, 70, -110, -111, 115, 69, -87, 65, -6, 105, 87, -95, 67, Ascii.VT, -109, -89, -18, -67, -89, -124, -5, 65, -105, -115, -89, -120, -117, -109, -99};
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        int iIsEnabledMessageCompanion = R.id.IsEnabledMessageCompanion();
        ColorUtils(-1460512336, R.id.IsEnabledMessageCompanion(), R.id.IsEnabledMessageCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_searchview_description_search).substring(1, 2).length() - 1526820757, 1460512337, new Object[]{this, context}, iIsEnabledMessageCompanion);
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCodec + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCodec + 83;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtilsCompanion(RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity, TabLayout.Tab tab, int i) {
        Object[] objArr = {rotativeLoanContractsHomeActivity, tab, Integer.valueOf(i)};
        int iIsEnabledMessage = SamplingUtil.IsEnabledMessage();
        ColorUtils(928236104, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), -928236100, objArr, iIsEnabledMessage);
    }

    private final void IsEnabledMessage() {
        int iIsEnabledMessageCompanion = R.id.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = R.id.IsEnabledMessageCompanion();
        ColorUtils(1588549183, R.id.IsEnabledMessageCompanion(), R.id.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion2, -1588549183, new Object[]{this}, iIsEnabledMessageCompanion);
    }

    private static /* synthetic */ void FlutterError(RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessage(rotativeLoanContractsHomeActivity);
                Callback.onClick_exit();
                int i4 = 50 / 0;
            } else {
                IsEnabledMessage(rotativeLoanContractsHomeActivity);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static final RotativeLoanContractsHomePagerAdapter IsEnabledMessageCompanion(RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity) {
        Object[] objArr = {rotativeLoanContractsHomeActivity};
        int iIsEnabledMessage = SamplingUtil.IsEnabledMessage();
        return (RotativeLoanContractsHomePagerAdapter) ColorUtils(2118629142, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), -2118629139, objArr, iIsEnabledMessage);
    }

    public static /* synthetic */ void ColorUtilsCompanion(RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(rotativeLoanContractsHomeActivity, view);
        int i4 = WakelockPlusApiCodec + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 51 / 0;
        }
    }

    public static /* synthetic */ Unit FlutterError(RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(rotativeLoanContractsHomeActivity);
        int i4 = WakelockPlusApiCodec + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity, RotativeLoanContractsHomeViewAction rotativeLoanContractsHomeViewAction) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(rotativeLoanContractsHomeActivity, rotativeLoanContractsHomeViewAction);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void IsEnabledMessage(RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity, TabLayout.Tab tab, int i) {
        Object[] objArr = {rotativeLoanContractsHomeActivity, tab, Integer.valueOf(i)};
        int iIsEnabledMessage = SamplingUtil.IsEnabledMessage();
        ColorUtils(-1397334910, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), 1397334912, objArr, iIsEnabledMessage);
    }

    public static /* synthetic */ RotativeLoanContractsHomePagerAdapter ColorUtils(RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            int iIsEnabledMessage = SamplingUtil.IsEnabledMessage();
            int iIsEnabledMessage2 = SamplingUtil.IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iIsEnabledMessage3 = SamplingUtil.IsEnabledMessage();
        int iIsEnabledMessage4 = SamplingUtil.IsEnabledMessage();
        RotativeLoanContractsHomePagerAdapter rotativeLoanContractsHomePagerAdapter = (RotativeLoanContractsHomePagerAdapter) ColorUtils(2118629142, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), iIsEnabledMessage4, -2118629139, new Object[]{rotativeLoanContractsHomeActivity}, iIsEnabledMessage3);
        int i3 = WakelockPlusApiCodec + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return rotativeLoanContractsHomePagerAdapter;
    }

    public static /* synthetic */ Unit FlutterError(RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity, String str, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCodec + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(rotativeLoanContractsHomeActivity, str, i);
        int i5 = WakelockPlusApiCodec + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(RotativeLoanContractsHomeActivity rotativeLoanContractsHomeActivity, RotativeLoanContractsHomeViewState rotativeLoanContractsHomeViewState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(rotativeLoanContractsHomeActivity, rotativeLoanContractsHomeViewState);
            throw null;
        }
        Unit unitColorUtils = ColorUtils(rotativeLoanContractsHomeActivity, rotativeLoanContractsHomeViewState);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 56 / 0;
        }
        return unitColorUtils;
    }
}
