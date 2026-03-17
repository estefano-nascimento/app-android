package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentManager;
import androidx.view.LiveData;
import androidx.view.ViewModelLazy;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.result.ActivityResult;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.view.result.contract.ActivityResultContracts;
import androidx.view.viewmodel.CreationExtras;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.mobile.facialbiometrics.R;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsCallback;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsFlow;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsProcessor;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK;
import br.com.xpinc.mobile.facialbiometrics.configuration.FeatureManager;
import br.com.xpinc.mobile.facialbiometrics.configuration.mapper.FacialBiometricsResultMapperKt;
import br.com.xpinc.mobile.facialbiometrics.configuration.models.OtpToken;
import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow;
import br.com.xpinc.mobile.facialbiometrics.databinding.ActivityRecognitionRouterBinding;
import br.com.xpinc.mobile.facialbiometrics.di.FacialServiceLocator;
import br.com.xpinc.mobile.facialbiometrics.di.FacialServiceLocatorIdentifier;
import br.com.xpinc.mobile.facialbiometrics.network.FacialBiometricsNetwork;
import br.com.xpinc.mobile.facialbiometrics.processor.facetec.colors.FacetecTheme;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.RecognitionRouterInteractor;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.models.InitializeDetailsVO;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.model.RecognitionRouterViewModelEvent;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel;
import br.com.xpinc.mobile.facialbiometrics.shared.enums.FacialBiometricsUserStatusEnum;
import br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers;
import br.com.xpinc.mobile.facialbiometrics.signup.presentation.SignupActivity;
import br.com.xpinc.mobile.facialbiometrics.userstatus.presentation.UserStatusActivity;
import br.com.xpinc.mobile.transactionauth.otp.OtpDialog;
import br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0;
import com.facetec.sdk.FaceTecAuditTrailType;
import com.facetec.sdk.FaceTecFaceScanProcessor;
import com.facetec.sdk.FaceTecFaceScanResultCallback;
import com.facetec.sdk.FaceTecSDK;
import com.facetec.sdk.FaceTecSDKStatus;
import com.facetec.sdk.FaceTecSessionActivity;
import com.facetec.sdk.FaceTecSessionResult;
import com.facetec.sdk.FaceTecSessionStatus;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.zxing.oned.rss.expanded.decoders.DecodedChar;
import io.flutter.plugins.webviewflutter.ResultCompat;
import io.ktor.client.request.BuildersKt$post$$inlined$request$5;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 d2\u00020\u0001:\u0001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\u0003J\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0011\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001a\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020!H\u0002¢\u0006\u0004\b\u001a\u0010\"J\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020!H\u0002¢\u0006\u0004\b\u001f\u0010\"J+\u0010&\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000e\u001a\u00020#2\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020(H\u0002¢\u0006\u0004\b&\u0010)J\u000f\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010\u0003J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020.H\u0002¢\u0006\u0004\b&\u0010/J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u000200H\u0002¢\u0006\u0004\b,\u00101J\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u000200H\u0002¢\u0006\u0004\b\u001f\u00101J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0019H\u0002¢\u0006\u0004\b,\u0010\u001bJ\u0019\u0010\u001f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001f\u0010\u001bR\u001d\u0010\u001a\u001a\u0004\u0018\u0001028CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001b\u0010\u001f\u001a\u0002078CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u00104\u001a\u0004\b8\u00109R\u001d\u0010&\u001a\u0004\u0018\u00010:8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b;\u00104\u001a\u0004\b<\u0010=R\u001b\u0010,\u001a\u00020>8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u00104\u001a\u0004\b?\u0010@R\u001d\u0010\u0017\u001a\u0004\u0018\u00010A8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\bB\u00104\u001a\u0004\bC\u0010DR\u001d\u00103\u001a\u0004\u0018\u00010E8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\bF\u00104\u001a\u0004\bG\u0010HR\u001b\u0010M\u001a\u00020I8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\bJ\u00104\u001a\u0004\bK\u0010LR\u001b\u0010;\u001a\u00020N8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\bO\u00104\u001a\u0004\bP\u0010QR\u001b\u0010F\u001a\u00020N8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\bR\u00104\u001a\u0004\bS\u0010QR\u001d\u0010B\u001a\u0004\u0018\u00010T8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b,\u00104\u001a\u0004\bU\u0010VR\u001b\u0010J\u001a\u00020W8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\bC\u00104\u001a\u0004\bX\u0010YR$\u0010U\u001a\f\u0012\b\u0012\u0006*\u00020$0$0Z8\u0007X\u0087\u0004¢\u0006\f\n\u0004\bM\u0010[\u001a\u0004\bM\u0010\\R\u001b\u0010`\u001a\u00020]8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b&\u00104\u001a\u0004\b^\u0010_R\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010R\u001a\u00020N8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bU\u0010aR\u0016\u0010^\u001a\u00020b8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0017\u0010c"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/RecognitionRouterActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/res/Configuration;", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onResume", "Landroid/os/PersistableBundle;", "p1", "onSaveInstanceState", "(Landroid/os/Bundle;Landroid/os/PersistableBundle;)V", "onRestoreInstanceState", "onLowMemory", "onDestroy", "onBackPressed", "ICustomTabsService_Parcel", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent$ShowOtpDialog;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent$ShowOtpDialog;)V", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;)V", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent;", "(Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent;)V", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/viewmodel/RecognitionRouterViewModel$VerifyState$VerifyResult;", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/viewmodel/RecognitionRouterViewModel$VerifyState$VerifyResult;)V", "Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;", "(Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;)V", "", "Landroid/content/Intent;", "p2", "FlutterError", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;ILandroid/content/Intent;)V", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus;", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult$UserStatus;)V", "IEngagementSignalsCallback", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/InitializeDetailsVO;", "ColorUtils", "(Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/InitializeDetailsVO;)V", "", "(Ljava/lang/String;)V", "Lcom/facetec/sdk/FaceTecSessionResult;", "(Lcom/facetec/sdk/FaceTecSessionResult;)V", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsProcessor;", "ToggleMessageCompanion", "Lkotlin/Lazy;", "CoroutineDebuggingKt", "()Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsProcessor;", "Lbr/com/xpinc/mobile/facialbiometrics/processor/facetec/colors/FacetecTheme;", "_CREATION", "()Lbr/com/xpinc/mobile/facialbiometrics/processor/facetec/colors/FacetecTheme;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/RecognitionRouterInteractor;", "ToggleMessage", "ICustomTabsCallbackStub", "()Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/RecognitionRouterInteractor;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;", "ICustomTabsCallbackDefault", "()Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;", "Lbr/com/xpinc/mobile/facialbiometrics/network/FacialBiometricsNetwork;", "Messages_gKt", "_BOUNDARY", "()Lbr/com/xpinc/mobile/facialbiometrics/network/FacialBiometricsNetwork;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FeatureManager;", "WakelockPlusApi", "ICustomTabsCallback_Parcel", "()Lbr/com/xpinc/mobile/facialbiometrics/configuration/FeatureManager;", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;", "WakelockPlusApiCodec", "ICustomTabsService", "()Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;", "WakelockPlusApiCompanion", "", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ICustomTabsServiceStub", "()Z", "ArtificialStackFrames", "ICustomTabsServiceDefault", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/RecognitionRouterAnalytics;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/RecognitionRouterAnalytics;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/viewmodel/RecognitionRouterViewModel;", "ICustomTabsCallbackStubProxy", "()Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/viewmodel/RecognitionRouterViewModel;", "Landroidx/activity/result/ActivityResultLauncher;", "Landroidx/activity/result/ActivityResultLauncher;", "()Landroidx/activity/result/ActivityResultLauncher;", "Lbr/com/xpinc/mobile/facialbiometrics/databinding/ActivityRecognitionRouterBinding;", "ICustomTabsCallback", "()Lbr/com/xpinc/mobile/facialbiometrics/databinding/ActivityRecognitionRouterBinding;", "WakelockPlusApiCompanioncodec2", "Z", "Lcom/facetec/sdk/FaceTecFaceScanResultCallback;", "Lcom/facetec/sdk/FaceTecFaceScanResultCallback;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RecognitionRouterActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int CoroutineDebuggingKt = 0;
    private static int ICustomTabsCallback = 1;
    private static int ICustomTabsCallbackDefault = 1;
    private static int _CREATION;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private FaceTecFaceScanResultCallback ICustomTabsCallback;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final ActivityResultLauncher<Intent> WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private boolean ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity$$ExternalSyntheticLambda7
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 89;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            FacialBiometricsProcessor facialBiometricsProcessorIsEnabledMessageCompanion = RecognitionRouterActivity.IsEnabledMessageCompanion();
            int i4 = ColorUtils + 71;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return facialBiometricsProcessorIsEnabledMessageCompanion;
            }
            throw null;
        }
    });

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity$$ExternalSyntheticLambda11
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 67;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iIsEnabledMessage = ResultCompat.Companion.IsEnabledMessage();
            int iIsEnabledMessage2 = ResultCompat.Companion.IsEnabledMessage();
            int iIsEnabledMessage3 = ResultCompat.Companion.IsEnabledMessage();
            FacetecTheme facetecTheme = (FacetecTheme) RecognitionRouterActivity.IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), -537401744, new Object[0], iIsEnabledMessage, iIsEnabledMessage3, 537401746, iIsEnabledMessage2);
            int i4 = ColorUtilsCompanion + 67;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return facetecTheme;
        }
    });

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity$$ExternalSyntheticLambda12
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 121;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            RecognitionRouterInteractor recognitionRouterInteractorColorUtils = RecognitionRouterActivity.ColorUtils();
            int i4 = ColorUtils + 79;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 30 / 0;
            }
            return recognitionRouterInteractorColorUtils;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity$$ExternalSyntheticLambda13
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 123;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            AppSchedulers appSchedulersFlutterError = RecognitionRouterActivity.FlutterError();
            int i4 = IsEnabledMessageCompanion + 55;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return appSchedulersFlutterError;
        }
    });

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity$$ExternalSyntheticLambda14
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            FacialBiometricsNetwork facialBiometricsNetworkColorUtilsCompanion;
            int i = 2 % 2;
            int i2 = ColorUtils + 123;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                facialBiometricsNetworkColorUtilsCompanion = RecognitionRouterActivity.ColorUtilsCompanion();
                int i3 = 68 / 0;
            } else {
                facialBiometricsNetworkColorUtilsCompanion = RecognitionRouterActivity.ColorUtilsCompanion();
            }
            int i4 = IsEnabledMessage + 123;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return facialBiometricsNetworkColorUtilsCompanion;
            }
            throw null;
        }
    });

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity$$ExternalSyntheticLambda1
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 87;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            FeatureManager featureManagerMessages_gKt = RecognitionRouterActivity.Messages_gKt();
            int i4 = ColorUtils + 25;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return featureManagerMessages_gKt;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    });

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity$$ExternalSyntheticLambda2
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 61;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            UserFlow userFlowIsEnabledMessage = RecognitionRouterActivity.IsEnabledMessage(this.ColorUtilsCompanion);
            int i4 = IsEnabledMessage + 7;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return userFlowIsEnabledMessage;
        }
    });

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final Lazy ToggleMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity$$ExternalSyntheticLambda3
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Boolean boolValueOf;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 35;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                boolValueOf = Boolean.valueOf(RecognitionRouterActivity.FlutterError(this.FlutterError));
                int i3 = 74 / 0;
            } else {
                boolValueOf = Boolean.valueOf(RecognitionRouterActivity.FlutterError(this.FlutterError));
            }
            int i4 = ColorUtils + 73;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return boolValueOf;
            }
            throw null;
        }
    });

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Lazy WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity$$ExternalSyntheticLambda4
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 93;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Boolean boolValueOf = Boolean.valueOf(RecognitionRouterActivity.ColorUtils(this.IsEnabledMessageCompanion));
            if (i3 != 0) {
                int i4 = 84 / 0;
            }
            return boolValueOf;
        }
    });

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity$$ExternalSyntheticLambda5
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 77;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return RecognitionRouterActivity.IsEnabledMessage();
            }
            RecognitionRouterActivity.IsEnabledMessage();
            throw null;
        }
    });

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~(i7 | i2);
        int i9 = (~(i7 | i3)) | i8 | (~(i2 | i3));
        int i10 = (~((~i2) | i5)) | (~(i5 | i3));
        int i11 = (~((~i3) | i7)) | i8;
        int i12 = i5 + i2 + i6 + (1821889583 * i4) + ((-349070011) * i);
        int i13 = i12 * i12;
        int i14 = (575745661 * i5) + 325058560 + (1920428227 * i2) + (i9 * 448227522) + ((-448227522) * i10) + (448227522 * i11) + (1472200704 * i6) + (473956352 * i4) + (1723858944 * i) + ((-1436549120) * i13);
        int i15 = (i5 * 921699331) + 387174459 + (i2 * 921699517) + (i9 * 62) + (i10 * (-62)) + (i11 * 62) + (i6 * 921699455) + (i4 * 347275089) + (i * 1925323067) + (i13 * 94371840);
        switch (i14 + (i15 * i15 * (-174063616))) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return ColorUtils(objArr);
            case 3:
                return FlutterError(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return WakelockPlusApi(objArr);
            case 6:
                return WakelockPlusApiCompanion(objArr);
            case 7:
                return ToggleMessage(objArr);
            case 8:
                return Messages_gKt(objArr);
            case 9:
                RecognitionRouterActivity recognitionRouterActivity = (RecognitionRouterActivity) objArr[0];
                int i16 = 2 % 2;
                int i17 = _CREATION + 117;
                ICustomTabsCallback = i17 % 128;
                int i18 = i17 % 2;
                RecognitionRouterViewModel recognitionRouterViewModel = (RecognitionRouterViewModel) recognitionRouterActivity.WakelockPlusApiCodec.getValue();
                int i19 = _CREATION + 31;
                ICustomTabsCallback = i19 % 128;
                int i20 = i19 % 2;
                return recognitionRouterViewModel;
            case 10:
                return ToggleMessageCompanion(objArr);
            case 11:
                return ArtificialStackFrames(objArr);
            case 12:
                return WakelockPlusApiCodec(objArr);
            case 13:
                return WakelockPlusApiCompanioncodec2(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    public RecognitionRouterActivity() {
        final RecognitionRouterActivity recognitionRouterActivity = this;
        this.WakelockPlusApiCodec = new ViewModelLazy(Reflection.getOrCreateKotlinClass(RecognitionRouterViewModel.class), new Function0<ViewModelStore>() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity$special$$inlined$viewModels$default$2
            private static int $IsEnabledMessage = 1;
            private static int $IsEnabledMessageCompanion;

            public final ViewModelStore IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = $IsEnabledMessageCompanion + 123;
                $IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                ViewModelStore store = recognitionRouterActivity.getStore();
                Intrinsics.checkNotNullExpressionValue(store, "");
                int i4 = $IsEnabledMessageCompanion + 7;
                $IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return store;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelStore invoke() {
                int i = 2 % 2;
                int i2 = $IsEnabledMessageCompanion + 9;
                $IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    return IsEnabledMessageCompanion();
                }
                IsEnabledMessageCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            {
                super(0);
            }
        }, new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 113;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                ViewModelProvider.Factory factory = (ViewModelProvider.Factory) RecognitionRouterActivity.IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), -1977680842, new Object[]{this.IsEnabledMessage}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 1977680846, ResultCompat.Companion.IsEnabledMessage());
                int i4 = ColorUtilsCompanion + 103;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 34 / 0;
                }
                return factory;
            }
        }, new Function0<CreationExtras>() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity$special$$inlined$viewModels$default$3
            private static int $ColorUtils = 0;
            private static int $IsEnabledMessage = 1;
            final /* synthetic */ Function0 $IsEnabledMessageCompanion = null;

            public final CreationExtras IsEnabledMessageCompanion() {
                CreationExtras defaultViewModelCreationExtras;
                int i = 2 % 2;
                int i2 = $ColorUtils + 75;
                $IsEnabledMessage = i2 % 128;
                Object obj = null;
                if (i2 % 2 == 0) {
                    obj.hashCode();
                    throw null;
                }
                Function0 function0 = this.$IsEnabledMessageCompanion;
                if (function0 == null || (defaultViewModelCreationExtras = (CreationExtras) function0.invoke()) == null) {
                    defaultViewModelCreationExtras = recognitionRouterActivity.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "");
                    int i3 = $IsEnabledMessage + 37;
                    $ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                }
                int i5 = $IsEnabledMessage + 29;
                $ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return defaultViewModelCreationExtras;
                }
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ CreationExtras invoke() {
                int i = 2 % 2;
                int i2 = $ColorUtils + 71;
                $IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    return IsEnabledMessageCompanion();
                }
                IsEnabledMessageCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            {
                super(0);
            }
        });
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 89;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                RecognitionRouterActivity recognitionRouterActivity2 = this.IsEnabledMessage;
                ActivityResult activityResult = (ActivityResult) obj;
                if (i3 == 0) {
                    RecognitionRouterActivity.IsEnabledMessage(recognitionRouterActivity2, activityResult);
                    return;
                }
                RecognitionRouterActivity.IsEnabledMessage(recognitionRouterActivity2, activityResult);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "");
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = activityResultLauncherRegisterForActivityResult;
        this.WakelockPlusApiCompanioncodec2 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity$$ExternalSyntheticLambda10
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 11;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    throw null;
                }
                ActivityRecognitionRouterBinding activityRecognitionRouterBinding = (ActivityRecognitionRouterBinding) RecognitionRouterActivity.IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), 1487153964, new Object[]{this.ColorUtilsCompanion}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -1487153961, ResultCompat.Companion.IsEnabledMessage());
                int i3 = FlutterError + 13;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                return activityRecognitionRouterBinding;
            }
        });
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
    }

    public static final /* synthetic */ void ColorUtilsCompanion(RecognitionRouterActivity recognitionRouterActivity, RecognitionRouterViewModelEvent.ShowOtpDialog showOtpDialog) {
        int i = 2 % 2;
        int i2 = _CREATION + 83;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        recognitionRouterActivity.IsEnabledMessageCompanion(showOtpDialog);
        int i4 = _CREATION + 65;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void IsEnabledMessage(RecognitionRouterActivity recognitionRouterActivity, RecognitionRouterViewModelEvent recognitionRouterViewModelEvent) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 77;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        recognitionRouterActivity.ColorUtilsCompanion(recognitionRouterViewModelEvent);
        if (i3 != 0) {
            int i4 = 70 / 0;
        }
    }

    public static final /* synthetic */ void IsEnabledMessage(RecognitionRouterActivity recognitionRouterActivity, RecognitionRouterViewModel.VerifyState.VerifyResult verifyResult) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 75;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        recognitionRouterActivity.IsEnabledMessage(verifyResult);
        int i4 = _CREATION + 55;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(RecognitionRouterActivity recognitionRouterActivity, FacialBiometricsResult facialBiometricsResult) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 37;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        recognitionRouterActivity.ColorUtilsCompanion(facialBiometricsResult);
        int i4 = _CREATION + 35;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static final /* synthetic */ UserFlow ToggleMessage(RecognitionRouterActivity recognitionRouterActivity) {
        int i = 2 % 2;
        int i2 = _CREATION + 69;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return recognitionRouterActivity.ICustomTabsService();
        }
        recognitionRouterActivity.ICustomTabsService();
        throw null;
    }

    public static final /* synthetic */ void WakelockPlusApi(RecognitionRouterActivity recognitionRouterActivity) {
        int i = 2 % 2;
        int i2 = _CREATION + 111;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        recognitionRouterActivity.IEngagementSignalsCallback();
        if (i3 == 0) {
            int i4 = 23 / 0;
        }
        int i5 = ICustomTabsCallback + 41;
        _CREATION = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 18 / 0;
        }
    }

    public static final /* synthetic */ RecognitionRouterViewModel WakelockPlusApiCompanion(RecognitionRouterActivity recognitionRouterActivity) {
        int i = 2 % 2;
        int i2 = _CREATION + 93;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        RecognitionRouterViewModel recognitionRouterViewModel = (RecognitionRouterViewModel) IsEnabledMessage(PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion(), -971563858, new Object[]{recognitionRouterActivity}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 971563867, ResultCompat.Companion.IsEnabledMessage());
        int i4 = ICustomTabsCallback + 71;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 76 / 0;
        }
        return recognitionRouterViewModel;
    }

    private final FacialBiometricsProcessor CoroutineDebuggingKt() {
        int i = 2 % 2;
        int i2 = _CREATION + 13;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FacialBiometricsProcessor facialBiometricsProcessor = (FacialBiometricsProcessor) this.ColorUtilsCompanion.getValue();
        int i3 = ICustomTabsCallback + 89;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        return facialBiometricsProcessor;
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 33;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        int iFlutterError = BuildersKt$post$$inlined$request$5.FlutterError();
        int iFlutterError2 = BuildersKt$post$$inlined$request$5.FlutterError();
        int iFlutterError3 = BuildersKt$post$$inlined$request$5.FlutterError();
        FacialBiometricsProcessor facialBiometricsProcessor = (FacialBiometricsProcessor) FacialBiometricsSDK.IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), 1614171277, iFlutterError, new Object[0], iFlutterError2, iFlutterError3, -1614171274);
        int i4 = ICustomTabsCallback + 17;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricsProcessor;
    }

    private static final FacetecTheme WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        FacetecTheme facetecTheme = new FacetecTheme();
        int i2 = _CREATION + 39;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        return facetecTheme;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        RecognitionRouterActivity recognitionRouterActivity = (RecognitionRouterActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 9;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            return (FacetecTheme) recognitionRouterActivity.IsEnabledMessage.getValue();
        }
        int i3 = 32 / 0;
        return (FacetecTheme) recognitionRouterActivity.IsEnabledMessage.getValue();
    }

    private final RecognitionRouterInteractor ICustomTabsCallbackStub() {
        int i = 2 % 2;
        int i2 = _CREATION + 125;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        RecognitionRouterInteractor recognitionRouterInteractor = (RecognitionRouterInteractor) this.FlutterError.getValue();
        int i4 = ICustomTabsCallback + 69;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            return recognitionRouterInteractor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final AppSchedulers ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = _CREATION + 93;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        AppSchedulers appSchedulers = (AppSchedulers) this.ColorUtils.getValue();
        int i3 = _CREATION + 103;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 != 0) {
            return appSchedulers;
        }
        throw null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        AppSchedulers appSchedulers;
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 117;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialServiceLocator facialServiceLocatorIsEnabledMessageCompanion = FacialBiometricsSDK.IsEnabledMessageCompanion();
        if (facialServiceLocatorIsEnabledMessageCompanion == null || (appSchedulers = (AppSchedulers) facialServiceLocatorIsEnabledMessageCompanion.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(AppSchedulers.class), "appSchedulers"))) == null) {
            appSchedulers = new AppSchedulers(null, null, null, 7, null);
        }
        int i4 = _CREATION + 99;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            return appSchedulers;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final FacialBiometricsNetwork _BOUNDARY() {
        int i = 2 % 2;
        int i2 = _CREATION + 87;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return (FacialBiometricsNetwork) this.IsEnabledMessageCompanion.getValue();
        }
        int i3 = 61 / 0;
        return (FacialBiometricsNetwork) this.IsEnabledMessageCompanion.getValue();
    }

    private final FeatureManager ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 69;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            return (FeatureManager) this.ToggleMessageCompanion.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final UserFlow ICustomTabsService() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 105;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        UserFlow userFlow = (UserFlow) this.WakelockPlusApiCompanion.getValue();
        int i3 = ICustomTabsCallback + 23;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        return userFlow;
    }

    private static final UserFlow WakelockPlusApiCompanionExternalSyntheticLambda0(RecognitionRouterActivity recognitionRouterActivity) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 81;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(recognitionRouterActivity, "");
        UserFlow userFlow = (UserFlow) recognitionRouterActivity.getIntent().getParcelableExtra("BUNDLE_USER_FLOW");
        if (userFlow == null) {
            userFlow = new UserFlow(null, null, null, false, 0L, 31, null);
        }
        int i4 = _CREATION + 65;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return userFlow;
    }

    private final boolean ICustomTabsServiceStub() {
        int i = 2 % 2;
        int i2 = _CREATION + 105;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        boolean zBooleanValue = ((Boolean) this.ToggleMessage.getValue()).booleanValue();
        int i4 = _CREATION + 19;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            return zBooleanValue;
        }
        throw null;
    }

    private static final boolean Messages_gKt(RecognitionRouterActivity recognitionRouterActivity) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 81;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(recognitionRouterActivity, "");
        boolean booleanExtra = recognitionRouterActivity.getIntent().getBooleanExtra("BUNDLE_IS_LEGACY_FLOW", false);
        int i4 = _CREATION + 83;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return booleanExtra;
    }

    private final boolean ICustomTabsServiceDefault() {
        int i = 2 % 2;
        int i2 = _CREATION + 57;
        ICustomTabsCallback = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ((Boolean) this.WakelockPlusApi.getValue()).booleanValue();
            obj.hashCode();
            throw null;
        }
        boolean zBooleanValue = ((Boolean) this.WakelockPlusApi.getValue()).booleanValue();
        int i3 = ICustomTabsCallback + 99;
        _CREATION = i3 % 128;
        if (i3 % 2 == 0) {
            return zBooleanValue;
        }
        obj.hashCode();
        throw null;
    }

    private static final boolean WakelockPlusApiCompanionExternalSyntheticLambda1(RecognitionRouterActivity recognitionRouterActivity) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 103;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(recognitionRouterActivity, "");
        } else {
            Intrinsics.checkNotNullParameter(recognitionRouterActivity, "");
        }
        boolean booleanExtra = recognitionRouterActivity.getIntent().getBooleanExtra("BUNDLE_SHOULD_SHOW_STATUS", true);
        int i3 = _CREATION + 95;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        return booleanExtra;
    }

    private final RecognitionRouterAnalytics WakelockPlusApiCompanionExternalSyntheticLambda1() {
        RecognitionRouterAnalytics recognitionRouterAnalytics;
        int i = 2 % 2;
        int i2 = _CREATION + 59;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            recognitionRouterAnalytics = (RecognitionRouterAnalytics) this.Messages_gKt.getValue();
            int i3 = 30 / 0;
        } else {
            recognitionRouterAnalytics = (RecognitionRouterAnalytics) this.Messages_gKt.getValue();
        }
        int i4 = ICustomTabsCallback + 23;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return recognitionRouterAnalytics;
    }

    private static final ViewModelProvider.Factory ArtificialStackFrames(RecognitionRouterActivity recognitionRouterActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(recognitionRouterActivity, "");
        RecognitionRouterViewModel.Factory factory = new RecognitionRouterViewModel.Factory(recognitionRouterActivity.ICustomTabsServiceStub(), recognitionRouterActivity.ICustomTabsCallbackStub(), recognitionRouterActivity.ICustomTabsService(), recognitionRouterActivity.ICustomTabsCallbackDefault(), recognitionRouterActivity.ICustomTabsServiceDefault(), recognitionRouterActivity.ICustomTabsCallback_Parcel(), recognitionRouterActivity.WakelockPlusApiCompanionExternalSyntheticLambda1());
        int i2 = _CREATION + 47;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        return factory;
    }

    private static final void IsEnabledMessageCompanion(RecognitionRouterActivity recognitionRouterActivity, ActivityResult activityResult) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(recognitionRouterActivity, "");
        Intrinsics.checkNotNullParameter(activityResult, "");
        int resultCode = activityResult.getResultCode();
        if (resultCode == -1) {
            Intent data = activityResult.getData();
            recognitionRouterActivity.FlutterError(data != null ? FacialBiometricsResultMapperKt.IsEnabledMessage(data) : null, activityResult.getResultCode(), activityResult.getData());
        } else if (resultCode == 0) {
            Intent intentPutExtra = recognitionRouterActivity.getIntent().putExtra("BUNDLE_FACIAL_BIOMETRICS_RESULT", FacialBiometricsResult.UserCancelled.Signup.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            recognitionRouterActivity.FlutterError(FacialBiometricsResult.UserCancelled.Signup.INSTANCE, activityResult.getResultCode(), intentPutExtra);
            int i2 = _CREATION + 65;
            ICustomTabsCallback = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        int i4 = _CREATION + 85;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        RecognitionRouterActivity recognitionRouterActivity = (RecognitionRouterActivity) objArr[0];
        int i = 2 % 2;
        int i2 = _CREATION + 39;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            Object value = recognitionRouterActivity.WakelockPlusApiCompanioncodec2.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "");
            throw null;
        }
        Object value2 = recognitionRouterActivity.WakelockPlusApiCompanioncodec2.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "");
        ActivityRecognitionRouterBinding activityRecognitionRouterBinding = (ActivityRecognitionRouterBinding) value2;
        int i3 = ICustomTabsCallback + 109;
        _CREATION = i3 % 128;
        int i4 = i3 % 2;
        return activityRecognitionRouterBinding;
    }

    private static final ActivityRecognitionRouterBinding ToggleMessageCompanion(RecognitionRouterActivity recognitionRouterActivity) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 7;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(recognitionRouterActivity, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(recognitionRouterActivity, "");
        ActivityRecognitionRouterBinding activityRecognitionRouterBinding = (ActivityRecognitionRouterBinding) DataBindingUtil.setContentView(recognitionRouterActivity, R.layout.IsEnabledMessage);
        int i3 = ICustomTabsCallback + 49;
        _CREATION = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 82 / 0;
        }
        return activityRecognitionRouterBinding;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        StringBuilder sb = new StringBuilder("[RecognitionRouterActivity][onCreate] - savedInstanceState: ");
        sb.append(p0);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        setContentView(((ActivityRecognitionRouterBinding) IsEnabledMessage(941761742 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length(), 1113369435, new Object[]{this}, ResultCompat.Companion.IsEnabledMessage(), 179405924 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_share_sheet_screenshot_via).substring(13, 14).length(), -1113369434, PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion())).getRoot());
        ICustomTabsService_Parcel();
        int i2 = _CREATION + 61;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        RecognitionRouterActivity recognitionRouterActivity = (RecognitionRouterActivity) objArr[0];
        Configuration configuration = (Configuration) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(configuration, "");
        super.onConfigurationChanged(configuration);
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        int i2 = configuration.orientation;
        StringBuilder sb = new StringBuilder("[RecognitionRouterActivity][onConfigurationChanged] orientation: ");
        sb.append(i2);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        int i3 = _CREATION + 63;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 93;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            super.onResume();
            ((RecognitionRouterViewModel) IsEnabledMessage(PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion(), -971563858, new Object[]{this}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 971563867, ResultCompat.Companion.IsEnabledMessage())).ToggleMessage();
            if (this.ArtificialStackFrames) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
                IEngagementSignalsCallback();
            }
            int i3 = _CREATION + 39;
            ICustomTabsCallback = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        super.onResume();
        ((RecognitionRouterViewModel) IsEnabledMessage(PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion(), -971563858, new Object[]{this}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 971563867, ResultCompat.Companion.IsEnabledMessage())).ToggleMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle p0, PersistableBundle p1) {
        int i = 2 % 2;
        int i2 = _CREATION + 21;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        super.onSaveInstanceState(p0, p1);
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[RecognitionRouterActivity][onSaveInstanceState]");
        int i4 = ICustomTabsCallback + 53;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle p0, PersistableBundle p1) {
        int i = 2 % 2;
        int i2 = _CREATION + 105;
        ICustomTabsCallback = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            super.onRestoreInstanceState(p0, p1);
            FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[RecognitionRouterActivity][onRestoreInstanceState]");
            int i3 = _CREATION + 97;
            ICustomTabsCallback = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            return;
        }
        super.onRestoreInstanceState(p0, p1);
        FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[RecognitionRouterActivity][onRestoreInstanceState]");
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        RecognitionRouterActivity recognitionRouterActivity = (RecognitionRouterActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 89;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        super.onLowMemory();
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[RecognitionRouterActivity][onLowMemory]");
        int i4 = ICustomTabsCallback + 5;
        _CREATION = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 103;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            super.onDestroy();
            FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
            int iFlutterError = BuildersKt$post$$inlined$request$5.FlutterError();
            int iFlutterError2 = BuildersKt$post$$inlined$request$5.FlutterError();
            int iFlutterError3 = BuildersKt$post$$inlined$request$5.FlutterError();
            FacialBiometricsSDK.IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), -2084191580, iFlutterError, new Object[0], iFlutterError2, iFlutterError3, 2084191588);
            FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
            FacialBiometricsSDK.ColorUtilsCompanion("[RecognitionRouterActivity][onDestroy]");
            int i3 = 44 / 0;
            return;
        }
        super.onDestroy();
        FacialBiometricsSDK facialBiometricsSDK3 = FacialBiometricsSDK.FlutterError;
        int iFlutterError4 = BuildersKt$post$$inlined$request$5.FlutterError();
        int iFlutterError5 = BuildersKt$post$$inlined$request$5.FlutterError();
        int iFlutterError6 = BuildersKt$post$$inlined$request$5.FlutterError();
        FacialBiometricsSDK.IsEnabledMessageCompanion(BuildersKt$post$$inlined$request$5.FlutterError(), -2084191580, iFlutterError4, new Object[0], iFlutterError5, iFlutterError6, 2084191588);
        FacialBiometricsSDK facialBiometricsSDK4 = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[RecognitionRouterActivity][onDestroy]");
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        RecognitionRouterActivity recognitionRouterActivity = (RecognitionRouterActivity) objArr[0];
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String strFlutterError = ((RecognitionRouterViewModel) IsEnabledMessage(PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion(), -971563858, new Object[]{recognitionRouterActivity}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 971563867, ResultCompat.Companion.IsEnabledMessage())).FlutterError();
        StringBuilder sb = new StringBuilder("[RecognitionRouterActivity][onBackPressed] lastTransactionId: ");
        sb.append(strFlutterError);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        recognitionRouterActivity.ColorUtils(new FacialBiometricsResult.UserCancelled.Generic(recognitionRouterActivity.ICustomTabsCallbackStubProxy().FlutterError()));
        int i2 = ICustomTabsCallback + 77;
        _CREATION = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private final void ICustomTabsService_Parcel() {
        int i = 2 % 2;
        RecognitionRouterActivity recognitionRouterActivity = this;
        ((RecognitionRouterViewModel) IsEnabledMessage(PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion(), -971563858, new Object[]{this}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 971563867, ResultCompat.Companion.IsEnabledMessage())).ToggleMessageCompanion().observe(recognitionRouterActivity, new SafeObserver(new RecognitionRouterActivity$observeEvents$1(this)));
        ((RecognitionRouterViewModel) IsEnabledMessage(PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion(), -971563858, new Object[]{this}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 971563867, ResultCompat.Companion.IsEnabledMessage())).IsEnabledMessage().observe(recognitionRouterActivity, new SafeObserver(new RecognitionRouterActivity$observeEvents$2(this)));
        ((LiveData) RecognitionRouterViewModel.ColorUtils(-1207130758, new Object[]{(RecognitionRouterViewModel) IsEnabledMessage(PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion(), -971563858, new Object[]{this}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 971563867, ResultCompat.Companion.IsEnabledMessage())}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), 1207130766)).observe(recognitionRouterActivity, new SafeObserver(new RecognitionRouterActivity$observeEvents$3(this)));
        ((RecognitionRouterViewModel) IsEnabledMessage(PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion(), -971563858, new Object[]{this}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 971563867, ResultCompat.Companion.IsEnabledMessage())).WakelockPlusApiCompanion().observe(recognitionRouterActivity, new SafeObserver(new RecognitionRouterActivity$observeEvents$4(this)));
        int i2 = ICustomTabsCallback + 19;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 3 / 0;
        }
    }

    private final void IsEnabledMessageCompanion(RecognitionRouterViewModelEvent.ShowOtpDialog p0) {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        StringBuilder sb = new StringBuilder("[RecognitionRouterActivity][onShowOtpDialog] ");
        sb.append(p0);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        ((RecognitionRouterViewModel) IsEnabledMessage(PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion(), -971563858, new Object[]{this}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 971563867, ResultCompat.Companion.IsEnabledMessage())).Messages_gKt();
        OtpDialog otpDialog = new OtpDialog(this, p0.getOtp().getExpirationTimeInSeconds() * 1000);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
        OtpDialog.IsEnabledMessageCompanion(otpDialog, supportFragmentManager);
        int i2 = _CREATION + 29;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ColorUtilsCompanion(FacialBiometricsResult p0) {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        StringBuilder sb = new StringBuilder("[RecognitionRouterActivity][onFacialBiometricResult] ");
        sb.append(p0);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        ColorUtils(p0);
        int i2 = _CREATION + 45;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(RecognitionRouterViewModelEvent p0) {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String simpleName = Reflection.getOrCreateKotlinClass(p0.getClass()).getSimpleName();
        StringBuilder sb = new StringBuilder("[RecognitionRouterActivity][onRecognitionRouterEvent] ");
        sb.append(simpleName);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        if (!(p0 instanceof RecognitionRouterViewModelEvent.ShowNotEligible)) {
            if (p0 instanceof RecognitionRouterViewModelEvent.OpenBiometrySignup) {
                int i2 = _CREATION + 77;
                ICustomTabsCallback = i2 % 128;
                if (i2 % 2 != 0) {
                    FlutterError(FacialBiometricsResult.UserStatus.Inactive.INSTANCE);
                    return;
                } else {
                    FlutterError(FacialBiometricsResult.UserStatus.Inactive.INSTANCE);
                    throw null;
                }
            }
            if (p0 instanceof RecognitionRouterViewModelEvent.OpenBiometryCheck) {
                FlutterError(FacialBiometricsResult.UserStatus.Active.INSTANCE);
                return;
            }
            if (p0 instanceof RecognitionRouterViewModelEvent.ShowStatus) {
                ColorUtilsCompanion(((RecognitionRouterViewModelEvent.ShowStatus) p0).getStatus());
                return;
            } else if (p0 instanceof RecognitionRouterViewModelEvent.Finish) {
                IsEnabledMessage(((RecognitionRouterViewModelEvent.Finish) p0).getStatus());
                return;
            } else {
                ColorUtils(FacialBiometricsResult.BiometryUnknownException.INSTANCE);
                return;
            }
        }
        int i3 = _CREATION + 65;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 != 0) {
            ColorUtils(FacialBiometricsResult.UserNotEligible.INSTANCE);
        } else {
            ColorUtils(FacialBiometricsResult.UserNotEligible.INSTANCE);
            throw null;
        }
    }

    private final void IsEnabledMessage(RecognitionRouterViewModel.VerifyState.VerifyResult p0) {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        StringBuilder sb = new StringBuilder("[RecognitionRouterActivity][validateFacialBiometrics] ");
        sb.append(p0);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        FaceTecFaceScanResultCallback faceTecFaceScanResultCallback = this.ICustomTabsCallback;
        FaceTecFaceScanResultCallback faceTecFaceScanResultCallback2 = null;
        if (faceTecFaceScanResultCallback == null) {
            int i2 = _CREATION + 77;
            ICustomTabsCallback = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                faceTecFaceScanResultCallback2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = ICustomTabsCallback + 105;
            _CREATION = i3 % 128;
            int i4 = i3 % 2;
            faceTecFaceScanResultCallback = null;
        }
        faceTecFaceScanResultCallback.uploadProgress(0.7f);
        if (p0.ColorUtils()) {
            int i5 = _CREATION + 51;
            ICustomTabsCallback = i5 % 128;
            int i6 = i5 % 2;
            if (p0.FlutterError() == null) {
                if (Intrinsics.areEqual(p0.ColorUtilsCompanion(), Boolean.TRUE)) {
                    ColorUtils(new FacialBiometricsResult.BiometrySuccess(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, p0.IsEnabledMessage(), 1, null));
                    return;
                } else {
                    ColorUtils(new FacialBiometricsResult.BiometryException(null, null, 3, null));
                    return;
                }
            }
            int i7 = _CREATION + 3;
            ICustomTabsCallback = i7 % 128;
            if (i7 % 2 == 0) {
                ((RecognitionRouterViewModel) IsEnabledMessage(PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion(), -971563858, new Object[]{this}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 971563867, ResultCompat.Companion.IsEnabledMessage())).ColorUtils();
                throw null;
            }
            Function1<RecognitionRouterViewModel.UiEvents, Unit> function1ColorUtils = ((RecognitionRouterViewModel) IsEnabledMessage(PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion(), -971563858, new Object[]{this}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 971563867, ResultCompat.Companion.IsEnabledMessage())).ColorUtils();
            FaceTecFaceScanResultCallback faceTecFaceScanResultCallback3 = this.ICustomTabsCallback;
            if (faceTecFaceScanResultCallback3 == null) {
                int i8 = _CREATION + 9;
                ICustomTabsCallback = i8 % 128;
                int i9 = i8 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                faceTecFaceScanResultCallback2 = faceTecFaceScanResultCallback3;
            }
            function1ColorUtils.invoke(new RecognitionRouterViewModel.UiEvents.ValidateBiometricCapture(faceTecFaceScanResultCallback2.proceedToNextStep(p0.FlutterError()), p0.IsEnabledMessage()));
        }
    }

    private final void ColorUtilsCompanion(FacialBiometricsUserStatusEnum p0) {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        StringBuilder sb = new StringBuilder("[RecognitionRouterActivity][showScreen] ");
        sb.append(p0);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        ActivityResultLauncher<Intent> activityResultLauncher = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        UserStatusActivity.Companion companion = UserStatusActivity.INSTANCE;
        activityResultLauncher.ColorUtils(UserStatusActivity.Companion.FlutterError(this, p0), null);
        int i2 = ICustomTabsCallback + 125;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void IsEnabledMessage(FacialBiometricsUserStatusEnum p0) {
        int i = 2 % 2;
        int i2 = _CREATION + 1;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsResult facialBiometricsResultFlutterError = FacialBiometricsResultMapperKt.FlutterError(p0);
        FlutterError(facialBiometricsResultFlutterError, -1, getIntent().putExtra("BUNDLE_FACIAL_BIOMETRICS_RESULT", facialBiometricsResultFlutterError));
        int i4 = ICustomTabsCallback + 9;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void FlutterError(FacialBiometricsResult p0, int p1, Intent p2) {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        StringBuilder sb = new StringBuilder("[RecognitionRouterActivity][finishActivityWithResult] ");
        sb.append(p0);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        IsEnabledMessage(p0);
        setResult(p1, p2);
        finish();
        int i2 = ICustomTabsCallback + 87;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 76 / 0;
        }
    }

    private final void FlutterError(FacialBiometricsResult.UserStatus p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 5;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsProcessor facialBiometricsProcessorCoroutineDebuggingKt = CoroutineDebuggingKt();
        if (facialBiometricsProcessorCoroutineDebuggingKt != null) {
            facialBiometricsProcessorCoroutineDebuggingKt.IsEnabledMessageCompanion(p0, new FacialBiometricsCallback() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity$waitForInput$1
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsCallback
                public final void FlutterError() {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 11;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
                    FacialBiometricsSDK.ColorUtilsCompanion("[RecognitionRouterActivity][waitForInput] finishFlow");
                    this.IsEnabledMessage.finish();
                    int i7 = FlutterError + 53;
                    IsEnabledMessageCompanion = i7 % 128;
                    if (i7 % 2 != 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                @Override // br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsCallback
                public final void FlutterError(FacialBiometricsFlow p02) {
                    int i4 = 2 % 2;
                    Intrinsics.checkNotNullParameter(p02, "");
                    FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
                    StringBuilder sb = new StringBuilder("[RecognitionRouterActivity][waitForInput] startFlow: ");
                    sb.append(p02);
                    FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
                    Object obj = null;
                    if (p02 instanceof FacialBiometricsFlow.Signup) {
                        int i5 = FlutterError + 73;
                        IsEnabledMessageCompanion = i5 % 128;
                        int i6 = i5 % 2;
                        FacialBiometricsFlow.Signup signup = (FacialBiometricsFlow.Signup) p02;
                        RecognitionRouterActivity.ToggleMessage(this.IsEnabledMessage).setProductAggregateId(signup.IsEnabledMessageCompanion());
                        RecognitionRouterActivity.ToggleMessage(this.IsEnabledMessage).setAntifraudId(signup.FlutterError());
                        ActivityResultLauncher<Intent> activityResultLauncherWakelockPlusApiCompanion = this.IsEnabledMessage.WakelockPlusApiCompanion();
                        SignupActivity.Companion_ companion_ = SignupActivity.Companion_;
                        RecognitionRouterActivity recognitionRouterActivity = this.IsEnabledMessage;
                        activityResultLauncherWakelockPlusApiCompanion.ColorUtils(SignupActivity.Companion_.IsEnabledMessage(recognitionRouterActivity, RecognitionRouterActivity.ToggleMessage(recognitionRouterActivity)), null);
                        return;
                    }
                    if (p02 instanceof FacialBiometricsFlow.Verify) {
                        FacialBiometricsFlow.Verify verify = (FacialBiometricsFlow.Verify) p02;
                        RecognitionRouterActivity.ToggleMessage(this.IsEnabledMessage).setProductAggregateId(verify.IsEnabledMessageCompanion());
                        RecognitionRouterActivity.ToggleMessage(this.IsEnabledMessage).setSource(verify.ColorUtilsCompanion());
                        RecognitionRouterActivity.WakelockPlusApi(this.IsEnabledMessage);
                        return;
                    }
                    if (p02 instanceof FacialBiometricsFlow.Blocked) {
                        int i7 = IsEnabledMessageCompanion + 15;
                        FlutterError = i7 % 128;
                        int i8 = i7 % 2;
                        ActivityResultLauncher<Intent> activityResultLauncherWakelockPlusApiCompanion2 = this.IsEnabledMessage.WakelockPlusApiCompanion();
                        UserStatusActivity.Companion companion = UserStatusActivity.INSTANCE;
                        activityResultLauncherWakelockPlusApiCompanion2.ColorUtils(UserStatusActivity.Companion.FlutterError(this.IsEnabledMessage, FacialBiometricsUserStatusEnum.NOT_ELIGIBLE), null);
                        return;
                    }
                    if (p02 instanceof FacialBiometricsFlow.Error) {
                        int i9 = IsEnabledMessageCompanion + 9;
                        FlutterError = i9 % 128;
                        int i10 = i9 % 2;
                        ActivityResultLauncher<Intent> activityResultLauncherWakelockPlusApiCompanion3 = this.IsEnabledMessage.WakelockPlusApiCompanion();
                        UserStatusActivity.Companion companion2 = UserStatusActivity.INSTANCE;
                        activityResultLauncherWakelockPlusApiCompanion3.ColorUtils(UserStatusActivity.Companion.FlutterError(this.IsEnabledMessage, FacialBiometricsUserStatusEnum.ERROR), null);
                        return;
                    }
                    if (p02 instanceof FacialBiometricsFlow.Denied) {
                        int i11 = FlutterError + 59;
                        IsEnabledMessageCompanion = i11 % 128;
                        if (i11 % 2 == 0) {
                            ActivityResultLauncher<Intent> activityResultLauncherWakelockPlusApiCompanion4 = this.IsEnabledMessage.WakelockPlusApiCompanion();
                            UserStatusActivity.Companion companion3 = UserStatusActivity.INSTANCE;
                            activityResultLauncherWakelockPlusApiCompanion4.ColorUtils(UserStatusActivity.Companion.FlutterError(this.IsEnabledMessage, FacialBiometricsUserStatusEnum.DISAPPROVED), null);
                            int i12 = 75 / 0;
                        } else {
                            ActivityResultLauncher<Intent> activityResultLauncherWakelockPlusApiCompanion5 = this.IsEnabledMessage.WakelockPlusApiCompanion();
                            UserStatusActivity.Companion companion4 = UserStatusActivity.INSTANCE;
                            activityResultLauncherWakelockPlusApiCompanion5.ColorUtils(UserStatusActivity.Companion.FlutterError(this.IsEnabledMessage, FacialBiometricsUserStatusEnum.DISAPPROVED), null);
                        }
                    }
                    int i13 = IsEnabledMessageCompanion + 83;
                    FlutterError = i13 % 128;
                    if (i13 % 2 == 0) {
                        return;
                    }
                    obj.hashCode();
                    throw null;
                }

                @Override // br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsCallback
                public final void ColorUtilsCompanion(OtpToken p02) {
                    int i4 = 2 % 2;
                    Intrinsics.checkNotNullParameter(p02, "");
                    FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
                    long expirationTimeInSeconds = p02.getExpirationTimeInSeconds();
                    String otpToken = p02.getOtpToken();
                    StringBuilder sb = new StringBuilder("[RecognitionRouterActivity][showOtpDialog] expirationTimeInSeconds: ");
                    sb.append(expirationTimeInSeconds);
                    sb.append(" otpToken: ");
                    sb.append(otpToken);
                    FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
                    RecognitionRouterActivity.WakelockPlusApiCompanion(this.IsEnabledMessage).ColorUtils().invoke(new RecognitionRouterViewModel.UiEvents.ShowOtpDialog(p02));
                    int i5 = FlutterError + 19;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                }
            });
            return;
        }
        Object obj = null;
        ColorUtils(new FacialBiometricsResult.BiometryException(null, "FacialBiometricsProcessor null", 1, null));
        int i4 = _CREATION + 21;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void IEngagementSignalsCallback() {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        boolean z = ((RecognitionRouterViewModel) IsEnabledMessage(PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion(), -971563858, new Object[]{this}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 971563867, ResultCompat.Companion.IsEnabledMessage())).ColorUtilsCompanion() == null;
        StringBuilder sb = new StringBuilder("[RecognitionRouterActivity][initializeV3Flow] initializeData: ");
        sb.append(z);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        InitializeDetailsVO initializeDetailsVOColorUtilsCompanion = ((RecognitionRouterViewModel) IsEnabledMessage(PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion(), -971563858, new Object[]{this}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 971563867, ResultCompat.Companion.IsEnabledMessage())).ColorUtilsCompanion();
        if (initializeDetailsVOColorUtilsCompanion != null) {
            int i2 = ICustomTabsCallback + 47;
            _CREATION = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessage(PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion(), 1118335431, new Object[]{this, initializeDetailsVOColorUtilsCompanion}, PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion(), ResultCompat.Companion.IsEnabledMessage(), -1118335419, ResultCompat.Companion.IsEnabledMessage());
            return;
        }
        ColorUtils(FacialBiometricsResult.BiometryUnknownException.INSTANCE);
        int i4 = ICustomTabsCallback + 107;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) throws Throwable {
        final RecognitionRouterActivity recognitionRouterActivity = (RecognitionRouterActivity) objArr[0];
        final InitializeDetailsVO initializeDetailsVO = (InitializeDetailsVO) objArr[1];
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[RecognitionRouterActivity][startV3SDK] Começando fluxo V3.");
        FeatureManager featureManagerICustomTabsCallback_Parcel = recognitionRouterActivity.ICustomTabsCallback_Parcel();
        if (featureManagerICustomTabsCallback_Parcel != null && featureManagerICustomTabsCallback_Parcel.IsEnabledMessage()) {
            int i2 = _CREATION + 61;
            ICustomTabsCallback = i2 % 128;
            int i3 = i2 % 2;
            FaceTecSDK.setAuditTrailType(FaceTecAuditTrailType.FULL_RESOLUTION);
            int i4 = _CREATION + 73;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
        }
        RecognitionRouterActivity recognitionRouterActivity2 = recognitionRouterActivity;
        FaceTecSDK.setCustomization(FacetecTheme.ColorUtils(recognitionRouterActivity2));
        FaceTecSDK.initializeInProductionMode(recognitionRouterActivity2, initializeDetailsVO.getLicense(), initializeDetailsVO.getDeviceKeyIdentifier(), initializeDetailsVO.getPublicEncryptionKey(), new FaceTecSDK.InitializeCallback() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.facetec.sdk.FaceTecSDK.InitializeCallback
            public final void onCompletion(boolean z) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 63;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    RecognitionRouterActivity.IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), 1014623740, new Object[]{this.ColorUtils, initializeDetailsVO, Boolean.valueOf(z)}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -1014623740, ResultCompat.Companion.IsEnabledMessage());
                    return;
                }
                RecognitionRouterActivity.IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), 1014623740, new Object[]{this.ColorUtils, initializeDetailsVO, Boolean.valueOf(z)}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -1014623740, ResultCompat.Companion.IsEnabledMessage());
                throw null;
            }
        });
        return null;
    }

    private static final void IsEnabledMessageCompanion(RecognitionRouterActivity recognitionRouterActivity, InitializeDetailsVO initializeDetailsVO, boolean z) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(recognitionRouterActivity, "");
        Intrinsics.checkNotNullParameter(initializeDetailsVO, "");
        Object obj = null;
        if (z) {
            int i2 = _CREATION + 63;
            ICustomTabsCallback = i2 % 128;
            if (i2 % 2 != 0) {
                FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
                FacialBiometricsSDK.ColorUtilsCompanion("[RecognitionRouterActivity][startV3SDK] SDK Inicializado. Roteando para v3");
                recognitionRouterActivity.FlutterError(initializeDetailsVO.getSessionToken());
                return;
            } else {
                FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
                FacialBiometricsSDK.ColorUtilsCompanion("[RecognitionRouterActivity][startV3SDK] SDK Inicializado. Roteando para v3");
                recognitionRouterActivity.FlutterError(initializeDetailsVO.getSessionToken());
                obj.hashCode();
                throw null;
            }
        }
        FacialBiometricsSDK facialBiometricsSDK3 = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[RecognitionRouterActivity][startV3SDK] SDK não inicializado. Finalizando fluxo.");
        RecognitionRouterViewModel recognitionRouterViewModel = (RecognitionRouterViewModel) IsEnabledMessage(PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion(), -971563858, new Object[]{recognitionRouterActivity}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 971563867, ResultCompat.Companion.IsEnabledMessage());
        FaceTecSDKStatus status = FaceTecSDK.getStatus(recognitionRouterActivity);
        StringBuilder sb = new StringBuilder("Fail initializing FaceTecSDK: ");
        sb.append(status);
        RecognitionRouterViewModel.ColorUtils(-1894940223, new Object[]{recognitionRouterViewModel, sb.toString()}, DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), DecodedChar.FlutterError(), 1894940227);
        recognitionRouterActivity.ColorUtils(FacialBiometricsResult.FacetecInitializationException.INSTANCE);
        int i3 = _CREATION + 79;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    private final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = _CREATION + 69;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            RecognitionRouterAnalytics recognitionRouterAnalyticsWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
            if (recognitionRouterAnalyticsWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
                recognitionRouterAnalyticsWakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion();
            }
            FaceTecSessionActivity.createAndLaunchSession(this, new FaceTecFaceScanProcessor() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity$$ExternalSyntheticLambda6
                private static int ColorUtils = 1;
                private static int ColorUtilsCompanion;

                @Override // com.facetec.sdk.FaceTecFaceScanProcessor
                public final void processSessionWhileFaceTecSDKWaits(FaceTecSessionResult faceTecSessionResult, FaceTecFaceScanResultCallback faceTecFaceScanResultCallback) {
                    int i3 = 2 % 2;
                    int i4 = ColorUtils + 117;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    RecognitionRouterActivity.ColorUtils(this.IsEnabledMessageCompanion, faceTecSessionResult, faceTecFaceScanResultCallback);
                    if (i5 != 0) {
                        throw null;
                    }
                }
            }, p0);
            int i3 = ICustomTabsCallback + 83;
            _CREATION = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        WakelockPlusApiCompanionExternalSyntheticLambda1();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessage(RecognitionRouterActivity recognitionRouterActivity, FaceTecSessionResult faceTecSessionResult, FaceTecFaceScanResultCallback faceTecFaceScanResultCallback) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(recognitionRouterActivity, "");
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        StringBuilder sb = new StringBuilder("[RecognitionRouterActivity][completeFlow] Verificando fluxo\nfaceTecSessionResult: ");
        sb.append(faceTecSessionResult);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        recognitionRouterActivity.ICustomTabsCallback = faceTecFaceScanResultCallback;
        Intrinsics.checkNotNull(faceTecSessionResult);
        IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), -1536159416, new Object[]{recognitionRouterActivity, faceTecSessionResult}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 1536159421, ResultCompat.Companion.IsEnabledMessage());
        int i2 = _CREATION + 99;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        int i;
        RecognitionRouterActivity recognitionRouterActivity = (RecognitionRouterActivity) objArr[0];
        FaceTecSessionResult faceTecSessionResult = (FaceTecSessionResult) objArr[1];
        int i2 = 2 % 2;
        FaceTecSessionStatus status = faceTecSessionResult.getStatus();
        if (status == null) {
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[status.ordinal()];
            int i3 = _CREATION + 31;
            ICustomTabsCallback = i3 % 128;
            int i4 = i3 % 2;
        }
        switch (i) {
            case 1:
                recognitionRouterActivity.ArtificialStackFrames = false;
                recognitionRouterActivity.IsEnabledMessage(faceTecSessionResult);
                return null;
            case 2:
            case 3:
                recognitionRouterActivity.ArtificialStackFrames = false;
                recognitionRouterActivity.ColorUtils(new FacialBiometricsResult.UserCancelled.Generic(recognitionRouterActivity.ICustomTabsCallbackStubProxy().FlutterError()));
                return null;
            case 4:
                recognitionRouterActivity.ArtificialStackFrames = true;
                if (!recognitionRouterActivity.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                    int i5 = ICustomTabsCallback + 35;
                    _CREATION = i5 % 128;
                    int i6 = i5 % 2;
                    recognitionRouterActivity.ColorUtils(FacialBiometricsResult.Camera.PermissionDenied.INSTANCE);
                    recognitionRouterActivity.ArtificialStackFrames = false;
                    return null;
                }
                return null;
            case 5:
                recognitionRouterActivity.ArtificialStackFrames = false;
                recognitionRouterActivity.ColorUtils(FacialBiometricsResult.BiometryUnknownException.INSTANCE);
                return null;
            case 6:
                recognitionRouterActivity.ColorUtils(new FacialBiometricsResult.FacetecError.Timout(faceTecSessionResult.getStatus().name()));
                return null;
            case 7:
                recognitionRouterActivity.ColorUtils(new FacialBiometricsResult.FacetecError.ContextSwitch(faceTecSessionResult.getStatus().name()));
                return null;
            case 8:
                recognitionRouterActivity.ColorUtils(new FacialBiometricsResult.FacetecError.CameraInitializationIssue(faceTecSessionResult.getStatus().name()));
                return null;
            case 9:
                recognitionRouterActivity.ColorUtils(new FacialBiometricsResult.FacetecError.LockOut(faceTecSessionResult.getStatus().name()));
                return null;
            default:
                recognitionRouterActivity.ColorUtils(FacialBiometricsResult.BiometryUnknownException.INSTANCE);
                return null;
        }
    }

    private final void IsEnabledMessage(FaceTecSessionResult p0) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 73;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.ColorUtilsCompanion("[RecognitionRouterActivity][completeFlow] Finalizando fluxo de RecognitionRouterActivity");
        RecognitionRouterViewModel recognitionRouterViewModel = (RecognitionRouterViewModel) IsEnabledMessage(PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion(), -971563858, new Object[]{this}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 971563867, ResultCompat.Companion.IsEnabledMessage());
        String faceScanBase64 = p0.getFaceScanBase64();
        Intrinsics.checkNotNullExpressionValue(faceScanBase64, "");
        String str = p0.getAuditTrailCompressedBase64()[0];
        Intrinsics.checkNotNullExpressionValue(str, "");
        String str2 = p0.getLowQualityAuditTrailCompressedBase64()[0];
        Intrinsics.checkNotNullExpressionValue(str2, "");
        recognitionRouterViewModel.ColorUtils(faceScanBase64, str, str2, ICustomTabsService().getOtp(), ICustomTabsService().getProductAggregateId());
        int i4 = _CREATION + 37;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtils(br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK r1 = br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK.FlutterError
            java.lang.String r1 = "[RecognitionRouterActivity][finishWithExtras] Finalizando fluxo de RecognitionRouterActivity"
            br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK.ColorUtilsCompanion(r1)
            android.content.Intent r1 = r4.getIntent()
            r2 = r5
            android.os.Parcelable r2 = (android.os.Parcelable) r2
            java.lang.String r3 = "BUNDLE_FACIAL_BIOMETRICS_RESULT"
            android.content.Intent r1 = r1.putExtra(r3, r2)
            r2 = -1
            r4.setResult(r2, r1)
            r4.IsEnabledMessage(r5)
            com.facetec.sdk.FaceTecFaceScanResultCallback r5 = r4.ICustomTabsCallback
            if (r5 == 0) goto L58
            int r5 = br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity.ICustomTabsCallback
            int r5 = r5 + 47
            int r1 = r5 % 128
            br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity._CREATION = r1
            int r5 = r5 % r0
            java.lang.String r1 = "[RecognitionRouterActivity][finishWithExtras] Cancelando faceTecFaceResultCallback"
            if (r5 == 0) goto L3d
            br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK r5 = br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK.FlutterError
            br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK.ColorUtilsCompanion(r1)
            com.facetec.sdk.FaceTecFaceScanResultCallback r5 = r4.ICustomTabsCallback
            r1 = 92
            int r1 = r1 / 0
            if (r5 != 0) goto L55
            goto L46
        L3d:
            br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK r5 = br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK.FlutterError
            br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK.ColorUtilsCompanion(r1)
            com.facetec.sdk.FaceTecFaceScanResultCallback r5 = r4.ICustomTabsCallback
            if (r5 != 0) goto L55
        L46:
            java.lang.String r5 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            int r5 = br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity.ICustomTabsCallback
            int r5 = r5 + 117
            int r1 = r5 % 128
            br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity._CREATION = r1
            int r5 = r5 % r0
            r5 = 0
        L55:
            r5.cancel()
        L58:
            r4.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity.ColorUtils(br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult):void");
    }

    private final void IsEnabledMessage(FacialBiometricsResult p0) {
        FacialBiometricsNetwork facialBiometricsNetwork_BOUNDARY;
        int i = 2 % 2;
        int i2 = _CREATION + 43;
        ICustomTabsCallback = i2 % 128;
        Boolean boolValueOf = null;
        if (i2 % 2 == 0) {
            FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
            ICustomTabsService().getSignup();
            boolValueOf.hashCode();
            throw null;
        }
        FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
        String str = ICustomTabsService().getSignup() ? "signup" : "validação";
        FacialBiometricsNetwork facialBiometricsNetwork_BOUNDARY2 = _BOUNDARY();
        FacialBiometricsNetwork facialBiometricsNetwork_BOUNDARY3 = _BOUNDARY();
        if (facialBiometricsNetwork_BOUNDARY3 != null) {
            int i3 = _CREATION + 99;
            ICustomTabsCallback = i3 % 128;
            int i4 = i3 % 2;
            boolValueOf = Boolean.valueOf(facialBiometricsNetwork_BOUNDARY3.IsEnabledMessage());
        } else {
            int i5 = _CREATION + 117;
            ICustomTabsCallback = i5 % 128;
            int i6 = i5 % 2;
        }
        StringBuilder sb = new StringBuilder("[RecognitionRouterActivity][notifyProcessor] Finalizando o fluxo de ");
        sb.append(str);
        sb.append(" do usuário\n facialBiometricsResult: ");
        sb.append(p0);
        sb.append("\n networkConfig: ");
        sb.append(facialBiometricsNetwork_BOUNDARY2);
        sb.append("\n isProductKeyBlank: ");
        sb.append(boolValueOf);
        FacialBiometricsSDK.ColorUtilsCompanion(sb.toString());
        if (p0 == null || (facialBiometricsNetwork_BOUNDARY = _BOUNDARY()) == null) {
            return;
        }
        int i7 = ICustomTabsCallback + 5;
        _CREATION = i7 % 128;
        if (i7 % 2 != 0) {
            boolean zIsEnabledMessage = facialBiometricsNetwork_BOUNDARY.IsEnabledMessage();
            int i8 = 26 / 0;
            if (zIsEnabledMessage) {
                return;
            }
        } else if (facialBiometricsNetwork_BOUNDARY.IsEnabledMessage()) {
            return;
        }
        FacialBiometricsSDK facialBiometricsSDK3 = FacialBiometricsSDK.FlutterError;
        StringBuilder sb2 = new StringBuilder("[RecognitionRouterActivity][notifyProcessor] Notificando RX ");
        sb2.append(p0);
        FacialBiometricsSDK.ColorUtilsCompanion(sb2.toString());
        FacialBiometricsProcessor facialBiometricsProcessorCoroutineDebuggingKt = CoroutineDebuggingKt();
        if (facialBiometricsProcessorCoroutineDebuggingKt != null) {
            facialBiometricsProcessorCoroutineDebuggingKt.IsEnabledMessageCompanion(p0, new FacialBiometricsCallback() { // from class: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity$notifyProcessor$1$1$1
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsCallback
                public final void ColorUtilsCompanion(OtpToken otpToken) {
                    int i9 = 2 % 2;
                    int i10 = IsEnabledMessage + 25;
                    ColorUtilsCompanion = i10 % 128;
                    int i11 = i10 % 2;
                    FacialBiometricsCallback.DefaultImpls.ColorUtils(otpToken);
                    int i12 = ColorUtilsCompanion + 63;
                    IsEnabledMessage = i12 % 128;
                    if (i12 % 2 != 0) {
                        int i13 = 4 / 0;
                    }
                }

                @Override // br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsCallback
                public final void FlutterError(FacialBiometricsFlow facialBiometricsFlow) {
                    int i9 = 2 % 2;
                    int i10 = IsEnabledMessage + 49;
                    ColorUtilsCompanion = i10 % 128;
                    int i11 = i10 % 2;
                    FacialBiometricsCallback.DefaultImpls.FlutterError(facialBiometricsFlow);
                    if (i11 == 0) {
                        throw null;
                    }
                }

                @Override // br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsCallback
                public final void FlutterError() {
                    int i9 = 2 % 2;
                    int i10 = IsEnabledMessage + 7;
                    ColorUtilsCompanion = i10 % 128;
                    int i11 = i10 % 2;
                    this.FlutterError.finish();
                    int i12 = IsEnabledMessage + 9;
                    ColorUtilsCompanion = i12 % 128;
                    int i13 = i12 % 2;
                }
            });
        }
    }

    /* JADX INFO: renamed from: br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.RecognitionRouterActivity$Companion_, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/RecognitionRouterActivity$Companion_;", "", "<init>", "()V", "Landroid/app/Activity;", "p0", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;", "p1", "", "p2", "", "p3", "p4", "", "ColorUtils", "(Landroid/app/Activity;Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        public static void ColorUtils(Activity activity, UserFlow userFlow, boolean z) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(activity, "");
            Intrinsics.checkNotNullParameter(userFlow, "");
            Intent intentPutExtra = new Intent(activity, (Class<?>) RecognitionRouterActivity.class).putExtra("BUNDLE_USER_FLOW", userFlow).putExtra("BUNDLE_IS_LEGACY_FLOW", false).putExtra("BUNDLE_SHOULD_SHOW_STATUS", z);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            activity.startActivityForResult(intentPutExtra, 121);
            int i2 = ColorUtils + 97;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final RecognitionRouterInteractor IEngagementSignalsCallbackDefault() {
        RecognitionRouterInteractor recognitionRouterInteractor;
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialServiceLocator facialServiceLocatorIsEnabledMessageCompanion = FacialBiometricsSDK.IsEnabledMessageCompanion();
        Object obj = null;
        if (facialServiceLocatorIsEnabledMessageCompanion != null) {
            recognitionRouterInteractor = (RecognitionRouterInteractor) facialServiceLocatorIsEnabledMessageCompanion.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(RecognitionRouterInteractor.class), "recognitionRouterInteractor"));
        } else {
            int i2 = ICustomTabsCallback + 121;
            _CREATION = i2 % 128;
            int i3 = i2 % 2;
            recognitionRouterInteractor = null;
        }
        int i4 = ICustomTabsCallback + 73;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            return recognitionRouterInteractor;
        }
        obj.hashCode();
        throw null;
    }

    private static final FacialBiometricsNetwork WakelockPlusApiCodec() {
        int i = 2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialServiceLocator facialServiceLocatorIsEnabledMessageCompanion = FacialBiometricsSDK.IsEnabledMessageCompanion();
        if (facialServiceLocatorIsEnabledMessageCompanion == null) {
            int i2 = _CREATION + 21;
            ICustomTabsCallback = i2 % 128;
            int i3 = i2 % 2;
            return null;
        }
        FacialBiometricsNetwork facialBiometricsNetwork = (FacialBiometricsNetwork) facialServiceLocatorIsEnabledMessageCompanion.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FacialBiometricsNetwork.class), "networkConfig"));
        int i4 = _CREATION + 17;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricsNetwork;
    }

    private static final FeatureManager ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 33;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        FacialServiceLocator facialServiceLocatorIsEnabledMessageCompanion = FacialBiometricsSDK.IsEnabledMessageCompanion();
        if (facialServiceLocatorIsEnabledMessageCompanion == null) {
            return null;
        }
        FeatureManager featureManager = (FeatureManager) facialServiceLocatorIsEnabledMessageCompanion.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(FeatureManager.class), "featureManager"));
        int i4 = _CREATION + 11;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 != 0) {
            return featureManager;
        }
        int i5 = 3 % 4;
        return featureManager;
    }

    private static final RecognitionRouterAnalytics ToggleMessage() {
        RecognitionRouterAnalytics recognitionRouterAnalytics;
        int i = 2 % 2;
        int i2 = _CREATION + 85;
        ICustomTabsCallback = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
            FacialServiceLocator facialServiceLocatorIsEnabledMessageCompanion = FacialBiometricsSDK.IsEnabledMessageCompanion();
            if (facialServiceLocatorIsEnabledMessageCompanion != null) {
                recognitionRouterAnalytics = (RecognitionRouterAnalytics) facialServiceLocatorIsEnabledMessageCompanion.IsEnabledMessageCompanion(new FacialServiceLocatorIdentifier(Reflection.getOrCreateKotlinClass(RecognitionRouterAnalytics.class), "recognitionRouterAnalytics"));
                int i3 = ICustomTabsCallback + 121;
                _CREATION = i3 % 128;
                int i4 = i3 % 2;
            } else {
                recognitionRouterAnalytics = null;
            }
            int i5 = ICustomTabsCallback + 35;
            _CREATION = i5 % 128;
            if (i5 % 2 == 0) {
                return recognitionRouterAnalytics;
            }
            obj.hashCode();
            throw null;
        }
        FacialBiometricsSDK facialBiometricsSDK2 = FacialBiometricsSDK.FlutterError;
        FacialBiometricsSDK.IsEnabledMessageCompanion();
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RecognitionRouterActivity recognitionRouterActivity = (RecognitionRouterActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 99;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        ViewModelProvider.Factory factoryArtificialStackFrames = ArtificialStackFrames(recognitionRouterActivity);
        int i4 = ICustomTabsCallback + 123;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 63 / 0;
        }
        return factoryArtificialStackFrames;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        RecognitionRouterActivity recognitionRouterActivity = (RecognitionRouterActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 5;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        ActivityRecognitionRouterBinding activityRecognitionRouterBindingToggleMessageCompanion = ToggleMessageCompanion(recognitionRouterActivity);
        int i4 = ICustomTabsCallback + 105;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 4 / 0;
        }
        return activityRecognitionRouterBindingToggleMessageCompanion;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 37;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApiCompanioncodec2();
        }
        WakelockPlusApiCompanioncodec2();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        RecognitionRouterActivity recognitionRouterActivity = (RecognitionRouterActivity) objArr[0];
        InitializeDetailsVO initializeDetailsVO = (InitializeDetailsVO) objArr[1];
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 113;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        IsEnabledMessageCompanion(recognitionRouterActivity, initializeDetailsVO, zBooleanValue);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ICustomTabsCallback + 23;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 50 / 0;
        }
        return null;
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

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), -1670360227, new Object[]{this}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 1670360234, PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration p0) {
        IsEnabledMessage(PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion(), -334607695, new Object[]{this, p0}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 334607705, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_quiz_with_title).substring(2, 3).codePointAt(0) + 521364820);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), -1179177202, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 202881211, ResultCompat.Companion.IsEnabledMessage(), 1179177208, PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion());
    }

    public final ActivityResultLauncher<Intent> WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = _CREATION + 105;
        int i3 = i2 % 128;
        ICustomTabsCallback = i3;
        int i4 = i2 % 2;
        ActivityResultLauncher<Intent> activityResultLauncher = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i5 = i3 + 73;
        _CREATION = i5 % 128;
        if (i5 % 2 == 0) {
            return activityResultLauncher;
        }
        throw null;
    }

    private final void ColorUtils(InitializeDetailsVO p0) {
        IsEnabledMessage(PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion(), 1118335431, new Object[]{this, p0}, PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion(), ResultCompat.Companion.IsEnabledMessage(), -1118335419, ResultCompat.Companion.IsEnabledMessage());
    }

    private final void ColorUtils(FaceTecSessionResult p0) {
        IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), -1536159416, new Object[]{this, p0}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 1536159421, ResultCompat.Companion.IsEnabledMessage());
    }

    private final RecognitionRouterViewModel ICustomTabsCallbackStubProxy() {
        return (RecognitionRouterViewModel) IsEnabledMessage(PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion(), -971563858, new Object[]{this}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 971563867, ResultCompat.Companion.IsEnabledMessage());
    }

    private final FacetecTheme _CREATION() {
        return (FacetecTheme) IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), -14217189, new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_hour).substring(0, 2).codePointAt(0) - 924733141, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) + 778039447, 14217202, (-1616978261) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_hour).substring(0, 2).codePointAt(1));
    }

    private final ActivityRecognitionRouterBinding ICustomTabsCallback() {
        return (ActivityRecognitionRouterBinding) IsEnabledMessage(941761742 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length(), 1113369435, new Object[]{this}, ResultCompat.Companion.IsEnabledMessage(), 179405924 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_share_sheet_screenshot_via).substring(13, 14).length(), -1113369434, PixChargeFlowActivity$sam$androidx_lifecycle_Observer$0.ColorUtilsCompanion());
    }

    private static final FacialBiometricsProcessor WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int iIsEnabledMessage = ResultCompat.Companion.IsEnabledMessage();
        int iIsEnabledMessage2 = ResultCompat.Companion.IsEnabledMessage();
        int iIsEnabledMessage3 = ResultCompat.Companion.IsEnabledMessage();
        return (FacialBiometricsProcessor) IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), 914136316, new Object[0], iIsEnabledMessage, iIsEnabledMessage3, -914136305, iIsEnabledMessage2);
    }

    private static final AppSchedulers ToggleMessageCompanion() {
        int iIsEnabledMessage = ResultCompat.Companion.IsEnabledMessage();
        int iIsEnabledMessage2 = ResultCompat.Companion.IsEnabledMessage();
        int iIsEnabledMessage3 = ResultCompat.Companion.IsEnabledMessage();
        return (AppSchedulers) IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), -1592439754, new Object[0], iIsEnabledMessage, iIsEnabledMessage3, 1592439762, iIsEnabledMessage2);
    }

    static {
        int i = ICustomTabsCallbackDefault + 3;
        CoroutineDebuggingKt = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ boolean ColorUtils(RecognitionRouterActivity recognitionRouterActivity) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 61;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApiCompanionExternalSyntheticLambda1(recognitionRouterActivity);
        }
        WakelockPlusApiCompanionExternalSyntheticLambda1(recognitionRouterActivity);
        throw null;
    }

    public static /* synthetic */ ViewModelProvider.Factory ColorUtilsCompanion(RecognitionRouterActivity recognitionRouterActivity) {
        return (ViewModelProvider.Factory) IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), -1977680842, new Object[]{recognitionRouterActivity}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), 1977680846, ResultCompat.Companion.IsEnabledMessage());
    }

    public static /* synthetic */ FeatureManager Messages_gKt() {
        int i = 2 % 2;
        int i2 = _CREATION + 101;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return ArtificialStackFrames();
        }
        ArtificialStackFrames();
        throw null;
    }

    public static /* synthetic */ FacetecTheme WakelockPlusApi() {
        int iIsEnabledMessage = ResultCompat.Companion.IsEnabledMessage();
        int iIsEnabledMessage2 = ResultCompat.Companion.IsEnabledMessage();
        int iIsEnabledMessage3 = ResultCompat.Companion.IsEnabledMessage();
        return (FacetecTheme) IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), -537401744, new Object[0], iIsEnabledMessage, iIsEnabledMessage3, 537401746, iIsEnabledMessage2);
    }

    public static /* synthetic */ RecognitionRouterInteractor ColorUtils() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 119;
        _CREATION = i2 % 128;
        if (i2 % 2 == 0) {
            return IEngagementSignalsCallbackDefault();
        }
        IEngagementSignalsCallbackDefault();
        throw null;
    }

    public static /* synthetic */ FacialBiometricsNetwork ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = _CREATION + 9;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            return WakelockPlusApiCodec();
        }
        WakelockPlusApiCodec();
        throw null;
    }

    public static /* synthetic */ void ColorUtils(RecognitionRouterActivity recognitionRouterActivity, FaceTecSessionResult faceTecSessionResult, FaceTecFaceScanResultCallback faceTecFaceScanResultCallback) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 35;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(recognitionRouterActivity, faceTecSessionResult, faceTecFaceScanResultCallback);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ RecognitionRouterAnalytics IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = _CREATION + 81;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        RecognitionRouterAnalytics recognitionRouterAnalyticsToggleMessage = ToggleMessage();
        int i4 = _CREATION + 115;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return recognitionRouterAnalyticsToggleMessage;
    }

    public static /* synthetic */ FacialBiometricsProcessor IsEnabledMessageCompanion() {
        FacialBiometricsProcessor facialBiometricsProcessor;
        int i = 2 % 2;
        int i2 = _CREATION + 5;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessage = ResultCompat.Companion.IsEnabledMessage();
            int iIsEnabledMessage2 = ResultCompat.Companion.IsEnabledMessage();
            int iIsEnabledMessage3 = ResultCompat.Companion.IsEnabledMessage();
            facialBiometricsProcessor = (FacialBiometricsProcessor) IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), 914136316, new Object[0], iIsEnabledMessage, iIsEnabledMessage3, -914136305, iIsEnabledMessage2);
            int i3 = 39 / 0;
        } else {
            int iIsEnabledMessage4 = ResultCompat.Companion.IsEnabledMessage();
            int iIsEnabledMessage5 = ResultCompat.Companion.IsEnabledMessage();
            int iIsEnabledMessage6 = ResultCompat.Companion.IsEnabledMessage();
            facialBiometricsProcessor = (FacialBiometricsProcessor) IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), 914136316, new Object[0], iIsEnabledMessage4, iIsEnabledMessage6, -914136305, iIsEnabledMessage5);
        }
        int i4 = ICustomTabsCallback + 53;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricsProcessor;
    }

    public static /* synthetic */ void IsEnabledMessage(RecognitionRouterActivity recognitionRouterActivity, ActivityResult activityResult) {
        int i = 2 % 2;
        int i2 = _CREATION + 19;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(recognitionRouterActivity, activityResult);
        int i4 = ICustomTabsCallback + 85;
        _CREATION = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AppSchedulers FlutterError() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 65;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = ResultCompat.Companion.IsEnabledMessage();
        int iIsEnabledMessage2 = ResultCompat.Companion.IsEnabledMessage();
        int iIsEnabledMessage3 = ResultCompat.Companion.IsEnabledMessage();
        AppSchedulers appSchedulers = (AppSchedulers) IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), -1592439754, new Object[0], iIsEnabledMessage, iIsEnabledMessage3, 1592439762, iIsEnabledMessage2);
        int i4 = _CREATION + 63;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return appSchedulers;
    }

    public static /* synthetic */ ActivityRecognitionRouterBinding IsEnabledMessageCompanion(RecognitionRouterActivity recognitionRouterActivity) {
        return (ActivityRecognitionRouterBinding) IsEnabledMessage(ResultCompat.Companion.IsEnabledMessage(), 1487153964, new Object[]{recognitionRouterActivity}, ResultCompat.Companion.IsEnabledMessage(), ResultCompat.Companion.IsEnabledMessage(), -1487153961, ResultCompat.Companion.IsEnabledMessage());
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[FaceTecSessionStatus.values().length];
            try {
                iArr[FaceTecSessionStatus.SESSION_COMPLETED_SUCCESSFULLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FaceTecSessionStatus.USER_CANCELLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FaceTecSessionStatus.USER_CANCELLED_VIA_HARDWARE_BUTTON.ordinal()] = 3;
                int i = IsEnabledMessageCompanion + 9;
                ColorUtils = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FaceTecSessionStatus.CAMERA_PERMISSION_DENIED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FaceTecSessionStatus.SESSION_UNSUCCESSFUL.ordinal()] = 5;
                int i4 = 2 % 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FaceTecSessionStatus.TIMEOUT.ordinal()] = 6;
                int i5 = 2 % 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FaceTecSessionStatus.CONTEXT_SWITCH.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[FaceTecSessionStatus.CAMERA_INITIALIZATION_ISSUE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[FaceTecSessionStatus.LOCKED_OUT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i6 = ColorUtils + 115;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    public static /* synthetic */ UserFlow IsEnabledMessage(RecognitionRouterActivity recognitionRouterActivity) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 73;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        UserFlow userFlowWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(recognitionRouterActivity);
        int i4 = _CREATION + 7;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 30 / 0;
        }
        return userFlowWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ boolean FlutterError(RecognitionRouterActivity recognitionRouterActivity) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 47;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        boolean zMessages_gKt = Messages_gKt(recognitionRouterActivity);
        if (i3 != 0) {
            int i4 = 74 / 0;
        }
        return zMessages_gKt;
    }
}
