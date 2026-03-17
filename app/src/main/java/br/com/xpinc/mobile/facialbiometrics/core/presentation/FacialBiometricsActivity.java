package br.com.xpinc.mobile.facialbiometrics.core.presentation;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Size;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.Preview;
import androidx.camera.core.impl.ImageCaptureConfig;
import androidx.camera.core.impl.utils.Threads;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import br.com.rico.mobile.R;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK;
import br.com.xpinc.mobile.facialbiometrics.configuration.OtpTokenProvider;
import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow;
import br.com.xpinc.mobile.facialbiometrics.core.data.models.response.ChallengeResponse;
import br.com.xpinc.mobile.facialbiometrics.core.domain.FacialBiometricsLegacyInteractor;
import br.com.xpinc.mobile.facialbiometrics.core.domain.models.CaptchaPattern;
import br.com.xpinc.mobile.facialbiometrics.databinding.ActivityFacialBiometricsBinding;
import br.com.xpinc.mobile.facialbiometrics.di.FacialServiceLocator;
import br.com.xpinc.mobile.facialbiometrics.di.FacialServiceLocatorIdentifier;
import br.com.xpinc.mobile.facialbiometrics.network.FacialBiometricsNetwork;
import br.com.xpinc.mobile.facialbiometrics.shared.log.FacialBiometricLogKt;
import br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.transition.FadeModeEvaluators;
import com.google.common.util.concurrent.ListenableFuture;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import com.xpinc.soma.alerts.SomaAlert;
import com.xpinc.soma.alerts.SomaOverlayLoadingAlert;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;
import org.bouncycastle.jcajce.provider.digest.RIPEMD160;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 K2\u00020\u0001:\u0001KB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J-\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u001b\u0010 \u001a\u00020\u00062\n\u0010\u0005\u001a\u00060\u001ej\u0002`\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\"H\u0002¢\u0006\u0004\b \u0010#J\u000f\u0010$\u001a\u00020\u001aH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(R\u0016\u0010 \u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010*R\u0016\u0010,\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010+R\u001d\u0010\u001b\u001a\u0004\u0018\u00010-8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001b\u0010$\u001a\u0002028CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b \u0010/\u001a\u0004\b3\u00104R\u001d\u0010'\u001a\u0004\u0018\u0001058CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b6\u0010/\u001a\u0004\b7\u00108R\u001b\u0010;\u001a\u0002098CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b0\u0010/\u001a\u0004\b6\u0010:R\u001b\u0010?\u001a\u00020<8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b7\u0010/\u001a\u0004\b=\u0010>R\u001b\u00103\u001a\u00020\u001a8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010/\u001a\u0004\b@\u0010%R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020B0A8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b?\u0010CR\u0018\u0010\u0018\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b3\u0010ER\u001b\u00100\u001a\u00020F8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b,\u0010/\u001a\u0004\b?\u0010GR\u001b\u0010I\u001a\u00020H8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b;\u0010/\u001a\u0004\bI\u0010J"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/core/presentation/FacialBiometricsActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "ICustomTabsCallback_Parcel", "ICustomTabsCallback", "onDestroy", "onBackPressed", "", "", "", "p1", "", "p2", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "ICustomTabsCallbackStubProxy", "CoroutineDebuggingKt", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/ChallengeResponse;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/ChallengeResponse;Z)V", "ICustomTabsCallbackStub", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "ColorUtilsCompanion", "(Ljava/lang/Exception;)V", "Landroidx/camera/core/ImageCaptureException;", "(Landroidx/camera/core/ImageCaptureException;)V", "IsEnabledMessage", "()Z", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "ColorUtils", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;)V", "Lbr/com/xpinc/mobile/facialbiometrics/databinding/ActivityFacialBiometricsBinding;", "Lbr/com/xpinc/mobile/facialbiometrics/databinding/ActivityFacialBiometricsBinding;", "Z", "FlutterError", "Lbr/com/xpinc/mobile/facialbiometrics/core/domain/FacialBiometricsLegacyInteractor;", "ToggleMessageCompanion", "Lkotlin/Lazy;", "ArtificialStackFrames", "()Lbr/com/xpinc/mobile/facialbiometrics/core/domain/FacialBiometricsLegacyInteractor;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;", "Messages_gKt", "()Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/OtpTokenProvider;", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Lbr/com/xpinc/mobile/facialbiometrics/configuration/OtpTokenProvider;", "Lbr/com/xpinc/mobile/facialbiometrics/core/presentation/FacialBiometricsViewModel;", "()Lbr/com/xpinc/mobile/facialbiometrics/core/presentation/FacialBiometricsViewModel;", "ToggleMessage", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;", "WakelockPlusApiCompanioncodec2", "()Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;", "WakelockPlusApi", "_BOUNDARY", "", "Lbr/com/xpinc/mobile/facialbiometrics/core/domain/models/CaptchaPattern;", "Ljava/util/List;", "Landroidx/camera/core/ImageCapture;", "Landroidx/camera/core/ImageCapture;", "Ljava/util/concurrent/ExecutorService;", "()Ljava/util/concurrent/ExecutorService;", "Lcom/xpinc/soma/alerts/SomaOverlayLoadingAlert;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()Lcom/xpinc/soma/alerts/SomaOverlayLoadingAlert;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialBiometricsActivity extends AppCompatActivity {
    private static int CoroutineDebuggingKt = 0;
    private static int ICustomTabsCallbackDefault = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ActivityFacialBiometricsBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private ImageCapture WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String[] IsEnabledMessageCompanion = {"android.permission.CAMERA"};

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private boolean FlutterError = true;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$$ExternalSyntheticLambda0
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 91;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                FacialBiometricsActivity.ColorUtilsCompanion();
                throw null;
            }
            FacialBiometricsLegacyInteractor facialBiometricsLegacyInteractorColorUtilsCompanion = FacialBiometricsActivity.ColorUtilsCompanion();
            int i3 = IsEnabledMessageCompanion + 105;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return facialBiometricsLegacyInteractorColorUtilsCompanion;
        }
    });

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$$ExternalSyntheticLambda7
        private static int ColorUtils = 1;
        private static int FlutterError;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 125;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            AppSchedulers appSchedulersColorUtils = FacialBiometricsActivity.ColorUtils();
            int i4 = FlutterError + 39;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return appSchedulersColorUtils;
        }
    });

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$$ExternalSyntheticLambda8
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            OtpTokenProvider otpTokenProviderFlutterError;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 21;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                otpTokenProviderFlutterError = FacialBiometricsActivity.FlutterError();
                int i3 = 69 / 0;
            } else {
                otpTokenProviderFlutterError = FacialBiometricsActivity.FlutterError();
            }
            int i4 = ColorUtilsCompanion + 119;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return otpTokenProviderFlutterError;
        }
    });

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Lazy ToggleMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$$ExternalSyntheticLambda9
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 7;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                FacialBiometricsActivity.FlutterError(this.IsEnabledMessageCompanion);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            FacialBiometricsViewModel facialBiometricsViewModelFlutterError = FacialBiometricsActivity.FlutterError(this.IsEnabledMessageCompanion);
            int i3 = IsEnabledMessage + 23;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return facialBiometricsViewModelFlutterError;
        }
    });

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final Lazy WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$$ExternalSyntheticLambda10
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 69;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            UserFlow userFlowIsEnabledMessageCompanion = FacialBiometricsActivity.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
            int i4 = ColorUtils + 53;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 11 / 0;
            }
            return userFlowIsEnabledMessageCompanion;
        }
    });

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Lazy Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$$ExternalSyntheticLambda11
        private static int ColorUtils = 1;
        private static int FlutterError;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 29;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Boolean boolValueOf = Boolean.valueOf(FacialBiometricsActivity.ColorUtilsCompanion(this.IsEnabledMessage));
            int i4 = FlutterError + 43;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return boolValueOf;
        }
    });

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final List<CaptchaPattern> ToggleMessageCompanion = new ArrayList();

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ArtificialStackFrames = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$$ExternalSyntheticLambda12
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 91;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            ExecutorService executorServiceIsEnabledMessageCompanion = FacialBiometricsActivity.IsEnabledMessageCompanion();
            int i4 = IsEnabledMessageCompanion + 47;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 26 / 0;
            }
            return executorServiceIsEnabledMessageCompanion;
        }
    });

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda0 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$$ExternalSyntheticLambda13
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 111;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                FacialBiometricsActivity.IsEnabledMessage(this.IsEnabledMessage);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            SomaOverlayLoadingAlert somaOverlayLoadingAlertIsEnabledMessage = FacialBiometricsActivity.IsEnabledMessage(this.IsEnabledMessage);
            int i3 = IsEnabledMessageCompanion + 65;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 45 / 0;
            }
            return somaOverlayLoadingAlertIsEnabledMessage;
        }
    });

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i4;
        int i9 = (~(i7 | i8)) | i5;
        int i10 = i8 | i5;
        int i11 = (~((~i5) | i)) | (~i10);
        int i12 = (~(i4 | i7 | i5)) | (~(i10 | i));
        int i13 = i5 + i + i3 + (528639218 * i2) + ((-532493036) * i6);
        int i14 = i13 * i13;
        int i15 = ((i5 * 873666089) - 1460666368) + (873666089 * i) + ((-875965520) * i9) + (437982760 * i11) + ((-437982760) * i12) + (435683328 * i3) + (1819279360 * i2) + ((-1621098496) * i6) + (586088448 * i14);
        int i16 = (i5 * (-1573143961)) + 2078511484 + (i * (-1573143961)) + (i9 * 1872) + (i11 * (-936)) + (i12 * 936) + (i3 * (-1573143025)) + (i2 * 123045422) + (i6 * (-1548035028)) + (i14 * 1845559296);
        switch (i15 + (i16 * i16 * 1848705024)) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                return IsEnabledMessage(objArr);
            case 4:
                FacialBiometricsActivity facialBiometricsActivity = (FacialBiometricsActivity) objArr[0];
                Boolean bool = (Boolean) objArr[1];
                int i17 = 2 % 2;
                int i18 = WakelockPlusApiCompanioncodec2 + 11;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i18 % 128;
                int i19 = i18 % 2;
                Unit unitToggleMessageCompanion = ToggleMessageCompanion(facialBiometricsActivity, bool);
                int i20 = WakelockPlusApiCompanioncodec2 + 117;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i20 % 128;
                int i21 = i20 % 2;
                return unitToggleMessageCompanion;
            case 5:
                FacialBiometricsActivity facialBiometricsActivity2 = (FacialBiometricsActivity) objArr[0];
                int i22 = 2 % 2;
                int i23 = WakelockPlusApiCompanioncodec2 + 77;
                int i24 = i23 % 128;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i24;
                int i25 = i23 % 2;
                List<CaptchaPattern> list = facialBiometricsActivity2.ToggleMessageCompanion;
                int i26 = i24 + 85;
                WakelockPlusApiCompanioncodec2 = i26 % 128;
                int i27 = i26 % 2;
                return list;
            case 6:
                return ColorUtilsCompanion(objArr);
            case 7:
                FacialBiometricsActivity facialBiometricsActivity3 = (FacialBiometricsActivity) objArr[0];
                int i28 = 2 % 2;
                int i29 = WakelockPlusApiCompanioncodec2 + 79;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i29 % 128;
                int i30 = i29 % 2;
                FacialBiometricsViewModel facialBiometricsViewModel = (FacialBiometricsViewModel) facialBiometricsActivity3.ToggleMessage.getValue();
                int i31 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
                WakelockPlusApiCompanioncodec2 = i31 % 128;
                int i32 = i31 % 2;
                return facialBiometricsViewModel;
            case 8:
                return WakelockPlusApi(objArr);
            case 9:
                return Messages_gKt(objArr);
            case 10:
                return ToggleMessageCompanion(objArr);
            case 11:
                return WakelockPlusApiCompanion(objArr);
            default:
                return FlutterError(objArr);
        }
    }

    public static final /* synthetic */ void FlutterError(FacialBiometricsActivity facialBiometricsActivity, ImageCaptureException imageCaptureException) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        facialBiometricsActivity.ColorUtilsCompanion(imageCaptureException);
        int i4 = WakelockPlusApiCompanioncodec2 + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 15 / 0;
        }
    }

    public static final /* synthetic */ FacialBiometricsViewModel WakelockPlusApiCompanion(FacialBiometricsActivity facialBiometricsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        int length = 223722929 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length();
        FacialBiometricsViewModel facialBiometricsViewModel = (FacialBiometricsViewModel) ColorUtils(481549603, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(14) + 40281971, (-1532191020) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_snackbar_dismiss).substring(0, 3).length(), new Object[]{facialBiometricsActivity}, length, -481549596, RxAppBarLayout.ColorUtilsCompanion());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricsViewModel;
    }

    private final FacialBiometricsLegacyInteractor ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsLegacyInteractor facialBiometricsLegacyInteractor = (FacialBiometricsLegacyInteractor) this.IsEnabledMessageCompanion.getValue();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 56 / 0;
        }
        return facialBiometricsLegacyInteractor;
    }

    private final AppSchedulers Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        AppSchedulers appSchedulers = (AppSchedulers) this.IsEnabledMessage.getValue();
        int i3 = WakelockPlusApiCompanioncodec2 + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            return appSchedulers;
        }
        obj.hashCode();
        throw null;
    }

    private static final AppSchedulers ToggleMessage() {
        AppSchedulers appSchedulers;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
        FacialServiceLocator facialServiceLocatorIsEnabledMessageCompanion = FacialBiometricsSDK.IsEnabledMessageCompanion();
        if (facialServiceLocatorIsEnabledMessageCompanion == null || (appSchedulers = (AppSchedulers) facialServiceLocatorIsEnabledMessageCompanion.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(AppSchedulers.class), "appSchedulers"))) == null) {
            appSchedulers = new AppSchedulers(null, null, null, 7, null);
        }
        int i3 = WakelockPlusApiCompanioncodec2 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return appSchedulers;
    }

    private final OtpTokenProvider WakelockPlusApiCompanionExternalSyntheticLambda1() {
        OtpTokenProvider otpTokenProvider;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 59;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            otpTokenProvider = (OtpTokenProvider) this.ColorUtils.getValue();
            int i3 = 47 / 0;
        } else {
            otpTokenProvider = (OtpTokenProvider) this.ColorUtils.getValue();
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return otpTokenProvider;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        FacialBiometricsNetwork facialBiometricsNetwork;
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialServiceLocator facialServiceLocatorIsEnabledMessageCompanion = FacialBiometricsSDK.IsEnabledMessageCompanion();
        OtpTokenProvider otpTokenProvider = null;
        if (facialServiceLocatorIsEnabledMessageCompanion != null && (facialBiometricsNetwork = (FacialBiometricsNetwork) facialServiceLocatorIsEnabledMessageCompanion.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FacialBiometricsNetwork.class), "networkConfig"))) != null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 57;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            if (i2 % 2 != 0) {
                otpTokenProvider.hashCode();
                throw null;
            }
            otpTokenProvider = (OtpTokenProvider) FacialBiometricsNetwork.ColorUtils(FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), -1193490672, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), new Object[]{facialBiometricsNetwork}, 1193490674, FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion(), FadeModeEvaluators.AnonymousClass2.IsEnabledMessageCompanion());
        }
        int i3 = WakelockPlusApiCompanioncodec2 + 115;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return otpTokenProvider;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        FacialBiometricsActivity facialBiometricsActivity = (FacialBiometricsActivity) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsActivity, "");
        FacialBiometricsViewModel facialBiometricsViewModel = new FacialBiometricsViewModel(facialBiometricsActivity.ArtificialStackFrames(), (UserFlow) ColorUtils(-357574567, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.call_notification_answer_action).substring(0, 1).length() - 1006478189, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{facialBiometricsActivity}, RIPEMD160.KeyGenerator.IsEnabledMessage(), 357574570, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_shareactionprovider_share_with_application).substring(7, 8).codePointAt(0) - 904684278), facialBiometricsActivity.Messages_gKt(), facialBiometricsActivity.WakelockPlusApiCompanionExternalSyntheticLambda1(), facialBiometricsActivity._BOUNDARY());
        int i2 = WakelockPlusApiCompanioncodec2 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 8 / 0;
        }
        return facialBiometricsViewModel;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        FacialBiometricsActivity facialBiometricsActivity = (FacialBiometricsActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        UserFlow userFlow = (UserFlow) facialBiometricsActivity.WakelockPlusApi.getValue();
        int i3 = WakelockPlusApiCompanioncodec2 + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        return userFlow;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        FacialBiometricsActivity facialBiometricsActivity = (FacialBiometricsActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 87;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(facialBiometricsActivity, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(facialBiometricsActivity, "");
        UserFlow userFlow = (UserFlow) facialBiometricsActivity.getIntent().getParcelableExtra("BUNDLE_USER_FLOW");
        if (userFlow == null) {
            userFlow = new UserFlow(null, null, null, false, 0L, 31, null);
        }
        int i3 = WakelockPlusApiCompanioncodec2 + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 42 / 0;
        }
        return userFlow;
    }

    private final boolean _BOUNDARY() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        boolean zBooleanValue = ((Boolean) this.Messages_gKt.getValue()).booleanValue();
        int i4 = WakelockPlusApiCompanioncodec2 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final boolean WakelockPlusApi(FacialBiometricsActivity facialBiometricsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsActivity, "");
        boolean booleanExtra = facialBiometricsActivity.getIntent().getBooleanExtra("BUNDLE_REGISTER", false);
        int i4 = WakelockPlusApiCompanioncodec2 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 93 / 0;
        }
        return booleanExtra;
    }

    private final ExecutorService WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Object value = this.ArtificialStackFrames.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "");
        ExecutorService executorService = (ExecutorService) value;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return executorService;
    }

    private static final ExecutorService ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        int i4 = WakelockPlusApiCompanioncodec2 + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return executorServiceNewSingleThreadExecutor;
        }
        throw null;
    }

    private final SomaOverlayLoadingAlert WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return (SomaOverlayLoadingAlert) this.WakelockPlusApiCompanionExternalSyntheticLambda0.getValue();
        }
        int i3 = 26 / 0;
        return (SomaOverlayLoadingAlert) this.WakelockPlusApiCompanionExternalSyntheticLambda0.getValue();
    }

    private static final SomaOverlayLoadingAlert ToggleMessageCompanion(FacialBiometricsActivity facialBiometricsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsActivity, "");
        SomaOverlayLoadingAlert.Companion companion = SomaOverlayLoadingAlert.INSTANCE;
        FacialBiometricsActivity facialBiometricsActivity2 = facialBiometricsActivity;
        String string = facialBiometricsActivity.getString(br.com.xpinc.mobile.facialbiometrics.R.string.ArtificialStackFrames);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaOverlayLoadingAlert somaOverlayLoadingAlertColorUtils = SomaOverlayLoadingAlert.Companion.ColorUtils(facialBiometricsActivity2, string, br.com.xpinc.mobile.facialbiometrics.R.drawable.WakelockPlusApiCompanion, SomaAlert.Gravity.Type.FlutterError, true);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return somaOverlayLoadingAlertColorUtils;
    }

    private static final void Messages_gKt(FacialBiometricsActivity facialBiometricsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(facialBiometricsActivity, "");
            ((FacialBiometricsViewModel) ColorUtils(481549603, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(14) + 40281971, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_snackbar_dismiss).substring(0, 3).length() - 1532191020, new Object[]{facialBiometricsActivity}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 223722929, -481549596, RxAppBarLayout.ColorUtilsCompanion()))._CREATION();
            return;
        }
        Intrinsics.checkNotNullParameter(facialBiometricsActivity, "");
        ((FacialBiometricsViewModel) ColorUtils(481549603, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(14) + 40281971, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_snackbar_dismiss).substring(0, 3).length() - 1532191020, new Object[]{facialBiometricsActivity}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 223722929, -481549596, RxAppBarLayout.ColorUtilsCompanion()))._CREATION();
        throw null;
    }

    private static final void ToggleMessage(FacialBiometricsActivity facialBiometricsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsActivity, "");
        facialBiometricsActivity.ICustomTabsCallback_Parcel();
        int i4 = WakelockPlusApiCompanioncodec2 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 31 / 0;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsActivity][onCreate]");
        ActivityFacialBiometricsBinding activityFacialBiometricsBinding = (ActivityFacialBiometricsBinding) DataBindingUtil.setContentView(this, br.com.xpinc.mobile.facialbiometrics.R.layout.ColorUtilsCompanion);
        ActivityFacialBiometricsBinding activityFacialBiometricsBinding2 = null;
        activityFacialBiometricsBinding.ColorUtils((FacialBiometricsViewModel) ColorUtils(481549603, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(14) + 40281971, (-1532191020) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_snackbar_dismiss).substring(0, 3).length(), new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 223722929, -481549596, RxAppBarLayout.ColorUtilsCompanion()));
        activityFacialBiometricsBinding.setLifecycleOwner(this);
        this.ColorUtilsCompanion = activityFacialBiometricsBinding;
        if (activityFacialBiometricsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApiCompanioncodec2 + 65;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 5 / 4;
            }
            activityFacialBiometricsBinding = null;
        }
        activityFacialBiometricsBinding.WakelockPlusApi.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$$ExternalSyntheticLambda14
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 85;
                FlutterError = i7 % 128;
                Object obj = null;
                if (i7 % 2 == 0) {
                    FacialBiometricsActivity.ColorUtilsCompanion(this.IsEnabledMessage, view);
                    obj.hashCode();
                    throw null;
                }
                FacialBiometricsActivity.ColorUtilsCompanion(this.IsEnabledMessage, view);
                int i8 = FlutterError + 75;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        });
        ActivityFacialBiometricsBinding activityFacialBiometricsBinding3 = this.ColorUtilsCompanion;
        if (activityFacialBiometricsBinding3 == null) {
            int i6 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 101;
            WakelockPlusApiCompanioncodec2 = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityFacialBiometricsBinding2 = activityFacialBiometricsBinding3;
        }
        activityFacialBiometricsBinding2.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$$ExternalSyntheticLambda15
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = 2 % 2;
                int i9 = FlutterError + 125;
                ColorUtils = i9 % 128;
                if (i9 % 2 != 0) {
                    FacialBiometricsActivity.IsEnabledMessageCompanion(this.IsEnabledMessage, view);
                    int i10 = 21 / 0;
                } else {
                    FacialBiometricsActivity.IsEnabledMessageCompanion(this.IsEnabledMessage, view);
                }
                int i11 = ColorUtils + 123;
                FlutterError = i11 % 128;
                if (i11 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        CoroutineDebuggingKt();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        super.onResume();
        FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsActivity][onResume]");
        if (!IsEnabledMessage()) {
            ICustomTabsCallbackStubProxy();
            return;
        }
        int i2 = WakelockPlusApiCompanioncodec2 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsCallbackStub();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 12 / 0;
        }
    }

    private final void ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsActivity][requestCameraPermission]");
        if (this.FlutterError) {
            int i4 = WakelockPlusApiCompanioncodec2 + 41;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            ActivityCompat.FlutterError(this, IsEnabledMessageCompanion, 10);
            return;
        }
        ICustomTabsCallback();
    }

    private final void ICustomTabsCallback() {
        int i = 2 % 2;
        FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsActivity][openAppSettingsActivity]");
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", getPackageName(), null));
        intent.addFlags(268435456);
        startActivity(intent);
        int i2 = WakelockPlusApiCompanioncodec2 + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FacialBiometricsActivity facialBiometricsActivity = (FacialBiometricsActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsActivity][onDestroy]");
        super.onDestroy();
        facialBiometricsActivity.WakelockPlusApi().shutdown();
        facialBiometricsActivity.WakelockPlusApiCompanion();
        int i4 = WakelockPlusApiCompanioncodec2 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 67 / 0;
        }
        return null;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsActivity][onBackPressed]");
            ColorUtils(-143763630, RxAppBarLayout.ColorUtilsCompanion(), RIPEMD160.KeyGenerator.IsEnabledMessage(), new Object[]{this, FacialBiometricsResult.UserCancelled.Biometry.INSTANCE}, RxAppBarLayout.ColorUtilsCompanion(), 143763632, RxAppBarLayout.ColorUtilsCompanion());
            int i3 = 35 / 0;
        } else {
            FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsActivity][onBackPressed]");
            ColorUtils(-143763630, RxAppBarLayout.ColorUtilsCompanion(), RIPEMD160.KeyGenerator.IsEnabledMessage(), new Object[]{this, FacialBiometricsResult.UserCancelled.Biometry.INSTANCE}, RxAppBarLayout.ColorUtilsCompanion(), 143763632, RxAppBarLayout.ColorUtilsCompanion());
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int p0, String[] p1, int[] p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        super.onRequestPermissionsResult(p0, p1, p2);
        FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsActivity][onRequestPermissionsResult]");
        if (p0 == 10) {
            int i4 = WakelockPlusApiCompanioncodec2 + 41;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            Object obj = null;
            if (i4 % 2 != 0) {
                IsEnabledMessage();
                throw null;
            }
            if (!IsEnabledMessage()) {
                this.FlutterError = false;
                ICustomTabsCallbackStubProxy();
                return;
            }
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            if (i5 % 2 != 0) {
                ICustomTabsCallbackStub();
            } else {
                ICustomTabsCallbackStub();
                obj.hashCode();
                throw null;
            }
        }
    }

    private final void ICustomTabsCallbackStubProxy() {
        int i = 2 % 2;
        FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsActivity][showEmptyCameraView]");
        ActivityFacialBiometricsBinding activityFacialBiometricsBinding = this.ColorUtilsCompanion;
        if (activityFacialBiometricsBinding == null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 47;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApiCompanioncodec2 + 113;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            activityFacialBiometricsBinding = null;
        }
        activityFacialBiometricsBinding.WakelockPlusApiCodec.setDisplayedChild(1);
        int i6 = WakelockPlusApiCompanioncodec2 + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
        int i7 = i6 % 2;
    }

    private static final Unit FlutterError(FacialBiometricsActivity facialBiometricsActivity, Pair pair) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsActivity, "");
        Intrinsics.checkNotNullParameter(pair, "");
        Object first = pair.getFirst();
        Object second = pair.getSecond();
        StringBuilder sb = new StringBuilder("[FacialBiometricsActivity][takePicture] ");
        sb.append(first);
        sb.append(" ");
        sb.append(second);
        FacialBiometricLogKt.ColorUtilsCompanion(sb.toString());
        facialBiometricsActivity.IsEnabledMessageCompanion((ChallengeResponse) pair.getFirst(), ((Boolean) pair.getSecond()).booleanValue());
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanioncodec2 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 94 / 0;
        }
        return unit;
    }

    private static final Unit ColorUtils(FacialBiometricsActivity facialBiometricsActivity, FacialBiometricsResult facialBiometricsResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(facialBiometricsActivity, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(facialBiometricsActivity, "");
        if (facialBiometricsResult != null) {
            StringBuilder sb = new StringBuilder("[FacialBiometricsActivity][challengeResult] ");
            sb.append(facialBiometricsResult);
            FacialBiometricLogKt.ColorUtilsCompanion(sb.toString());
            int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
            ColorUtils(-143763630, RxAppBarLayout.ColorUtilsCompanion(), RIPEMD160.KeyGenerator.IsEnabledMessage(), new Object[]{facialBiometricsActivity, facialBiometricsResult}, iColorUtilsCompanion, 143763632, RxAppBarLayout.ColorUtilsCompanion());
        }
        Unit unit = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanioncodec2 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit FlutterError(FacialBiometricsActivity facialBiometricsActivity, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsActivity, "");
        if (bool.booleanValue()) {
            StringBuilder sb = new StringBuilder("[FacialBiometricsActivity][cameraErrorTimeout] ");
            sb.append(bool);
            FacialBiometricLogKt.ColorUtilsCompanion(sb.toString());
            ColorUtils(-143763630, RxAppBarLayout.ColorUtilsCompanion(), RIPEMD160.KeyGenerator.IsEnabledMessage(), new Object[]{facialBiometricsActivity, FacialBiometricsResult.Camera.ValidationTimeout.INSTANCE}, RxAppBarLayout.ColorUtilsCompanion(), 143763632, RxAppBarLayout.ColorUtilsCompanion());
        }
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessageCompanion(java.lang.Object[] r5) {
        /*
            r0 = 0
            r1 = r5[r0]
            br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity r1 = (br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity) r1
            r2 = 1
            r5 = r5[r2]
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            r2 = 2
            int r3 = r2 % r2
            int r3 = br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity.WakelockPlusApiCompanioncodec2
            int r3 = r3 + 3
            int r4 = r3 % 128
            br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity.WakelockPlusApiCompanionExternalSyntheticLambda0 = r4
            int r3 = r3 % r2
            java.lang.String r4 = ""
            if (r3 == 0) goto L27
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            boolean r3 = r5.booleanValue()
            r4 = 16
            int r4 = r4 / r0
            if (r3 == 0) goto L4d
            goto L30
        L27:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            boolean r0 = r5.booleanValue()
            if (r0 == 0) goto L4d
        L30:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "[FacialBiometricsActivity][closeScreen] "
            r0.<init>(r3)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            br.com.xpinc.mobile.facialbiometrics.shared.log.FacialBiometricLogKt.ColorUtilsCompanion(r5)
            r1.onBackPressed()
            int r5 = br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity.WakelockPlusApiCompanioncodec2
            int r5 = r5 + 23
            int r0 = r5 % 128
            br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity.WakelockPlusApiCompanionExternalSyntheticLambda0 = r0
            int r5 = r5 % r2
        L4d:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity.IsEnabledMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    private final void CoroutineDebuggingKt() {
        int i = 2 % 2;
        FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsActivity][observeStates]");
        FacialBiometricsActivity facialBiometricsActivity = this;
        ((FacialBiometricsViewModel) ColorUtils(481549603, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(14) + 40281971, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_snackbar_dismiss).substring(0, 3).length() - 1532191020, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 223722929, -481549596, RxAppBarLayout.ColorUtilsCompanion())).WakelockPlusApiCompanioncodec2().observe(facialBiometricsActivity, new FacialBiometricsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 3;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) FacialBiometricsActivity.ColorUtils(1092292254, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this.ColorUtils, (Pair) obj}, RxAppBarLayout.ColorUtilsCompanion(), -1092292245, RxAppBarLayout.ColorUtilsCompanion());
                }
                throw null;
            }
        }));
        ((SingleLiveEvent) FacialBiometricsViewModel.FlutterError(ErrorTypeConstructor.ColorUtils(), -1050762394, 1050762402, ErrorTypeConstructor.ColorUtils(), new Object[]{(FacialBiometricsViewModel) ColorUtils(481549603, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(14) + 40281971, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_snackbar_dismiss).substring(0, 3).length() - 1532191020, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 223722929, -481549596, RxAppBarLayout.ColorUtilsCompanion())}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils())).observe(facialBiometricsActivity, new FacialBiometricsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 101;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = FacialBiometricsActivity.IsEnabledMessage(this.IsEnabledMessage, (FacialBiometricsResult) obj);
                int i5 = IsEnabledMessageCompanion + 77;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        }));
        ((FacialBiometricsViewModel) ColorUtils(481549603, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(14) + 40281971, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_snackbar_dismiss).substring(0, 3).length() - 1532191020, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 223722929, -481549596, RxAppBarLayout.ColorUtilsCompanion())).ColorUtilsCompanion().observe(facialBiometricsActivity, new FacialBiometricsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 67;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FacialBiometricsActivity facialBiometricsActivity2 = this.IsEnabledMessageCompanion;
                Boolean bool = (Boolean) obj;
                if (i4 == 0) {
                    return FacialBiometricsActivity.IsEnabledMessage(facialBiometricsActivity2, bool);
                }
                FacialBiometricsActivity.IsEnabledMessage(facialBiometricsActivity2, bool);
                throw null;
            }
        }));
        ((FacialBiometricsViewModel) ColorUtils(481549603, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(14) + 40281971, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_snackbar_dismiss).substring(0, 3).length() - 1532191020, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 223722929, -481549596, RxAppBarLayout.ColorUtilsCompanion())).WakelockPlusApi().observe(facialBiometricsActivity, new FacialBiometricsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 21;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = FacialBiometricsActivity.ColorUtils(this.ColorUtilsCompanion, (Boolean) obj);
                int i5 = IsEnabledMessageCompanion + 3;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtils;
                }
                throw null;
            }
        }));
        ((FacialBiometricsViewModel) ColorUtils(481549603, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(14) + 40281971, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_snackbar_dismiss).substring(0, 3).length() - 1532191020, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 223722929, -481549596, RxAppBarLayout.ColorUtilsCompanion())).WakelockPlusApiCodec().observe(facialBiometricsActivity, new FacialBiometricsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$$ExternalSyntheticLambda6
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 9;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) FacialBiometricsActivity.ColorUtils(1022320175, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this.FlutterError, (Boolean) obj}, RxAppBarLayout.ColorUtilsCompanion(), -1022320171, RxAppBarLayout.ColorUtilsCompanion());
                int i5 = IsEnabledMessageCompanion + 99;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }));
        int i2 = WakelockPlusApiCompanioncodec2 + 101;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ToggleMessageCompanion(FacialBiometricsActivity facialBiometricsActivity, Boolean bool) {
        int i;
        int i2;
        int i3 = 2 % 2;
        int i4 = WakelockPlusApiCompanioncodec2 + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsActivity, "");
        if (bool.booleanValue()) {
            StringBuilder sb = new StringBuilder("[FacialBiometricsActivity][loadingOtp] ");
            sb.append(bool);
            FacialBiometricLogKt.ColorUtilsCompanion(sb.toString());
            facialBiometricsActivity.WakelockPlusApiCompanionExternalSyntheticLambda0().show(facialBiometricsActivity.getSupportFragmentManager(), "OTP_DIALOG");
            i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
            i2 = i % 128;
        } else {
            FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsActivity][dismiss]");
            facialBiometricsActivity.WakelockPlusApiCompanion();
            i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
            i2 = i % 128;
        }
        WakelockPlusApiCompanioncodec2 = i2;
        int i6 = i % 2;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void WakelockPlusApiCompanion() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 109
            int r2 = r1 % 128
            br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity.WakelockPlusApiCompanioncodec2 = r2
            int r1 = r1 % r0
            java.lang.String r2 = "[FacialBiometricsActivity][dismissOtpDialog]"
            if (r1 != 0) goto L22
            br.com.xpinc.mobile.facialbiometrics.shared.log.FacialBiometricLogKt.ColorUtilsCompanion(r2)
            com.xpinc.soma.alerts.SomaOverlayLoadingAlert r1 = r3.WakelockPlusApiCompanionExternalSyntheticLambda0()
            boolean r1 = r1.isAdded()
            r2 = 8
            int r2 = r2 / 0
            if (r1 == 0) goto L39
            goto L32
        L22:
            br.com.xpinc.mobile.facialbiometrics.shared.log.FacialBiometricLogKt.ColorUtilsCompanion(r2)
            com.xpinc.soma.alerts.SomaOverlayLoadingAlert r1 = r3.WakelockPlusApiCompanionExternalSyntheticLambda0()
            boolean r1 = r1.isAdded()
            r1 = r1 ^ 1
            if (r1 == 0) goto L32
            goto L39
        L32:
            com.xpinc.soma.alerts.SomaOverlayLoadingAlert r1 = r3.WakelockPlusApiCompanionExternalSyntheticLambda0()
            r1.dismiss()
        L39:
            int r1 = br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r1 = r1 + 59
            int r2 = r1 % 128
            br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity.WakelockPlusApiCompanioncodec2 = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L45
            return
        L45:
            r0 = 0
            r0.hashCode()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity.WakelockPlusApiCompanion():void");
    }

    private final void IsEnabledMessageCompanion(final ChallengeResponse p0, final boolean p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsActivity][takePhoto]");
            ImageCapture imageCapture = this.WakelockPlusApiCompanion;
            if (imageCapture == null) {
                return;
            }
            imageCapture.FlutterError(ContextCompat.getMainExecutor(this), new ImageCapture.OnImageCapturedCallback() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$takePhoto$1
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // androidx.camera.core.ImageCapture.OnImageCapturedCallback
                public final void FlutterError(ImageCaptureException p02) {
                    int i3 = 2 % 2;
                    Intrinsics.checkNotNullParameter(p02, "");
                    super.FlutterError(p02);
                    StringBuilder sb = new StringBuilder("[FacialBiometricsActivity][onError] ");
                    sb.append(p02);
                    FacialBiometricLogKt.ColorUtilsCompanion(sb.toString());
                    FacialBiometricsActivity.FlutterError(this.IsEnabledMessage, p02);
                    int i4 = IsEnabledMessageCompanion + 125;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                }

                /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
                @Override // androidx.camera.core.ImageCapture.OnImageCapturedCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void IsEnabledMessage(androidx.camera.core.ImageProxy r22) {
                    /*
                        r21 = this;
                        r0 = r21
                        r1 = r22
                        r2 = 2
                        int r3 = r2 % r2
                        java.lang.String r3 = ""
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)
                        java.lang.StringBuilder r3 = new java.lang.StringBuilder
                        java.lang.String r4 = "[FacialBiometricsActivity][onCaptureSuccess] "
                        r3.<init>(r4)
                        r3.append(r1)
                        java.lang.String r3 = r3.toString()
                        br.com.xpinc.mobile.facialbiometrics.shared.log.FacialBiometricLogKt.ColorUtilsCompanion(r3)
                        android.graphics.Bitmap r3 = br.com.xpinc.mobile.facialbiometrics.shared.extensions.ImageProxyExtensionsKt.IsEnabledMessage(r22)
                        int r4 = r3.getWidth()
                        r5 = 320(0x140, float:4.48E-43)
                        if (r4 > r5) goto L34
                        int r4 = r3.getHeight()
                        r5 = 480(0x1e0, float:6.73E-43)
                        if (r4 <= r5) goto L32
                        goto L34
                    L32:
                        r4 = 0
                        goto L38
                    L34:
                        android.graphics.Bitmap r4 = br.com.xpinc.mobile.facialbiometrics.shared.extensions.ImageProxyExtensionsKt.FlutterError(r3)
                    L38:
                        if (r4 == 0) goto L49
                        int r5 = br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$takePhoto$1.IsEnabledMessageCompanion
                        int r5 = r5 + 89
                        int r6 = r5 % 128
                        br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$takePhoto$1.ColorUtils = r6
                        int r5 = r5 % r2
                        java.lang.String r4 = br.com.xpinc.mobile.facialbiometrics.shared.extensions.BitmapExtensionsKt.ColorUtilsCompanion(r4)
                        if (r4 != 0) goto L4d
                    L49:
                        java.lang.String r4 = br.com.xpinc.mobile.facialbiometrics.shared.extensions.BitmapExtensionsKt.ColorUtilsCompanion(r3)
                    L4d:
                        br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity r3 = r0.IsEnabledMessage
                        r5 = 1
                        java.lang.Object[] r9 = new java.lang.Object[r5]
                        r13 = 0
                        r9[r13] = r3
                        int r10 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
                        int r8 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
                        int r7 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
                        int r12 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
                        r19 = 1537860729(0x5ba9e479, float:9.564096E16)
                        r14 = -1537860724(0xffffffffa4561b8c, float:-4.6427186E-17)
                        r6 = r14
                        r11 = r19
                        java.lang.Object r3 = br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity.ColorUtils(r6, r7, r8, r9, r10, r11, r12)
                        java.util.List r3 = (java.util.List) r3
                        br.com.xpinc.mobile.facialbiometrics.core.data.models.response.ChallengeResponse r6 = r2
                        br.com.xpinc.mobile.facialbiometrics.core.data.models.response.FaceTypeResponse r6 = r6.getFaceType()
                        java.lang.String r6 = r6.getCode()
                        br.com.xpinc.mobile.facialbiometrics.core.domain.models.CaptchaPattern r7 = new br.com.xpinc.mobile.facialbiometrics.core.domain.models.CaptchaPattern
                        r7.<init>(r6, r4)
                        r3.add(r7)
                        boolean r3 = r3
                        if (r3 == 0) goto Lb1
                        br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity r3 = r0.IsEnabledMessage
                        br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel r3 = br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity.WakelockPlusApiCompanion(r3)
                        br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity r4 = r0.IsEnabledMessage
                        java.lang.Object[] r5 = new java.lang.Object[r5]
                        r5[r13] = r4
                        int r18 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
                        int r16 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
                        int r15 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
                        int r20 = com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout.ColorUtilsCompanion()
                        r17 = r5
                        java.lang.Object r4 = br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity.ColorUtils(r14, r15, r16, r17, r18, r19, r20)
                        java.util.List r4 = (java.util.List) r4
                        r3.ColorUtils(r4)
                    Lb1:
                        r22.close()
                        int r1 = br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$takePhoto$1.IsEnabledMessageCompanion
                        int r1 = r1 + 29
                        int r3 = r1 % 128
                        br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$takePhoto$1.ColorUtils = r3
                        int r1 = r1 % r2
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$takePhoto$1.IsEnabledMessage(androidx.camera.core.ImageProxy):void");
                }
            });
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 43;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsActivity][takePhoto]");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ICustomTabsCallbackStub() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        ActivityFacialBiometricsBinding activityFacialBiometricsBinding = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        ActivityFacialBiometricsBinding activityFacialBiometricsBinding2 = this.ColorUtilsCompanion;
        if (activityFacialBiometricsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
        } else {
            activityFacialBiometricsBinding = activityFacialBiometricsBinding2;
        }
        activityFacialBiometricsBinding.WakelockPlusApiCodec.setDisplayedChild(0);
        FacialBiometricsActivity facialBiometricsActivity = this;
        final ListenableFuture<ProcessCameraProvider> listenableFutureColorUtilsCompanion = ProcessCameraProvider.ColorUtilsCompanion(facialBiometricsActivity);
        Intrinsics.checkNotNullExpressionValue(listenableFutureColorUtilsCompanion, "");
        listenableFutureColorUtilsCompanion.addListener(new Runnable() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // java.lang.Runnable
            public final void run() {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 119;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                FacialBiometricsActivity.IsEnabledMessageCompanion(listenableFutureColorUtilsCompanion, this);
                int i8 = IsEnabledMessageCompanion + 125;
                ColorUtils = i8 % 128;
                if (i8 % 2 != 0) {
                    throw null;
                }
            }
        }, ContextCompat.getMainExecutor(facialBiometricsActivity));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void IsEnabledMessage(ListenableFuture listenableFuture, FacialBiometricsActivity facialBiometricsActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(listenableFuture, "");
        Intrinsics.checkNotNullParameter(facialBiometricsActivity, "");
        V v = listenableFuture.get();
        Intrinsics.checkNotNullExpressionValue(v, "");
        ProcessCameraProvider processCameraProvider = (ProcessCameraProvider) v;
        Preview previewColorUtils = new Preview.Builder().ColorUtils();
        ActivityFacialBiometricsBinding activityFacialBiometricsBinding = facialBiometricsActivity.ColorUtilsCompanion;
        if (activityFacialBiometricsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 5;
            }
            activityFacialBiometricsBinding = null;
        }
        PreviewView previewView = activityFacialBiometricsBinding.WakelockPlusApiCompanion;
        Threads.FlutterError();
        previewColorUtils.IsEnabledMessage(previewView.WakelockPlusApi);
        Intrinsics.checkNotNullExpressionValue(previewColorUtils, "");
        ImageCapture.Builder builder = new ImageCapture.Builder();
        builder.FlutterError.FlutterError(ImageCaptureConfig.h_, new Size(320, 480));
        facialBiometricsActivity.WakelockPlusApiCompanion = builder.FlutterError();
        CameraSelector cameraSelector = CameraSelector.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(cameraSelector, "");
        try {
            processCameraProvider.ColorUtilsCompanion();
            processCameraProvider.IsEnabledMessageCompanion(facialBiometricsActivity, cameraSelector, null, previewColorUtils, facialBiometricsActivity.WakelockPlusApiCompanion);
            int i4 = WakelockPlusApiCompanioncodec2 + 35;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Exception e) {
            facialBiometricsActivity.ColorUtilsCompanion(e);
        }
    }

    private final void ColorUtilsCompanion(Exception p0) {
        int i = 2 % 2;
        ColorUtils(-143763630, RxAppBarLayout.ColorUtilsCompanion(), RIPEMD160.KeyGenerator.IsEnabledMessage(), new Object[]{this, new FacialBiometricsResult.Camera.CameraBindError(p0.getMessage())}, RxAppBarLayout.ColorUtilsCompanion(), 143763632, RxAppBarLayout.ColorUtilsCompanion());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private final void ColorUtilsCompanion(ImageCaptureException p0) {
        int i = 2 % 2;
        ColorUtils(-143763630, RxAppBarLayout.ColorUtilsCompanion(), RIPEMD160.KeyGenerator.IsEnabledMessage(), new Object[]{this, new FacialBiometricsResult.Camera.ImageCaptureError(p0.getMessage())}, RxAppBarLayout.ColorUtilsCompanion(), 143763632, RxAppBarLayout.ColorUtilsCompanion());
        int i2 = WakelockPlusApiCompanioncodec2 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
    }

    private final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        String[] strArr = IsEnabledMessageCompanion;
        int i5 = i3 + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(getBaseContext(), str) != 0) {
                return false;
            }
        }
        return true;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        FacialBiometricsActivity facialBiometricsActivity = (FacialBiometricsActivity) objArr[0];
        FacialBiometricsResult facialBiometricsResult = (FacialBiometricsResult) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        facialBiometricsActivity.setResult(-1, facialBiometricsActivity.getIntent().putExtra("BUNDLE_FACIAL_BIOMETRICS_RESULT", facialBiometricsResult));
        facialBiometricsActivity.finish();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsActivity$Companion_, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/core/presentation/FacialBiometricsActivity$Companion_;", "", "<init>", "()V", "", "", "IsEnabledMessageCompanion", "[Ljava/lang/String;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = CoroutineDebuggingKt + 77;
        ICustomTabsCallbackDefault = i % 128;
        int i2 = i % 2;
    }

    private static final FacialBiometricsLegacyInteractor ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialServiceLocator facialServiceLocatorIsEnabledMessageCompanion = FacialBiometricsSDK.IsEnabledMessageCompanion();
        if (facialServiceLocatorIsEnabledMessageCompanion != null) {
            return (FacialBiometricsLegacyInteractor) facialServiceLocatorIsEnabledMessageCompanion.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FacialBiometricsLegacyInteractor.class), "facialBiometricsLegacyInteractor"));
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        FacialBiometricsActivity facialBiometricsActivity = (FacialBiometricsActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ToggleMessage(facialBiometricsActivity);
                Callback.onClick_exit();
                return null;
            }
            ToggleMessage(facialBiometricsActivity);
            Callback.onClick_exit();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        FacialBiometricsActivity facialBiometricsActivity = (FacialBiometricsActivity) objArr[0];
        Pair pair = (Pair) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 109;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(facialBiometricsActivity, pair);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 29;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int i = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 856161254;
        ColorUtils(106787846, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this}, i, -106787846, RxAppBarLayout.ColorUtilsCompanion());
    }

    private static final FacialBiometricsViewModel WakelockPlusApiCompanionExternalSyntheticLambda0(FacialBiometricsActivity facialBiometricsActivity) {
        return (FacialBiometricsViewModel) ColorUtils(522950076, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{facialBiometricsActivity}, RxAppBarLayout.ColorUtilsCompanion(), -522950068, RxAppBarLayout.ColorUtilsCompanion());
    }

    private static final UserFlow WakelockPlusApiCompanioncodec2(FacialBiometricsActivity facialBiometricsActivity) {
        return (UserFlow) ColorUtils(-607971368, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{facialBiometricsActivity}, RxAppBarLayout.ColorUtilsCompanion(), 607971379, RxAppBarLayout.ColorUtilsCompanion());
    }

    private static final OtpTokenProvider _CREATION() {
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = RxAppBarLayout.ColorUtilsCompanion();
        return (OtpTokenProvider) ColorUtils(-1785053059, RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion2, new Object[0], iColorUtilsCompanion, 1785053065, RxAppBarLayout.ColorUtilsCompanion());
    }

    private static final Unit IsEnabledMessageCompanion(FacialBiometricsActivity facialBiometricsActivity, Boolean bool) {
        return (Unit) ColorUtils(-2145867046, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{facialBiometricsActivity, bool}, RxAppBarLayout.ColorUtilsCompanion(), 2145867047, RxAppBarLayout.ColorUtilsCompanion());
    }

    private static /* synthetic */ void IsEnabledMessage(FacialBiometricsActivity facialBiometricsActivity, View view) {
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        ColorUtils(-572155058, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{facialBiometricsActivity, view}, iColorUtilsCompanion, 572155068, RxAppBarLayout.ColorUtilsCompanion());
    }

    private static /* synthetic */ void FlutterError(FacialBiometricsActivity facialBiometricsActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            Messages_gKt(facialBiometricsActivity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanioncodec2 + 95;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final FacialBiometricsViewModel WakelockPlusApiCodec() {
        return (FacialBiometricsViewModel) ColorUtils(481549603, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(14) + 40281971, (-1532191020) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_snackbar_dismiss).substring(0, 3).length(), new Object[]{this}, 223722929 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length(), -481549596, RxAppBarLayout.ColorUtilsCompanion());
    }

    private final UserFlow WakelockPlusApiCompanioncodec2() {
        return (UserFlow) ColorUtils(-357574567, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.call_notification_answer_action).substring(0, 1).length() - 1006478189, RxAppBarLayout.ColorUtilsCompanion(), new Object[]{this}, RIPEMD160.KeyGenerator.IsEnabledMessage(), 357574570, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_shareactionprovider_share_with_application).substring(7, 8).codePointAt(0) - 904684278);
    }

    private final void ColorUtils(FacialBiometricsResult p0) {
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        ColorUtils(-143763630, RxAppBarLayout.ColorUtilsCompanion(), RIPEMD160.KeyGenerator.IsEnabledMessage(), new Object[]{this, p0}, iColorUtilsCompanion, 143763632, RxAppBarLayout.ColorUtilsCompanion());
    }

    public static final /* synthetic */ List ColorUtils(FacialBiometricsActivity facialBiometricsActivity) {
        return (List) ColorUtils(-1537860724, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{facialBiometricsActivity}, RxAppBarLayout.ColorUtilsCompanion(), 1537860729, RxAppBarLayout.ColorUtilsCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessage(FacialBiometricsActivity facialBiometricsActivity, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(facialBiometricsActivity, bool);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit ColorUtils(FacialBiometricsActivity facialBiometricsActivity, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        Unit unit = (Unit) ColorUtils(-2145867046, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{facialBiometricsActivity, bool}, iColorUtilsCompanion, 2145867047, RxAppBarLayout.ColorUtilsCompanion());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessage(FacialBiometricsActivity facialBiometricsActivity, FacialBiometricsResult facialBiometricsResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(facialBiometricsActivity, facialBiometricsResult);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 57;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 81 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ FacialBiometricsLegacyInteractor ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsLegacyInteractor facialBiometricsLegacyInteractorICustomTabsCallbackDefault = ICustomTabsCallbackDefault();
        int i4 = WakelockPlusApiCompanioncodec2 + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricsLegacyInteractorICustomTabsCallbackDefault;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(ListenableFuture listenableFuture, FacialBiometricsActivity facialBiometricsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(listenableFuture, facialBiometricsActivity);
        int i4 = WakelockPlusApiCompanioncodec2 + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(FacialBiometricsActivity facialBiometricsActivity, Boolean bool) {
        return (Unit) ColorUtils(1022320175, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{facialBiometricsActivity, bool}, RxAppBarLayout.ColorUtilsCompanion(), -1022320171, RxAppBarLayout.ColorUtilsCompanion());
    }

    public static /* synthetic */ void ColorUtilsCompanion(FacialBiometricsActivity facialBiometricsActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(facialBiometricsActivity, view);
        if (i3 == 0) {
            int i4 = 1 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 87;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(FacialBiometricsActivity facialBiometricsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 37;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApi(facialBiometricsActivity);
        }
        WakelockPlusApi(facialBiometricsActivity);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ OtpTokenProvider FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        int iColorUtilsCompanion2 = RxAppBarLayout.ColorUtilsCompanion();
        OtpTokenProvider otpTokenProvider = (OtpTokenProvider) ColorUtils(-1785053059, RxAppBarLayout.ColorUtilsCompanion(), iColorUtilsCompanion2, new Object[0], iColorUtilsCompanion, 1785053065, RxAppBarLayout.ColorUtilsCompanion());
        int i4 = WakelockPlusApiCompanioncodec2 + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return otpTokenProvider;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SomaOverlayLoadingAlert IsEnabledMessage(FacialBiometricsActivity facialBiometricsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return ToggleMessageCompanion(facialBiometricsActivity);
        }
        ToggleMessageCompanion(facialBiometricsActivity);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ExecutorService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return ToggleMessageCompanion();
        }
        ToggleMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AppSchedulers ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        AppSchedulers appSchedulersToggleMessage = ToggleMessage();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return appSchedulersToggleMessage;
    }

    public static /* synthetic */ FacialBiometricsViewModel FlutterError(FacialBiometricsActivity facialBiometricsActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return (FacialBiometricsViewModel) ColorUtils(522950076, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{facialBiometricsActivity}, RxAppBarLayout.ColorUtilsCompanion(), -522950068, RxAppBarLayout.ColorUtilsCompanion());
        }
        int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(FacialBiometricsActivity facialBiometricsActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
            ColorUtils(-572155058, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{facialBiometricsActivity, view}, iColorUtilsCompanion, 572155068, RxAppBarLayout.ColorUtilsCompanion());
        } else {
            int iColorUtilsCompanion2 = RxAppBarLayout.ColorUtilsCompanion();
            ColorUtils(-572155058, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{facialBiometricsActivity, view}, iColorUtilsCompanion2, 572155068, RxAppBarLayout.ColorUtilsCompanion());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(FacialBiometricsActivity facialBiometricsActivity, Pair pair) {
        return (Unit) ColorUtils(1092292254, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{facialBiometricsActivity, pair}, RxAppBarLayout.ColorUtilsCompanion(), -1092292245, RxAppBarLayout.ColorUtilsCompanion());
    }

    public static /* synthetic */ UserFlow IsEnabledMessageCompanion(FacialBiometricsActivity facialBiometricsActivity) {
        UserFlow userFlow;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            int iColorUtilsCompanion = RxAppBarLayout.ColorUtilsCompanion();
            userFlow = (UserFlow) ColorUtils(-607971368, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{facialBiometricsActivity}, iColorUtilsCompanion, 607971379, RxAppBarLayout.ColorUtilsCompanion());
            int i3 = 41 / 0;
        } else {
            int iColorUtilsCompanion2 = RxAppBarLayout.ColorUtilsCompanion();
            userFlow = (UserFlow) ColorUtils(-607971368, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{facialBiometricsActivity}, iColorUtilsCompanion2, 607971379, RxAppBarLayout.ColorUtilsCompanion());
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return userFlow;
    }
}
