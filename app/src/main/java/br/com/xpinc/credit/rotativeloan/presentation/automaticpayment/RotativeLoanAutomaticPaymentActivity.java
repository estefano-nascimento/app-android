package br.com.xpinc.credit.rotativeloan.presentation.automaticpayment;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;
import androidx.view.LiveData;
import br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding;
import br.com.xpinc.credit.network.ext.ErrorViewExtKt;
import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.R;
import br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanAutomaticPaymentBinding;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanAutomaticPaymentEnablementModel;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanAutomaticPaymentModel;
import br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentEnablementState;
import br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentViewState;
import br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.adapter.RotativeLoanAutomaticPaymentAdapter;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.alerts.SomaAlert;
import com.xpinc.soma.alerts.SomaOverlayLoadingAlert;
import com.xpinc.soma.cells.cell.SomaCell;
import com.xpinc.soma.cells.cell.SomaCellVO;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.stepper.R;
import com.xpinc.soma.toggles.SomaSwitch;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.view.StateComponent;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda1;
import org.bouncycastle.jcajce.provider.asymmetric.rsa.DigestSignatureSpi;
import x.u;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0014\u0010\u0017J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\r\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\r\u0010!J\u000f\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010\u0003R\u001b\u0010\u001b\u001a\u00020#8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010$\u001a\u0004\b\r\u0010%R\u0016\u0010\u0014\u001a\u00020&8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0014\u0010'R\u0016\u0010\r\u001a\u00020(8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\r\u0010)R\u001b\u0010\u0010\u001a\u00020*8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010+\u001a\u0004\b\u001b\u0010,"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "", "onResume", "Landroid/os/Bundle;", "p0", "onCreate", "(Landroid/os/Bundle;)V", "WakelockPlusApi", "Messages_gKt", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentViewState;", "IsEnabledMessage", "(Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentViewState;)V", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentEnablementState;", "ColorUtilsCompanion", "(Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentEnablementState;)V", "WakelockPlusApiCompanion", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel;", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Toggle;", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Toggle;)V", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Info;", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel$Info;)V", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "FlutterError", "(Lbr/com/xpinc/credit/network/model/NetworkErrorType;)V", "ToggleMessage", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentEnablementModel;", "", "p1", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentEnablementModel;Ljava/lang/String;)V", "ToggleMessageCompanion", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "()Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentViewModel;", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanAutomaticPaymentBinding;", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanAutomaticPaymentBinding;", "Lcom/xpinc/soma/alerts/SomaOverlayLoadingAlert;", "Lcom/xpinc/soma/alerts/SomaOverlayLoadingAlert;", "Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/adapter/RotativeLoanAutomaticPaymentAdapter;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/adapter/RotativeLoanAutomaticPaymentAdapter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanAutomaticPaymentActivity extends BaseMvvmActivity {
    private static int ArtificialStackFrames;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion;
    private static char Messages_gKt;
    private static char ToggleMessage;
    private static char ToggleMessageCompanion;
    private static char WakelockPlusApiCompanion;
    private ActivityRotativeLoanAutomaticPaymentBinding ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ViewModelDelegate FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentActivity$$ExternalSyntheticLambda4
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 71;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return RotativeLoanAutomaticPaymentActivity.ColorUtils();
            }
            RotativeLoanAutomaticPaymentActivity.ColorUtils();
            throw null;
        }
    });
    private SomaOverlayLoadingAlert IsEnabledMessage;
    private static final byte[] $$c = {Ascii.SI, 92, -71, -85};
    private static final int $$d = 95;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {48, 116, 125, 49, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 141;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    private static String $$e(short s, short s2, short s3) {
        int i = 4 - (s2 * 2);
        int i2 = (s * 2) + 107;
        int i3 = s3 * 4;
        byte[] bArr = $$c;
        byte[] bArr2 = new byte[i3 + 1];
        int i4 = -1;
        if (bArr == null) {
            i2 = (-i2) + i3;
            i++;
            i4 = -1;
        }
        while (true) {
            int i5 = i4 + 1;
            bArr2[i5] = (byte) i2;
            if (i5 == i3) {
                return new String(bArr2, 0);
            }
            i2 = (-bArr[i]) + i2;
            i++;
            i4 = i5;
        }
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i4;
        int i9 = ~(i7 | i8 | i);
        int i10 = ~i;
        int i11 = i9 | (~(i7 | i10 | i4));
        int i12 = (~(i | i8)) | i7 | (~(i10 | i4));
        int i13 = i6 + i4 + i3 + (1112421973 * i5) + ((-1897213938) * i2);
        int i14 = i13 * i13;
        int i15 = ((1216318437 * i6) - 781189120) + ((-1395624931) * i4) + (i11 * (-1305971684)) + ((-1305971684) * i8) + (1305971684 * i12) + ((-89653248) * i3) + ((-1446510592) * i5) + (892338176 * i2) + ((-1657864192) * i14);
        int i16 = (i6 * 2010092721) + 1217064380 + (i4 * 2010090761) + (i11 * (-980)) + (i8 * (-980)) + (i12 * 980) + (i3 * 2010091741) + (i5 * (-1378896031)) + (i2 * 856652822) + (i14 * 563281920);
        int i17 = i15 + (i16 * i16 * (-1077346304));
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? i17 != 4 ? i17 != 5 ? ColorUtilsCompanion(objArr) : WakelockPlusApi(objArr) : FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 3
            int r6 = 73 - r6
            int r8 = r8 * 3
            int r8 = r8 + 4
            int r0 = r7 + 10
            byte[] r1 = br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentActivity.$$a
            byte[] r0 = new byte[r0]
            int r7 = r7 + 9
            r2 = 0
            if (r1 != 0) goto L17
            r6 = r7
            r3 = r8
            r4 = r2
            goto L2d
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L25:
            r4 = r1[r8]
            int r3 = r3 + 1
            r5 = r3
            r3 = r8
            r8 = r4
            r4 = r5
        L2d:
            int r8 = -r8
            int r6 = r6 + r8
            int r8 = r3 + 1
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentActivity.a(int, short, byte, java.lang.Object[]):void");
    }

    public RotativeLoanAutomaticPaymentActivity() {
        final RotativeLoanAutomaticPaymentActivity rotativeLoanAutomaticPaymentActivity = this;
        this.FlutterError = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(RotativeLoanAutomaticPaymentViewModel.class), rotativeLoanAutomaticPaymentActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 21;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = rotativeLoanAutomaticPaymentActivity.getVmFactory();
                int i4 = ColorUtils + 27;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return vmFactory;
                }
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 41;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessage = IsEnabledMessage();
                int i4 = ColorUtils + 93;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryIsEnabledMessage;
                }
                throw null;
            }
        });
    }

    static {
        ArtificialStackFrames = 0;
        IsEnabledMessageCompanion();
        IsEnabledMessageCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(RotativeLoanAutomaticPaymentActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/credit/rotativeloan/presentation/automaticpayment/RotativeLoanAutomaticPaymentViewModel;", 0))};
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 37;
        ArtificialStackFrames = i % 128;
        int i2 = i % 2;
    }

    private final RotativeLoanAutomaticPaymentViewModel IsEnabledMessage() {
        ViewModelDelegate viewModelDelegate;
        RotativeLoanAutomaticPaymentActivity rotativeLoanAutomaticPaymentActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 5;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            viewModelDelegate = this.FlutterError;
            rotativeLoanAutomaticPaymentActivity = this;
            kProperty = IsEnabledMessageCompanion[1];
        } else {
            viewModelDelegate = this.FlutterError;
            rotativeLoanAutomaticPaymentActivity = this;
            kProperty = IsEnabledMessageCompanion[0];
        }
        RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModel = (RotativeLoanAutomaticPaymentViewModel) viewModelDelegate.FlutterError(rotativeLoanAutomaticPaymentActivity, kProperty);
        int i3 = WakelockPlusApiCompanioncodec2 + 75;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return rotativeLoanAutomaticPaymentViewModel;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        RotativeLoanAutomaticPaymentAdapter rotativeLoanAutomaticPaymentAdapter;
        RotativeLoanAutomaticPaymentActivity rotativeLoanAutomaticPaymentActivity = (RotativeLoanAutomaticPaymentActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 51;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            rotativeLoanAutomaticPaymentAdapter = (RotativeLoanAutomaticPaymentAdapter) rotativeLoanAutomaticPaymentActivity.ColorUtilsCompanion.getValue();
            int i3 = 14 / 0;
        } else {
            rotativeLoanAutomaticPaymentAdapter = (RotativeLoanAutomaticPaymentAdapter) rotativeLoanAutomaticPaymentActivity.ColorUtilsCompanion.getValue();
        }
        int i4 = WakelockPlusApi + 39;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanAutomaticPaymentAdapter;
    }

    private static final RotativeLoanAutomaticPaymentAdapter ColorUtilsCompanion() {
        int i = 2 % 2;
        RotativeLoanAutomaticPaymentAdapter rotativeLoanAutomaticPaymentAdapter = new RotativeLoanAutomaticPaymentAdapter();
        int i2 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanAutomaticPaymentAdapter;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            super.onResume();
            RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModelIsEnabledMessage = IsEnabledMessage();
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "");
            rotativeLoanAutomaticPaymentViewModelIsEnabledMessage.IsEnabledMessage(simpleName);
            int i3 = WakelockPlusApi + 7;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        super.onResume();
        RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModelIsEnabledMessage2 = IsEnabledMessage();
        String simpleName2 = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName2, "");
        rotativeLoanAutomaticPaymentViewModelIsEnabledMessage2.IsEnabledMessage(simpleName2);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onCreate(android.os.Bundle r12) {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentActivity.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentActivity.WakelockPlusApi = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L22
            super.onCreate(r12)
            android.view.LayoutInflater r12 = r11.getLayoutInflater()
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanAutomaticPaymentBinding r12 = br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanAutomaticPaymentBinding.IsEnabledMessageCompanion(r12)
            r11.ColorUtils = r12
            r1 = 1
            int r1 = r1 / r3
            if (r12 != 0) goto L40
            goto L31
        L22:
            super.onCreate(r12)
            android.view.LayoutInflater r12 = r11.getLayoutInflater()
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanAutomaticPaymentBinding r12 = br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanAutomaticPaymentBinding.IsEnabledMessageCompanion(r12)
            r11.ColorUtils = r12
            if (r12 != 0) goto L40
        L31:
            int r12 = br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentActivity.WakelockPlusApiCompanioncodec2
            int r12 = r12 + 95
            int r1 = r12 % 128
            br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentActivity.WakelockPlusApi = r1
            int r12 = r12 % r0
            java.lang.String r12 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r12)
            r12 = r2
        L40:
            androidx.constraintlayout.widget.ConstraintLayout r12 = r12.IsEnabledMessageCompanion()
            android.view.View r12 = (android.view.View) r12
            r11.setContentView(r12)
            r12 = 1
            java.lang.Object[] r6 = new java.lang.Object[r12]
            r6[r3] = r11
            java.lang.String r12 = "android.app.ActivityThread"
            java.lang.Class r12 = java.lang.Class.forName(r12)
            java.lang.String r1 = "currentApplication"
            java.lang.Class[] r4 = new java.lang.Class[r3]
            java.lang.reflect.Method r12 = r12.getMethod(r1, r4)
            r1 = r2
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.lang.Object r12 = r12.invoke(r2, r2)
            android.content.Context r12 = (android.content.Context) r12
            android.content.Context r12 = r12.getApplicationContext()
            android.content.res.Resources r12 = r12.getResources()
            r1 = 2131952944(0x7f130530, float:1.9542345E38)
            java.lang.String r12 = r12.getString(r1)
            r1 = 5
            java.lang.String r12 = r12.substring(r3, r1)
            int r12 = r12.codePointAt(r0)
            r0 = -296447736(0xffffffffee549108, float:-1.6446539E28)
            int r4 = r12 + r0
            int r7 = x.u.IsEnabledMessageCompanion()
            int r9 = x.u.IsEnabledMessageCompanion()
            int r5 = x.u.IsEnabledMessageCompanion()
            r10 = -985326919(0xffffffffc5451ab9, float:-3153.6702)
            r8 = 985326919(0x3abae547, float:0.0014259004)
            FlutterError(r4, r5, r6, r7, r8, r9, r10)
            r11.Messages_gKt()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentActivity.onCreate(android.os.Bundle):void");
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final RotativeLoanAutomaticPaymentActivity rotativeLoanAutomaticPaymentActivity = (RotativeLoanAutomaticPaymentActivity) objArr[0];
        int i = 2 % 2;
        ActivityRotativeLoanAutomaticPaymentBinding activityRotativeLoanAutomaticPaymentBinding = rotativeLoanAutomaticPaymentActivity.ColorUtils;
        if (activityRotativeLoanAutomaticPaymentBinding == null) {
            int i2 = WakelockPlusApi + 63;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApi + 3;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            activityRotativeLoanAutomaticPaymentBinding = null;
        }
        SomaToolbar somaToolbar = activityRotativeLoanAutomaticPaymentBinding.ArtificialStackFrames;
        somaToolbar.setTitle("");
        rotativeLoanAutomaticPaymentActivity.setSupportActionBar(somaToolbar);
        somaToolbar.setBackEnabled(rotativeLoanAutomaticPaymentActivity, true, ContextCompat.getDrawable(rotativeLoanAutomaticPaymentActivity, R.drawable.IsEnabledMessage));
        somaToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentActivity$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 41;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                RotativeLoanAutomaticPaymentActivity.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, view);
                int i9 = IsEnabledMessage + 85;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    throw null;
                }
            }
        });
        return null;
    }

    private static final void IsEnabledMessage(RotativeLoanAutomaticPaymentActivity rotativeLoanAutomaticPaymentActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 79;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentActivity, "");
        rotativeLoanAutomaticPaymentActivity.onBackPressed();
        int i4 = WakelockPlusApi + 5;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(RotativeLoanAutomaticPaymentActivity rotativeLoanAutomaticPaymentActivity, RotativeLoanAutomaticPaymentViewState rotativeLoanAutomaticPaymentViewState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentActivity, "");
            Intrinsics.checkNotNull(rotativeLoanAutomaticPaymentViewState);
            rotativeLoanAutomaticPaymentActivity.IsEnabledMessage(rotativeLoanAutomaticPaymentViewState);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentActivity, "");
        Intrinsics.checkNotNull(rotativeLoanAutomaticPaymentViewState);
        rotativeLoanAutomaticPaymentActivity.IsEnabledMessage(rotativeLoanAutomaticPaymentViewState);
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanioncodec2 + 17;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        RotativeLoanAutomaticPaymentViewModel rotativeLoanAutomaticPaymentViewModelIsEnabledMessage = IsEnabledMessage();
        int iIsEnabledMessageCompanion = SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion();
        LiveData liveData = (LiveData) RotativeLoanAutomaticPaymentViewModel.FlutterError(-1895144472, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{rotativeLoanAutomaticPaymentViewModelIsEnabledMessage}, 1895144473, iIsEnabledMessageCompanion, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
        RotativeLoanAutomaticPaymentActivity rotativeLoanAutomaticPaymentActivity = this;
        liveData.observe(rotativeLoanAutomaticPaymentActivity, new RotativeLoanAutomaticPaymentActivityKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 93;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    RotativeLoanAutomaticPaymentActivity.FlutterError(this.IsEnabledMessageCompanion, (RotativeLoanAutomaticPaymentViewState) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitFlutterError = RotativeLoanAutomaticPaymentActivity.FlutterError(this.IsEnabledMessageCompanion, (RotativeLoanAutomaticPaymentViewState) obj);
                int i4 = ColorUtils + 83;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        }));
        rotativeLoanAutomaticPaymentViewModelIsEnabledMessage.IsEnabledMessage().observe(rotativeLoanAutomaticPaymentActivity, new RotativeLoanAutomaticPaymentActivityKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentActivity$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 57;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) RotativeLoanAutomaticPaymentActivity.FlutterError(u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{this.ColorUtils, (RotativeLoanAutomaticPaymentEnablementState) obj}, u.IsEnabledMessageCompanion(), 591952851, u.IsEnabledMessageCompanion(), -591952846);
                int i5 = IsEnabledMessageCompanion + 101;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }));
        int i2 = WakelockPlusApi + 1;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit FlutterError(RotativeLoanAutomaticPaymentActivity rotativeLoanAutomaticPaymentActivity, RotativeLoanAutomaticPaymentEnablementState rotativeLoanAutomaticPaymentEnablementState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 41;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentActivity, "");
            Intrinsics.checkNotNull(rotativeLoanAutomaticPaymentEnablementState);
            rotativeLoanAutomaticPaymentActivity.ColorUtilsCompanion(rotativeLoanAutomaticPaymentEnablementState);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentActivity, "");
        Intrinsics.checkNotNull(rotativeLoanAutomaticPaymentEnablementState);
        rotativeLoanAutomaticPaymentActivity.ColorUtilsCompanion(rotativeLoanAutomaticPaymentEnablementState);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private final void IsEnabledMessage(RotativeLoanAutomaticPaymentViewState p0) {
        int i = 2 % 2;
        Object obj = null;
        if (p0 instanceof RotativeLoanAutomaticPaymentViewState.Loading) {
            int i2 = WakelockPlusApiCompanioncodec2 + 35;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0) {
                WakelockPlusApiCompanion();
                return;
            } else {
                WakelockPlusApiCompanion();
                throw null;
            }
        }
        if (!(p0 instanceof RotativeLoanAutomaticPaymentViewState.Success)) {
            if (!(p0 instanceof RotativeLoanAutomaticPaymentViewState.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            FlutterError(((RotativeLoanAutomaticPaymentViewState.Error) p0).FlutterError());
            return;
        }
        int i3 = WakelockPlusApiCompanioncodec2 + 123;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            FlutterError(u.IsEnabledMessageCompanion(), R.interpolator.FlutterError(), new Object[]{this, ((RotativeLoanAutomaticPaymentViewState.Success) p0).ColorUtilsCompanion()}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 871505358, 897239419, R.interpolator.FlutterError(), -897239417);
        } else {
            FlutterError(u.IsEnabledMessageCompanion(), R.interpolator.FlutterError(), new Object[]{this, ((RotativeLoanAutomaticPaymentViewState.Success) p0).ColorUtilsCompanion()}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 871505358, 897239419, R.interpolator.FlutterError(), -897239417);
            obj.hashCode();
            throw null;
        }
    }

    private final void ColorUtilsCompanion(RotativeLoanAutomaticPaymentEnablementState p0) {
        int i = 2 % 2;
        if (p0 instanceof RotativeLoanAutomaticPaymentEnablementState.Loading) {
            int i2 = WakelockPlusApiCompanioncodec2 + 107;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            ToggleMessage();
            return;
        }
        if (p0 instanceof RotativeLoanAutomaticPaymentEnablementState.Success) {
            RotativeLoanAutomaticPaymentEnablementState.Success success = (RotativeLoanAutomaticPaymentEnablementState.Success) p0;
            IsEnabledMessage(success.ColorUtilsCompanion(), success.IsEnabledMessageCompanion());
            int i4 = WakelockPlusApi + 51;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        if (!(p0 instanceof RotativeLoanAutomaticPaymentEnablementState.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        int i6 = WakelockPlusApiCompanioncodec2 + 5;
        WakelockPlusApi = i6 % 128;
        if (i6 % 2 == 0) {
            ToggleMessageCompanion();
        } else {
            ToggleMessageCompanion();
            int i7 = 56 / 0;
        }
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        ActivityRotativeLoanAutomaticPaymentBinding activityRotativeLoanAutomaticPaymentBinding = this.ColorUtils;
        if (activityRotativeLoanAutomaticPaymentBinding == null) {
            int i2 = WakelockPlusApi + 53;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanAutomaticPaymentBinding = null;
        }
        SomaProgressView somaProgressView = activityRotativeLoanAutomaticPaymentBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
        int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{somaProgressView}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils);
        ConstraintLayout constraintLayoutColorUtilsCompanion = activityRotativeLoanAutomaticPaymentBinding.ColorUtils.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        ExtentionsKt.IsEnabledMessage(constraintLayoutColorUtilsCompanion);
        NestedScrollView nestedScrollView = activityRotativeLoanAutomaticPaymentBinding.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "");
        ExtentionsKt.IsEnabledMessage(nestedScrollView);
        int i4 = WakelockPlusApiCompanioncodec2 + 93;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 19 / 0;
        }
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2;
        int i3 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1 wakelockPlusApiCompanionExternalSyntheticLambda1 = new WakelockPlusApiCompanionExternalSyntheticLambda1();
        char[] cArr2 = new char[cArr.length];
        int i4 = 0;
        wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion = 0;
        char[] cArr3 = new char[2];
        int i5 = $10 + 81;
        $11 = i5 % 128;
        int i6 = i5 % 2;
        while (wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion < cArr.length) {
            int i7 = $10 + 91;
            $11 = i7 % 128;
            int i8 = 58224;
            if (i7 % 2 == 0) {
                cArr3[i4] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
                cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
                i2 = 1;
            } else {
                cArr3[i4] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
                cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1];
                i2 = i4;
            }
            while (i2 < 16) {
                int i9 = $11 + 7;
                $10 = i9 % 128;
                int i10 = i9 % 2;
                char c = cArr3[1];
                char c2 = cArr3[i4];
                char[] cArr4 = cArr3;
                try {
                    Object[] objArr2 = {Integer.valueOf(c), Integer.valueOf((c2 + i8) ^ ((c2 << 4) + ((char) (((long) WakelockPlusApiCompanion) ^ 4302155562274205189L)))), Integer.valueOf(c2 >>> 5), Integer.valueOf(Messages_gKt)};
                    Object objColorUtils = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils == null) {
                        byte b = (byte) 0;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.indexOf("", ""), 906 - MotionEvent.axisFromString(""), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 37, 418503545, false, $$e(b, b2, b2), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    char cCharValue = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    cArr4[1] = cCharValue;
                    Object[] objArr3 = {Integer.valueOf(cArr4[0]), Integer.valueOf((cCharValue + i8) ^ ((cCharValue << 4) + ((char) (((long) ToggleMessageCompanion) ^ 4302155562274205189L)))), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(ToggleMessage)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getEdgeSlop() >> 16), (ViewConfiguration.getPressedStateDuration() >> 16) + 907, (ViewConfiguration.getTapTimeout() >> 16) + 37, 418503545, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[0] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                    i8 -= 40503;
                    i2++;
                    int i11 = $11 + 17;
                    $10 = i11 % 128;
                    int i12 = i11 % 2;
                    cArr3 = cArr4;
                    i4 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            char[] cArr5 = cArr3;
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion] = cArr5[0];
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1] = cArr5[1];
            Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda1, wakelockPlusApiCompanionExternalSyntheticLambda1};
            Object objColorUtils3 = ICustomTabsService.ColorUtils(2009783849);
            if (objColorUtils3 == null) {
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - MotionEvent.axisFromString("")), 47 - (ViewConfiguration.getJumpTapTimeout() >> 16), KeyEvent.keyCodeFromString("") + 27, -1938209811, false, "l", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils3).invoke(null, objArr4);
            int i13 = $11 + 81;
            $10 = i13 % 128;
            int i14 = i13 % 2;
            cArr3 = cArr5;
            i4 = 0;
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RotativeLoanAutomaticPaymentActivity rotativeLoanAutomaticPaymentActivity = (RotativeLoanAutomaticPaymentActivity) objArr[0];
        RotativeLoanAutomaticPaymentModel rotativeLoanAutomaticPaymentModel = (RotativeLoanAutomaticPaymentModel) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 87;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ActivityRotativeLoanAutomaticPaymentBinding activityRotativeLoanAutomaticPaymentBinding = rotativeLoanAutomaticPaymentActivity.ColorUtils;
        if (activityRotativeLoanAutomaticPaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApiCompanioncodec2 + 41;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            activityRotativeLoanAutomaticPaymentBinding = null;
        }
        SomaProgressView somaProgressView = activityRotativeLoanAutomaticPaymentBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
        ExtentionsKt.IsEnabledMessage(somaProgressView);
        NestedScrollView nestedScrollView = activityRotativeLoanAutomaticPaymentBinding.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "");
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{nestedScrollView}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, DigestSignatureSpi.SHA512_256.ColorUtils());
        activityRotativeLoanAutomaticPaymentBinding.ArtificialStackFrames.setTitle(rotativeLoanAutomaticPaymentModel.getNavigationTitle());
        SomaTextView somaTextView = activityRotativeLoanAutomaticPaymentBinding.WakelockPlusApi;
        somaTextView.setText(rotativeLoanAutomaticPaymentModel.getTitle());
        Intrinsics.checkNotNull(somaTextView);
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaTextView, true, false, null, 6);
        activityRotativeLoanAutomaticPaymentBinding.WakelockPlusApiCompanion.setText(rotativeLoanAutomaticPaymentModel.getSubtitle());
        rotativeLoanAutomaticPaymentActivity.ColorUtils(rotativeLoanAutomaticPaymentModel.getToggle());
        rotativeLoanAutomaticPaymentActivity.IsEnabledMessage(rotativeLoanAutomaticPaymentModel.getInfo());
        return null;
    }

    private final void ColorUtils(RotativeLoanAutomaticPaymentModel.Toggle p0) {
        int i = 2 % 2;
        final ActivityRotativeLoanAutomaticPaymentBinding activityRotativeLoanAutomaticPaymentBinding = this.ColorUtils;
        if (activityRotativeLoanAutomaticPaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = WakelockPlusApi + 29;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            activityRotativeLoanAutomaticPaymentBinding = null;
        }
        SomaCell somaCell = activityRotativeLoanAutomaticPaymentBinding.ToggleMessageCompanion;
        somaCell.setSomaCellVO(new SomaCellVO(p0.getTitle(), p0.getSubtitle(), null, false, null, null, null, 124, null));
        somaCell.setCurrentState(StateComponent.State.ColorUtilsCompanion);
        somaCell.IsEnabledMessageCompanion();
        somaCell.setImportantForAccessibility(1);
        Intrinsics.checkNotNull(somaCell);
        String title = p0.getTitle();
        String subtitle = p0.getSubtitle();
        StringBuilder sb = new StringBuilder();
        sb.append(title);
        sb.append(subtitle);
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaCell, false, false, sb.toString(), 3);
        SomaSwitch somaSwitch = activityRotativeLoanAutomaticPaymentBinding.WakelockPlusApiCompanionExternalSyntheticLambda1;
        somaSwitch.setChecked(p0.isEnabled());
        somaSwitch.setOnTouchListener(new View.OnTouchListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentActivity$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 105;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return ((Boolean) RotativeLoanAutomaticPaymentActivity.FlutterError(u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{this.FlutterError, activityRotativeLoanAutomaticPaymentBinding}, u.IsEnabledMessageCompanion(), 383748669, u.IsEnabledMessageCompanion(), -383748666)).booleanValue();
                }
                ((Boolean) RotativeLoanAutomaticPaymentActivity.FlutterError(u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{this.FlutterError, activityRotativeLoanAutomaticPaymentBinding}, u.IsEnabledMessageCompanion(), 383748669, u.IsEnabledMessageCompanion(), -383748666)).booleanValue();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i4 = WakelockPlusApiCompanioncodec2 + 1;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 89 / 0;
        }
    }

    private static final boolean IsEnabledMessageCompanion(RotativeLoanAutomaticPaymentActivity rotativeLoanAutomaticPaymentActivity, ActivityRotativeLoanAutomaticPaymentBinding activityRotativeLoanAutomaticPaymentBinding) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentActivity, "");
        Intrinsics.checkNotNullParameter(activityRotativeLoanAutomaticPaymentBinding, "");
        rotativeLoanAutomaticPaymentActivity.IsEnabledMessage().FlutterError(activityRotativeLoanAutomaticPaymentBinding.WakelockPlusApiCompanionExternalSyntheticLambda1.isChecked());
        int i4 = WakelockPlusApiCompanioncodec2 + 79;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage(br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanAutomaticPaymentModel.Info r25) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.automaticpayment.RotativeLoanAutomaticPaymentActivity.IsEnabledMessage(br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanAutomaticPaymentModel$Info):void");
    }

    private final void FlutterError(NetworkErrorType p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 67;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ActivityRotativeLoanAutomaticPaymentBinding activityRotativeLoanAutomaticPaymentBinding = this.ColorUtils;
        if (activityRotativeLoanAutomaticPaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanAutomaticPaymentBinding = null;
        }
        SomaProgressView somaProgressView = activityRotativeLoanAutomaticPaymentBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
        ExtentionsKt.IsEnabledMessage(somaProgressView);
        CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding = activityRotativeLoanAutomaticPaymentBinding.ColorUtils;
        ConstraintLayout constraintLayoutColorUtilsCompanion = creditNetworkCommonErrorViewBinding.ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtilsCompanion, "");
        int iColorUtils = DigestSignatureSpi.SHA512_256.ColorUtils();
        ExtentionsKt.FlutterError(DigestSignatureSpi.SHA512_256.ColorUtils(), new Object[]{constraintLayoutColorUtilsCompanion}, DigestSignatureSpi.SHA512_256.ColorUtils(), 949218577, DigestSignatureSpi.SHA512_256.ColorUtils(), -949218576, iColorUtils);
        Intrinsics.checkNotNull(creditNetworkCommonErrorViewBinding);
        ErrorViewExtKt.ColorUtilsCompanion(creditNetworkCommonErrorViewBinding, p0, new RotativeLoanAutomaticPaymentActivity$handleError$1$1$1(IsEnabledMessage()));
        int i4 = WakelockPlusApiCompanioncodec2 + 99;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        SomaOverlayLoadingAlert.Companion companion = SomaOverlayLoadingAlert.INSTANCE;
        String string = getString(br.com.xpinc.credit.rotativeloan.R.string.Messages_gKt);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaOverlayLoadingAlert somaOverlayLoadingAlertColorUtils = SomaOverlayLoadingAlert.Companion.ColorUtils(this, string, br.com.xpinc.credit.rotativeloan.R.drawable.ColorUtilsCompanion, SomaAlert.Gravity.Type.ColorUtils, true);
        this.IsEnabledMessage = somaOverlayLoadingAlertColorUtils;
        if (somaOverlayLoadingAlertColorUtils == null) {
            int i2 = WakelockPlusApi + 113;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaOverlayLoadingAlertColorUtils = null;
        }
        somaOverlayLoadingAlertColorUtils.show(getSupportFragmentManager(), "SomaOverlayLoadingAlert");
        int i4 = WakelockPlusApiCompanioncodec2 + 99;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void IsEnabledMessage(RotativeLoanAutomaticPaymentEnablementModel p0, String p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 109;
        WakelockPlusApi = i2 % 128;
        ActivityRotativeLoanAutomaticPaymentBinding activityRotativeLoanAutomaticPaymentBinding = null;
        if (i2 % 2 != 0) {
            activityRotativeLoanAutomaticPaymentBinding.hashCode();
            throw null;
        }
        SomaOverlayLoadingAlert somaOverlayLoadingAlert = this.IsEnabledMessage;
        if (somaOverlayLoadingAlert == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaOverlayLoadingAlert = null;
        }
        somaOverlayLoadingAlert.dismiss();
        SomaAlert.Companion companion = SomaAlert.INSTANCE;
        SomaAlert.Companion.IsEnabledMessage(this, null, p0.getMessage(), SomaAlert.Mode.Type.IsEnabledMessageCompanion, null, 0L, false, 114).show();
        ActivityRotativeLoanAutomaticPaymentBinding activityRotativeLoanAutomaticPaymentBinding2 = this.ColorUtils;
        if (activityRotativeLoanAutomaticPaymentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanAutomaticPaymentBinding2 = null;
        }
        SomaCell somaCell = activityRotativeLoanAutomaticPaymentBinding2.ToggleMessageCompanion;
        somaCell.setSomaCellVO(new SomaCellVO(p1, p0.getStatus(), null, false, null, null, null, 124, null));
        somaCell.setCurrentState(StateComponent.State.ColorUtilsCompanion);
        somaCell.IsEnabledMessageCompanion();
        ActivityRotativeLoanAutomaticPaymentBinding activityRotativeLoanAutomaticPaymentBinding3 = this.ColorUtils;
        if (activityRotativeLoanAutomaticPaymentBinding3 == null) {
            int i3 = WakelockPlusApiCompanioncodec2 + 35;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityRotativeLoanAutomaticPaymentBinding = activityRotativeLoanAutomaticPaymentBinding3;
        }
        activityRotativeLoanAutomaticPaymentBinding.WakelockPlusApiCompanionExternalSyntheticLambda1.setChecked(p0.isEnabled());
        int i5 = WakelockPlusApiCompanioncodec2 + 11;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 63 / 0;
        }
    }

    private final void ToggleMessageCompanion() {
        String string;
        int i = 2 % 2;
        SomaOverlayLoadingAlert somaOverlayLoadingAlert = this.IsEnabledMessage;
        Object obj = null;
        if (somaOverlayLoadingAlert == null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 107;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            somaOverlayLoadingAlert = null;
        }
        somaOverlayLoadingAlert.dismiss();
        SomaAlert.Companion companion = SomaAlert.INSTANCE;
        RotativeLoanAutomaticPaymentActivity rotativeLoanAutomaticPaymentActivity = this;
        ActivityRotativeLoanAutomaticPaymentBinding activityRotativeLoanAutomaticPaymentBinding = this.ColorUtils;
        if (activityRotativeLoanAutomaticPaymentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanAutomaticPaymentBinding = null;
        }
        if (activityRotativeLoanAutomaticPaymentBinding.WakelockPlusApiCompanionExternalSyntheticLambda1.isChecked()) {
            int i3 = WakelockPlusApi + 57;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            if (i3 % 2 == 0) {
                getString(br.com.xpinc.credit.rotativeloan.R.string.ToggleMessageCompanion);
                throw null;
            }
            string = getString(br.com.xpinc.credit.rotativeloan.R.string.ToggleMessageCompanion);
        } else {
            string = getString(br.com.xpinc.credit.rotativeloan.R.string.WakelockPlusApiCompanion);
        }
        String str = string;
        Intrinsics.checkNotNull(str);
        SomaAlert.Companion.IsEnabledMessage(rotativeLoanAutomaticPaymentActivity, null, str, SomaAlert.Mode.Type.ColorUtilsCompanion, null, 0L, false, 114).show();
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        char c2;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cIndexOf = (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1);
            int defaultSize = 872 - View.getDefaultSize(0, 0);
            int iAlpha = Color.alpha(0) + 35;
            byte b = $$a[15];
            Object[] objArr2 = new Object[1];
            a(b, r1[23], b, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, defaultSize, iAlpha, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, new char[]{10152, 58981, 26735, 57565, 27960, 10646, 37287, 34637, 31633, 5904, 15021, 64639, 57278, 5616, 36155, 45943, 54292, 54941, 46899, 64688, 18285, 47463}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_sym_shortcut_label).substring(0, 4).length() + 11, new char[]{21092, 64301, 52220, 36232, 58688, 56131, 52522, 53143, 23273, 2733, 22397, 46856, 7695, 52101, 4928, 39349}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c3 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
            int jumpTapTimeout = 872 - (ViewConfiguration.getJumpTapTimeout() >> 16);
            int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 35;
            byte[] bArr = $$a;
            byte b2 = bArr[18];
            byte b3 = bArr[15];
            Object[] objArr5 = new Object[1];
            a(b2, b3, (byte) (b3 | 8), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c3, jumpTapTimeout, packedPositionGroup, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i4 = WakelockPlusApiCompanioncodec2 + 77;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c4 = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                int i6 = 873 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                int i7 = 36 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[11], bArr2[18], bArr2[34], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c4, i6, i7, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i8 = ((int[]) objArr7[2])[0];
            int i9 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i10 = (((987554932 | r0) * (-658)) - 1769134012) + (((~(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().getLayoutDirection() | 399410920)) | 672161812) * 658) + 233105630;
            int i11 = (i10 << 13) ^ i10;
            int i12 = i11 ^ (i11 >>> 17);
            ((int[]) objArr[0])[0] = i12 ^ (i12 << 5);
            c2 = 3;
            c = 2;
        } else {
            Object[] objArr8 = new Object[1];
            b(16 - View.resolveSizeAndState(0, 0, 0), new char[]{16577, 29769, 22715, 23310, 10014, 43275, 10152, 58981, 20430, 64388, 64297, 15729, 11568, 60311, 46700, 59990}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 15, new char[]{28755, 61283, 8113, 2165, 56107, 64434, 59810, 23625, 43071, 59887, 17379, 41935, 36741, 33995, 55877, 52665}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-155074590};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getScrollDefaultDelay() >> 16), Color.red(0) + 1188, 33 - (ViewConfiguration.getJumpTapTimeout() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 233105630, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                    int iGreen = Color.green(0) + 872;
                    int iArgb = Color.argb(0, 0, 0, 0) + 35;
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[11], bArr3[18], bArr3[34], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, iGreen, iArgb, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), 1090 - Color.green(0), 51 - Process.getGidForName("")), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char capsMode = (char) TextUtils.getCapsMode("", 0, 0);
                    int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 873;
                    int iRed = 35 - Color.red(0);
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[11], bArr4[18], bArr4[34], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(capsMode, bitsPerPixel, iRed, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_no_selection_description).substring(0, 1).length() + 21, new char[]{10152, 58981, 26735, 57565, 27960, 10646, 37287, 34637, 31633, 5904, 15021, 64639, 57278, 5616, 36155, 45943, 54292, 54941, 46899, 64688, 18285, 47463}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.biometric_prompt_message).substring(0, 4).length() + 11, new char[]{21092, 64301, 52220, 36232, 58688, 56131, 52522, 53143, 23273, 2733, 22397, 46856, 7695, 52101, 4928, 39349}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
                        int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 872;
                        int iNormalizeMetaState = 35 - KeyEvent.normalizeMetaState(0);
                        byte[] bArr5 = $$a;
                        byte b4 = bArr5[18];
                        byte b5 = bArr5[15];
                        Object[] objArr16 = new Object[1];
                        a(b4, b5, (byte) (b5 | 8), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionType, longPressTimeout, iNormalizeMetaState, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char size = (char) View.MeasureSpec.getSize(0);
                        int packedPositionType2 = ExpandableListView.getPackedPositionType(0L) + 872;
                        int i13 = 35 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                        byte b6 = $$a[15];
                        Object[] objArr17 = new Object[1];
                        a(b6, r1[23], b6, objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(size, packedPositionType2, i13, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i14 = WakelockPlusApi + 37;
                    WakelockPlusApiCompanioncodec2 = i14 % 128;
                    c = 2;
                    int i15 = i14 % 2;
                    c2 = 3;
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
        int i16 = ((int[]) objArr[c2])[0];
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
            int iMyPid = Process.myPid();
            int i21 = ~iMyPid;
            int i22 = ~((-330166895) | i21);
            int i23 = ~((-825423639) | iMyPid);
            int i24 = i18 + (-1884001784) + ((i22 | i23) * 1150) + (((~(825423638 | i21)) | i23) * (-575)) + (((~(iMyPid | (-330166895))) | (~(i21 | 330166894))) * 575);
            int i25 = (i24 << 13) ^ i24;
            int i26 = i25 ^ (i25 >>> 17);
            ((int[]) objArr18[0])[0] = i26 ^ (i26 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr2 = (String[]) objArr[1];
        if (strArr2 != null) {
            int i27 = 0;
            while (i27 < strArr2.length) {
                int i28 = WakelockPlusApiCompanioncodec2 + 107;
                WakelockPlusApi = i28 % 128;
                if (i28 % 2 != 0) {
                    arrayList.add(strArr2[i27]);
                    i27 += 12;
                } else {
                    arrayList.add(strArr2[i27]);
                    i27++;
                }
            }
        }
        int[] iArr = new int[i17];
        int i29 = i17 - 1;
        iArr[i29] = 1;
        Toast.makeText((Context) null, iArr[((i17 * i29) % 2) - 1], 1).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i30 = ((int[]) objArr[0])[0];
        int i31 = ((int[]) objArr[2])[0];
        int i32 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        int i33 = i30 + 1038010088 + ((~((~elapsedCpuTime) | (-303349857))) * 433) + (((~((-766122261) | elapsedCpuTime)) | (-389468273)) * (-433)) + (((~(elapsedCpuTime | (-389468273))) | (-1069472117)) * 433);
        int i34 = (i33 << 13) ^ i33;
        int i35 = i34 ^ (i34 >>> 17);
        ((int[]) objArr19[0])[0] = i35 ^ (i35 << 5);
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        RotativeLoanAutomaticPaymentActivity rotativeLoanAutomaticPaymentActivity = (RotativeLoanAutomaticPaymentActivity) objArr[0];
        RotativeLoanAutomaticPaymentEnablementState rotativeLoanAutomaticPaymentEnablementState = (RotativeLoanAutomaticPaymentEnablementState) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 43;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError(rotativeLoanAutomaticPaymentActivity, rotativeLoanAutomaticPaymentEnablementState);
            obj.hashCode();
            throw null;
        }
        Unit unitFlutterError = FlutterError(rotativeLoanAutomaticPaymentActivity, rotativeLoanAutomaticPaymentEnablementState);
        int i3 = WakelockPlusApi + 91;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            return unitFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        RotativeLoanAutomaticPaymentActivity rotativeLoanAutomaticPaymentActivity = (RotativeLoanAutomaticPaymentActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(rotativeLoanAutomaticPaymentActivity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanioncodec2 + 95;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 88 / 0;
            }
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        RotativeLoanAutomaticPaymentActivity rotativeLoanAutomaticPaymentActivity = (RotativeLoanAutomaticPaymentActivity) objArr[0];
        ActivityRotativeLoanAutomaticPaymentBinding activityRotativeLoanAutomaticPaymentBinding = (ActivityRotativeLoanAutomaticPaymentBinding) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 77;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return Boolean.valueOf(IsEnabledMessageCompanion(rotativeLoanAutomaticPaymentActivity, activityRotativeLoanAutomaticPaymentBinding));
        }
        IsEnabledMessageCompanion(rotativeLoanAutomaticPaymentActivity, activityRotativeLoanAutomaticPaymentBinding);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static void IsEnabledMessageCompanion() {
        ToggleMessageCompanion = (char) 19984;
        ToggleMessage = (char) 48233;
        WakelockPlusApiCompanion = (char) 26307;
        Messages_gKt = (char) 47489;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = WakelockPlusApi + 63;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            int i4 = 12 / 0;
        }
    }

    private final void WakelockPlusApi() {
        FlutterError((-296447736) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_range_picker_title).substring(0, 5).codePointAt(2), u.IsEnabledMessageCompanion(), new Object[]{this}, u.IsEnabledMessageCompanion(), 985326919, u.IsEnabledMessageCompanion(), -985326919);
    }

    private final void ColorUtils(RotativeLoanAutomaticPaymentModel p0) {
        FlutterError(u.IsEnabledMessageCompanion(), R.interpolator.FlutterError(), new Object[]{this, p0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 871505358, 897239419, R.interpolator.FlutterError(), -897239417);
    }

    private final RotativeLoanAutomaticPaymentAdapter FlutterError() {
        return (RotativeLoanAutomaticPaymentAdapter) FlutterError(R.interpolator.FlutterError(), 1012820789 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_input_invalid_for_pattern).substring(26, 27).codePointAt(0), new Object[]{this}, R.interpolator.FlutterError(), 484594340, R.interpolator.FlutterError(), -484594339);
    }

    public static /* synthetic */ RotativeLoanAutomaticPaymentAdapter ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanAutomaticPaymentAdapter rotativeLoanAutomaticPaymentAdapterColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 85 / 0;
        }
        return rotativeLoanAutomaticPaymentAdapterColorUtilsCompanion;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(RotativeLoanAutomaticPaymentActivity rotativeLoanAutomaticPaymentActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 87;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{rotativeLoanAutomaticPaymentActivity, view}, u.IsEnabledMessageCompanion(), 15813562, u.IsEnabledMessageCompanion(), -15813558);
        int i4 = WakelockPlusApi + 31;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit FlutterError(RotativeLoanAutomaticPaymentActivity rotativeLoanAutomaticPaymentActivity, RotativeLoanAutomaticPaymentViewState rotativeLoanAutomaticPaymentViewState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(rotativeLoanAutomaticPaymentActivity, rotativeLoanAutomaticPaymentViewState);
        int i4 = WakelockPlusApiCompanioncodec2 + 103;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(RotativeLoanAutomaticPaymentActivity rotativeLoanAutomaticPaymentActivity, RotativeLoanAutomaticPaymentEnablementState rotativeLoanAutomaticPaymentEnablementState) {
        return (Unit) FlutterError(u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{rotativeLoanAutomaticPaymentActivity, rotativeLoanAutomaticPaymentEnablementState}, u.IsEnabledMessageCompanion(), 591952851, u.IsEnabledMessageCompanion(), -591952846);
    }
}
