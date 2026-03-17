package br.com.xpinc.mobile.facialbiometrics.core.presentation;

import android.graphics.Bitmap;
import androidx.view.LiveData;
import androidx.view.MutableLiveData;
import androidx.view.Transformations;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.facialbiometrics.configuration.OtpTokenProvider;
import br.com.xpinc.mobile.facialbiometrics.configuration.models.OtpToken;
import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow;
import br.com.xpinc.mobile.facialbiometrics.core.data.models.request.SendChallengeRequest;
import br.com.xpinc.mobile.facialbiometrics.core.data.models.response.ChallengeDataResponse;
import br.com.xpinc.mobile.facialbiometrics.core.data.models.response.ChallengeResponse;
import br.com.xpinc.mobile.facialbiometrics.core.domain.FacialBiometricsLegacyInteractor;
import br.com.xpinc.mobile.facialbiometrics.core.domain.models.CaptchaPattern;
import br.com.xpinc.mobile.facialbiometrics.network.RequestResult;
import br.com.xpinc.mobile.facialbiometrics.shared.BaseViewModel;
import br.com.xpinc.mobile.facialbiometrics.shared.extensions.LongExtentionsKt;
import br.com.xpinc.mobile.facialbiometrics.shared.extensions.SingleExtensionsKt;
import br.com.xpinc.mobile.facialbiometrics.shared.extensions.StringExtensionsKt;
import br.com.xpinc.mobile.facialbiometrics.shared.log.FacialBiometricLogKt;
import br.com.xpinc.mobile.facialbiometrics.shared.rx.AppSchedulers;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.rxkotlin.SubscribersKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 B2\u00020\u0001:\u0001BB3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0010J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J;\u0010\u0017\u001a\u00020\u000e2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0005\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001d\u0010\u0010R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0014\u0010!\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010%\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R!\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001b0)8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R#\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160)8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b(\u0010+\u001a\u0004\b/\u0010-R#\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010)8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b%\u0010+\u001a\u0004\b2\u0010-R$\u0010*\u001a\f\u0012\b\u0012\u0006*\u00020\n0\n048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R$\u00102\u001a\f\u0012\b\u0012\u0006*\u00020\n0\n048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b7\u00106\u001a\u0004\b&\u00108R$\u00109\u001a\f\u0012\b\u0012\u0006*\u00020\n0\n048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b2\u00106\u001a\u0004\b*\u00108R$\u0010&\u001a\f\u0012\b\u0012\u0006*\u00020\n0\n048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b0\u00106\u001a\u0004\b3\u00108R$\u00105\u001a\f\u0012\b\u0012\u0006*\u00020\n0\n048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00106\u001a\u0004\b(\u00108R$\u0010\u0015\u001a\f\u0012\b\u0012\u0006*\u00020\n0\n048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b3\u00106\u001a\u0004\b.\u00108R-\u00107\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\n0\u00190)8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b:\u0010+\u001a\u0004\b9\u0010-R \u0010#\u001a\b\u0012\u0004\u0012\u00020<0;8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010=\u001a\u0004\b0\u0010>R \u0010:\u001a\b\u0012\u0004\u0012\u00020<0;8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010=\u001a\u0004\b5\u0010>R\u0016\u0010\u001f\u001a\u00020\u001a8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b9\u0010?R\u0014\u0010\u000f\u001a\u00020@8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010A"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/core/presentation/FacialBiometricsViewModel;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/BaseViewModel;", "Lbr/com/xpinc/mobile/facialbiometrics/core/domain/FacialBiometricsLegacyInteractor;", "p0", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;", "p1", "Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;", "p2", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/OtpTokenProvider;", "p3", "", "p4", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/core/domain/FacialBiometricsLegacyInteractor;Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;Lbr/com/xpinc/mobile/facialbiometrics/configuration/OtpTokenProvider;Z)V", "", "_CREATION", "()V", "", "Lbr/com/xpinc/mobile/facialbiometrics/core/domain/models/CaptchaPattern;", "ColorUtils", "(Ljava/util/List;)V", "ArtificialStackFrames", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/ChallengeDataResponse;", "FlutterError", "(Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/ChallengeDataResponse;)V", "Lkotlin/Pair;", "", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/ChallengeResponse;", "(Lkotlin/Pair;Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/ChallengeDataResponse;Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/ChallengeResponse;Z)V", "onCleared", "Lbr/com/xpinc/mobile/facialbiometrics/core/domain/FacialBiometricsLegacyInteractor;", "ICustomTabsCallbackDefault", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/UserFlow;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/facialbiometrics/shared/rx/AppSchedulers;", "_BOUNDARY", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/OtpTokenProvider;", "IsEnabledMessage", "WakelockPlusApiCodec", "Z", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "WakelockPlusApiCompanion", "Lkotlin/Lazy;", "ICustomTabsCallbackStubProxy", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "WakelockPlusApi", "ICustomTabsService", "Messages_gKt", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "ToggleMessage", "ToggleMessageCompanion", "Landroidx/lifecycle/MutableLiveData;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/lifecycle/MutableLiveData;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()Landroidx/lifecycle/MutableLiveData;", "WakelockPlusApiCompanioncodec2", "ICustomTabsCallback", "Landroidx/lifecycle/LiveData;", "Landroid/graphics/Bitmap;", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "I", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialBiometricsViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int CoroutineDebuggingKt = 0;
    private static int ICustomTabsCallbackStub = 0;
    private static int ICustomTabsCallback_Parcel = 1;
    private static int ICustomTabsServiceDefault = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final FacialBiometricsLegacyInteractor FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CompositeDisposable _CREATION;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final UserFlow IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AppSchedulers ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final LiveData<Bitmap> _BOUNDARY;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Lazy WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final MutableLiveData<Boolean> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private int ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final OtpTokenProvider IsEnabledMessage;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final LiveData<Bitmap> ICustomTabsCallback;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~(i7 | i2);
        int i9 = ~i2;
        int i10 = ~(i9 | i3);
        int i11 = ~((~i6) | i2);
        int i12 = i10 | i11;
        int i13 = i11 | (~(i7 | i9));
        int i14 = i2 + i3 + i5 + ((-1232316077) * i) + ((-263306238) * i4);
        int i15 = i14 * i14;
        int i16 = (((-69115011) * i2) - 1785593856) + (933837065 * i3) + (763021048 * i8) + (1765973124 * i12) + ((-1765973124) * i13) + (1696858112 * i5) + (1319895040 * i) + (1514668032 * i4) + (1334968320 * i15);
        int i17 = ((i2 * (-2046307327)) - 1888090795) + (i3 * (-2046308995)) + (i8 * 1112) + (i12 * (-556)) + (i13 * 556) + (i5 * (-2046307883)) + (i * 1526207759) + (i4 * (-1095616598)) + (i15 * 1719271424);
        switch (i16 + (i17 * i17 * 2111700992)) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return FlutterError(objArr);
            case 5:
                return Messages_gKt(objArr);
            case 6:
                return ToggleMessageCompanion(objArr);
            case 7:
                return WakelockPlusApi(objArr);
            case 8:
                return ToggleMessage(objArr);
            case 9:
                return WakelockPlusApiCompanion(objArr);
            case 10:
                return WakelockPlusApiCodec(objArr);
            case 11:
                return WakelockPlusApiCompanioncodec2(objArr);
            case 12:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 13:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            case 14:
                int i18 = 2 % 2;
                int i19 = ICustomTabsCallback_Parcel + 5;
                CoroutineDebuggingKt = i19 % 128;
                int i20 = i19 % 2;
                SingleLiveEvent singleLiveEventICustomTabsCallbackDefault = ICustomTabsCallbackDefault();
                int i21 = ICustomTabsCallback_Parcel + 3;
                CoroutineDebuggingKt = i21 % 128;
                int i22 = i21 % 2;
                return singleLiveEventICustomTabsCallbackDefault;
            default:
                return ColorUtils(objArr);
        }
    }

    public FacialBiometricsViewModel(FacialBiometricsLegacyInteractor facialBiometricsLegacyInteractor, UserFlow userFlow, AppSchedulers appSchedulers, OtpTokenProvider otpTokenProvider, boolean z) {
        Intrinsics.checkNotNullParameter(userFlow, "");
        Intrinsics.checkNotNullParameter(appSchedulers, "");
        this.FlutterError = facialBiometricsLegacyInteractor;
        this.IsEnabledMessageCompanion = userFlow;
        this.ColorUtils = appSchedulers;
        this.IsEnabledMessage = otpTokenProvider;
        this.ColorUtilsCompanion = z;
        this.WakelockPlusApi = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda16
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 93;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventIsEnabledMessageCompanion = FacialBiometricsViewModel.IsEnabledMessageCompanion();
                int i4 = ColorUtilsCompanion + 67;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 71 / 0;
                }
                return singleLiveEventIsEnabledMessageCompanion;
            }
        });
        this.Messages_gKt = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda17
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 113;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    int iColorUtils = ErrorTypeConstructor.ColorUtils();
                    int iColorUtils2 = ErrorTypeConstructor.ColorUtils();
                    throw null;
                }
                int iColorUtils3 = ErrorTypeConstructor.ColorUtils();
                int iColorUtils4 = ErrorTypeConstructor.ColorUtils();
                SingleLiveEvent singleLiveEvent = (SingleLiveEvent) FacialBiometricsViewModel.FlutterError(ErrorTypeConstructor.ColorUtils(), -1277716919, 1277716933, ErrorTypeConstructor.ColorUtils(), new Object[0], iColorUtils4, iColorUtils3);
                int i3 = ColorUtils + 115;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 35 / 0;
                }
                return singleLiveEvent;
            }
        });
        this.ToggleMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda18
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 27;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                SingleLiveEvent singleLiveEventIsEnabledMessage = FacialBiometricsViewModel.IsEnabledMessage();
                int i4 = ColorUtilsCompanion + 69;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return singleLiveEventIsEnabledMessage;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        Boolean bool = Boolean.FALSE;
        this.WakelockPlusApiCompanion = new MutableLiveData<>(bool);
        this.ToggleMessage = new MutableLiveData<>(bool);
        this.WakelockPlusApiCompanioncodec2 = new MutableLiveData<>(bool);
        this.WakelockPlusApiCodec = new MutableLiveData<>(bool);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new MutableLiveData<>(bool);
        this.ArtificialStackFrames = new MutableLiveData<>(bool);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda19
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 67;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                int iColorUtils = ErrorTypeConstructor.ColorUtils();
                int iColorUtils2 = ErrorTypeConstructor.ColorUtils();
                SingleLiveEvent singleLiveEvent = (SingleLiveEvent) FacialBiometricsViewModel.FlutterError(ErrorTypeConstructor.ColorUtils(), -1589334722, 1589334729, ErrorTypeConstructor.ColorUtils(), new Object[0], iColorUtils2, iColorUtils);
                int i4 = IsEnabledMessageCompanion + 57;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return singleLiveEvent;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this._BOUNDARY = Transformations.map((SingleLiveEvent) FlutterError(ErrorTypeConstructor.ColorUtils(), -1481168099, 1481168104, ErrorTypeConstructor.ColorUtils(), new Object[]{this}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils()), new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda20
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = FlutterError + 29;
                ColorUtils = i2 % 128;
                ChallengeResponse challengeResponse = (ChallengeResponse) obj;
                if (i2 % 2 == 0) {
                    return FacialBiometricsViewModel.FlutterError(challengeResponse);
                }
                FacialBiometricsViewModel.FlutterError(challengeResponse);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        this.ICustomTabsCallback = Transformations.map((SingleLiveEvent) FlutterError(ErrorTypeConstructor.ColorUtils(), -1481168099, 1481168104, ErrorTypeConstructor.ColorUtils(), new Object[]{this}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils()), new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda21
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 35;
                ColorUtilsCompanion = i2 % 128;
                ChallengeResponse challengeResponse = (ChallengeResponse) obj;
                Object[] objArr = new Object[1];
                if (i2 % 2 == 0) {
                    objArr[0] = challengeResponse;
                    int iColorUtils = ErrorTypeConstructor.ColorUtils();
                    return (Bitmap) FacialBiometricsViewModel.FlutterError(ErrorTypeConstructor.ColorUtils(), 445845271, -445845269, ErrorTypeConstructor.ColorUtils(), objArr, ErrorTypeConstructor.ColorUtils(), iColorUtils);
                }
                objArr[0] = challengeResponse;
                int iColorUtils2 = ErrorTypeConstructor.ColorUtils();
                throw null;
            }
        });
        this._CREATION = new CompositeDisposable();
    }

    private static final SingleLiveEvent ICustomTabsCallback() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = CoroutineDebuggingKt + 91;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        FacialBiometricsViewModel facialBiometricsViewModel = (FacialBiometricsViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 121;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return (SingleLiveEvent) facialBiometricsViewModel.WakelockPlusApi.getValue();
        }
        throw null;
    }

    private static final SingleLiveEvent ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = ICustomTabsCallback_Parcel + 113;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    private SingleLiveEvent<ChallengeDataResponse> ICustomTabsService() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 45;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<ChallengeDataResponse> singleLiveEvent = (SingleLiveEvent) this.Messages_gKt.getValue();
        int i4 = ICustomTabsCallback_Parcel + 41;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static final SingleLiveEvent CoroutineDebuggingKt() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = CoroutineDebuggingKt + 111;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        return singleLiveEvent;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        FacialBiometricsViewModel facialBiometricsViewModel = (FacialBiometricsViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 91;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) facialBiometricsViewModel.ToggleMessageCompanion.getValue();
        int i4 = CoroutineDebuggingKt + 55;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEvent;
        }
        throw null;
    }

    private static final SingleLiveEvent ICustomTabsServiceDefault() {
        int i = 2 % 2;
        SingleLiveEvent singleLiveEvent = new SingleLiveEvent();
        int i2 = CoroutineDebuggingKt + 13;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 8 / 0;
        }
        return singleLiveEvent;
    }

    public final SingleLiveEvent<Pair<ChallengeResponse, Boolean>> WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 83;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<Pair<ChallengeResponse, Boolean>> singleLiveEvent = (SingleLiveEvent) this.WakelockPlusApiCompanionExternalSyntheticLambda0.getValue();
        int i4 = CoroutineDebuggingKt + 79;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return singleLiveEvent;
    }

    private static final Bitmap ColorUtilsCompanion(ChallengeResponse challengeResponse) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 125;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Bitmap bitmapIsEnabledMessage = StringExtensionsKt.IsEnabledMessage(challengeResponse.getFaceType().getImage());
        int i4 = ICustomTabsCallback_Parcel + 1;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return bitmapIsEnabledMessage;
    }

    private static final Bitmap ColorUtils(ChallengeResponse challengeResponse) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 19;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        String message = challengeResponse.getMessage();
        if (i3 == 0) {
            StringExtensionsKt.IsEnabledMessage(message);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Bitmap bitmapIsEnabledMessage = StringExtensionsKt.IsEnabledMessage(message);
        int i4 = ICustomTabsCallback_Parcel + 13;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return bitmapIsEnabledMessage;
    }

    private static final OtpTokenProvider WakelockPlusApiCompanionExternalSyntheticLambda0(FacialBiometricsViewModel facialBiometricsViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 111;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(facialBiometricsViewModel, "");
            OtpTokenProvider otpTokenProvider = facialBiometricsViewModel.IsEnabledMessage;
            Intrinsics.checkNotNull(otpTokenProvider);
            return otpTokenProvider;
        }
        Intrinsics.checkNotNullParameter(facialBiometricsViewModel, "");
        Intrinsics.checkNotNull(facialBiometricsViewModel.IsEnabledMessage);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void _CREATION() {
        int i = 2 % 2;
        FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsViewModel][onClickStartingChallenge]");
        CompositeDisposable compositeDisposable_BOUNDARY = _BOUNDARY();
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 101;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                FacialBiometricsViewModel facialBiometricsViewModel = this.IsEnabledMessageCompanion;
                if (i4 == 0) {
                    return FacialBiometricsViewModel.FlutterError(facialBiometricsViewModel);
                }
                FacialBiometricsViewModel.FlutterError(facialBiometricsViewModel);
                throw null;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                SingleSource singleSourceColorUtils;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 101;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    singleSourceColorUtils = FacialBiometricsViewModel.ColorUtils(this.IsEnabledMessage, (OtpTokenProvider) obj);
                    int i4 = 15 / 0;
                } else {
                    singleSourceColorUtils = FacialBiometricsViewModel.ColorUtils(this.IsEnabledMessage, (OtpTokenProvider) obj);
                }
                int i5 = IsEnabledMessageCompanion + 23;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 36 / 0;
                }
                return singleSourceColorUtils;
            }
        };
        Single singleFlatMap = singleFromCallable.flatMap(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 63;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return (SingleSource) FacialBiometricsViewModel.FlutterError(ErrorTypeConstructor.ColorUtils(), 713989900, -713989894, ErrorTypeConstructor.ColorUtils(), new Object[]{function1, obj}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
                }
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda8
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 47;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    FacialBiometricsViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (OtpToken) obj);
                    throw null;
                }
                SingleSource singleSourceIsEnabledMessageCompanion = FacialBiometricsViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (OtpToken) obj);
                int i4 = IsEnabledMessage + 15;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return singleSourceIsEnabledMessageCompanion;
            }
        };
        Single singleObserveOn = singleFlatMap.flatMap(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 19;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function13 = function12;
                if (i4 == 0) {
                    return FacialBiometricsViewModel.ColorUtilsCompanion(function13, obj);
                }
                FacialBiometricsViewModel.ColorUtilsCompanion(function13, obj);
                throw null;
            }
        }).subscribeOn(this.ColorUtils.ColorUtilsCompanion()).observeOn(this.ColorUtils.IsEnabledMessageCompanion());
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 107;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = FacialBiometricsViewModel.IsEnabledMessage(this.FlutterError);
                int i5 = ColorUtilsCompanion + 23;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        };
        Single singleDoAfterTerminate = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda12
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 99;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                FacialBiometricsViewModel.FlutterError(function13, obj);
                int i5 = ColorUtilsCompanion + 115;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        }).doAfterTerminate(new Action() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda13
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 71;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FacialBiometricsViewModel.ColorUtils(this.FlutterError);
                int i5 = ColorUtils + 71;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        final Function1 function14 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda14
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 13;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    FacialBiometricsViewModel.FlutterError(this.ColorUtilsCompanion, (RequestResult) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitFlutterError = FacialBiometricsViewModel.FlutterError(this.ColorUtilsCompanion, (RequestResult) obj);
                int i4 = IsEnabledMessageCompanion + 95;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitFlutterError;
            }
        };
        Consumer consumer = new Consumer() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda15
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 115;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FacialBiometricsViewModel.IsEnabledMessageCompanion(function14, obj);
                int i5 = IsEnabledMessage + 83;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        final Function1 function15 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda4
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 111;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = FacialBiometricsViewModel.ColorUtilsCompanion(this.IsEnabledMessage, (Throwable) obj);
                int i5 = FlutterError + 95;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        };
        Disposable disposableSubscribe = singleDoAfterTerminate.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 75;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                FacialBiometricsViewModel.IsEnabledMessage(function15, obj);
                int i5 = IsEnabledMessageCompanion + 63;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "");
        ColorUtilsCompanion(compositeDisposable_BOUNDARY, disposableSubscribe);
        int i2 = ICustomTabsCallback_Parcel + 11;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final SingleSource IsEnabledMessage(FacialBiometricsViewModel facialBiometricsViewModel, OtpTokenProvider otpTokenProvider) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 81;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsViewModel, "");
        Intrinsics.checkNotNullParameter(otpTokenProvider, "");
        Single<OtpToken> singleFlutterError = SingleExtensionsKt.FlutterError(otpTokenProvider, facialBiometricsViewModel.ColorUtils.ColorUtils());
        int i4 = CoroutineDebuggingKt + 47;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return singleFlutterError;
    }

    private static final SingleSource WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 111;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = 74 / 0;
        return singleSource;
    }

    private static final SingleSource Messages_gKt(Function1 function1, Object obj) {
        SingleSource singleSource;
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 17;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            singleSource = (SingleSource) function1.invoke(obj);
            int i3 = 44 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            singleSource = (SingleSource) function1.invoke(obj);
        }
        int i4 = CoroutineDebuggingKt + 71;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029 A[PHI: r1
      0x0029: PHI (r1v5 br.com.xpinc.mobile.facialbiometrics.core.domain.FacialBiometricsLegacyInteractor) = 
      (r1v4 br.com.xpinc.mobile.facialbiometrics.core.domain.FacialBiometricsLegacyInteractor)
      (r1v7 br.com.xpinc.mobile.facialbiometrics.core.domain.FacialBiometricsLegacyInteractor)
     binds: [B:8:0x0027, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final io.reactivex.SingleSource IsEnabledMessage(br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel r3, br.com.xpinc.mobile.facialbiometrics.configuration.models.OtpToken r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel.ICustomTabsCallback_Parcel
            int r1 = r1 + 1
            int r2 = r1 % 128
            br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel.CoroutineDebuggingKt = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            br.com.xpinc.mobile.facialbiometrics.core.domain.FacialBiometricsLegacyInteractor r1 = r3.FlutterError
            r2 = 71
            int r2 = r2 / 0
            if (r1 == 0) goto L34
            goto L29
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            br.com.xpinc.mobile.facialbiometrics.core.domain.FacialBiometricsLegacyInteractor r1 = r3.FlutterError
            if (r1 == 0) goto L34
        L29:
            br.com.xpinc.mobile.facialbiometrics.core.data.models.UserFlow r3 = r3.IsEnabledMessageCompanion
            java.lang.String r3 = r3.getSource()
            io.reactivex.Single r3 = r1.FlutterError(r3, r4)
            goto L35
        L34:
            r3 = 0
        L35:
            io.reactivex.SingleSource r3 = (io.reactivex.SingleSource) r3
            int r4 = br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel.ICustomTabsCallback_Parcel
            int r4 = r4 + 1
            int r1 = r4 % 128
            br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel.CoroutineDebuggingKt = r1
            int r4 = r4 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel.IsEnabledMessage(br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel, br.com.xpinc.mobile.facialbiometrics.configuration.models.OtpToken):io.reactivex.SingleSource");
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 15;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 55 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ICustomTabsCallback_Parcel + 63;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final Unit WakelockPlusApiCompanioncodec2(FacialBiometricsViewModel facialBiometricsViewModel) {
        Unit unit;
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 53;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(facialBiometricsViewModel, "");
            MutableLiveData<Boolean> mutableLiveData = facialBiometricsViewModel.WakelockPlusApiCodec;
            Boolean bool = Boolean.TRUE;
            mutableLiveData.setValue(bool);
            facialBiometricsViewModel.WakelockPlusApiCompanion.setValue(bool);
            FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsViewModel][onClickStartingChallenge] Buscando desafios");
            unit = Unit.INSTANCE;
            int i3 = 59 / 0;
        } else {
            Intrinsics.checkNotNullParameter(facialBiometricsViewModel, "");
            MutableLiveData<Boolean> mutableLiveData2 = facialBiometricsViewModel.WakelockPlusApiCodec;
            Boolean bool2 = Boolean.TRUE;
            mutableLiveData2.setValue(bool2);
            facialBiometricsViewModel.WakelockPlusApiCompanion.setValue(bool2);
            FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsViewModel][onClickStartingChallenge] Buscando desafios");
            unit = Unit.INSTANCE;
        }
        int i4 = ICustomTabsCallback_Parcel + 57;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void WakelockPlusApiCodec(FacialBiometricsViewModel facialBiometricsViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 101;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsViewModel, "");
        facialBiometricsViewModel.WakelockPlusApiCompanion.setValue(Boolean.FALSE);
        int i4 = CoroutineDebuggingKt + 13;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 123;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallback_Parcel + 125;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(FacialBiometricsViewModel facialBiometricsViewModel, RequestResult requestResult) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsViewModel, "");
        if (requestResult instanceof RequestResult.Success) {
            RequestResult.Success success = (RequestResult.Success) requestResult;
            int size = ((ChallengeDataResponse) success.ColorUtils()).getChallenges().size();
            long jIsEnabledMessageCompanion = LongExtentionsKt.IsEnabledMessageCompanion(((ChallengeDataResponse) success.ColorUtils()).getDuration());
            StringBuilder sb = new StringBuilder("[FacialBiometricsViewModel][onClickStartingChallenge] Encontrado ");
            sb.append(size);
            sb.append(" desafios em um total de ");
            sb.append(jIsEnabledMessageCompanion);
            sb.append(" seg");
            FacialBiometricLogKt.ColorUtilsCompanion(sb.toString());
            facialBiometricsViewModel.ICustomTabsService().setValue(success.ColorUtils());
            facialBiometricsViewModel.FlutterError((ChallengeDataResponse) success.ColorUtils());
            int i2 = CoroutineDebuggingKt + 81;
            ICustomTabsCallback_Parcel = i2 % 128;
            int i3 = i2 % 2;
        } else if (requestResult instanceof RequestResult.Error) {
            int i4 = CoroutineDebuggingKt + 31;
            ICustomTabsCallback_Parcel = i4 % 128;
            int i5 = i4 % 2;
            FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsViewModel][onClickStartingChallenge] Error");
            ((SingleLiveEvent) FlutterError(ErrorTypeConstructor.ColorUtils(), -1050762394, 1050762402, ErrorTypeConstructor.ColorUtils(), new Object[]{facialBiometricsViewModel}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils())).setValue(((RequestResult.Error) requestResult).IsEnabledMessageCompanion());
        } else {
            FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsViewModel][onClickStartingChallenge] Else");
            ((SingleLiveEvent) FlutterError(ErrorTypeConstructor.ColorUtils(), -1050762394, 1050762402, ErrorTypeConstructor.ColorUtils(), new Object[]{facialBiometricsViewModel}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils())).setValue(FacialBiometricsResult.BiometryUnknownException.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    private static final void WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 25;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = CoroutineDebuggingKt + 35;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(FacialBiometricsViewModel facialBiometricsViewModel, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsViewModel, "");
        FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsViewModel][onClickStartingChallenge] Erro");
        facialBiometricsViewModel.WakelockPlusApiCodec.setValue(Boolean.FALSE);
        ((SingleLiveEvent) FlutterError(ErrorTypeConstructor.ColorUtils(), -1050762394, 1050762402, ErrorTypeConstructor.ColorUtils(), new Object[]{facialBiometricsViewModel}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils())).setValue(new FacialBiometricsResult.BiometryException(null, th.getMessage(), 1, null));
        Unit unit = Unit.INSTANCE;
        int i2 = CoroutineDebuggingKt + 77;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        CaptchaPattern captchaPattern = (CaptchaPattern) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 119;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(captchaPattern, "");
        String str = String.format("data:image/jpeg;base64,type:%s,%s", Arrays.copyOf(new Object[]{captchaPattern.getFaceTypeCode(), captchaPattern.getBase64Image()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "");
        String str2 = str;
        int i4 = CoroutineDebuggingKt + 37;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return str2;
        }
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanioncodec2(Object[] objArr) {
        FacialBiometricsViewModel facialBiometricsViewModel = (FacialBiometricsViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 9;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(facialBiometricsViewModel, "");
            Intrinsics.checkNotNull(facialBiometricsViewModel.FlutterError);
            throw null;
        }
        Intrinsics.checkNotNullParameter(facialBiometricsViewModel, "");
        FacialBiometricsLegacyInteractor facialBiometricsLegacyInteractor = facialBiometricsViewModel.FlutterError;
        Intrinsics.checkNotNull(facialBiometricsLegacyInteractor);
        int i3 = CoroutineDebuggingKt + 49;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        return facialBiometricsLegacyInteractor;
    }

    public final void ColorUtils(List<CaptchaPattern> p0) {
        int iIntValue;
        String transactionId;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int size = p0.size();
        StringBuilder sb = new StringBuilder("[FacialBiometricsViewModel][onChallengesCompleted] captchaPatterns size: ");
        sb.append(size);
        FacialBiometricLogKt.ColorUtilsCompanion(sb.toString());
        ChallengeDataResponse value = ICustomTabsService().getValue();
        if (value != null) {
            List<ChallengeResponse> challenges = value.getChallenges();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(challenges, 10));
            Iterator<T> it = challenges.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf((int) (((ChallengeResponse) it.next()).getDuration() / value.getFrequency())));
                int i2 = CoroutineDebuggingKt + 13;
                ICustomTabsCallback_Parcel = i2 % 128;
                int i3 = i2 % 2;
            }
            Iterator it2 = arrayList.iterator();
            iIntValue = 0;
            while (it2.hasNext()) {
                iIntValue += ((Number) it2.next()).intValue();
            }
        } else {
            iIntValue = 0;
        }
        if (p0.size() < iIntValue) {
            FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsViewModel][onChallengesCompleted] captchaPatterns.size < numberOfPictures");
            ((SingleLiveEvent) FlutterError(ErrorTypeConstructor.ColorUtils(), -1050762394, 1050762402, ErrorTypeConstructor.ColorUtils(), new Object[]{this}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils())).setValue(FacialBiometricsResult.Camera.SkippedPictureError.INSTANCE);
            return;
        }
        FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsViewModel][onChallengesCompleted] captchaPatterns.size >= numberOfPictures");
        this._CREATION.ColorUtilsCompanion();
        String strJoinToString$default = CollectionsKt.joinToString$default(p0, "", null, null, 0, null, new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda22
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessageCompanion + 85;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                CharSequence charSequenceIsEnabledMessageCompanion = FacialBiometricsViewModel.IsEnabledMessageCompanion((CaptchaPattern) obj);
                int i7 = ColorUtilsCompanion + 61;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 34 / 0;
                }
                return charSequenceIsEnabledMessageCompanion;
            }
        }, 30, null);
        ChallengeDataResponse value2 = ICustomTabsService().getValue();
        if (value2 != null) {
            int i4 = ICustomTabsCallback_Parcel + 111;
            CoroutineDebuggingKt = i4 % 128;
            int i5 = i4 % 2;
            transactionId = value2.getTransactionId();
            if (transactionId == null) {
                int i6 = CoroutineDebuggingKt + 17;
                ICustomTabsCallback_Parcel = i6 % 128;
                int i7 = i6 % 2;
                transactionId = "";
            }
        } else {
            transactionId = "";
        }
        final SendChallengeRequest sendChallengeRequest = new SendChallengeRequest(transactionId, strJoinToString$default);
        CompositeDisposable compositeDisposable_BOUNDARY = _BOUNDARY();
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda23
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i8 = 2 % 2;
                int i9 = ColorUtilsCompanion + 65;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                FacialBiometricsViewModel facialBiometricsViewModel = this.ColorUtils;
                if (i10 == 0) {
                    return FacialBiometricsViewModel.ColorUtilsCompanion(facialBiometricsViewModel);
                }
                FacialBiometricsViewModel.ColorUtilsCompanion(facialBiometricsViewModel);
                throw null;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda24
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8 = 2 % 2;
                int i9 = FlutterError + 77;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                SingleSource singleSourceFlutterError = FacialBiometricsViewModel.FlutterError(this.ColorUtilsCompanion, sendChallengeRequest, (FacialBiometricsLegacyInteractor) obj);
                int i11 = ColorUtils + 67;
                FlutterError = i11 % 128;
                int i12 = i11 % 2;
                return singleSourceFlutterError;
            }
        };
        Single singleObserveOn = singleFromCallable.flatMap(new Function() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda25
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessage + 113;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                SingleSource singleSourceToggleMessageCompanion = FacialBiometricsViewModel.ToggleMessageCompanion(function1, obj);
                int i11 = IsEnabledMessageCompanion + 91;
                IsEnabledMessage = i11 % 128;
                int i12 = i11 % 2;
                return singleSourceToggleMessageCompanion;
            }
        }).subscribeOn(this.ColorUtils.ColorUtilsCompanion()).observeOn(this.ColorUtils.IsEnabledMessageCompanion());
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda26
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessage + 99;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                Unit unitMessages_gKt = FacialBiometricsViewModel.Messages_gKt(this.FlutterError);
                int i11 = IsEnabledMessage + 85;
                IsEnabledMessageCompanion = i11 % 128;
                int i12 = i11 % 2;
                return unitMessages_gKt;
            }
        };
        Single singleDoAfterTerminate = singleObserveOn.doOnSubscribe(new Consumer() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda27
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessageCompanion + 119;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
                FacialBiometricsViewModel.WakelockPlusApiCompanion(function12, obj);
                if (i10 != 0) {
                    throw null;
                }
            }
        }).doAfterTerminate(new Action() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda28
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessage + 41;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
                FacialBiometricsViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                if (i10 != 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoAfterTerminate, "");
        ColorUtilsCompanion(compositeDisposable_BOUNDARY, SubscribersKt.subscribeBy(singleDoAfterTerminate, (Function1<? super Throwable, Unit>) new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda29
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessageCompanion + 43;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
                FacialBiometricsViewModel facialBiometricsViewModel = this.ColorUtilsCompanion;
                Throwable th = (Throwable) obj;
                if (i10 != 0) {
                    return FacialBiometricsViewModel.ColorUtils(facialBiometricsViewModel, th);
                }
                Unit unitColorUtils = FacialBiometricsViewModel.ColorUtils(facialBiometricsViewModel, th);
                int i11 = 14 / 0;
                return unitColorUtils;
            }
        }, new Function1() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8 = 2 % 2;
                int i9 = ColorUtils + 81;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                Unit unitIsEnabledMessageCompanion = FacialBiometricsViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (RequestResult) obj);
                int i11 = ColorUtils + 57;
                ColorUtilsCompanion = i11 % 128;
                if (i11 % 2 != 0) {
                    int i12 = 82 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        }));
    }

    private static final SingleSource IsEnabledMessage(FacialBiometricsViewModel facialBiometricsViewModel, SendChallengeRequest sendChallengeRequest, FacialBiometricsLegacyInteractor facialBiometricsLegacyInteractor) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 57;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(facialBiometricsViewModel, "");
            Intrinsics.checkNotNullParameter(sendChallengeRequest, "");
            Intrinsics.checkNotNullParameter(facialBiometricsLegacyInteractor, "");
            return facialBiometricsLegacyInteractor.ColorUtils(facialBiometricsViewModel.IsEnabledMessageCompanion.getSource(), sendChallengeRequest);
        }
        Intrinsics.checkNotNullParameter(facialBiometricsViewModel, "");
        Intrinsics.checkNotNullParameter(sendChallengeRequest, "");
        Intrinsics.checkNotNullParameter(facialBiometricsLegacyInteractor, "");
        facialBiometricsLegacyInteractor.ColorUtils(facialBiometricsViewModel.IsEnabledMessageCompanion.getSource(), sendChallengeRequest);
        throw null;
    }

    private static final SingleSource WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 45;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = CoroutineDebuggingKt + 61;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final void ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 111;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ICustomTabsCallback_Parcel + 51;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FacialBiometricsViewModel facialBiometricsViewModel = (FacialBiometricsViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 59;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsViewModel, "");
        FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsViewModel][onChallengesCompleted] doOnSubscribe");
        MutableLiveData<Boolean> mutableLiveData = facialBiometricsViewModel.WakelockPlusApiCompanioncodec2;
        Boolean bool = Boolean.TRUE;
        mutableLiveData.setValue(bool);
        facialBiometricsViewModel.WakelockPlusApiCompanion.setValue(bool);
        Unit unit = Unit.INSTANCE;
        int i4 = CoroutineDebuggingKt + 55;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final void WakelockPlusApi(FacialBiometricsViewModel facialBiometricsViewModel) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 73;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(facialBiometricsViewModel, "");
            FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsViewModel][onChallengesCompleted] doAfterTerminate");
            facialBiometricsViewModel.WakelockPlusApiCompanion.setValue(Boolean.FALSE);
        } else {
            Intrinsics.checkNotNullParameter(facialBiometricsViewModel, "");
            FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsViewModel][onChallengesCompleted] doAfterTerminate");
            facialBiometricsViewModel.WakelockPlusApiCompanion.setValue(Boolean.FALSE);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        FacialBiometricsViewModel facialBiometricsViewModel = (FacialBiometricsViewModel) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsViewModel, "");
        Intrinsics.checkNotNullParameter(th, "");
        StringBuilder sb = new StringBuilder("[FacialBiometricsViewModel][onChallengesCompleted] onError: ");
        sb.append(th);
        FacialBiometricLogKt.ColorUtilsCompanion(sb.toString());
        Object obj = null;
        ((SingleLiveEvent) FlutterError(ErrorTypeConstructor.ColorUtils(), -1050762394, 1050762402, ErrorTypeConstructor.ColorUtils(), new Object[]{facialBiometricsViewModel}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils())).setValue(new FacialBiometricsResult.BiometryException(null, th.getMessage(), 1, null));
        Unit unit = Unit.INSTANCE;
        int i2 = ICustomTabsCallback_Parcel + 41;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(FacialBiometricsViewModel facialBiometricsViewModel, RequestResult requestResult) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsViewModel, "");
        StringBuilder sb = new StringBuilder("[FacialBiometricsViewModel][onChallengesCompleted] onSuccess: ");
        sb.append(requestResult);
        FacialBiometricLogKt.ColorUtilsCompanion(sb.toString());
        if (requestResult instanceof RequestResult.Success) {
            int i2 = ICustomTabsCallback_Parcel + 35;
            CoroutineDebuggingKt = i2 % 128;
            if (i2 % 2 != 0) {
                ((SingleLiveEvent) FlutterError(ErrorTypeConstructor.ColorUtils(), -1050762394, 1050762402, ErrorTypeConstructor.ColorUtils(), new Object[]{facialBiometricsViewModel}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils())).setValue(((RequestResult.Success) requestResult).ColorUtils());
                int i3 = 27 / 0;
            } else {
                ((SingleLiveEvent) FlutterError(ErrorTypeConstructor.ColorUtils(), -1050762394, 1050762402, ErrorTypeConstructor.ColorUtils(), new Object[]{facialBiometricsViewModel}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils())).setValue(((RequestResult.Success) requestResult).ColorUtils());
            }
        } else if (!(requestResult instanceof RequestResult.Error)) {
            ((SingleLiveEvent) FlutterError(ErrorTypeConstructor.ColorUtils(), -1050762394, 1050762402, ErrorTypeConstructor.ColorUtils(), new Object[]{facialBiometricsViewModel}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils())).setValue(FacialBiometricsResult.BiometryUnknownException.INSTANCE);
            int i4 = ICustomTabsCallback_Parcel + 83;
            CoroutineDebuggingKt = i4 % 128;
            int i5 = i4 % 2;
        } else {
            ((SingleLiveEvent) FlutterError(ErrorTypeConstructor.ColorUtils(), -1050762394, 1050762402, ErrorTypeConstructor.ColorUtils(), new Object[]{facialBiometricsViewModel}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils())).setValue(((RequestResult.Error) requestResult).IsEnabledMessageCompanion());
        }
        return Unit.INSTANCE;
    }

    public final void ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 79;
        CoroutineDebuggingKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsViewModel][onClickAtClose]");
            this.ArtificialStackFrames.setValue(Boolean.TRUE);
            int i3 = CoroutineDebuggingKt + 13;
            ICustomTabsCallback_Parcel = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            return;
        }
        FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsViewModel][onClickAtClose]");
        this.ArtificialStackFrames.setValue(Boolean.TRUE);
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(ChallengeDataResponse challengeDataResponse, FacialBiometricsViewModel facialBiometricsViewModel, int i, int i2) {
        boolean z;
        int i3 = 2 % 2;
        Intrinsics.checkNotNullParameter(challengeDataResponse, "");
        Intrinsics.checkNotNullParameter(facialBiometricsViewModel, "");
        ChallengeResponse challengeResponse = challengeDataResponse.getChallenges().get(facialBiometricsViewModel.ICustomTabsCallbackDefault);
        Pair<Integer, Integer> pair = new Pair<>(Integer.valueOf(i + 1), Integer.valueOf(i2));
        if (facialBiometricsViewModel.ICustomTabsCallbackDefault == challengeDataResponse.getChallenges().size() - 1) {
            int i4 = CoroutineDebuggingKt + 47;
            ICustomTabsCallback_Parcel = i4 % 128;
            int i5 = i4 % 2;
            z = true;
        } else {
            int i6 = CoroutineDebuggingKt + 83;
            ICustomTabsCallback_Parcel = i6 % 128;
            int i7 = i6 % 2;
            z = false;
        }
        facialBiometricsViewModel.FlutterError(pair, challengeDataResponse, challengeResponse, z);
        ((SingleLiveEvent) FlutterError(ErrorTypeConstructor.ColorUtils(), -1481168099, 1481168104, ErrorTypeConstructor.ColorUtils(), new Object[]{facialBiometricsViewModel}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils())).setValue(challengeResponse);
        facialBiometricsViewModel.ICustomTabsCallbackDefault++;
        return Unit.INSTANCE;
    }

    private final void FlutterError(final ChallengeDataResponse p0) {
        Object obj;
        Object next;
        int i = 2 % 2;
        StringBuilder sb = new StringBuilder("[FacialBiometricsViewModel][provideChallengeFlow] response: ");
        sb.append(p0);
        FacialBiometricLogKt.ColorUtilsCompanion(sb.toString());
        final int size = p0.getChallenges().size();
        Iterator<T> it = p0.getChallenges().iterator();
        long duration = 0;
        final int i2 = 0;
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            int i3 = ICustomTabsCallback_Parcel + 121;
            CoroutineDebuggingKt = i3 % 128;
            int i4 = i3 % 2;
            Object next2 = it.next();
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            CompositeDisposable compositeDisposable_BOUNDARY = _BOUNDARY();
            Completable completableIgnoreElement = Single.timer(duration, TimeUnit.MILLISECONDS, this.ColorUtils.ColorUtils()).subscribeOn(this.ColorUtils.ColorUtilsCompanion()).observeOn(this.ColorUtils.IsEnabledMessageCompanion()).ignoreElement();
            Intrinsics.checkNotNullExpressionValue(completableIgnoreElement, "");
            ColorUtilsCompanion(compositeDisposable_BOUNDARY, SubscribersKt.subscribeBy$default(completableIgnoreElement, (Function1) null, new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda0
                private static int IsEnabledMessage = 0;
                private static int ToggleMessage = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessage + 29;
                    ToggleMessage = i6 % 128;
                    int i7 = i6 % 2;
                    Unit unit = (Unit) FacialBiometricsViewModel.FlutterError(ErrorTypeConstructor.ColorUtils(), 293633600, -293633590, ErrorTypeConstructor.ColorUtils(), new Object[]{p0, this, Integer.valueOf(i2), Integer.valueOf(size)}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
                    int i8 = ToggleMessage + 87;
                    IsEnabledMessage = i8 % 128;
                    if (i8 % 2 == 0) {
                        return unit;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            }, 1, (Object) null));
            duration += ((ChallengeResponse) next2).getDuration();
            i2++;
        }
        FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsViewModel][provideChallengeFlow] Desafios registrados com sucesso");
        long duration2 = p0.getDuration();
        Iterator<T> it2 = p0.getChallenges().iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                long duration3 = ((ChallengeResponse) next).getDuration();
                do {
                    Object next3 = it2.next();
                    long duration4 = ((ChallengeResponse) next3).getDuration();
                    if (duration3 < duration4) {
                        int i5 = CoroutineDebuggingKt + 9;
                        ICustomTabsCallback_Parcel = i5 % 128;
                        if (i5 % 2 == 0) {
                            obj.hashCode();
                            throw null;
                        }
                        next = next3;
                        duration3 = duration4;
                    }
                } while (it2.hasNext());
            }
        } else {
            next = null;
        }
        ChallengeResponse challengeResponse = (ChallengeResponse) next;
        long duration5 = challengeResponse != null ? challengeResponse.getDuration() : ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
        CompositeDisposable compositeDisposable = this._CREATION;
        Completable completableIgnoreElement2 = Single.timer(duration2 + duration5, TimeUnit.MILLISECONDS, this.ColorUtils.ColorUtils()).subscribeOn(this.ColorUtils.ColorUtilsCompanion()).observeOn(this.ColorUtils.IsEnabledMessageCompanion()).ignoreElement();
        Intrinsics.checkNotNullExpressionValue(completableIgnoreElement2, "");
        ColorUtilsCompanion(compositeDisposable, SubscribersKt.subscribeBy$default(completableIgnoreElement2, (Function1) null, new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 107;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                Unit unitToggleMessageCompanion = FacialBiometricsViewModel.ToggleMessageCompanion(this.IsEnabledMessageCompanion);
                int i9 = ColorUtilsCompanion + 1;
                ColorUtils = i9 % 128;
                if (i9 % 2 != 0) {
                    return unitToggleMessageCompanion;
                }
                throw null;
            }
        }, 1, (Object) null));
        int i6 = ICustomTabsCallback_Parcel + 59;
        CoroutineDebuggingKt = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        FacialBiometricsViewModel facialBiometricsViewModel = (FacialBiometricsViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 25;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(facialBiometricsViewModel, "");
            facialBiometricsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1.setValue(Boolean.TRUE);
            FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsViewModel][provideChallengeFlow] Não conseguimos capturar as fotos");
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(facialBiometricsViewModel, "");
        facialBiometricsViewModel.WakelockPlusApiCompanionExternalSyntheticLambda1.setValue(Boolean.TRUE);
        FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsViewModel][provideChallengeFlow] Não conseguimos capturar as fotos");
        Unit unit2 = Unit.INSTANCE;
        int i3 = ICustomTabsCallback_Parcel + 65;
        CoroutineDebuggingKt = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        throw null;
    }

    private static final Unit IsEnabledMessage(Pair pair, int i, FacialBiometricsViewModel facialBiometricsViewModel, ChallengeResponse challengeResponse, boolean z, Ref.IntRef intRef, int i2) {
        int i3 = 2 % 2;
        Intrinsics.checkNotNullParameter(pair, "");
        Intrinsics.checkNotNullParameter(facialBiometricsViewModel, "");
        Intrinsics.checkNotNullParameter(challengeResponse, "");
        Intrinsics.checkNotNullParameter(intRef, "");
        Object first = pair.getFirst();
        Object second = pair.getSecond();
        StringBuilder sb = new StringBuilder("[FacialBiometricsViewModel][provideTakePicture] Capturando desafio ");
        sb.append(first);
        sb.append("/");
        sb.append(second);
        sb.append(" Foto ");
        sb.append(i + 1);
        FacialBiometricLogKt.ColorUtilsCompanion(sb.toString());
        SingleLiveEvent<Pair<ChallengeResponse, Boolean>> singleLiveEventWakelockPlusApiCompanioncodec2 = facialBiometricsViewModel.WakelockPlusApiCompanioncodec2();
        boolean z2 = false;
        if (z && intRef.element == i2 - 1) {
            int i4 = ICustomTabsCallback_Parcel + 109;
            int i5 = i4 % 128;
            CoroutineDebuggingKt = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 13;
            ICustomTabsCallback_Parcel = i7 % 128;
            int i8 = i7 % 2;
            z2 = true;
        }
        singleLiveEventWakelockPlusApiCompanioncodec2.setValue(new Pair<>(challengeResponse, Boolean.valueOf(z2)));
        intRef.element++;
        return Unit.INSTANCE;
    }

    private final void FlutterError(final Pair<Integer, Integer> p0, ChallengeDataResponse p1, final ChallengeResponse p2, final boolean p3) {
        FacialBiometricsViewModel facialBiometricsViewModel = this;
        int i = 2 % 2;
        long frequency = p1.getFrequency();
        final Ref.IntRef intRef = new Ref.IntRef();
        final int duration = (int) (p2.getDuration() / p1.getFrequency());
        Integer first = p0.getFirst();
        StringBuilder sb = new StringBuilder("[FacialBiometricsViewModel][provideTakePicture] Registrando scheduler de desafios, ");
        sb.append(duration);
        sb.append(" fotos para o desafio ");
        sb.append(first);
        FacialBiometricLogKt.ColorUtilsCompanion(sb.toString());
        int i2 = ICustomTabsCallback_Parcel + 115;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        int i4 = 0;
        long frequency2 = frequency;
        while (i4 < duration) {
            CompositeDisposable compositeDisposable_BOUNDARY = _BOUNDARY();
            Completable completableIgnoreElement = Single.timer(frequency2, TimeUnit.MILLISECONDS, facialBiometricsViewModel.ColorUtils.ColorUtils()).subscribeOn(facialBiometricsViewModel.ColorUtils.ColorUtilsCompanion()).observeOn(facialBiometricsViewModel.ColorUtils.IsEnabledMessageCompanion()).ignoreElement();
            Intrinsics.checkNotNullExpressionValue(completableIgnoreElement, "");
            final int i5 = i4;
            ColorUtilsCompanion(compositeDisposable_BOUNDARY, SubscribersKt.subscribeBy$default(completableIgnoreElement, (Function1) null, new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.core.presentation.FacialBiometricsViewModel$$ExternalSyntheticLambda2
                private static int ToggleMessage = 0;
                private static int WakelockPlusApiCompanion = 1;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit unitIsEnabledMessageCompanion;
                    int i6 = 2 % 2;
                    int i7 = ToggleMessage + 51;
                    WakelockPlusApiCompanion = i7 % 128;
                    if (i7 % 2 == 0) {
                        unitIsEnabledMessageCompanion = FacialBiometricsViewModel.IsEnabledMessageCompanion(p0, i5, this, p2, p3, intRef, duration);
                        int i8 = 34 / 0;
                    } else {
                        unitIsEnabledMessageCompanion = FacialBiometricsViewModel.IsEnabledMessageCompanion(p0, i5, this, p2, p3, intRef, duration);
                    }
                    int i9 = WakelockPlusApiCompanion + 35;
                    ToggleMessage = i9 % 128;
                    if (i9 % 2 == 0) {
                        return unitIsEnabledMessageCompanion;
                    }
                    throw null;
                }
            }, 1, (Object) null));
            frequency2 += p1.getFrequency();
            i4++;
            facialBiometricsViewModel = this;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        FacialBiometricsViewModel facialBiometricsViewModel = (FacialBiometricsViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 37;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsViewModel][onCleared]");
            super.onCleared();
            facialBiometricsViewModel._CREATION.ColorUtilsCompanion();
            int i3 = 43 / 0;
            return null;
        }
        FacialBiometricLogKt.ColorUtilsCompanion("[FacialBiometricsViewModel][onCleared]");
        super.onCleared();
        facialBiometricsViewModel._CREATION.ColorUtilsCompanion();
        return null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/core/presentation/FacialBiometricsViewModel$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        ChallengeDataResponse challengeDataResponse = (ChallengeDataResponse) objArr[0];
        FacialBiometricsViewModel facialBiometricsViewModel = (FacialBiometricsViewModel) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        int iIntValue2 = ((Number) objArr[3]).intValue();
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 35;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(challengeDataResponse, facialBiometricsViewModel, iIntValue, iIntValue2);
        if (i3 == 0) {
            int i4 = 47 / 0;
        }
        int i5 = ICustomTabsCallback_Parcel + 51;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtilsCompanion;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        SingleLiveEvent singleLiveEventICustomTabsServiceDefault;
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 65;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            singleLiveEventICustomTabsServiceDefault = ICustomTabsServiceDefault();
            int i3 = 97 / 0;
        } else {
            singleLiveEventICustomTabsServiceDefault = ICustomTabsServiceDefault();
        }
        int i4 = CoroutineDebuggingKt + 5;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEventICustomTabsServiceDefault;
        }
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 97;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApiCodec(function1, obj);
        }
        WakelockPlusApiCodec(function1, obj);
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        FacialBiometricsViewModel facialBiometricsViewModel = (FacialBiometricsViewModel) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 13;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = facialBiometricsViewModel.WakelockPlusApiCompanioncodec2;
        if (i3 == 0) {
            return mutableLiveData;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ChallengeResponse challengeResponse = (ChallengeResponse) objArr[0];
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 73;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        Bitmap bitmapColorUtils = ColorUtils(challengeResponse);
        int i4 = ICustomTabsCallback_Parcel + 63;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return bitmapColorUtils;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.shared.BaseViewModel, androidx.view.ViewModel
    public final void onCleared() {
        FlutterError(ErrorTypeConstructor.ColorUtils(), -942849840, 942849840, ErrorTypeConstructor.ColorUtils(), new Object[]{this}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    public final LiveData<Bitmap> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        LiveData<Bitmap> liveData;
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 49;
        int i3 = i2 % 128;
        CoroutineDebuggingKt = i3;
        if (i2 % 2 != 0) {
            liveData = this.ICustomTabsCallback;
            int i4 = 99 / 0;
        } else {
            liveData = this.ICustomTabsCallback;
        }
        int i5 = i3 + 91;
        ICustomTabsCallback_Parcel = i5 % 128;
        if (i5 % 2 != 0) {
            return liveData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MutableLiveData<Boolean> WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt;
        int i3 = i2 + 91;
        ICustomTabsCallback_Parcel = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        MutableLiveData<Boolean> mutableLiveData = this.ToggleMessage;
        int i4 = i2 + 43;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return mutableLiveData;
        }
        throw null;
    }

    public final MutableLiveData<Boolean> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 119;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.WakelockPlusApiCompanion;
        if (i3 != 0) {
            int i4 = 52 / 0;
        }
        return mutableLiveData;
    }

    public final LiveData<Bitmap> Messages_gKt() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 69;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 != 0) {
            return this._BOUNDARY;
        }
        throw null;
    }

    public final MutableLiveData<Boolean> WakelockPlusApiCompanion() {
        return (MutableLiveData) FlutterError(ErrorTypeConstructor.ColorUtils(), 502497289, -502497286, ErrorTypeConstructor.ColorUtils(), new Object[]{this}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    public final MutableLiveData<Boolean> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 123;
        int i3 = i2 % 128;
        ICustomTabsCallback_Parcel = i3;
        int i4 = i2 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.WakelockPlusApiCodec;
        int i5 = i3 + 45;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    private SingleLiveEvent<ChallengeResponse> ICustomTabsCallbackStubProxy() {
        return (SingleLiveEvent) FlutterError(ErrorTypeConstructor.ColorUtils(), -1481168099, 1481168104, ErrorTypeConstructor.ColorUtils(), new Object[]{this}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    public final MutableLiveData<Boolean> WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt;
        int i3 = i2 + 71;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.ArtificialStackFrames;
        int i5 = i2 + 49;
        ICustomTabsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    public final SingleLiveEvent<FacialBiometricsResult> ToggleMessage() {
        return (SingleLiveEvent) FlutterError(ErrorTypeConstructor.ColorUtils(), -1050762394, 1050762402, ErrorTypeConstructor.ColorUtils(), new Object[]{this}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    public final MutableLiveData<Boolean> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt;
        int i3 = i2 + 39;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        MutableLiveData<Boolean> mutableLiveData = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i5 = i2 + 119;
        ICustomTabsCallback_Parcel = i5 % 128;
        int i6 = i5 % 2;
        return mutableLiveData;
    }

    private static final Unit ArtificialStackFrames(FacialBiometricsViewModel facialBiometricsViewModel) {
        return (Unit) FlutterError(ErrorTypeConstructor.ColorUtils(), 2119920219, -2119920206, ErrorTypeConstructor.ColorUtils(), new Object[]{facialBiometricsViewModel}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    private static final void WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        FlutterError(ErrorTypeConstructor.ColorUtils(), -1564781874, 1564781875, ErrorTypeConstructor.ColorUtils(), new Object[]{function1, obj}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    private static final Unit IsEnabledMessageCompanion(FacialBiometricsViewModel facialBiometricsViewModel, Throwable th) {
        return (Unit) FlutterError(ErrorTypeConstructor.ColorUtils(), -1826615206, 1826615215, ErrorTypeConstructor.ColorUtils(), new Object[]{facialBiometricsViewModel, th}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    private static final Unit WakelockPlusApiCompanion(FacialBiometricsViewModel facialBiometricsViewModel) {
        return (Unit) FlutterError(ErrorTypeConstructor.ColorUtils(), 284125591, -284125587, ErrorTypeConstructor.ColorUtils(), new Object[]{facialBiometricsViewModel}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    private static final FacialBiometricsLegacyInteractor ToggleMessage(FacialBiometricsViewModel facialBiometricsViewModel) {
        return (FacialBiometricsLegacyInteractor) FlutterError(ErrorTypeConstructor.ColorUtils(), 1182356836, -1182356825, ErrorTypeConstructor.ColorUtils(), new Object[]{facialBiometricsViewModel}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    private static final CharSequence ColorUtilsCompanion(CaptchaPattern captchaPattern) {
        return (CharSequence) FlutterError(ErrorTypeConstructor.ColorUtils(), -1250998738, 1250998750, ErrorTypeConstructor.ColorUtils(), new Object[]{captchaPattern}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    static {
        int i = ICustomTabsCallbackStub + 53;
        ICustomTabsServiceDefault = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ SingleSource ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 25;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i4 = ICustomTabsCallback_Parcel + 113;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceWakelockPlusApi;
    }

    public static /* synthetic */ SingleLiveEvent FlutterError() {
        int iColorUtils = ErrorTypeConstructor.ColorUtils();
        int iColorUtils2 = ErrorTypeConstructor.ColorUtils();
        return (SingleLiveEvent) FlutterError(ErrorTypeConstructor.ColorUtils(), -1277716919, 1277716933, ErrorTypeConstructor.ColorUtils(), new Object[0], iColorUtils2, iColorUtils);
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(FacialBiometricsViewModel facialBiometricsViewModel, OtpToken otpToken) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 1;
        ICustomTabsCallback_Parcel = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage(facialBiometricsViewModel, otpToken);
            obj.hashCode();
            throw null;
        }
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(facialBiometricsViewModel, otpToken);
        int i3 = CoroutineDebuggingKt + 11;
        ICustomTabsCallback_Parcel = i3 % 128;
        if (i3 % 2 != 0) {
            return singleSourceIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit Messages_gKt(FacialBiometricsViewModel facialBiometricsViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 101;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(ErrorTypeConstructor.ColorUtils(), 284125591, -284125587, ErrorTypeConstructor.ColorUtils(), new Object[]{facialBiometricsViewModel}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
        int i4 = CoroutineDebuggingKt + 115;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 37 / 0;
        }
        return unit;
    }

    public static /* synthetic */ void WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 35;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(function1, obj);
        if (i3 == 0) {
            throw null;
        }
        int i4 = CoroutineDebuggingKt + 123;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 61 / 0;
        }
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(FacialBiometricsViewModel facialBiometricsViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 53;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(ErrorTypeConstructor.ColorUtils(), 2119920219, -2119920206, ErrorTypeConstructor.ColorUtils(), new Object[]{facialBiometricsViewModel}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
        int i4 = ICustomTabsCallback_Parcel + 117;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 9;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventICustomTabsCallback = ICustomTabsCallback();
        int i4 = CoroutineDebuggingKt + 51;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 47 / 0;
        }
        return singleLiveEventICustomTabsCallback;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(FacialBiometricsViewModel facialBiometricsViewModel) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 67;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(facialBiometricsViewModel);
        int i4 = ICustomTabsCallback_Parcel + 89;
        CoroutineDebuggingKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ SingleSource ColorUtils(Function1 function1, Object obj) {
        return (SingleSource) FlutterError(ErrorTypeConstructor.ColorUtils(), 713989900, -713989894, ErrorTypeConstructor.ColorUtils(), new Object[]{function1, obj}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 37;
        CoroutineDebuggingKt = i2 % 128;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = function1;
            objArr[1] = obj;
            int iColorUtils = ErrorTypeConstructor.ColorUtils();
            FlutterError(ErrorTypeConstructor.ColorUtils(), -1564781874, 1564781875, ErrorTypeConstructor.ColorUtils(), objArr, ErrorTypeConstructor.ColorUtils(), iColorUtils);
            int i3 = 0 / 0;
        } else {
            objArr[0] = function1;
            objArr[1] = obj;
            int iColorUtils2 = ErrorTypeConstructor.ColorUtils();
            FlutterError(ErrorTypeConstructor.ColorUtils(), -1564781874, 1564781875, ErrorTypeConstructor.ColorUtils(), objArr, ErrorTypeConstructor.ColorUtils(), iColorUtils2);
        }
        int i4 = CoroutineDebuggingKt + 93;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ SingleLiveEvent ColorUtils() {
        int iColorUtils = ErrorTypeConstructor.ColorUtils();
        int iColorUtils2 = ErrorTypeConstructor.ColorUtils();
        return (SingleLiveEvent) FlutterError(ErrorTypeConstructor.ColorUtils(), -1589334722, 1589334729, ErrorTypeConstructor.ColorUtils(), new Object[0], iColorUtils2, iColorUtils);
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 125;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
        int i4 = CoroutineDebuggingKt + 39;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 67;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0(function1, obj);
        if (i3 != 0) {
            throw null;
        }
        int i4 = CoroutineDebuggingKt + 111;
        ICustomTabsCallback_Parcel = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(FacialBiometricsViewModel facialBiometricsViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 83;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit = (Unit) FlutterError(ErrorTypeConstructor.ColorUtils(), -1826615206, 1826615215, ErrorTypeConstructor.ColorUtils(), new Object[]{facialBiometricsViewModel, th}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
        int i3 = ICustomTabsCallback_Parcel + 19;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(FacialBiometricsViewModel facialBiometricsViewModel, RequestResult requestResult) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 83;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(facialBiometricsViewModel, requestResult);
        }
        ColorUtils(facialBiometricsViewModel, requestResult);
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 33;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceMessages_gKt = Messages_gKt(function1, obj);
        int i4 = CoroutineDebuggingKt + 125;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 23 / 0;
        }
        return singleSourceMessages_gKt;
    }

    public static /* synthetic */ SingleLiveEvent IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 5;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEventCoroutineDebuggingKt = CoroutineDebuggingKt();
        int i4 = CoroutineDebuggingKt + 49;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 != 0) {
            return singleLiveEventCoroutineDebuggingKt;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(FacialBiometricsViewModel facialBiometricsViewModel) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 47;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCompanioncodec2(facialBiometricsViewModel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(facialBiometricsViewModel);
        int i3 = ICustomTabsCallback_Parcel + 61;
        CoroutineDebuggingKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 49 / 0;
        }
        return unitWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ Unit FlutterError(FacialBiometricsViewModel facialBiometricsViewModel, RequestResult requestResult) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 97;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(facialBiometricsViewModel, requestResult);
        if (i3 != 0) {
            int i4 = 48 / 0;
        }
        int i5 = CoroutineDebuggingKt + 71;
        ICustomTabsCallback_Parcel = i5 % 128;
        if (i5 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource FlutterError(FacialBiometricsViewModel facialBiometricsViewModel, SendChallengeRequest sendChallengeRequest, FacialBiometricsLegacyInteractor facialBiometricsLegacyInteractor) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 75;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(facialBiometricsViewModel, sendChallengeRequest, facialBiometricsLegacyInteractor);
        int i4 = ICustomTabsCallback_Parcel + 9;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSourceIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ OtpTokenProvider FlutterError(FacialBiometricsViewModel facialBiometricsViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 31;
        CoroutineDebuggingKt = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApiCompanionExternalSyntheticLambda0(facialBiometricsViewModel);
        }
        WakelockPlusApiCompanionExternalSyntheticLambda0(facialBiometricsViewModel);
        throw null;
    }

    public static /* synthetic */ Bitmap IsEnabledMessageCompanion(ChallengeResponse challengeResponse) {
        return (Bitmap) FlutterError(ErrorTypeConstructor.ColorUtils(), 445845271, -445845269, ErrorTypeConstructor.ColorUtils(), new Object[]{challengeResponse}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }

    public static /* synthetic */ FacialBiometricsLegacyInteractor ColorUtilsCompanion(FacialBiometricsViewModel facialBiometricsViewModel) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 41;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        FacialBiometricsLegacyInteractor facialBiometricsLegacyInteractor = (FacialBiometricsLegacyInteractor) FlutterError(ErrorTypeConstructor.ColorUtils(), 1182356836, -1182356825, ErrorTypeConstructor.ColorUtils(), new Object[]{facialBiometricsViewModel}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
        int i3 = ICustomTabsCallback_Parcel + 35;
        CoroutineDebuggingKt = i3 % 128;
        int i4 = i3 % 2;
        return facialBiometricsLegacyInteractor;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(FacialBiometricsViewModel facialBiometricsViewModel, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 25;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(facialBiometricsViewModel, th);
        int i4 = CoroutineDebuggingKt + 41;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 50 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ SingleSource ColorUtils(FacialBiometricsViewModel facialBiometricsViewModel, OtpTokenProvider otpTokenProvider) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 69;
        ICustomTabsCallback_Parcel = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(facialBiometricsViewModel, otpTokenProvider);
        if (i3 == 0) {
            int i4 = 4 / 0;
        }
        int i5 = ICustomTabsCallback_Parcel + 43;
        CoroutineDebuggingKt = i5 % 128;
        int i6 = i5 % 2;
        return singleSourceIsEnabledMessage;
    }

    public static /* synthetic */ CharSequence IsEnabledMessageCompanion(CaptchaPattern captchaPattern) {
        int i = 2 % 2;
        int i2 = CoroutineDebuggingKt + 23;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        CharSequence charSequence = (CharSequence) FlutterError(ErrorTypeConstructor.ColorUtils(), -1250998738, 1250998750, ErrorTypeConstructor.ColorUtils(), new Object[]{captchaPattern}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
        int i3 = CoroutineDebuggingKt + 79;
        ICustomTabsCallback_Parcel = i3 % 128;
        int i4 = i3 % 2;
        return charSequence;
    }

    public static /* synthetic */ Bitmap FlutterError(ChallengeResponse challengeResponse) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 69;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Bitmap bitmapColorUtilsCompanion = ColorUtilsCompanion(challengeResponse);
        int i4 = CoroutineDebuggingKt + 75;
        ICustomTabsCallback_Parcel = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 62 / 0;
        }
        return bitmapColorUtilsCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Pair pair, int i, FacialBiometricsViewModel facialBiometricsViewModel, ChallengeResponse challengeResponse, boolean z, Ref.IntRef intRef, int i2) {
        int i3 = 2 % 2;
        int i4 = CoroutineDebuggingKt + 21;
        ICustomTabsCallback_Parcel = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            IsEnabledMessage(pair, i, facialBiometricsViewModel, challengeResponse, z, intRef, i2);
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(pair, i, facialBiometricsViewModel, challengeResponse, z, intRef, i2);
        int i5 = CoroutineDebuggingKt + 35;
        ICustomTabsCallback_Parcel = i5 % 128;
        if (i5 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtils(FacialBiometricsViewModel facialBiometricsViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 13;
        CoroutineDebuggingKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        WakelockPlusApiCodec(facialBiometricsViewModel);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ICustomTabsCallback_Parcel + 37;
        CoroutineDebuggingKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(ChallengeDataResponse challengeDataResponse, FacialBiometricsViewModel facialBiometricsViewModel, int i, int i2) {
        return (Unit) FlutterError(ErrorTypeConstructor.ColorUtils(), 293633600, -293633590, ErrorTypeConstructor.ColorUtils(), new Object[]{challengeDataResponse, facialBiometricsViewModel, Integer.valueOf(i), Integer.valueOf(i2)}, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils());
    }
}
