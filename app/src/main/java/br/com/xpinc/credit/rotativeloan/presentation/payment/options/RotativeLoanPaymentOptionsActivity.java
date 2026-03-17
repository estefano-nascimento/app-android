package br.com.xpinc.credit.rotativeloan.presentation.payment.options;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding;
import br.com.xpinc.credit.network.ext.ErrorViewExtKt;
import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.R;
import br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanPaymentOptionsBinding;
import br.com.xpinc.credit.rotativeloan.presentation.payment.options.adapter.RotativeLoanSettlementOptionsPaymentAdapter;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler;
import br.com.xpinc.stock.management.R;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.android.material.internal.NavigationMenuPresenter;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.qualtrics.digital.AbstractC0374c;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.xpinc.soma.cards.SomaCardAccountMD;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.toggles.EyeToggleListener;
import com.xpinc.soma.toggles.SomaEyeToggle;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import io.reactivex.internal.subscribers.DeferredScalarSubscriber;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o.WakelockPlusApiCodec;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0010\u0010\u0012J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u000b\u001a\u00020\u00168CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018R\u0016\u0010\u0014\u001a\u00020\u00198\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR\u0014\u0010\u0010\u001a\u00020\u001b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001c"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/RotativeLoanPaymentOptionsActivity;", "Lbr/com/xpinc/mobile/commons/linkhandler/base/BaseMvvmActivityWithLinkHandler;", "<init>", "()V", "", "onResume", "Landroid/os/Bundle;", "p0", "onCreate", "(Landroid/os/Bundle;)V", "WakelockPlusApiCompanion", "ColorUtils", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/RotativeLoanPaymentOptionsViewState;", "ColorUtilsCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/RotativeLoanPaymentOptionsViewState;)V", "IsEnabledMessage", "FlutterError", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "(Lbr/com/xpinc/credit/network/model/NetworkErrorType;)V", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/RotativeLoanPaymentOptionsViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/RotativeLoanPaymentOptionsViewModel;", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanPaymentOptionsBinding;", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanPaymentOptionsBinding;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/adapter/RotativeLoanSettlementOptionsPaymentAdapter;", "Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/adapter/RotativeLoanSettlementOptionsPaymentAdapter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanPaymentOptionsActivity extends BaseMvvmActivityWithLinkHandler {
    private static int ColorUtils;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage;
    private static short[] Messages_gKt;
    private static int ToggleMessage;
    private static byte[] ToggleMessageCompanion;
    private static int WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RotativeLoanSettlementOptionsPaymentAdapter FlutterError = new RotativeLoanSettlementOptionsPaymentAdapter(new Function3() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.options.RotativeLoanPaymentOptionsActivity$$ExternalSyntheticLambda1
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 69;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Unit unitFlutterError = RotativeLoanPaymentOptionsActivity.FlutterError(this.IsEnabledMessageCompanion, (String) obj, (String) obj2, (String) obj3);
            int i4 = FlutterError + 53;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 50 / 0;
            }
            return unitFlutterError;
        }
    });

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ActivityRotativeLoanPaymentOptionsBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtils;
    private static final byte[] $$c = {32, -88, 118, -84};
    private static final int $$f = 255;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {107, -28, -105, 108, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 50;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$i(int r6, short r7, byte r8) {
        /*
            byte[] r0 = br.com.xpinc.credit.rotativeloan.presentation.payment.options.RotativeLoanPaymentOptionsActivity.$$c
            int r6 = 116 - r6
            int r8 = r8 * 2
            int r8 = r8 + 1
            int r7 = r7 + 4
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L12
            r3 = r7
            r4 = r2
            goto L29
        L12:
            r3 = r2
        L13:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L22:
            r4 = r0[r7]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L29:
            int r6 = r6 + r7
            r7 = r3
            r3 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.payment.options.RotativeLoanPaymentOptionsActivity.$$i(int, short, byte):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i3;
        int i8 = (~(i7 | i)) | (~(i2 | i));
        int i9 = i2 | i3;
        int i10 = (~(i3 | (~i))) | (~(i7 | (~i2))) | (~i9);
        int i11 = i2 + i + i6 + (1350191703 * i4) + ((-44904237) * i5);
        int i12 = i11 * i11;
        int i13 = ((i2 * (-560584373)) - 948043776) + ((-560584373) * i) + ((-826660534) * i8) + (i9 * 826660534) + (826660534 * i10) + (266076160 * i6) + ((-71041024) * i4) + ((-766246912) * i5) + (1339949056 * i12);
        int i14 = (i2 * 1657715387) + 2046152777 + (i * 1657715387) + (i8 * (-918)) + (i9 * 918) + (i10 * 918) + (i6 * 1657716305) + (i4 * 1507858311) + (i5 * 1845144771) + (i12 * 155058176);
        int i15 = i13 + (i14 * i14 * 417464320);
        if (i15 != 1) {
            return i15 != 2 ? i15 != 3 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
        }
        RotativeLoanPaymentOptionsActivity rotativeLoanPaymentOptionsActivity = (RotativeLoanPaymentOptionsActivity) objArr[0];
        int i16 = 2 % 2;
        int i17 = WakelockPlusApi + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i17 % 128;
        int i18 = i17 % 2;
        super.onPause();
        int i19 = WakelockPlusApi + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i19 % 128;
        int i20 = i19 % 2;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, int r7, int r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 3
            int r7 = 37 - r7
            byte[] r0 = br.com.xpinc.credit.rotativeloan.presentation.payment.options.RotativeLoanPaymentOptionsActivity.$$a
            int r6 = r6 * 3
            int r6 = 73 - r6
            int r1 = r8 + 10
            byte[] r1 = new byte[r1]
            int r8 = r8 + 9
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r7
            r4 = r2
            goto L2c
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L24:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r3
            r3 = r7
            r7 = r4
            r4 = r5
        L2c:
            int r6 = r6 + r7
            int r7 = r3 + 1
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.payment.options.RotativeLoanPaymentOptionsActivity.a(byte, int, int, java.lang.Object[]):void");
    }

    public RotativeLoanPaymentOptionsActivity() {
        final RotativeLoanPaymentOptionsActivity rotativeLoanPaymentOptionsActivity = this;
        this.ColorUtils = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(RotativeLoanPaymentOptionsViewModel.class), rotativeLoanPaymentOptionsActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.options.RotativeLoanPaymentOptionsActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtils + 103;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return rotativeLoanPaymentOptionsActivity.getVmFactory();
                }
                rotativeLoanPaymentOptionsActivity.getVmFactory();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 83;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i4 = FlutterError + 79;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
    }

    public static final /* synthetic */ void IsEnabledMessage(RotativeLoanPaymentOptionsActivity rotativeLoanPaymentOptionsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        rotativeLoanPaymentOptionsActivity.ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        RotativeLoanPaymentOptionsActivity rotativeLoanPaymentOptionsActivity = (RotativeLoanPaymentOptionsActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentOptionsViewModel rotativeLoanPaymentOptionsViewModelIsEnabledMessageCompanion = rotativeLoanPaymentOptionsActivity.IsEnabledMessageCompanion();
        int i4 = WakelockPlusApi + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanPaymentOptionsViewModelIsEnabledMessageCompanion;
    }

    static {
        WakelockPlusApiCompanioncodec2 = 1;
        IsEnabledMessage();
        IsEnabledMessage = new KProperty[]{Reflection.property1(new PropertyReference1Impl(RotativeLoanPaymentOptionsActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/credit/rotativeloan/presentation/payment/options/RotativeLoanPaymentOptionsViewModel;", 0))};
        int i = WakelockPlusApiCodec + 69;
        WakelockPlusApiCompanioncodec2 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private final RotativeLoanPaymentOptionsViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentOptionsViewModel rotativeLoanPaymentOptionsViewModel = (RotativeLoanPaymentOptionsViewModel) this.ColorUtils.FlutterError(this, IsEnabledMessage[0]);
        int i4 = WakelockPlusApi + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return rotativeLoanPaymentOptionsViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(RotativeLoanPaymentOptionsActivity rotativeLoanPaymentOptionsActivity, String str, String str2, String str3) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentOptionsActivity, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        rotativeLoanPaymentOptionsActivity.IsEnabledMessageCompanion().IsEnabledMessageCompanion(str2, str3);
        rotativeLoanPaymentOptionsActivity.IsEnabledMessageCompanion(str);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        RotativeLoanPaymentOptionsViewModel rotativeLoanPaymentOptionsViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "");
        rotativeLoanPaymentOptionsViewModelIsEnabledMessageCompanion.FlutterError(simpleName);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        ActivityRotativeLoanPaymentOptionsBinding activityRotativeLoanPaymentOptionsBindingColorUtilsCompanion = ActivityRotativeLoanPaymentOptionsBinding.ColorUtilsCompanion(getLayoutInflater());
        this.IsEnabledMessageCompanion = activityRotativeLoanPaymentOptionsBindingColorUtilsCompanion;
        if (activityRotativeLoanPaymentOptionsBindingColorUtilsCompanion == null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanPaymentOptionsBindingColorUtilsCompanion = null;
        }
        setContentView(activityRotativeLoanPaymentOptionsBindingColorUtilsCompanion.IsEnabledMessageCompanion());
        WakelockPlusApiCompanion();
        ColorUtils();
        int i6 = WakelockPlusApi + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        int i7 = i6 % 2;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ActivityRotativeLoanPaymentOptionsBinding activityRotativeLoanPaymentOptionsBinding = this.IsEnabledMessageCompanion;
        Object obj = null;
        if (activityRotativeLoanPaymentOptionsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanPaymentOptionsBinding = null;
        }
        SomaToolbar somaToolbar = activityRotativeLoanPaymentOptionsBinding.Messages_gKt;
        somaToolbar.setTitle("");
        setSupportActionBar(somaToolbar);
        somaToolbar.setBackEnabled(this, true, ContextCompat.getDrawable(this, R.drawable.IsEnabledMessage));
        somaToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.options.RotativeLoanPaymentOptionsActivity$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 79;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                RotativeLoanPaymentOptionsActivity.FlutterError(this.ColorUtilsCompanion, view);
                if (i6 != 0) {
                    throw null;
                }
            }
        });
        int i4 = WakelockPlusApi + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtils(RotativeLoanPaymentOptionsActivity rotativeLoanPaymentOptionsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanPaymentOptionsActivity, "");
            rotativeLoanPaymentOptionsActivity.onBackPressed();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentOptionsActivity, "");
        rotativeLoanPaymentOptionsActivity.onBackPressed();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        IsEnabledMessageCompanion().IsEnabledMessage().observe(this, new RotativeLoanPaymentOptionsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.options.RotativeLoanPaymentOptionsActivity$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 23;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    RotativeLoanPaymentOptionsActivity.ColorUtilsCompanion(this.ColorUtils, (RotativeLoanPaymentOptionsViewState) obj);
                    throw null;
                }
                Unit unitColorUtilsCompanion = RotativeLoanPaymentOptionsActivity.ColorUtilsCompanion(this.ColorUtils, (RotativeLoanPaymentOptionsViewState) obj);
                int i4 = FlutterError + 113;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(RotativeLoanPaymentOptionsActivity rotativeLoanPaymentOptionsActivity, RotativeLoanPaymentOptionsViewState rotativeLoanPaymentOptionsViewState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentOptionsActivity, "");
        Intrinsics.checkNotNull(rotativeLoanPaymentOptionsViewState);
        rotativeLoanPaymentOptionsActivity.ColorUtilsCompanion(rotativeLoanPaymentOptionsViewState);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ColorUtilsCompanion(RotativeLoanPaymentOptionsViewState p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        if (((Boolean) RotativeLoanPaymentOptionsViewState.IsEnabledMessage(-301689806, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 301689806, new Object[]{p0}, AbstractC0374c.IsEnabledMessage())).booleanValue()) {
            int i4 = WakelockPlusApi + 29;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            if (i4 % 2 == 0) {
                IsEnabledMessage(p0);
                int i5 = 66 / 0;
            } else {
                IsEnabledMessage(p0);
            }
        } else if (p0.ArtificialStackFrames()) {
            FlutterError((NetworkErrorType) RotativeLoanPaymentOptionsViewState.IsEnabledMessage(515252621, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -515252619, new Object[]{p0}, AbstractC0374c.IsEnabledMessage()));
        }
        ActivityRotativeLoanPaymentOptionsBinding activityRotativeLoanPaymentOptionsBinding = this.IsEnabledMessageCompanion;
        ActivityRotativeLoanPaymentOptionsBinding activityRotativeLoanPaymentOptionsBinding2 = null;
        if (activityRotativeLoanPaymentOptionsBinding == null) {
            int i6 = WakelockPlusApi + 5;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i8 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
            WakelockPlusApi = i8 % 128;
            int i9 = i8 % 2;
            activityRotativeLoanPaymentOptionsBinding = null;
        }
        ConstraintLayout constraintLayout = activityRotativeLoanPaymentOptionsBinding.WakelockPlusApiCompanion;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        constraintLayout.setVisibility(((Boolean) RotativeLoanPaymentOptionsViewState.IsEnabledMessage(-301689806, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 301689806, new Object[]{p0}, AbstractC0374c.IsEnabledMessage())).booleanValue() ? 0 : 8);
        ActivityRotativeLoanPaymentOptionsBinding activityRotativeLoanPaymentOptionsBinding3 = this.IsEnabledMessageCompanion;
        if (activityRotativeLoanPaymentOptionsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i10 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
            WakelockPlusApi = i10 % 128;
            int i11 = i10 % 2;
            activityRotativeLoanPaymentOptionsBinding3 = null;
        }
        ConstraintLayout constraintLayoutColorUtilsCompanion = activityRotativeLoanPaymentOptionsBinding3.ColorUtilsCompanion.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        constraintLayoutColorUtilsCompanion.setVisibility(p0.ArtificialStackFrames() ? 0 : 8);
        ActivityRotativeLoanPaymentOptionsBinding activityRotativeLoanPaymentOptionsBinding4 = this.IsEnabledMessageCompanion;
        if (activityRotativeLoanPaymentOptionsBinding4 == null) {
            int i12 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 21;
            WakelockPlusApi = i12 % 128;
            if (i12 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityRotativeLoanPaymentOptionsBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanPaymentOptionsBinding4 = null;
        }
        SomaProgressView somaProgressView = activityRotativeLoanPaymentOptionsBinding4.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
        somaProgressView.setVisibility(!p0.WakelockPlusApiCodec() ? 8 : 0);
        ActivityRotativeLoanPaymentOptionsBinding activityRotativeLoanPaymentOptionsBinding5 = this.IsEnabledMessageCompanion;
        if (activityRotativeLoanPaymentOptionsBinding5 == null) {
            int i13 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 21;
            WakelockPlusApi = i13 % 128;
            if (i13 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityRotativeLoanPaymentOptionsBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanPaymentOptionsBinding5 = null;
        }
        activityRotativeLoanPaymentOptionsBinding5.ColorUtils.setCurrentState(p0.WakelockPlusApi());
        ActivityRotativeLoanPaymentOptionsBinding activityRotativeLoanPaymentOptionsBinding6 = this.IsEnabledMessageCompanion;
        if (activityRotativeLoanPaymentOptionsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityRotativeLoanPaymentOptionsBinding2 = activityRotativeLoanPaymentOptionsBinding6;
        }
        SomaEyeToggle somaEyeToggle = activityRotativeLoanPaymentOptionsBinding2.IsEnabledMessage;
        Intrinsics.checkNotNull(somaEyeToggle);
        SomaEyeToggle somaEyeToggle2 = somaEyeToggle;
        somaEyeToggle2.setVisibility(((Boolean) RotativeLoanPaymentOptionsViewState.IsEnabledMessage(-301689806, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 301689806, new Object[]{p0}, AbstractC0374c.IsEnabledMessage())).booleanValue() ? 0 : 8);
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaEyeToggle2, false, false, somaEyeToggle.getContext().getString(p0.ColorUtils()), 3);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private final void IsEnabledMessage(RotativeLoanPaymentOptionsViewState p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(123148626, -123148623, R.font.IsEnabledMessageCompanion(), R.font.IsEnabledMessageCompanion(), new Object[]{this}, R.font.IsEnabledMessageCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.copy_toast_msg).substring(0, 9).length() + 1138826450);
        ActivityRotativeLoanPaymentOptionsBinding activityRotativeLoanPaymentOptionsBinding = this.IsEnabledMessageCompanion;
        if (activityRotativeLoanPaymentOptionsBinding == null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = 38 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            activityRotativeLoanPaymentOptionsBinding = null;
        }
        activityRotativeLoanPaymentOptionsBinding.Messages_gKt.setTitle(StyleTextExtensionKt.IsEnabledMessage(p0.ColorUtilsCompanion(), new Style[0]));
        SomaCardAccountMD somaCardAccountMD = activityRotativeLoanPaymentOptionsBinding.ColorUtils;
        somaCardAccountMD.setTitle(p0.WakelockPlusApiCompanion());
        somaCardAccountMD.setValue(p0.ToggleMessage());
        somaCardAccountMD.setSubtitle(p0.ToggleMessageCompanion());
        somaCardAccountMD.setSecundaryValue(p0.Messages_gKt());
        SomaTextView somaTextView = activityRotativeLoanPaymentOptionsBinding.ToggleMessageCompanion;
        somaTextView.setText(StyleTextExtensionKt.IsEnabledMessage(p0.IsEnabledMessageCompanion(), new Style[0]));
        Intrinsics.checkNotNull(somaTextView);
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaTextView, true, false, null, 6);
        activityRotativeLoanPaymentOptionsBinding.IsEnabledMessageCompanion.setAdapter(this.FlutterError);
        RotativeLoanSettlementOptionsPaymentAdapter rotativeLoanSettlementOptionsPaymentAdapter = this.FlutterError;
        int iIsEnabledMessage = AbstractC0374c.IsEnabledMessage();
        rotativeLoanSettlementOptionsPaymentAdapter.ColorUtils.IsEnabledMessage((List<T>) ((List) RotativeLoanPaymentOptionsViewState.IsEnabledMessage(-1505682013, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1505682014, new Object[]{p0}, iIsEnabledMessage)));
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final RotativeLoanPaymentOptionsActivity rotativeLoanPaymentOptionsActivity = (RotativeLoanPaymentOptionsActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ActivityRotativeLoanPaymentOptionsBinding activityRotativeLoanPaymentOptionsBinding = rotativeLoanPaymentOptionsActivity.IsEnabledMessageCompanion;
        if (activityRotativeLoanPaymentOptionsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanPaymentOptionsBinding = null;
        }
        activityRotativeLoanPaymentOptionsBinding.IsEnabledMessage.setOnEyeToggleChangeListener(new EyeToggleListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.payment.options.RotativeLoanPaymentOptionsActivity$setupEyeClick$1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // com.xpinc.soma.toggles.EyeToggleListener
            public final void IsEnabledMessageCompanion(boolean p0) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 41;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                RotativeLoanPaymentOptionsViewModel.ColorUtilsCompanion(1280548695, DeferredScalarSubscriber.IsEnabledMessageCompanion(), DeferredScalarSubscriber.IsEnabledMessageCompanion(), DeferredScalarSubscriber.IsEnabledMessageCompanion(), -1280548695, DeferredScalarSubscriber.IsEnabledMessageCompanion(), new Object[]{RotativeLoanPaymentOptionsActivity.FlutterError(this.ColorUtils), Boolean.valueOf(p0)});
                int i7 = FlutterError + 45;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
            }
        });
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private final void FlutterError(NetworkErrorType p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ActivityRotativeLoanPaymentOptionsBinding activityRotativeLoanPaymentOptionsBinding = this.IsEnabledMessageCompanion;
        if (activityRotativeLoanPaymentOptionsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApi + 87;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            activityRotativeLoanPaymentOptionsBinding = null;
        }
        CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding = activityRotativeLoanPaymentOptionsBinding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(creditNetworkCommonErrorViewBinding, "");
        ErrorViewExtKt.ColorUtilsCompanion(creditNetworkCommonErrorViewBinding, p0, new RotativeLoanPaymentOptionsActivity$handleError$1(this));
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion().FlutterError();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(p0)), this);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 80 / 0;
        }
    }

    private static void b(short s, int i, byte b, int i2, int i3, Object[] objArr) throws Throwable {
        int i4;
        long j;
        boolean z;
        int i5 = 2;
        int i6 = 2 % 2;
        WakelockPlusApiCodec wakelockPlusApiCodec = new WakelockPlusApiCodec();
        StringBuilder sb = new StringBuilder();
        try {
            Object[] objArr2 = {Integer.valueOf(i2), Integer.valueOf(WakelockPlusApiCompanion)};
            Object objColorUtils = ICustomTabsService.ColorUtils(-61397787);
            if (objColorUtils == null) {
                byte b2 = (byte) 0;
                byte b3 = (byte) (b2 - 1);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 35023), TextUtils.getTrimmedLength("") + 944, 16777253 + Color.rgb(0, 0, 0), 132430113, false, $$i(b2, b3, (byte) (b3 + 1)), new Class[]{Integer.TYPE, Integer.TYPE});
            }
            int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                int i7 = $10 + 1;
                $11 = i7 % 128;
                int i8 = i7 % 2;
                i4 = 1;
            } else {
                i4 = 0;
            }
            if (i4 == 0) {
                j = -5252869659652478536L;
            } else {
                byte[] bArr = ToggleMessageCompanion;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i9 = 0;
                    while (i9 < length) {
                        int i10 = $11 + 11;
                        $10 = i10 % 128;
                        if (i10 % i5 != 0) {
                            try {
                                Object[] objArr3 = {Integer.valueOf(bArr[i9])};
                                Object objColorUtils2 = ICustomTabsService.ColorUtils(1960703134);
                                if (objColorUtils2 == null) {
                                    char cIndexOf = (char) TextUtils.indexOf("", "", 0, 0);
                                    int keyRepeatDelay = 3296 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                                    int i11 = 35 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                                    byte b4 = (byte) ($$f & 1);
                                    byte b5 = (byte) (-b4);
                                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, keyRepeatDelay, i11, -1888589478, false, $$i(b4, b5, (byte) (b5 + 1)), new Class[]{Integer.TYPE});
                                }
                                bArr2[i9] = ((Byte) ((Method) objColorUtils2).invoke(null, objArr3)).byteValue();
                                i9 %= 1;
                            } catch (Throwable th) {
                                Throwable cause = th.getCause();
                                if (cause == null) {
                                    throw th;
                                }
                                throw cause;
                            }
                        } else {
                            Object[] objArr4 = {Integer.valueOf(bArr[i9])};
                            Object objColorUtils3 = ICustomTabsService.ColorUtils(1960703134);
                            if (objColorUtils3 == null) {
                                char trimmedLength = (char) TextUtils.getTrimmedLength("");
                                int offsetAfter = 3296 - TextUtils.getOffsetAfter("", 0);
                                int i12 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 34;
                                byte b6 = (byte) ($$f & 1);
                                byte b7 = (byte) (-b6);
                                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(trimmedLength, offsetAfter, i12, -1888589478, false, $$i(b6, b7, (byte) (b7 + 1)), new Class[]{Integer.TYPE});
                            }
                            bArr2[i9] = ((Byte) ((Method) objColorUtils3).invoke(null, objArr4)).byteValue();
                            i9++;
                        }
                        i5 = 2;
                    }
                    bArr = bArr2;
                }
                if (bArr != null) {
                    byte[] bArr3 = ToggleMessageCompanion;
                    Object[] objArr5 = {Integer.valueOf(i3), Integer.valueOf(ColorUtils)};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(-61397787);
                    if (objColorUtils4 == null) {
                        byte b8 = (byte) 0;
                        byte b9 = (byte) (b8 - 1);
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (35024 - View.resolveSize(0, 0)), 945 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 37 - Color.green(0), 132430113, false, $$i(b8, b9, (byte) (b9 + 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objColorUtils4).invoke(null, objArr5)).intValue()]) ^ (-5252869659652478536L))) + ((int) (((long) WakelockPlusApiCompanion) ^ (-5252869659652478536L))));
                    j = -5252869659652478536L;
                } else {
                    j = -5252869659652478536L;
                    iIntValue = (short) (((short) (((long) Messages_gKt[i3 + ((int) (((long) ColorUtils) ^ (-5252869659652478536L)))]) ^ (-5252869659652478536L))) + ((int) (((long) WakelockPlusApiCompanion) ^ (-5252869659652478536L))));
                }
            }
            if (iIntValue > 0) {
                wakelockPlusApiCodec.IsEnabledMessage = ((i3 + iIntValue) - 2) + ((int) (((long) ColorUtils) ^ j)) + i4;
                Object[] objArr6 = {wakelockPlusApiCodec, Integer.valueOf(i), Integer.valueOf(ToggleMessage), sb};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(232379972);
                if (objColorUtils5 == null) {
                    char cIndexOf2 = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0));
                    int iMyPid = (Process.myPid() >> 22) + 907;
                    int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 37;
                    byte b10 = (byte) ($$f & 2);
                    byte b11 = (byte) (b10 - 3);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf2, iMyPid, maximumFlingVelocity, -160806016, false, $$i(b10, b11, (byte) (b11 + 1)), new Class[]{Object.class, Integer.TYPE, Integer.TYPE, Object.class});
                }
                ((StringBuilder) ((Method) objColorUtils5).invoke(null, objArr6)).append(wakelockPlusApiCodec.FlutterError);
                wakelockPlusApiCodec.ColorUtilsCompanion = wakelockPlusApiCodec.FlutterError;
                byte[] bArr4 = ToggleMessageCompanion;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i13 = 0; i13 < length2; i13++) {
                        int i14 = $11 + 75;
                        $10 = i14 % 128;
                        int i15 = i14 % 2;
                        bArr5[i13] = (byte) (((long) bArr4[i13]) ^ (-5252869659652478536L));
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    int i16 = $11 + 17;
                    $10 = i16 % 128;
                    int i17 = i16 % 2;
                    z = true;
                } else {
                    z = false;
                }
                wakelockPlusApiCodec.ColorUtils = 1;
                while (wakelockPlusApiCodec.ColorUtils < iIntValue) {
                    int i18 = $10;
                    int i19 = i18 + 19;
                    $11 = i19 % 128;
                    int i20 = i19 % 2;
                    if (z) {
                        int i21 = i18 + 111;
                        $11 = i21 % 128;
                        int i22 = i21 % 2;
                        byte[] bArr6 = ToggleMessageCompanion;
                        wakelockPlusApiCodec.IsEnabledMessage = wakelockPlusApiCodec.IsEnabledMessage - 1;
                        wakelockPlusApiCodec.FlutterError = (char) (wakelockPlusApiCodec.ColorUtilsCompanion + (((byte) (((byte) (((long) bArr6[r8]) ^ (-5252869659652478536L))) + s)) ^ b));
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

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) throws Throwable {
        Object[] objArr2;
        RotativeLoanPaymentOptionsActivity rotativeLoanPaymentOptionsActivity = (RotativeLoanPaymentOptionsActivity) objArr[0];
        Context context = (Context) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char gidForName = (char) (Process.getGidForName("") + 1);
            int maximumFlingVelocity = 872 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
            int iAxisFromString = MotionEvent.axisFromString("") + 36;
            byte[] bArr = $$a;
            Object[] objArr3 = new Object[1];
            a(bArr[15], (byte) (-bArr[34]), (byte) (-bArr[23]), objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(gidForName, maximumFlingVelocity, iAxisFromString, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_share_sheet_screenshot_via).substring(13, 14).length() - 61), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.generic_error_no_keyguard).substring(4, 6).length() + 685005568, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.copy).substring(0, 3).codePointAt(1) + PaymentManager.ERROR_TRANSACTION_TIMED_OUT), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 48, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(16) - 420816658, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b((short) (View.combineMeasuredStates(0, 0) - 31), (ViewConfiguration.getTouchSlop() >> 8) + 685005574, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.template_percent).substring(0, 4).codePointAt(2) - 49, KeyEvent.normalizeMetaState(0) - 420816528, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
            int iBlue = Color.blue(0) + 872;
            int i4 = 36 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
            Object[] objArr6 = new Object[1];
            a((byte) (-$$a[18]), r17[22], r17[15], objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, iBlue, i4, -1719256914, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char mode = (char) View.MeasureSpec.getMode(0);
                int iAxisFromString2 = 871 - MotionEvent.axisFromString("");
                int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0, 0) + 36;
                Object[] objArr7 = new Object[1];
                a(r1[8], r1[15], (byte) (-$$a[18]), objArr7);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(mode, iAxisFromString2, iLastIndexOf, 1224434860, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr8[2])[0];
            int i6 = ((int[]) objArr8[3])[0];
            String[] strArr = (String[]) objArr8[1];
            int i7 = ~Process.myUid();
            int i8 = (-1373916651) + (((~((-576321953) | i7)) | (-579268581)) * (-983)) + (((~(i7 | (-579268581))) | 8783428) * 983) + 2028226836;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr2[0])[0] = i10 ^ (i10 << 5);
        } else {
            Object[] objArr9 = new Object[1];
            b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 92), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(0) + 685005481, (byte) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (-12) - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_removing).substring(0, 5).codePointAt(3) - 420816624, objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b((short) (View.getDefaultSize(0, 0) + 94), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_share_sheet_screenshot_via).substring(13, 14).length() + 685005577, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.default_popup_window_title).substring(6, 7).codePointAt(0) - 32), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 48, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_failed).substring(8, 9).codePointAt(0) - 420816529, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, rotativeLoanPaymentOptionsActivity)).intValue();
            try {
                Object[] objArr11 = {-477613071};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ('0' - AndroidCharacter.getMirror('0')), View.getDefaultSize(0, 0) + 1188, 33 - View.getDefaultSize(0, 0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, 2028226836, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 872;
                    int i11 = 36 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                    Object[] objArr13 = new Object[1];
                    a(r8[8], r8[15], (byte) (-$$a[18]), objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatTimeout, maxKeyCode, i11, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 1090 - Color.argb(0, 0, 0, 0), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 51), Boolean.TYPE});
                }
                objArr2 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cIndexOf = (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1);
                    int i12 = 872 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 36;
                    Object[] objArr14 = new Object[1];
                    a(r8[8], r8[15], (byte) (-$$a[18]), objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, i12, packedPositionChild, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr2);
                try {
                    Object[] objArr15 = new Object[1];
                    b((short) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 61), TextUtils.lastIndexOf("", '0') + 685005571, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(15) + SpaySdk.ERROR_DUPLICATED_SDK_API_CALLED), (-13) - (ViewConfiguration.getDoubleTapTimeout() >> 16), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 420816585, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.zxing_msg_default_status).substring(1, 2).codePointAt(0) - 139), 685005476 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(14), (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 31, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 420816563, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char c = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                        int absoluteGravity = 872 - Gravity.getAbsoluteGravity(0, 0);
                        int i13 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 34;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-$$a[18]), r3[22], r3[15], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c, absoluteGravity, i13, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        int iNormalizeMetaState = 872 - KeyEvent.normalizeMetaState(0);
                        int deadChar = KeyEvent.getDeadChar(0, 0) + 35;
                        byte[] bArr2 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr2[15], (byte) (-bArr2[34]), (byte) (-bArr2[23]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize, iNormalizeMetaState, deadChar, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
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
        int i14 = ((int[]) objArr2[3])[0];
        int i15 = ((int[]) objArr2[2])[0];
        if (i15 == i14) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i16 = ((int[]) objArr2[0])[0];
            int i17 = ((int[]) objArr2[2])[0];
            int i18 = ((int[]) objArr2[3])[0];
            String[] strArr2 = (String[]) objArr2[1];
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            int i19 = i16 + 1423385130 + (((~(iUptimeMillis | 926101096)) | (-1069531005)) * 305) + (((~((~iUptimeMillis) | 926101096)) | (-229489437)) * 305);
            int i20 = (i19 << 13) ^ i19;
            int i21 = i20 ^ (i20 >>> 17);
            ((int[]) objArr19[0])[0] = i21 ^ (i21 << 5);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr2[1];
        if (strArr3 != null) {
            int i22 = WakelockPlusApi + 109;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i22 % 128;
            int i23 = 2;
            int i24 = i22 % 2;
            int i25 = 0;
            while (i25 < strArr3.length) {
                int i26 = WakelockPlusApi + 113;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i26 % 128;
                if (i26 % i23 == 0) {
                    arrayList.add(strArr3[i25]);
                    i25 += 87;
                } else {
                    arrayList.add(strArr3[i25]);
                    i25++;
                }
                i23 = 2;
            }
        }
        int[] iArr = new int[i15];
        int i27 = i15 - 1;
        iArr[i27] = 1;
        Toast.makeText((Context) null, iArr[((i15 * i27) % 2) - 1], 1).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i28 = ((int[]) objArr2[0])[0];
        int i29 = ((int[]) objArr2[2])[0];
        int i30 = ((int[]) objArr2[3])[0];
        String[] strArr4 = (String[]) objArr2[1];
        int iMyUid = Process.myUid();
        int i31 = ~iMyUid;
        int i32 = (~((-773238006) | i31)) | 672432240;
        int i33 = ~(iMyUid | (-281546763));
        int i34 = i28 + 684062106 + ((i32 | i33) * (-713)) + (i33 * 1426) + ((~((-382352528) | i31)) * 713);
        int i35 = (i34 << 13) ^ i34;
        int i36 = i35 ^ (i35 >>> 17);
        ((int[]) objArr20[0])[0] = i36 ^ (i36 << 5);
        return null;
    }

    static void IsEnabledMessage() {
        ColorUtils = 99192606;
        WakelockPlusApiCompanion = 486320564;
        ToggleMessage = -875098905;
        ToggleMessageCompanion = new byte[]{-78, -4, -120, -121, -35, -86, -4, -107, -123, -114, -38, -39, 79, -8, -59, -66, -113, -114, -127, -14, -118, -15, ByteSourceJsonBootstrapper.UTF8_BOM_2, -81, -101, -84, -97, -110, -93, -118, -75, -90, -87, -102, -106, -84, -98, PSSSigner.TRAILER_IMPLICIT, -22, -125, -13, -4, -56, -41, -87, -5, ByteSourceJsonBootstrapper.UTF8_BOM_1, -121, 48, -81, -115, -25, -7, PSSSigner.TRAILER_IMPLICIT, Ascii.ESC, 47, 118, -59, 47, Ascii.FF, 3, -55, Ascii.US, Ascii.NAK, 47, 16, 19, Ascii.ESC, 37};
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        IsEnabledMessage(449401336, -449401336, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), R.font.IsEnabledMessageCompanion(), new Object[]{this, context}, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), R.font.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        IsEnabledMessage(-1505804081, 1505804082, 1033957366 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_action_menu_overflow_description).substring(4, 7).length(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 114349448, R.font.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void FlutterError() {
        IsEnabledMessage(123148626, -123148623, R.font.IsEnabledMessageCompanion(), R.font.IsEnabledMessageCompanion(), new Object[]{this}, R.font.IsEnabledMessageCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.copy_toast_msg).substring(0, 9).length() + 1138826450);
    }

    private static /* synthetic */ void ColorUtilsCompanion(RotativeLoanPaymentOptionsActivity rotativeLoanPaymentOptionsActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(rotativeLoanPaymentOptionsActivity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static final /* synthetic */ RotativeLoanPaymentOptionsViewModel FlutterError(RotativeLoanPaymentOptionsActivity rotativeLoanPaymentOptionsActivity) {
        return (RotativeLoanPaymentOptionsViewModel) IsEnabledMessage(-155857016, 155857018, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), new Object[]{rotativeLoanPaymentOptionsActivity}, NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils(), NavigationMenuPresenter.NavigationMenuTextItem.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(RotativeLoanPaymentOptionsActivity rotativeLoanPaymentOptionsActivity, RotativeLoanPaymentOptionsViewState rotativeLoanPaymentOptionsViewState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(rotativeLoanPaymentOptionsActivity, rotativeLoanPaymentOptionsViewState);
        if (i3 == 0) {
            int i4 = 85 / 0;
        }
        int i5 = WakelockPlusApi + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(RotativeLoanPaymentOptionsActivity rotativeLoanPaymentOptionsActivity, String str, String str2, String str3) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(rotativeLoanPaymentOptionsActivity, str, str2, str3);
        }
        IsEnabledMessageCompanion(rotativeLoanPaymentOptionsActivity, str, str2, str3);
        throw null;
    }

    public static /* synthetic */ void FlutterError(RotativeLoanPaymentOptionsActivity rotativeLoanPaymentOptionsActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(rotativeLoanPaymentOptionsActivity, view);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 27 / 0;
        }
    }
}
