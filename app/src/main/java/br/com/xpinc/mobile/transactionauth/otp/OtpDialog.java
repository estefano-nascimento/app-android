package br.com.xpinc.mobile.transactionauth.otp;

import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import br.com.xpinc.mobile.soma.transactionauth.R;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.xpinc.soma.alerts.SomaAlert;
import com.xpinc.soma.alerts.SomaLoadingAlertView;
import com.xpinc.soma.alerts.SomaOverlayLoadingAlert;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000  2\u00020\u0001:\u0001 B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0013\u001a\u00020\u000eH\u0002J\b\u0010\u0014\u001a\u00020\u000eH\u0002J\b\u0010\u0015\u001a\u00020\u000eH\u0002J \u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00182\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rJ\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0018\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u000eH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lbr/com/xpinc/mobile/transactionauth/otp/OtpDialog;", "Landroidx/lifecycle/LifecycleEventObserver;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "delay", "", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;J)V", "getActivity", "()Landroidx/appcompat/app/AppCompatActivity;", "getDelay", "()J", "finishCallback", "Lkotlin/Function0;", "", "dialog", "Lcom/xpinc/soma/alerts/SomaOverlayLoadingAlert;", "timer", "Landroid/os/CountDownTimer;", "createDialog", "applyMargins", "createTimer", "showAndCall", "supportFragmentManager", "Landroidx/fragment/app/FragmentManager;", "present", "onStateChanged", "source", "Landroidx/lifecycle/LifecycleOwner;", "event", "Landroidx/lifecycle/Lifecycle$Event;", "dispose", "Companion", "transactionauth_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OtpDialog implements LifecycleEventObserver {
    public static final Companion IsEnabledMessage = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    private final long ColorUtils;
    private Function0<Unit> ColorUtilsCompanion;
    private SomaOverlayLoadingAlert FlutterError;
    private final AppCompatActivity IsEnabledMessageCompanion;
    private CountDownTimer WakelockPlusApi;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~((~i) | i7);
        int i9 = ~i6;
        int i10 = i8 | (~(i9 | i)) | (~(i2 | i));
        int i11 = i7 | i;
        int i12 = i9 | i11;
        int i13 = i2 + i + i5 + ((-1542968645) * i4) + (1789173782 * i3);
        int i14 = i13 * i13;
        int i15 = (1553370224 * i2) + 752877568 + ((-368479342) * i) + (i10 * 1186558865) + (1921849566 * i11) + (1186558865 * i12) + ((-1555038208) * i5) + (1802502144 * i4) + (148897792 * i3) + (289275904 * i14);
        int i16 = (i2 * (-930071408)) + 1959937684 + (i * (-930070194)) + (i10 * 607) + (i11 * (-1214)) + (i12 * 607) + (i5 * (-930070801)) + (i4 * 1059663509) + (i3 * (-1428764534)) + (i14 * 484573184);
        if (i15 + (i16 * i16 * 411172864) != 1) {
            return ColorUtilsCompanion(objArr);
        }
        OtpDialog otpDialog = (OtpDialog) objArr[0];
        int i17 = 2 % 2;
        int i18 = ToggleMessageCompanion;
        int i19 = i18 + 77;
        WakelockPlusApiCompanion = i19 % 128;
        int i20 = i19 % 2;
        SomaOverlayLoadingAlert somaOverlayLoadingAlert = otpDialog.FlutterError;
        int i21 = i18 + 89;
        WakelockPlusApiCompanion = i21 % 128;
        int i22 = i21 % 2;
        return somaOverlayLoadingAlert;
    }

    public OtpDialog(AppCompatActivity appCompatActivity, long j) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "");
        this.IsEnabledMessageCompanion = appCompatActivity;
        this.ColorUtils = j;
        FlutterError();
        ColorUtilsCompanion();
        IsEnabledMessage();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OtpDialog(AppCompatActivity appCompatActivity, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ToggleMessageCompanion;
            int i3 = i2 + 17;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = i2 + 63;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 5 / 3;
            } else {
                int i6 = 2 % 2;
            }
            j = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
        }
        this(appCompatActivity, j);
    }

    public static final /* synthetic */ Function0 ColorUtils(OtpDialog otpDialog) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 29;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        Function0<Unit> function0 = otpDialog.ColorUtilsCompanion;
        int i5 = i2 + 51;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 7 / 0;
        }
        return function0;
    }

    public static final /* synthetic */ void IsEnabledMessage(OtpDialog otpDialog) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        otpDialog.ColorUtils();
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 53;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/transactionauth/otp/OtpDialog$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaOverlayLoadingAlert.Companion companion = SomaOverlayLoadingAlert.INSTANCE;
        AppCompatActivity appCompatActivity = this.IsEnabledMessageCompanion;
        AppCompatActivity appCompatActivity2 = appCompatActivity;
        String string = appCompatActivity.getString(R.string.FlutterError);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaOverlayLoadingAlert somaOverlayLoadingAlertColorUtils = SomaOverlayLoadingAlert.Companion.ColorUtils(appCompatActivity2, string, R.drawable.IsEnabledMessageCompanion, SomaAlert.Gravity.Type.FlutterError, false);
        this.FlutterError = somaOverlayLoadingAlertColorUtils;
        somaOverlayLoadingAlertColorUtils.setCancelable(false);
        int i4 = WakelockPlusApiCompanion + 41;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtilsCompanion() {
        SomaAlert somaAlert;
        int i = 2 % 2;
        SomaOverlayLoadingAlert somaOverlayLoadingAlert = this.FlutterError;
        ViewGroup.LayoutParams layoutParams = null;
        View view = (somaOverlayLoadingAlert == null || (somaAlert = somaOverlayLoadingAlert.ColorUtilsCompanion) == null) ? null : somaAlert.getView();
        int iColorUtils = (int) (ContextExtensionKt.ColorUtils(this.IsEnabledMessageCompanion, R.attr.ColorUtils) - ContextExtensionKt.ColorUtils(this.IsEnabledMessageCompanion, R.attr.ColorUtilsCompanion));
        if (view != null) {
            int i2 = ToggleMessageCompanion + 125;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            layoutParams = view.getLayoutParams();
            int i4 = ToggleMessageCompanion + 39;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        Intrinsics.checkNotNull(layoutParams, "");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(iColorUtils, iColorUtils, iColorUtils, iColorUtils);
        view.setLayoutParams(marginLayoutParams);
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        final long j = this.ColorUtils;
        this.WakelockPlusApi = new CountDownTimer(j) { // from class: br.com.xpinc.mobile.transactionauth.otp.OtpDialog$createTimer$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.os.CountDownTimer
            public final void onTick(long p0) {
                int i2 = 2 % 2;
                SomaOverlayLoadingAlert somaOverlayLoadingAlert = (SomaOverlayLoadingAlert) OtpDialog.ColorUtils(-1813093216, 1813093217, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this.IsEnabledMessageCompanion}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
                Object obj = null;
                if (somaOverlayLoadingAlert != null) {
                    int i3 = IsEnabledMessage + 1;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    int iIsEnabledMessageCompanion = (int) ((((this.IsEnabledMessageCompanion.IsEnabledMessageCompanion() - 300) - p0) * 100) / (this.IsEnabledMessageCompanion.IsEnabledMessageCompanion() - 300));
                    somaOverlayLoadingAlert.IsEnabledMessageCompanion = iIsEnabledMessageCompanion;
                    SomaAlert somaAlert = somaOverlayLoadingAlert.ColorUtilsCompanion;
                    if (somaAlert != null) {
                        int i5 = ColorUtils + 83;
                        IsEnabledMessage = i5 % 128;
                        int i6 = i5 % 2;
                        somaAlert.FlutterError = iIsEnabledMessageCompanion;
                        ViewGroup viewGroup = somaAlert.IsEnabledMessageCompanion;
                        SomaLoadingAlertView somaLoadingAlertView = !(viewGroup instanceof SomaLoadingAlertView) ? null : (SomaLoadingAlertView) viewGroup;
                        if (somaLoadingAlertView != null) {
                            int i7 = ColorUtils + 101;
                            IsEnabledMessage = i7 % 128;
                            if (i7 % 2 != 0) {
                                somaLoadingAlertView.setProgress(iIsEnabledMessageCompanion);
                                throw null;
                            }
                            somaLoadingAlertView.setProgress(iIsEnabledMessageCompanion);
                        }
                    }
                }
                int i8 = IsEnabledMessage + 67;
                ColorUtils = i8 % 128;
                if (i8 % 2 != 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 23;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                OtpDialog.IsEnabledMessage(this.IsEnabledMessageCompanion);
                Function0 function0ColorUtils = OtpDialog.ColorUtils(this.IsEnabledMessageCompanion);
                if (function0ColorUtils != null) {
                    function0ColorUtils.invoke();
                    int i5 = IsEnabledMessage + 91;
                    ColorUtils = i5 % 128;
                    if (i5 % 2 == 0) {
                        int i6 = 3 % 5;
                    }
                }
            }
        };
        int i2 = ToggleMessageCompanion + 43;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(OtpDialog otpDialog, FragmentManager fragmentManager) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = ErrorTypeConstructor.ColorUtils();
        int iColorUtils2 = ErrorTypeConstructor.ColorUtils();
        ColorUtils(740591608, -740591608, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{otpDialog, fragmentManager, null}, iColorUtils2, iColorUtils);
        int i4 = WakelockPlusApiCompanion + 47;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 34 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        OtpDialog otpDialog = (OtpDialog) objArr[0];
        FragmentManager fragmentManager = (FragmentManager) objArr[1];
        Function0<Unit> function0 = (Function0) objArr[2];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        otpDialog.ColorUtilsCompanion = function0;
        SomaOverlayLoadingAlert somaOverlayLoadingAlert = otpDialog.FlutterError;
        if (somaOverlayLoadingAlert != null) {
            int i4 = ToggleMessageCompanion + 91;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0 ? somaOverlayLoadingAlert.isAdded() : somaOverlayLoadingAlert.isAdded()) {
                otpDialog.ColorUtils();
                otpDialog.FlutterError();
            }
        }
        otpDialog.FlutterError(fragmentManager);
        int i5 = WakelockPlusApiCompanion + 37;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    private final void FlutterError(FragmentManager fragmentManager) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 87;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaOverlayLoadingAlert somaOverlayLoadingAlert = this.FlutterError;
        if (somaOverlayLoadingAlert != null) {
            somaOverlayLoadingAlert.showNow(fragmentManager, "dialog_tag");
            int i4 = ToggleMessageCompanion + 101;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        this.IsEnabledMessageCompanion.getLifecycle().addObserver(this);
        CountDownTimer countDownTimer = this.WakelockPlusApi;
        if (countDownTimer == null) {
            int i6 = WakelockPlusApiCompanion + 43;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            Object obj = null;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i7 == 0) {
                obj.hashCode();
                throw null;
            }
            countDownTimer = null;
        }
        countDownTimer.start();
    }

    @Override // androidx.view.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 15;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(source, "");
            Intrinsics.checkNotNullParameter(event, "");
            Lifecycle.Event event2 = Lifecycle.Event.ON_PAUSE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(source, "");
        Intrinsics.checkNotNullParameter(event, "");
        if (event == Lifecycle.Event.ON_PAUSE || event == Lifecycle.Event.ON_DESTROY) {
            ColorUtils();
        }
        int i3 = ToggleMessageCompanion + 121;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        CountDownTimer countDownTimer = this.WakelockPlusApi;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            countDownTimer = null;
        }
        countDownTimer.cancel();
        SomaOverlayLoadingAlert somaOverlayLoadingAlert = this.FlutterError;
        if (somaOverlayLoadingAlert != null) {
            somaOverlayLoadingAlert.dismiss();
            int i2 = ToggleMessageCompanion + 67;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        this.IsEnabledMessageCompanion.getLifecycle().removeObserver(this);
        int i4 = ToggleMessageCompanion + 71;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void IsEnabledMessageCompanion(FragmentManager fragmentManager, Function0<Unit> function0) {
        int iColorUtils = ErrorTypeConstructor.ColorUtils();
        int iColorUtils2 = ErrorTypeConstructor.ColorUtils();
        ColorUtils(740591608, -740591608, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), new Object[]{this, fragmentManager, function0}, iColorUtils2, iColorUtils);
    }

    public final long IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        long j = this.ColorUtils;
        int i5 = i3 + 119;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return j;
        }
        throw null;
    }

    public static final /* synthetic */ SomaOverlayLoadingAlert IsEnabledMessageCompanion(OtpDialog otpDialog) {
        Object[] objArr = {otpDialog};
        int iColorUtils = ErrorTypeConstructor.ColorUtils();
        return (SomaOverlayLoadingAlert) ColorUtils(-1813093216, 1813093217, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), objArr, ErrorTypeConstructor.ColorUtils(), iColorUtils);
    }

    static {
        int i = Messages_gKt + 109;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }
}
