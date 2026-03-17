package br.com.xpinc.mobile.facialbiometrics.signup.presentation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentManager;
import androidx.view.ViewModelLazy;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.viewmodel.CreationExtras;
import br.com.rico.mobile.R;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsCallback;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsProcessor;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK;
import br.com.xpinc.mobile.facialbiometrics.configuration.FeatureManager;
import br.com.xpinc.mobile.facialbiometrics.configuration.models.OtpToken;
import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow;
import br.com.xpinc.mobile.facialbiometrics.databinding.ActivitySignupBinding;
import br.com.xpinc.mobile.facialbiometrics.di.FacialServiceLocator;
import br.com.xpinc.mobile.facialbiometrics.di.FacialServiceLocatorIdentifier;
import br.com.xpinc.mobile.facialbiometrics.processor.facetec.colors.FacetecTheme;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.models.InitializeDetailsVO;
import br.com.xpinc.mobile.facialbiometrics.shared.ModalDialogBuilder;
import br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers;
import br.com.xpinc.mobile.facialbiometrics.signup.domain.SignupInteractor;
import br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegate;
import br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignUpAfterFacialBiometricCollectionDelegateImpl;
import br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignupViewModelState;
import br.com.xpinc.mobile.facialbiometrics.signup.presentation.model.SignUpResultVO;
import br.com.xpinc.mobile.facialbiometrics.signup.presentation.viewmodel.SignupViewModel;
import br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusAnalytics;
import com.dynatrace.android.callback.Callback;
import com.facetec.sdk.FaceTecAuditTrailType;
import com.facetec.sdk.FaceTecFaceScanProcessor;
import com.facetec.sdk.FaceTecFaceScanResultCallback;
import com.facetec.sdk.FaceTecSDK;
import com.facetec.sdk.FaceTecSDKStatus;
import com.facetec.sdk.FaceTecSessionActivity;
import com.facetec.sdk.FaceTecSessionResult;
import com.facetec.sdk.FaceTecSessionStatus;
import com.google.common.primitives.ImmutableDoubleArray;
import com.samsung.android.sdk.samsungpay.v2.PartnerRequest;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;
import io.ktor.client.request.BuildersKt$post$$inlined$request$5;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 U2\u00020\u0001:\u0001UB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\f\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0014\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u0003J\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b \u0010\bJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b!\u0010\bJ\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020#H\u0002¢\u0006\u0004\b\u0014\u0010$J\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0003R\u001d\u0010+\u001a\u0004\u0018\u00010&8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001d\u00100\u001a\u0004\u0018\u00010,8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010/R\u001b\u0010\u001a\u001a\u0002018CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b2\u00103R\u001b\u0010\u0014\u001a\u0002048CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b0\u0010(\u001a\u0004\b5\u00106R\u001d\u0010\f\u001a\u0004\u0018\u0001078CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b8\u0010(\u001a\u0004\b9\u0010:R\u001b\u0010-\u001a\u00020;8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b2\u0010(\u001a\u0004\b<\u0010=R\u001d\u00108\u001a\u0004\u0018\u00010>8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010(\u001a\u0004\b?\u0010@R\u001d\u0010D\u001a\u0004\u0018\u00010A8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b.\u0010(\u001a\u0004\bB\u0010CR\u0014\u0010G\u001a\u00020E8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b+\u0010FR\u001b\u0010'\u001a\u00020H8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b)\u0010(\u001a\u0004\bI\u0010JR\u001b\u0010?\u001a\u00020K8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\bG\u0010(\u001a\u0004\bL\u0010MR\u001b\u00109\u001a\u00020N8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b5\u0010(\u001a\u0004\bO\u0010PR\u0016\u0010S\u001a\u00020Q8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u001a\u0010RR\u0016\u00105\u001a\u00020\u00128\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b?\u0010TR\u0016\u00102\u001a\u00020\u00128\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b9\u0010TR\u0016\u0010.\u001a\u00020\u00128\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010<\u001a\u00020\u00128\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bD\u0010T"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/SignupActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "ICustomTabsServiceDefault", "IEngagementSignalsCallbackDefault", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/model/SignUpResultVO$Success;", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/model/SignUpResultVO$Success;)V", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/model/SignUpResultVO$Failure;", "ICustomTabsServiceStub", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;)V", "", "p1", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;Z)V", "ICustomTabsCallback_Parcel", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/InitializeDetailsVO;", "(Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/InitializeDetailsVO;)V", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V", "IEngagementSignalsCallback", "onDestroy", "onResume", "onLowMemory", "onSaveInstanceState", "onRestoreInstanceState", "onBackPressed", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/delegates/SignupViewModelState;", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/delegates/SignupViewModelState;)V", "ICustomTabsServiceStubProxy", "Lbr/com/xpinc/mobile/facialbiometrics/signup/domain/SignupInteractor;", "ToggleMessageCompanion", "Lkotlin/Lazy;", "CoroutineDebuggingKt", "()Lbr/com/xpinc/mobile/facialbiometrics/signup/domain/SignupInteractor;", "FlutterError", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsProcessor;", "Messages_gKt", "ICustomTabsCallbackDefault", "()Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsProcessor;", "ColorUtils", "Lbr/com/xpinc/mobile/facialbiometrics/processor/facetec/colors/FacetecTheme;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()Lbr/com/xpinc/mobile/facialbiometrics/processor/facetec/colors/FacetecTheme;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;", "WakelockPlusApiCompanioncodec2", "()Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FeatureManager;", "ToggleMessage", "WakelockPlusApiCodec", "()Lbr/com/xpinc/mobile/facialbiometrics/configuration/FeatureManager;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/delegates/SignUpAfterFacialBiometricCollectionDelegate;", "_CREATION", "()Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/delegates/SignUpAfterFacialBiometricCollectionDelegate;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/SignupAnalytics;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/SignupAnalytics;", "Lbr/com/xpinc/mobile/facialbiometrics/userstatus/presentation/UserStatusAnalytics;", "ICustomTabsCallbackStub", "()Lbr/com/xpinc/mobile/facialbiometrics/userstatus/presentation/UserStatusAnalytics;", "WakelockPlusApi", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/SignupActivity$facialBiometricsCallback$1;", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/SignupActivity$facialBiometricsCallback$1;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/viewmodel/SignupViewModel;", "ICustomTabsService", "()Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/viewmodel/SignupViewModel;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/ModalDialogBuilder;", "_BOUNDARY", "()Lbr/com/xpinc/mobile/facialbiometrics/shared/ModalDialogBuilder;", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;", "ICustomTabsCallback", "()Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;", "Lbr/com/xpinc/mobile/facialbiometrics/databinding/ActivitySignupBinding;", "Lbr/com/xpinc/mobile/facialbiometrics/databinding/ActivitySignupBinding;", "ArtificialStackFrames", "Z", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SignupActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int ICustomTabsCallback = 0;
    private static int ICustomTabsService = 1;
    private static int _BOUNDARY = 0;
    private static int _CREATION = 1;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ActivitySignupBinding ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private boolean _CREATION;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$$ExternalSyntheticLambda16
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 81;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int iIsEnabledMessage = ImmutableDoubleArray.Builder.IsEnabledMessage();
                return (SignupInteractor) SignupActivity.IsEnabledMessage(new Object[0], ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 1328655876, ImmutableDoubleArray.Builder.IsEnabledMessage(), iIsEnabledMessage, -1328655865);
            }
            int iIsEnabledMessage2 = ImmutableDoubleArray.Builder.IsEnabledMessage();
            int i3 = 37 / 0;
            return (SignupInteractor) SignupActivity.IsEnabledMessage(new Object[0], ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 1328655876, ImmutableDoubleArray.Builder.IsEnabledMessage(), iIsEnabledMessage2, -1328655865);
        }
    });

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$$ExternalSyntheticLambda18
        private static int ColorUtils = 1;
        private static int FlutterError;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 67;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iIsEnabledMessage = ImmutableDoubleArray.Builder.IsEnabledMessage();
            FacialBiometricsProcessor facialBiometricsProcessor = (FacialBiometricsProcessor) SignupActivity.IsEnabledMessage(new Object[0], ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1254461281, ImmutableDoubleArray.Builder.IsEnabledMessage(), iIsEnabledMessage, 1254461291);
            int i4 = ColorUtils + 95;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return facialBiometricsProcessor;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$$ExternalSyntheticLambda0
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            FacetecTheme facetecTheme;
            int i = 2 % 2;
            int i2 = FlutterError + 13;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int iIsEnabledMessage = ImmutableDoubleArray.Builder.IsEnabledMessage();
                facetecTheme = (FacetecTheme) SignupActivity.IsEnabledMessage(new Object[0], ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1247168200, ImmutableDoubleArray.Builder.IsEnabledMessage(), iIsEnabledMessage, 1247168202);
                int i3 = 83 / 0;
            } else {
                int iIsEnabledMessage2 = ImmutableDoubleArray.Builder.IsEnabledMessage();
                facetecTheme = (FacetecTheme) SignupActivity.IsEnabledMessage(new Object[0], ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1247168200, ImmutableDoubleArray.Builder.IsEnabledMessage(), iIsEnabledMessage2, 1247168202);
            }
            int i4 = FlutterError + 47;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return facetecTheme;
            }
            throw null;
        }
    });

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$$ExternalSyntheticLambda1
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 67;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return SignupActivity.ToggleMessageCompanion();
            }
            SignupActivity.ToggleMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    });

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$$ExternalSyntheticLambda2
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 7;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            FeatureManager featureManagerIsEnabledMessage = SignupActivity.IsEnabledMessage();
            int i4 = IsEnabledMessage + 111;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 89 / 0;
            }
            return featureManagerIsEnabledMessage;
        }
    });

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final Lazy Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$$ExternalSyntheticLambda3
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 43;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl = (SignUpAfterFacialBiometricCollectionDelegateImpl) SignupActivity.IsEnabledMessage(new Object[]{this.ColorUtilsCompanion}, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 1335489604, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1335489603);
            int i4 = FlutterError + 39;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 8 / 0;
            }
            return signUpAfterFacialBiometricCollectionDelegateImpl;
        }
    });

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy ToggleMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$$ExternalSyntheticLambda4
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 107;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            SignupAnalytics signupAnalyticsColorUtilsCompanion = SignupActivity.ColorUtilsCompanion();
            int i4 = FlutterError + 35;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return signupAnalyticsColorUtilsCompanion;
        }
    });

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final Lazy WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$$ExternalSyntheticLambda5
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 25;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                SignupActivity.ColorUtils();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            UserStatusAnalytics userStatusAnalyticsColorUtils = SignupActivity.ColorUtils();
            int i3 = ColorUtils + 25;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return userStatusAnalyticsColorUtils;
        }
    });

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SignupActivity$facialBiometricsCallback$1 WakelockPlusApiCompanion = new FacialBiometricsCallback() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$facialBiometricsCallback$1
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        @Override // br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsCallback
        public final void ColorUtilsCompanion(OtpToken otpToken) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 33;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            FacialBiometricsCallback.DefaultImpls.ColorUtils(otpToken);
            int i4 = FlutterError + 19;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        @Override // br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsCallback
        public final void FlutterError(FacialBiometricsFlow facialBiometricsFlow) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 99;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            FacialBiometricsCallback.DefaultImpls.FlutterError(facialBiometricsFlow);
            int i4 = FlutterError + 123;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 51 / 0;
            }
        }

        @Override // br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsCallback
        public final void FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 31;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    };

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda1 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$$ExternalSyntheticLambda7
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 33;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            ModalDialogBuilder modalDialogBuilderColorUtilsCompanion = SignupActivity.ColorUtilsCompanion(this.ColorUtilsCompanion);
            if (i3 == 0) {
                int i4 = 43 / 0;
            }
            return modalDialogBuilderColorUtilsCompanion;
        }
    });

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCodec = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$$ExternalSyntheticLambda17
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 39;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return (UserFlow) SignupActivity.IsEnabledMessage(new Object[]{this.FlutterError}, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 1909912370, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1909912357);
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    });

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanioncodec2 = true;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0 = true;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private boolean ICustomTabsCallbackDefault = true;

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~(i7 | i6);
        int i9 = ~(i6 | i3);
        int i10 = i7 | (~i6);
        int i11 = i9 | (~(i10 | i5));
        int i12 = (~i5) | i10;
        int i13 = i6 + i3 + i + (1134938392 * i4) + ((-1730424158) * i2);
        int i14 = i13 * i13;
        int i15 = (1345404558 * i6) + 1061748736 + ((-382549644) * i3) + (1727954202 * i8) + ((-1283506547) * i11) + (1283506547 * i12) + ((-1666056192) * i) + (1924136960 * i4) + (748945408 * i2) + (912850944 * i14);
        int i16 = (i6 * 1914917686) + 639827133 + (i3 * 1914918628) + (i8 * (-942)) + (i11 * (-471)) + (i12 * 471) + (i * 1914918157) + (i4 * (-1451741640)) + (i2 * (-1338016710)) + (i14 * (-1605042176));
        switch (i15 + (i16 * i16 * (-230752256))) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return ColorUtilsCompanion(objArr);
            case 5:
                return WakelockPlusApi(objArr);
            case 6:
                return WakelockPlusApiCompanion(objArr);
            case 7:
                return ToggleMessage(objArr);
            case 8:
                return Messages_gKt(objArr);
            case 9:
                return ToggleMessageCompanion(objArr);
            case 10:
                return WakelockPlusApiCodec(objArr);
            case 11:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 12:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 13:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 14:
                return ArtificialStackFrames(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$facialBiometricsCallback$1] */
    public SignupActivity() {
        final SignupActivity signupActivity = this;
        this.ToggleMessageCompanion = new ViewModelLazy(Reflection.getOrCreateKotlinClass(SignupViewModel.class), new Function0<ViewModelStore>() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$special$$inlined$viewModels$default$2
            private static int $ColorUtils = 0;
            private static int $FlutterError = 1;

            public final ViewModelStore FlutterError() {
                int i = 2 % 2;
                int i2 = $ColorUtils + 65;
                $FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    Intrinsics.checkNotNullExpressionValue(signupActivity.getStore(), "");
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                ViewModelStore store = signupActivity.getStore();
                Intrinsics.checkNotNullExpressionValue(store, "");
                int i3 = $ColorUtils + 5;
                $FlutterError = i3 % 128;
                int i4 = i3 % 2;
                return store;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelStore invoke() {
                int i = 2 % 2;
                int i2 = $FlutterError + 111;
                $ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                ViewModelStore viewModelStoreFlutterError = FlutterError();
                int i4 = $FlutterError + 97;
                $ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return viewModelStoreFlutterError;
                }
                throw null;
            }

            {
                super(0);
            }
        }, new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 5;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factoryWakelockPlusApi = SignupActivity.WakelockPlusApi(this.IsEnabledMessageCompanion);
                int i4 = ColorUtils + 55;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return factoryWakelockPlusApi;
            }
        }, new Function0<CreationExtras>() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$special$$inlined$viewModels$default$3
            private static int $ColorUtilsCompanion = 0;
            private static int $FlutterError = 1;
            final /* synthetic */ Function0 $ColorUtils = null;

            public final CreationExtras ColorUtils() {
                CreationExtras defaultViewModelCreationExtras;
                int i = 2 % 2;
                int i2 = $FlutterError + 53;
                $ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Function0 function0 = this.$ColorUtils;
                if (function0 == null || (defaultViewModelCreationExtras = (CreationExtras) function0.invoke()) == null) {
                    defaultViewModelCreationExtras = signupActivity.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "");
                }
                int i4 = $ColorUtilsCompanion + 29;
                $FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 41 / 0;
                }
                return defaultViewModelCreationExtras;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ CreationExtras invoke() {
                int i = 2 % 2;
                int i2 = $ColorUtilsCompanion + 111;
                $FlutterError = i2 % 128;
                int i3 = i2 % 2;
                CreationExtras creationExtrasColorUtils = ColorUtils();
                int i4 = $FlutterError + 97;
                $ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return creationExtrasColorUtils;
                }
                throw null;
            }

            {
                super(0);
            }
        });
    }

    public static final /* synthetic */ void ColorUtils(SignupActivity signupActivity, SignupViewModelState signupViewModelState) throws Throwable {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 67;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        signupActivity.ColorUtilsCompanion(signupViewModelState);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void ColorUtilsCompanion(SignupActivity signupActivity, SignUpResultVO.Success success) {
        int i = 2 % 2;
        int i2 = _CREATION + 11;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        signupActivity.IsEnabledMessage(success);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = _BOUNDARY + 79;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 4 / 0;
        }
    }

    public static final /* synthetic */ void FlutterError(SignupActivity signupActivity, FacialBiometricsResult facialBiometricsResult) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 21;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        signupActivity.IsEnabledMessage(facialBiometricsResult);
        int i4 = _BOUNDARY + 51;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void IsEnabledMessage(SignupActivity signupActivity, SignUpResultVO.Failure failure) {
        int i = 2 % 2;
        int i2 = _CREATION + 113;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        signupActivity.ICustomTabsServiceStub();
        if (i3 != 0) {
            int i4 = 97 / 0;
        }
        int i5 = _BOUNDARY + 89;
        _CREATION = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 59 / 0;
        }
    }

    private final SignupInteractor CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = _CREATION + 59;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SignupInteractor signupInteractor = (SignupInteractor) this.FlutterError.getValue();
        int i4 = _CREATION + 125;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 35 / 0;
        }
        return signupInteractor;
    }

    private final FacialBiometricsProcessor ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 51;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return (FacialBiometricsProcessor) this.ColorUtils.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final FacialBiometricsProcessor ICustomTabsService_Parcel() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 117;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        int iFlutterError = BuildersKt$post$$inlined$request$5.FlutterError();
        int iFlutterError2 = BuildersKt$post$$inlined$request$5.FlutterError();
        int iFlutterError3 = BuildersKt$post$$inlined$request$5.FlutterError();
        FacialBiometricsProcessor facialBiometricsProcessor = (FacialBiometricsProcessor) FacialBiometricsSDK.IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 1614171277, iFlutterError, new Object[0], iFlutterError2, iFlutterError3, -1614171274);
        int i4 = _BOUNDARY + 89;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 31 / 0;
        }
        return facialBiometricsProcessor;
    }

    private static final FacetecTheme WakelockPlusApiCompanion() {
        int i = 2 % 2;
        FacetecTheme facetecTheme = new FacetecTheme();
        int i2 = _BOUNDARY + 15;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        return facetecTheme;
    }

    private final FacetecTheme WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = _CREATION + 87;
        _BOUNDARY = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        FacetecTheme facetecTheme = (FacetecTheme) this.IsEnabledMessageCompanion.getValue();
        int i3 = _CREATION + 49;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 == 0) {
            return facetecTheme;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SignupActivity signupActivity = (SignupActivity) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 57;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        AppSchedulers appSchedulers = (AppSchedulers) signupActivity.ColorUtilsCompanion.getValue();
        int i4 = _CREATION + 29;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            return appSchedulers;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final AppSchedulers ToggleMessage() {
        AppSchedulers appSchedulers;
        int i = 2 % 2;
        int i2 = _CREATION + 79;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
            FacialServiceLocator facialServiceLocatorIsEnabledMessageCompanion = FacialBiometricsSDK.IsEnabledMessageCompanion();
            if (facialServiceLocatorIsEnabledMessageCompanion == null || (appSchedulers = (AppSchedulers) facialServiceLocatorIsEnabledMessageCompanion.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(AppSchedulers.class), "appSchedulers"))) == null) {
                appSchedulers = new AppSchedulers(null, null, null, 7, null);
            }
            int i3 = _BOUNDARY + 119;
            _CREATION = i3 % 128;
            int i4 = i3 % 2;
            return appSchedulers;
        }
        FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final FeatureManager WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 117;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        FeatureManager featureManager = (FeatureManager) this.IsEnabledMessage.getValue();
        int i4 = _BOUNDARY + 99;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return featureManager;
    }

    private final SignUpAfterFacialBiometricCollectionDelegate _CREATION() {
        int i = 2 % 2;
        int i2 = _CREATION + 21;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SignUpAfterFacialBiometricCollectionDelegate signUpAfterFacialBiometricCollectionDelegate = (SignUpAfterFacialBiometricCollectionDelegate) this.Messages_gKt.getValue();
        int i4 = _BOUNDARY + 31;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            return signUpAfterFacialBiometricCollectionDelegate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SignUpAfterFacialBiometricCollectionDelegateImpl WakelockPlusApiCompanionExternalSyntheticLambda1(SignupActivity signupActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(signupActivity, "");
        SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImpl = new SignUpAfterFacialBiometricCollectionDelegateImpl(signupActivity.CoroutineDebuggingKt(), (AppSchedulers) IsEnabledMessage(new Object[]{signupActivity}, ImmutableDoubleArray.Builder.IsEnabledMessage(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_shareactionprovider_share_with_application).substring(7, 8).codePointAt(0) - 303596283, 1649769252, 1522229567 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(11), PartnerRequest.Builder.IsEnabledMessageCompanion(), -1649769252));
        int i2 = _BOUNDARY + 107;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        return signUpAfterFacialBiometricCollectionDelegateImpl;
    }

    private final SignupAnalytics WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 61;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return (SignupAnalytics) this.ToggleMessage.getValue();
        }
        int i3 = 34 / 0;
        return (SignupAnalytics) this.ToggleMessage.getValue();
    }

    private final UserStatusAnalytics ICustomTabsCallbackStub() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 111;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        UserStatusAnalytics userStatusAnalytics = (UserStatusAnalytics) this.WakelockPlusApi.getValue();
        int i4 = _CREATION + 43;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 15 / 0;
        }
        return userStatusAnalytics;
    }

    private final SignupViewModel ICustomTabsService() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 49;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        SignupViewModel signupViewModel = (SignupViewModel) this.ToggleMessageCompanion.getValue();
        int i4 = _CREATION + 63;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return signupViewModel;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        SignupActivity signupActivity = (SignupActivity) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(signupActivity, "");
        SignupViewModel.Factory factory = new SignupViewModel.Factory(signupActivity.ICustomTabsCallback(), signupActivity.ICustomTabsCallbackDefault(), signupActivity._CREATION(), signupActivity.WakelockPlusApiCompanionExternalSyntheticLambda1(), signupActivity.ICustomTabsCallbackStub(), signupActivity.CoroutineDebuggingKt(), (AppSchedulers) IsEnabledMessage(new Object[]{signupActivity}, ImmutableDoubleArray.Builder.IsEnabledMessage(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_shareactionprovider_share_with_application).substring(7, 8).codePointAt(0) - 303596283, 1649769252, 1522229567 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(11), PartnerRequest.Builder.IsEnabledMessageCompanion(), -1649769252), signupActivity.WakelockPlusApiCompanion);
        int i2 = _BOUNDARY + 33;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        return factory;
    }

    private static final ModalDialogBuilder Messages_gKt(SignupActivity signupActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(signupActivity, "");
        Resources resources = signupActivity.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "");
        ModalDialogBuilder modalDialogBuilder = new ModalDialogBuilder(resources);
        int i2 = _CREATION + 117;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        return modalDialogBuilder;
    }

    private final ModalDialogBuilder _BOUNDARY() {
        int i = 2 % 2;
        int i2 = _CREATION + 23;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            return (ModalDialogBuilder) this.WakelockPlusApiCompanionExternalSyntheticLambda1.getValue();
        }
        throw null;
    }

    private final UserFlow ICustomTabsCallback() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 31;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return (UserFlow) this.WakelockPlusApiCodec.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final UserFlow ArtificialStackFrames(SignupActivity signupActivity) {
        int i = 2 % 2;
        int i2 = _CREATION + 59;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(signupActivity, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(signupActivity, "");
        UserFlow userFlow = (UserFlow) signupActivity.getIntent().getParcelableExtra("BUNDLE_USER_FLOW");
        if (userFlow == null) {
            FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[SignupActivity][userFlow] Using fallback");
            userFlow = new UserFlow(null, null, null, false, 0L, 31, null);
        }
        int i3 = _CREATION + 123;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 == 0) {
            return userFlow;
        }
        throw null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 67;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[SignupActivity][onCreate]");
        this.ArtificialStackFrames = (ActivitySignupBinding) DataBindingUtil.setContentView(this, br.com.xpinc.mobile.facialbiometrics.R.layout.FlutterError);
        IsEnabledMessage(new Object[]{this}, PartnerRequest.Builder.IsEnabledMessageCompanion(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1570976460, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 1570976468);
        IEngagementSignalsCallbackDefault();
        int i4 = _BOUNDARY + 121;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        SignupActivity signupActivity = (SignupActivity) objArr[0];
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[SignupActivity][observeStates]");
        SignupActivity signupActivity2 = signupActivity;
        ((SingleLiveEvent) SignupViewModel.ColorUtilsCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1972509993, new Object[]{signupActivity.ICustomTabsService()}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1972509993)).observe(signupActivity2, new SafeObserver(new SignupActivity$observeStates$1(signupActivity)));
        signupActivity.ICustomTabsService().ToggleMessageCompanion().observe(signupActivity2, new SafeObserver(new SignupActivity$observeStates$2(signupActivity)));
        signupActivity.ICustomTabsService().IsEnabledMessage().observe(signupActivity2, new SafeObserver(new SignupActivity$observeStates$3(signupActivity)));
        signupActivity.ICustomTabsService().WakelockPlusApiCompanioncodec2().observe(signupActivity2, new SafeObserver(new SignupActivity$observeStates$4(signupActivity)));
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) SignupViewModel.ColorUtilsCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1634275249, new Object[]{signupActivity.ICustomTabsService()}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1634275256);
        ActivitySignupBinding activitySignupBinding = signupActivity.ArtificialStackFrames;
        Object obj = null;
        if (activitySignupBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = _CREATION + 117;
            _BOUNDARY = i2 % 128;
            int i3 = i2 % 2;
            activitySignupBinding = null;
        }
        singleLiveEvent.observe(signupActivity2, new SafeObserver(new SignupActivity$observeStates$5(activitySignupBinding.WakelockPlusApiCompanionExternalSyntheticLambda1)));
        int i4 = _BOUNDARY + 53;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static final void ToggleMessage(SignupActivity signupActivity) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 123;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(signupActivity, "");
        signupActivity.onBackPressed();
        int i4 = _CREATION + 121;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda0(SignupActivity signupActivity) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 41;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(signupActivity, "");
        signupActivity.ICustomTabsCallback_Parcel();
        int i4 = _CREATION + 67;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IEngagementSignalsCallbackDefault() {
        Spanned spannedFromHtml;
        int i = 2 % 2;
        int i2 = _BOUNDARY + 67;
        _CREATION = i2 % 128;
        ActivitySignupBinding activitySignupBinding = null;
        if (i2 % 2 == 0) {
            FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[SignupActivity][setUpView]");
            activitySignupBinding.hashCode();
            throw null;
        }
        FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[SignupActivity][setUpView]");
        ActivitySignupBinding activitySignupBinding2 = this.ArtificialStackFrames;
        if (activitySignupBinding2 == null) {
            int i3 = _CREATION + 55;
            _BOUNDARY = i3 % 128;
            if (i3 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i4 = 74 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            activitySignupBinding2 = null;
        }
        SomaToolbar somaToolbar = activitySignupBinding2.ToggleMessage;
        somaToolbar.setTitle(getString(br.com.xpinc.mobile.facialbiometrics.R.string.ColorUtils));
        somaToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$$ExternalSyntheticLambda13
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = FlutterError + 5;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    SignupActivity.IsEnabledMessage(new Object[]{this.IsEnabledMessageCompanion, view}, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -653191218, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 653191225);
                } else {
                    SignupActivity.IsEnabledMessage(new Object[]{this.IsEnabledMessageCompanion, view}, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -653191218, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 653191225);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }
        });
        ActivitySignupBinding activitySignupBinding3 = this.ArtificialStackFrames;
        if (activitySignupBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activitySignupBinding3 = null;
        }
        activitySignupBinding3.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$$ExternalSyntheticLambda14
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = FlutterError + 25;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                SignupActivity.IsEnabledMessage(new Object[]{this.IsEnabledMessageCompanion, view}, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1036099976, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 1036099985);
                int i8 = ColorUtils + 29;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
            }
        });
        ActivitySignupBinding activitySignupBinding4 = this.ArtificialStackFrames;
        if (activitySignupBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = _BOUNDARY + 91;
            _CREATION = i5 % 128;
            int i6 = i5 % 2;
        } else {
            activitySignupBinding = activitySignupBinding4;
        }
        SomaTextView somaTextView = activitySignupBinding.WakelockPlusApiCompanioncodec2;
        if (Build.VERSION.SDK_INT >= 24) {
            int i7 = _CREATION + 23;
            _BOUNDARY = i7 % 128;
            int i8 = i7 % 2;
            spannedFromHtml = Html.fromHtml(getString(br.com.xpinc.mobile.facialbiometrics.R.string.ColorUtilsCompanion), 63);
        } else {
            spannedFromHtml = Html.fromHtml(getString(br.com.xpinc.mobile.facialbiometrics.R.string.ColorUtilsCompanion));
        }
        somaTextView.setText(spannedFromHtml);
    }

    private final void IsEnabledMessage(SignUpResultVO.Success p0) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 83;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanioncodec2 = false;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
        ICustomTabsService().ICustomTabsService();
        ActivitySignupBinding activitySignupBinding = this.ArtificialStackFrames;
        ActivitySignupBinding activitySignupBinding2 = null;
        if (activitySignupBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activitySignupBinding = null;
        }
        SomaDialog somaDialog = activitySignupBinding.ColorUtils.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaDialog, "");
        somaDialog.setVisibility(0);
        ActivitySignupBinding activitySignupBinding3 = this.ArtificialStackFrames;
        if (activitySignupBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activitySignupBinding3 = null;
        }
        activitySignupBinding3.ColorUtils.ColorUtilsCompanion.setTitle(getResources().getString(p0.getDialogTitle()));
        ActivitySignupBinding activitySignupBinding4 = this.ArtificialStackFrames;
        if (activitySignupBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activitySignupBinding4 = null;
        }
        activitySignupBinding4.ColorUtils.ColorUtils.setText(getResources().getString(p0.getMessageRes()));
        ActivitySignupBinding activitySignupBinding5 = this.ArtificialStackFrames;
        if (activitySignupBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activitySignupBinding5 = null;
        }
        activitySignupBinding5.ColorUtils.ColorUtilsCompanion.setMessage(getResources().getString(p0.getDialogMessage()));
        ActivitySignupBinding activitySignupBinding6 = this.ArtificialStackFrames;
        if (activitySignupBinding6 == null) {
            int i4 = _BOUNDARY + 1;
            _CREATION = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = _BOUNDARY + 81;
            _CREATION = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 4 / 2;
            }
            activitySignupBinding6 = null;
        }
        activitySignupBinding6.ColorUtils.IsEnabledMessageCompanion.setVisibility(0);
        ActivitySignupBinding activitySignupBinding7 = this.ArtificialStackFrames;
        if (activitySignupBinding7 == null) {
            int i8 = _BOUNDARY + 107;
            _CREATION = i8 % 128;
            int i9 = i8 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i9 == 0) {
                int i10 = 68 / 0;
            }
        } else {
            activitySignupBinding2 = activitySignupBinding7;
        }
        activitySignupBinding2.ColorUtils.FlutterError.setVisibility(8);
    }

    private final void IsEnabledMessage(FacialBiometricsResult p0) {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        StringBuilder sb = new StringBuilder("[SignupActivity][onFacialBiometricsResult] facialBiometricsResult: ");
        sb.append(p0);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        ICustomTabsService().ToggleMessage();
        SignupViewModel.ColorUtilsCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1898718062, new Object[]{ICustomTabsService(), p0}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1898718057);
        IEngagementSignalsCallback();
        ColorUtilsCompanion(p0, p0 instanceof FacialBiometricsResult.BiometrySuccess);
        int i2 = _CREATION + 85;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ColorUtilsCompanion(final FacialBiometricsResult p0, final boolean p1) {
        int i = 2 % 2;
        ActivitySignupBinding activitySignupBinding = this.ArtificialStackFrames;
        Object obj = null;
        if (activitySignupBinding == null) {
            int i2 = _BOUNDARY + 19;
            _CREATION = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = _BOUNDARY + 15;
            _CREATION = i3 % 128;
            int i4 = i3 % 2;
            activitySignupBinding = null;
        }
        SomaLoadingButton somaLoadingButton = activitySignupBinding.IsEnabledMessageCompanion;
        somaLoadingButton.setLoading(false);
        somaLoadingButton.setEnabled(true);
        somaLoadingButton.setText(somaLoadingButton.getResources().getString(br.com.xpinc.mobile.facialbiometrics.R.string.Messages_gKt));
        somaLoadingButton.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$$ExternalSyntheticLambda15
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 1;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                SignupActivity.IsEnabledMessage(this.ColorUtils, p1, p0, view);
                int i8 = IsEnabledMessageCompanion + 33;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    int i9 = 85 / 0;
                }
            }
        });
        int i5 = _BOUNDARY + 95;
        _CREATION = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtilsCompanion(SignupActivity signupActivity, boolean z, FacialBiometricsResult facialBiometricsResult) {
        int i = 2 % 2;
        int i2 = _CREATION + 61;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(signupActivity, "");
            Intrinsics.checkNotNullParameter(facialBiometricsResult, "");
            boolean z2 = signupActivity.WakelockPlusApiCompanioncodec2;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(signupActivity, "");
        Intrinsics.checkNotNullParameter(facialBiometricsResult, "");
        if (!(!signupActivity.WakelockPlusApiCompanioncodec2)) {
            int i3 = _BOUNDARY + 45;
            _CREATION = i3 % 128;
            int i4 = i3 % 2;
            signupActivity.ICustomTabsService().ICustomTabsCallbackDefault();
        }
        signupActivity.setResult(z ? -1 : 0, signupActivity.getIntent().putExtra("BUNDLE_FACIAL_BIOMETRICS_RESULT", facialBiometricsResult));
        signupActivity.finish();
    }

    private final void ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        int i2 = _CREATION + 95;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        ICustomTabsService().ICustomTabsCallback();
        ICustomTabsService().WakelockPlusApiCompanionExternalSyntheticLambda0();
        int i4 = _CREATION + 75;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtilsCompanion(final InitializeDetailsVO p0) throws Throwable {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 5;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        FeatureManager featureManagerWakelockPlusApiCodec = WakelockPlusApiCodec();
        if (featureManagerWakelockPlusApiCodec != null && featureManagerWakelockPlusApiCodec.IsEnabledMessage()) {
            int i4 = _CREATION + 51;
            _BOUNDARY = i4 % 128;
            if (i4 % 2 == 0) {
                FaceTecSDK.setAuditTrailType(FaceTecAuditTrailType.FULL_RESOLUTION);
            } else {
                FaceTecSDK.setAuditTrailType(FaceTecAuditTrailType.FULL_RESOLUTION);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        WakelockPlusApiCompanionExternalSyntheticLambda0();
        SignupActivity signupActivity = this;
        FaceTecSDK.setCustomization(FacetecTheme.ColorUtils(signupActivity));
        FaceTecSDK.initializeInProductionMode(signupActivity, p0.getLicense(), p0.getDeviceKeyIdentifier(), p0.getPublicEncryptionKey(), new FaceTecSDK.InitializeCallback() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // com.facetec.sdk.FaceTecSDK.InitializeCallback
            public final void onCompletion(boolean z) {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 61;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    SignupActivity.ColorUtils(this.IsEnabledMessageCompanion, p0, z);
                    int i7 = 87 / 0;
                } else {
                    SignupActivity.ColorUtils(this.IsEnabledMessageCompanion, p0, z);
                }
                int i8 = IsEnabledMessage + 37;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
            }
        });
    }

    private static final void IsEnabledMessageCompanion(SignupActivity signupActivity, InitializeDetailsVO initializeDetailsVO, boolean z) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 85;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(signupActivity, "");
            Intrinsics.checkNotNullParameter(initializeDetailsVO, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(signupActivity, "");
        Intrinsics.checkNotNullParameter(initializeDetailsVO, "");
        if (z) {
            FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[SignupActivity][startFacetecSDK] SDK Inicializado");
            signupActivity.IsEnabledMessageCompanion(initializeDetailsVO.getSessionToken());
            return;
        }
        SignupViewModel signupViewModelICustomTabsService = signupActivity.ICustomTabsService();
        FaceTecSDKStatus status = FaceTecSDK.getStatus(signupActivity);
        StringBuilder sb = new StringBuilder("Fail initializing FaceTecSDK: ");
        sb.append(status);
        SignupViewModel.ColorUtilsCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1290316296, new Object[]{signupViewModelICustomTabsService, sb.toString()}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1290316293);
        FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[SignupActivity][startFacetecSDK] SDK não inicializado. Finalizando fluxo.");
        int i3 = _CREATION + 79;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 62 / 0;
        }
    }

    private final void IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = _CREATION + 33;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[SignupActivity][startBiometryV3Flow]");
            WakelockPlusApiCompanionExternalSyntheticLambda1();
            throw null;
        }
        FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[SignupActivity][startBiometryV3Flow]");
        SignupAnalytics signupAnalyticsWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (signupAnalyticsWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            int i3 = _BOUNDARY + 83;
            _CREATION = i3 % 128;
            if (i3 % 2 == 0) {
                signupAnalyticsWakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError();
                throw null;
            }
            signupAnalyticsWakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError();
        }
        FaceTecSessionActivity.createAndLaunchSession(this, new FaceTecFaceScanProcessor() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$$ExternalSyntheticLambda12
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // com.facetec.sdk.FaceTecFaceScanProcessor
            public final void processSessionWhileFaceTecSDKWaits(FaceTecSessionResult faceTecSessionResult, FaceTecFaceScanResultCallback faceTecFaceScanResultCallback) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 65;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                SignupActivity.IsEnabledMessage(new Object[]{this.IsEnabledMessage, faceTecSessionResult, faceTecFaceScanResultCallback}, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -896843361, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 896843375);
                int i7 = ColorUtilsCompanion + 5;
                ColorUtils = i7 % 128;
                if (i7 % 2 == 0) {
                    throw null;
                }
            }
        }, p0);
    }

    private static final void ColorUtilsCompanion(SignupActivity signupActivity, FaceTecSessionResult faceTecSessionResult, FaceTecFaceScanResultCallback faceTecFaceScanResultCallback) {
        FaceTecSessionStatus status;
        int i;
        FaceTecSessionStatus status2;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(signupActivity, "");
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        StringBuilder sb = new StringBuilder("[SignupActivity][startBiometryV3Flow]faceTecSessionResult: ");
        sb.append(faceTecSessionResult);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        if (faceTecSessionResult != null) {
            int i3 = _BOUNDARY + 61;
            _CREATION = i3 % 128;
            if (i3 % 2 == 0) {
                faceTecSessionResult.getStatus();
                throw null;
            }
            status = faceTecSessionResult.getStatus();
        } else {
            status = null;
        }
        if (status == null) {
            int i4 = _BOUNDARY + 107;
            _CREATION = i4 % 128;
            int i5 = i4 % 2;
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[status.ordinal()];
        }
        if (i == 1) {
            signupActivity._CREATION = false;
            FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[SignupActivity] SESSION_COMPLETED_SUCCESSFULLY");
            signupActivity.ICustomTabsService().FlutterError(faceTecSessionResult, faceTecFaceScanResultCallback);
            return;
        }
        int i6 = _CREATION + 53;
        _BOUNDARY = i6 % 128;
        int i7 = i6 % 2;
        if (i == 2 || i == 3) {
            FacialBiometricsSDK facialBiometricsSDK3 = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[SignupActivity] USER_CANCELLED");
            SignupViewModel signupViewModelICustomTabsService = signupActivity.ICustomTabsService();
            String strName = faceTecSessionResult.getStatus().name();
            StringBuilder sb2 = new StringBuilder("FaceTecSessionStatus: ");
            sb2.append(strName);
            signupViewModelICustomTabsService.ColorUtilsCompanion(sb2.toString());
            signupActivity._CREATION = false;
            return;
        }
        if (i == 4) {
            signupActivity._CREATION = true;
            if (signupActivity.ICustomTabsCallbackDefault) {
                return;
            }
            SignupViewModel.ColorUtilsCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1667774812, new Object[]{signupActivity.ICustomTabsService(), FacialBiometricsResult.Camera.PermissionDenied.INSTANCE, faceTecSessionResult.getStatus()}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1667774806);
            signupActivity._CREATION = false;
            return;
        }
        signupActivity._CREATION = false;
        FacialBiometricsSDK facialBiometricsSDK4 = FacialBiometricsSDK.FlutterError;
        if (faceTecSessionResult != null) {
            int i8 = _BOUNDARY + 55;
            _CREATION = i8 % 128;
            int i9 = i8 % 2;
            status2 = faceTecSessionResult.getStatus();
        } else {
            status2 = null;
        }
        StringBuilder sb3 = new StringBuilder("[SignupActivity] else: ");
        sb3.append(status2);
        FacialBiometricsSDK.ColorUtilsCompanion(sb3.toString());
        SignupViewModel.ColorUtilsCompanion(DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), 1667774812, new Object[]{signupActivity.ICustomTabsService(), FacialBiometricsResult.BiometryUnknownException.INSTANCE, faceTecSessionResult != null ? faceTecSessionResult.getStatus() : null}, DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), DaggerAppComponent.StockBaseTradeActivitySubcomponentImpl.StockBookingFragmentSubcomponentImplIA.ColorUtilsCompanion(), -1667774806);
    }

    private final void IEngagementSignalsCallback() {
        int i = 2 % 2;
        ActivitySignupBinding activitySignupBinding = this.ArtificialStackFrames;
        if (activitySignupBinding == null) {
            int i2 = _CREATION + 17;
            _BOUNDARY = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activitySignupBinding = null;
        }
        activitySignupBinding.ToggleMessage.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 29;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                SignupActivity.IsEnabledMessage(this.ColorUtils, view);
                if (i6 != 0) {
                    int i7 = 54 / 0;
                }
            }
        });
        int i4 = _BOUNDARY + 5;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        SignupActivity signupActivity = (SignupActivity) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 3;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(signupActivity, "");
        signupActivity.finish();
        int i4 = _CREATION + 61;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 27 / 0;
        }
        return null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = _CREATION + 47;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[SignupActivity][onDestroy]");
            super.onDestroy();
            int i3 = 14 / 0;
            return;
        }
        FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[SignupActivity][onDestroy]");
        super.onDestroy();
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) throws Throwable {
        SignupActivity signupActivity = (SignupActivity) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 25;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            super.onResume();
            boolean z = signupActivity.WakelockPlusApiCompanioncodec2;
            throw null;
        }
        super.onResume();
        if (signupActivity.WakelockPlusApiCompanioncodec2) {
            signupActivity.ICustomTabsService().CoroutineDebuggingKt();
        }
        if (!(!signupActivity._CREATION)) {
            signupActivity.ICustomTabsCallbackDefault = false;
            signupActivity.ColorUtilsCompanion(SignupViewModelState.FlutterError);
        }
        int i3 = _BOUNDARY + 33;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 83;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        super.onLowMemory();
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[SignupActivity][onLowMemory]");
        int i4 = _BOUNDARY + 1;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle p0) {
        int i = 2 % 2;
        int i2 = _CREATION + 73;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onSaveInstanceState(p0);
            FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[SignupActivity][onSaveInstanceState]");
            int i3 = 0 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onSaveInstanceState(p0);
            FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[SignupActivity][onSaveInstanceState]");
        }
        int i4 = _CREATION + 101;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.app.Activity
    protected final void onRestoreInstanceState(Bundle p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onRestoreInstanceState(p0);
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        StringBuilder sb = new StringBuilder("[SignupActivity][onSaveInstanceState] ");
        sb.append(p0);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        int i2 = _BOUNDARY + 65;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        SignupActivity signupActivity = (SignupActivity) objArr[0];
        int i = 2 % 2;
        int i2 = _CREATION + 25;
        _BOUNDARY = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[SignupActivity][onBackPressed]");
            signupActivity.ICustomTabsServiceStubProxy();
            int i3 = _BOUNDARY + 119;
            _CREATION = i3 % 128;
            int i4 = i3 % 2;
            return null;
        }
        FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[SignupActivity][onBackPressed]");
        signupActivity.ICustomTabsServiceStubProxy();
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(SignupViewModelState p0) throws Throwable {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        StringBuilder sb = new StringBuilder("[SignupActivity][onSignUpState] ");
        sb.append(p0);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        InitializeDetailsVO initializeDetailsVOWakelockPlusApi = ICustomTabsService().WakelockPlusApi();
        if (initializeDetailsVOWakelockPlusApi != null) {
            int i2 = _CREATION + 47;
            _BOUNDARY = i2 % 128;
            ActivitySignupBinding activitySignupBinding = null;
            if (i2 % 2 != 0) {
                activitySignupBinding.hashCode();
                throw null;
            }
            ActivitySignupBinding activitySignupBinding2 = this.ArtificialStackFrames;
            if (activitySignupBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = _CREATION + 55;
                _BOUNDARY = i3 % 128;
                int i4 = i3 % 2;
            } else {
                activitySignupBinding = activitySignupBinding2;
            }
            SomaLoadingButton somaLoadingButton = activitySignupBinding.IsEnabledMessageCompanion;
            somaLoadingButton.setLoading(true);
            somaLoadingButton.setEnabled(false);
            ColorUtilsCompanion(initializeDetailsVOWakelockPlusApi);
        }
    }

    private final void ICustomTabsServiceStubProxy() {
        int i = 2 % 2;
        int i2 = _CREATION + 85;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            ICustomTabsService()._CREATION();
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
            _BOUNDARY().FlutterError(this, supportFragmentManager, new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$$ExternalSyntheticLambda10
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 19;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unitFlutterError = SignupActivity.FlutterError(this.FlutterError);
                    int i7 = IsEnabledMessageCompanion + 31;
                    IsEnabledMessage = i7 % 128;
                    int i8 = i7 % 2;
                    return unitFlutterError;
                }
            }, new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$$ExternalSyntheticLambda11
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 77;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    SignupActivity signupActivity = this.IsEnabledMessageCompanion;
                    if (i6 != 0) {
                        return SignupActivity.IsEnabledMessage(signupActivity);
                    }
                    SignupActivity.IsEnabledMessage(signupActivity);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
            int i4 = _CREATION + 55;
            _BOUNDARY = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static final Unit ToggleMessageCompanion(SignupActivity signupActivity) {
        int i = 2 % 2;
        int i2 = _CREATION + 3;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(signupActivity, "");
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[SignupActivity][onBackPressed] secondaryButtonClicked");
        signupActivity.ICustomTabsService().ColorUtilsCompanion("Customer abandoned at facial biometrics instructions screen");
        signupActivity.finish();
        Unit unit = Unit.INSTANCE;
        int i4 = _CREATION + 35;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit WakelockPlusApiCompanion(SignupActivity signupActivity) {
        int i = 2 % 2;
        int i2 = _CREATION + 85;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(signupActivity, "");
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[SignupActivity][onBackPressed] primaryButtonClicked");
        signupActivity.ICustomTabsService().WakelockPlusApiCompanionExternalSyntheticLambda1();
        signupActivity.ICustomTabsCallback_Parcel();
        Unit unit = Unit.INSTANCE;
        int i4 = _CREATION + 115;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity$Companion_, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/SignupActivity$Companion_;", "", "<init>", "()V", "Landroid/app/Activity;", "p0", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;", "p1", "Landroid/content/Intent;", "IsEnabledMessage", "(Landroid/app/Activity;Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        public static Intent IsEnabledMessage(Activity p0, UserFlow p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intent = new Intent(p0, (Class<?>) SignupActivity.class);
            intent.putExtra("BUNDLE_USER_FLOW", p1);
            int i2 = FlutterError + 25;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void ICustomTabsServiceStub() {
        int i = 2 % 2;
        int i2 = _CREATION + 33;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanioncodec2 = false;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
        ActivitySignupBinding activitySignupBinding = this.ArtificialStackFrames;
        ActivitySignupBinding activitySignupBinding2 = null;
        if (activitySignupBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activitySignupBinding = null;
        }
        activitySignupBinding.ColorUtils.IsEnabledMessageCompanion.setVisibility(8);
        ActivitySignupBinding activitySignupBinding3 = this.ArtificialStackFrames;
        if (activitySignupBinding3 == null) {
            int i4 = _BOUNDARY + 51;
            _CREATION = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activitySignupBinding3 = null;
        }
        activitySignupBinding3.ColorUtils.FlutterError.setVisibility(0);
        ICustomTabsService().ICustomTabsCallbackStub();
        ActivitySignupBinding activitySignupBinding4 = this.ArtificialStackFrames;
        if (activitySignupBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = _BOUNDARY + 35;
            _CREATION = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 3 / 2;
            }
        } else {
            activitySignupBinding2 = activitySignupBinding4;
        }
        SomaDialog somaDialog = activitySignupBinding2.ColorUtils.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaDialog, "");
        somaDialog.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023 A[PHI: r1
      0x0023: PHI (r1v6 br.com.xpinc.mobile.facialbiometrics.di.FacialServiceLocator) = 
      (r1v5 br.com.xpinc.mobile.facialbiometrics.di.FacialServiceLocator)
      (r1v12 br.com.xpinc.mobile.facialbiometrics.di.FacialServiceLocator)
     binds: [B:8:0x0021, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final br.com.xpinc.mobile.facialbiometrics.signup.domain.SignupInteractor ICustomTabsCallbackStubProxy() {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity._CREATION
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity._BOUNDARY = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1b
            br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK r1 = br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK.FlutterError
            br.com.xpinc.mobile.facialbiometrics.di.FacialServiceLocator r1 = br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK.IsEnabledMessageCompanion()
            r2 = 35
            int r2 = r2 / 0
            if (r1 == 0) goto L37
            goto L23
        L1b:
            br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK r1 = br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK.FlutterError
            br.com.xpinc.mobile.facialbiometrics.di.FacialServiceLocator r1 = br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK.IsEnabledMessageCompanion()
            if (r1 == 0) goto L37
        L23:
            br.com.xpinc.mobile.facialbiometrics.di.FacialServiceLocatorIdentifier r2 = new br.com.xpinc.mobile.facialbiometrics.di.FacialServiceLocatorIdentifier
            java.lang.Class<br.com.xpinc.mobile.facialbiometrics.signup.domain.SignupInteractor> r3 = br.com.xpinc.mobile.facialbiometrics.signup.domain.SignupInteractor.class
            kotlin.reflect.KClass r3 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r3)
            java.lang.String r4 = "signupInteractor"
            r2.<init>(r3, r4)
            java.lang.Object r1 = r1.IsEnabledMessageCompanion(r2)
            br.com.xpinc.mobile.facialbiometrics.signup.domain.SignupInteractor r1 = (br.com.xpinc.mobile.facialbiometrics.signup.domain.SignupInteractor) r1
            goto L38
        L37:
            r1 = 0
        L38:
            int r2 = br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity._CREATION
            int r2 = r2 + 115
            int r3 = r2 % 128
            br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity._BOUNDARY = r3
            int r2 = r2 % r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity.ICustomTabsCallbackStubProxy():br.com.xpinc.mobile.facialbiometrics.signup.domain.SignupInteractor");
    }

    private static final FeatureManager ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 35;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialServiceLocator facialServiceLocatorIsEnabledMessageCompanion = FacialBiometricsSDK.IsEnabledMessageCompanion();
        if (facialServiceLocatorIsEnabledMessageCompanion == null) {
            return null;
        }
        FeatureManager featureManager = (FeatureManager) facialServiceLocatorIsEnabledMessageCompanion.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FeatureManager.class), "featureManager"));
        int i4 = _CREATION + 53;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return featureManager;
    }

    private static final SignupAnalytics Messages_gKt() {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialServiceLocator facialServiceLocatorIsEnabledMessageCompanion = FacialBiometricsSDK.IsEnabledMessageCompanion();
        if (facialServiceLocatorIsEnabledMessageCompanion == null) {
            int i2 = _BOUNDARY + 33;
            _CREATION = i2 % 128;
            int i3 = i2 % 2;
            return null;
        }
        SignupAnalytics signupAnalytics = (SignupAnalytics) facialServiceLocatorIsEnabledMessageCompanion.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(SignupAnalytics.class), "signupAnalytics"));
        int i4 = _CREATION + 87;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return signupAnalytics;
    }

    private static final UserStatusAnalytics IEngagementSignalsCallbackStubProxy() {
        int i = 2 % 2;
        int i2 = _CREATION + 17;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialServiceLocator facialServiceLocatorIsEnabledMessageCompanion = FacialBiometricsSDK.IsEnabledMessageCompanion();
        if (facialServiceLocatorIsEnabledMessageCompanion != null) {
            return (UserStatusAnalytics) facialServiceLocatorIsEnabledMessageCompanion.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(UserStatusAnalytics.class), "userStatusAnalytics"));
        }
        int i4 = _BOUNDARY + 107;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        SignupActivity signupActivity = (SignupActivity) objArr[0];
        FaceTecSessionResult faceTecSessionResult = (FaceTecSessionResult) objArr[1];
        FaceTecFaceScanResultCallback faceTecFaceScanResultCallback = (FaceTecFaceScanResultCallback) objArr[2];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 17;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(signupActivity, faceTecSessionResult, faceTecFaceScanResultCallback);
        if (i3 == 0) {
            int i4 = 92 / 0;
        }
        int i5 = _CREATION + 125;
        _BOUNDARY = i5 % 128;
        Object obj = null;
        if (i5 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        SignupActivity signupActivity = (SignupActivity) objArr[0];
        int i = 2 % 2;
        int i2 = _CREATION + 53;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        UserFlow userFlowArtificialStackFrames = ArtificialStackFrames(signupActivity);
        if (i3 != 0) {
            int i4 = 0 / 0;
        }
        return userFlowArtificialStackFrames;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        int i = 2 % 2;
        int i2 = _CREATION + 113;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            return ICustomTabsCallbackStubProxy();
        }
        ICustomTabsCallbackStubProxy();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        FacialBiometricsProcessor facialBiometricsProcessorICustomTabsService_Parcel;
        int i = 2 % 2;
        int i2 = _BOUNDARY + 103;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            facialBiometricsProcessorICustomTabsService_Parcel = ICustomTabsService_Parcel();
            int i3 = 62 / 0;
        } else {
            facialBiometricsProcessorICustomTabsService_Parcel = ICustomTabsService_Parcel();
        }
        int i4 = _CREATION + 37;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricsProcessorICustomTabsService_Parcel;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        SignupActivity signupActivity = (SignupActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 37;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(new Object[]{signupActivity, view}, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 2027110366, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -2027110362);
            int i3 = 23 / 0;
        } else {
            IsEnabledMessage(new Object[]{signupActivity, view}, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 2027110366, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -2027110362);
        }
        int i4 = _BOUNDARY + 115;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        SignupActivity signupActivity = (SignupActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = _CREATION + 37;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(signupActivity, view);
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SignupActivity signupActivity = (SignupActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = _CREATION + 73;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            WakelockPlusApiCompanionExternalSyntheticLambda0(signupActivity);
            Callback.onClick_exit();
            int i4 = _CREATION + 53;
            _BOUNDARY = i4 % 128;
            if (i4 % 2 == 0) {
                return null;
            }
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 81;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FacetecTheme facetecThemeWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        int i3 = _BOUNDARY + 67;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        return facetecThemeWakelockPlusApiCompanion;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SignupActivity signupActivity = (SignupActivity) objArr[0];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 85;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        SignUpAfterFacialBiometricCollectionDelegateImpl signUpAfterFacialBiometricCollectionDelegateImplWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(signupActivity);
        if (i3 == 0) {
            int i4 = 76 / 0;
        }
        return signUpAfterFacialBiometricCollectionDelegateImplWakelockPlusApiCompanionExternalSyntheticLambda1;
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

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        IsEnabledMessage(new Object[]{this}, PartnerRequest.Builder.IsEnabledMessageCompanion(), 1616600120 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_dialog_icon_description).substring(4, 5).length(), -282038890, ImmutableDoubleArray.Builder.IsEnabledMessage(), PartnerRequest.Builder.IsEnabledMessageCompanion(), 282038893);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        IsEnabledMessage(new Object[]{this}, PartnerRequest.Builder.IsEnabledMessageCompanion(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -221935569, PartnerRequest.Builder.IsEnabledMessageCompanion(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 221935575);
    }

    private static final ViewModelProvider.Factory WakelockPlusApiCodec(SignupActivity signupActivity) {
        return (ViewModelProvider.Factory) IsEnabledMessage(new Object[]{signupActivity}, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 1940978433, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1940978428);
    }

    private static final void WakelockPlusApiCompanioncodec2(SignupActivity signupActivity) {
        IsEnabledMessage(new Object[]{signupActivity}, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 711759350, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -711759338);
    }

    private final void ICustomTabsServiceDefault() {
        IsEnabledMessage(new Object[]{this}, PartnerRequest.Builder.IsEnabledMessageCompanion(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1570976460, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 1570976468);
    }

    private static /* synthetic */ void ColorUtilsCompanion(SignupActivity signupActivity, View view) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 117;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(new Object[]{signupActivity}, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 711759350, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -711759338);
            Callback.onClick_exit();
            int i4 = _BOUNDARY + 37;
            _CREATION = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtilsCompanion(SignupActivity signupActivity, boolean z, FacialBiometricsResult facialBiometricsResult, View view) {
        int i = 2 % 2;
        int i2 = _CREATION + 95;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(signupActivity, z, facialBiometricsResult);
                Callback.onClick_exit();
                throw null;
            }
            ColorUtilsCompanion(signupActivity, z, facialBiometricsResult);
            Callback.onClick_exit();
            int i4 = _BOUNDARY + 59;
            _CREATION = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtils(SignupActivity signupActivity, View view) {
        int i = 2 % 2;
        int i2 = _CREATION + 3;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ToggleMessage(signupActivity);
            Callback.onClick_exit();
            int i4 = _CREATION + 121;
            _BOUNDARY = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final AppSchedulers WakelockPlusApiCompanioncodec2() {
        return (AppSchedulers) IsEnabledMessage(new Object[]{this}, ImmutableDoubleArray.Builder.IsEnabledMessage(), (-303596283) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_shareactionprovider_share_with_application).substring(7, 8).codePointAt(0), 1649769252, 1522229567 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(11), PartnerRequest.Builder.IsEnabledMessageCompanion(), -1649769252);
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ICustomTabsService + 103;
        ICustomTabsCallback = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ ViewModelProvider.Factory WakelockPlusApi(SignupActivity signupActivity) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 83;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        ViewModelProvider.Factory factory = (ViewModelProvider.Factory) IsEnabledMessage(new Object[]{signupActivity}, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 1940978433, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1940978428);
        int i4 = _BOUNDARY + 9;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return factory;
    }

    public static /* synthetic */ AppSchedulers ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = _CREATION + 5;
        _BOUNDARY = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ToggleMessage();
            throw null;
        }
        AppSchedulers appSchedulersToggleMessage = ToggleMessage();
        int i3 = _BOUNDARY + 33;
        _CREATION = i3 % 128;
        if (i3 % 2 != 0) {
            return appSchedulersToggleMessage;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SignupInteractor WakelockPlusApi() {
        int iIsEnabledMessage = ImmutableDoubleArray.Builder.IsEnabledMessage();
        return (SignupInteractor) IsEnabledMessage(new Object[0], ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 1328655876, ImmutableDoubleArray.Builder.IsEnabledMessage(), iIsEnabledMessage, -1328655865);
    }

    public static /* synthetic */ SignupAnalytics ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = _CREATION + 61;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SignupAnalytics signupAnalyticsMessages_gKt = Messages_gKt();
        int i4 = _BOUNDARY + 75;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
        return signupAnalyticsMessages_gKt;
    }

    public static /* synthetic */ void ColorUtils(SignupActivity signupActivity, InitializeDetailsVO initializeDetailsVO, boolean z) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 29;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(signupActivity, initializeDetailsVO, z);
        int i4 = _BOUNDARY + 123;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessage(SignupActivity signupActivity, View view) {
        int i = 2 % 2;
        int i2 = _CREATION + 123;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(signupActivity, view);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ SignUpAfterFacialBiometricCollectionDelegateImpl ColorUtils(SignupActivity signupActivity) {
        return (SignUpAfterFacialBiometricCollectionDelegateImpl) IsEnabledMessage(new Object[]{signupActivity}, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 1335489604, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1335489603);
    }

    public static /* synthetic */ FacetecTheme FlutterError() {
        int iIsEnabledMessage = ImmutableDoubleArray.Builder.IsEnabledMessage();
        return (FacetecTheme) IsEnabledMessage(new Object[0], ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1247168200, ImmutableDoubleArray.Builder.IsEnabledMessage(), iIsEnabledMessage, 1247168202);
    }

    public static /* synthetic */ FeatureManager IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 95;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        FeatureManager featureManagerArtificialStackFrames = ArtificialStackFrames();
        int i4 = _BOUNDARY + 27;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return featureManagerArtificialStackFrames;
    }

    public static /* synthetic */ Unit FlutterError(SignupActivity signupActivity) {
        int i = 2 % 2;
        int i2 = _CREATION + 97;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(signupActivity);
        int i4 = _BOUNDARY + 55;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessageCompanion;
    }

    public static /* synthetic */ FacialBiometricsProcessor IsEnabledMessageCompanion() {
        int iIsEnabledMessage = ImmutableDoubleArray.Builder.IsEnabledMessage();
        return (FacialBiometricsProcessor) IsEnabledMessage(new Object[0], ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1254461281, ImmutableDoubleArray.Builder.IsEnabledMessage(), iIsEnabledMessage, 1254461291);
    }

    public static /* synthetic */ UserStatusAnalytics ColorUtils() {
        int i = 2 % 2;
        int i2 = _CREATION + 61;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            return IEngagementSignalsCallbackStubProxy();
        }
        IEngagementSignalsCallbackStubProxy();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ModalDialogBuilder ColorUtilsCompanion(SignupActivity signupActivity) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 83;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        ModalDialogBuilder modalDialogBuilderMessages_gKt = Messages_gKt(signupActivity);
        int i4 = _BOUNDARY + 87;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return modalDialogBuilderMessages_gKt;
    }

    public static /* synthetic */ void IsEnabledMessage(SignupActivity signupActivity, boolean z, FacialBiometricsResult facialBiometricsResult, View view) {
        int i = 2 % 2;
        int i2 = _CREATION + 115;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(signupActivity, z, facialBiometricsResult, view);
        if (i3 != 0) {
            throw null;
        }
        int i4 = _CREATION + 35;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ UserFlow IsEnabledMessageCompanion(SignupActivity signupActivity) {
        return (UserFlow) IsEnabledMessage(new Object[]{signupActivity}, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 1909912370, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1909912357);
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[FaceTecSessionStatus.values().length];
            try {
                iArr[FaceTecSessionStatus.SESSION_COMPLETED_SUCCESSFULLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FaceTecSessionStatus.USER_CANCELLED.ordinal()] = 2;
                int i = ColorUtilsCompanion + 7;
                IsEnabledMessageCompanion = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FaceTecSessionStatus.USER_CANCELLED_VIA_HARDWARE_BUTTON.ordinal()] = 3;
                int i4 = IsEnabledMessageCompanion + 81;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FaceTecSessionStatus.CAMERA_PERMISSION_DENIED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i7 = IsEnabledMessageCompanion + 27;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                throw null;
            }
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(SignupActivity signupActivity) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 59;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(signupActivity);
        int i4 = _BOUNDARY + 95;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCompanion;
    }
}
