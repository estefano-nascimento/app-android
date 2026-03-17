package br.com.xpinc.finance.loading.data.repository;

import br.com.xpinc.credit.servicecore.R;
import br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IIsFlutterHomeEnabledFeatureToggle;
import br.com.xpinc.finance.digitalaccount.R;
import br.com.xpinc.finance.digitalaccount.service.IDigitalAccountRequestHandler;
import br.com.xpinc.finance.digitalaccount.service.model.DigitalAccountDataResponse;
import br.com.xpinc.finance.digitalaccount.service.model.FinanceNavigationResponse;
import br.com.xpinc.finance.digitalaccount.service.model.IsFlutterHomeAvailableResponse;
import br.com.xpinc.finance.loading.domain.model.InAppDefaultRemoteConfigValuesException;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\nH\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u001b\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\nH\u0016¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019"}, d2 = {"Lbr/com/xpinc/finance/loading/data/repository/LoadingHomeRepository;", "Lbr/com/xpinc/finance/loading/data/repository/ILoadingHomeRepository;", "Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;", "p0", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p1", "Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IIsFlutterHomeEnabledFeatureToggle;", "p2", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IIsFlutterHomeEnabledFeatureToggle;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/digitalaccount/service/model/IsFlutterHomeAvailableResponse;", "ColorUtils", "()Lio/reactivex/Single;", "Lbr/com/xpinc/finance/digitalaccount/service/model/FinanceNavigationResponse;", "IsEnabledMessage", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountDataResponse;", "ColorUtilsCompanion", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "()Lio/reactivex/Completable;", "Lbr/com/xpinc/finance/digitalaccount/service/IDigitalAccountRequestHandler;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "FlutterError", "Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IIsFlutterHomeEnabledFeatureToggle;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LoadingHomeRepository implements ILoadingHomeRepository {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FirebaseRemoteConfig FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IIsFlutterHomeEnabledFeatureToggle IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IDigitalAccountRequestHandler ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~((~i3) | i | i6);
        int i8 = i3 | i | i6;
        int i9 = (~((~i) | (~i6))) | i7;
        int i10 = i + i6 + i5 + (1512347918 * i2) + (2033855975 * i4);
        int i11 = i10 * i10;
        int i12 = ((i * 1295388527) - 26148864) + (1295388527 * i6) + (2139102940 * i7) + (i8 * 1077932178) + (1077932178 * i9) + ((-1921646592) * i5) + (1114898432 * i2) + (1668939776 * i4) + (346619904 * i11);
        int i13 = ((i * 1848112433) - 751391395) + (i6 * 1848112433) + (i7 * (-92)) + (i8 * 46) + (i9 * 46) + (i5 * 1848112479) + (i2 * (-818859470)) + (i4 * (-357164103)) + (i11 * 1740046336);
        return i12 + ((i13 * i13) * 1721171968) != 1 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    @Inject
    public LoadingHomeRepository(IDigitalAccountRequestHandler iDigitalAccountRequestHandler, FirebaseRemoteConfig firebaseRemoteConfig, IIsFlutterHomeEnabledFeatureToggle iIsFlutterHomeEnabledFeatureToggle) {
        Intrinsics.checkNotNullParameter(iDigitalAccountRequestHandler, "");
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        Intrinsics.checkNotNullParameter(iIsFlutterHomeEnabledFeatureToggle, "");
        this.ColorUtilsCompanion = iDigitalAccountRequestHandler;
        this.FlutterError = firebaseRemoteConfig;
        this.IsEnabledMessageCompanion = iIsFlutterHomeEnabledFeatureToggle;
    }

    private static final IsFlutterHomeAvailableResponse ColorUtils(Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        IsFlutterHomeAvailableResponse isFlutterHomeAvailableResponse = new IsFlutterHomeAvailableResponse(true);
        int i2 = FlutterError + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return isFlutterHomeAvailableResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.loading.data.repository.ILoadingHomeRepository
    public final Single<IsFlutterHomeAvailableResponse> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!this.IsEnabledMessageCompanion.ColorUtils()) {
            Single<IsFlutterHomeAvailableResponse> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.loading.data.repository.LoadingHomeRepository$$ExternalSyntheticLambda3
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    int i3 = 2 % 2;
                    int i4 = FlutterError + 29;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    IsFlutterHomeAvailableResponse isFlutterHomeAvailableResponseFlutterError = LoadingHomeRepository.FlutterError();
                    if (i5 == 0) {
                        int i6 = 25 / 0;
                    }
                    return isFlutterHomeAvailableResponseFlutterError;
                }
            });
            Intrinsics.checkNotNull(singleFromCallable);
            return singleFromCallable;
        }
        Single<IsFlutterHomeAvailableResponse> singleOnErrorReturn = this.ColorUtilsCompanion.Messages_gKt().onErrorReturn(new Function() { // from class: br.com.xpinc.finance.loading.data.repository.LoadingHomeRepository$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj2) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 59;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                IsFlutterHomeAvailableResponse isFlutterHomeAvailableResponseColorUtilsCompanion = LoadingHomeRepository.ColorUtilsCompanion((Throwable) obj2);
                int i6 = ColorUtils + 23;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return isFlutterHomeAvailableResponseColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNull(singleOnErrorReturn);
        int i3 = IsEnabledMessage + 105;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return singleOnErrorReturn;
    }

    private static final IsFlutterHomeAvailableResponse ToggleMessageCompanion() {
        int i = 2 % 2;
        IsFlutterHomeAvailableResponse isFlutterHomeAvailableResponse = new IsFlutterHomeAvailableResponse(true);
        int i2 = FlutterError + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return isFlutterHomeAvailableResponse;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.loading.data.repository.ILoadingHomeRepository
    public final Single<FinanceNavigationResponse> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion.IsEnabledMessage();
        }
        int i3 = 63 / 0;
        return this.ColorUtilsCompanion.IsEnabledMessage();
    }

    @Override // br.com.xpinc.finance.loading.data.repository.ILoadingHomeRepository
    public final Single<XPDigitalAccountBody<DigitalAccountDataResponse>> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.ColorUtilsCompanion.ColorUtilsCompanion();
            throw null;
        }
        Single<XPDigitalAccountBody<DigitalAccountDataResponse>> singleColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion();
        int i3 = IsEnabledMessage + 73;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return singleColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.loading.data.repository.ILoadingHomeRepository
    public final Completable IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: br.com.xpinc.finance.loading.data.repository.LoadingHomeRepository$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter completableEmitter) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 77;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                LoadingHomeRepository.ColorUtils(this.ColorUtils, completableEmitter);
                if (i4 == 0) {
                    int i5 = 25 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableCreate, "");
        int i2 = IsEnabledMessage + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return completableCreate;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        LoadingHomeRepository loadingHomeRepository = (LoadingHomeRepository) objArr[0];
        final CompletableEmitter completableEmitter = (CompletableEmitter) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(loadingHomeRepository, "");
        Intrinsics.checkNotNullParameter(completableEmitter, "");
        loadingHomeRepository.FlutterError.setDefaultsAsync(R.xml.IsEnabledMessageCompanion).addOnCompleteListener(new OnCompleteListener() { // from class: br.com.xpinc.finance.loading.data.repository.LoadingHomeRepository$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 81;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    LoadingHomeRepository.ColorUtils(new Object[]{completableEmitter, task}, -1824792196, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 1824792197);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                LoadingHomeRepository.ColorUtils(new Object[]{completableEmitter, task}, -1824792196, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), 1824792197);
                int i4 = IsEnabledMessage + 117;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        int i2 = FlutterError + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 3 / 0;
        }
        return null;
    }

    private static final void IsEnabledMessageCompanion(CompletableEmitter completableEmitter, Task task) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(completableEmitter, "");
            Intrinsics.checkNotNullParameter(task, "");
            task.isSuccessful();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(completableEmitter, "");
        Intrinsics.checkNotNullParameter(task, "");
        if (!task.isSuccessful() || !(!completableEmitter.isDisposed())) {
            completableEmitter.onError(new InAppDefaultRemoteConfigValuesException());
            return;
        }
        int i3 = IsEnabledMessage + 123;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            completableEmitter.onComplete();
        } else {
            completableEmitter.onComplete();
            int i4 = 64 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        CompletableEmitter completableEmitter = (CompletableEmitter) objArr[0];
        Task task = (Task) objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(completableEmitter, task);
        int i4 = FlutterError + 97;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final void ColorUtilsCompanion(LoadingHomeRepository loadingHomeRepository, CompletableEmitter completableEmitter) {
        ColorUtils(new Object[]{loadingHomeRepository, completableEmitter}, 1616712016, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), -1616712016);
    }

    public static /* synthetic */ IsFlutterHomeAvailableResponse FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ToggleMessageCompanion();
        }
        ToggleMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtils(LoadingHomeRepository loadingHomeRepository, CompletableEmitter completableEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(new Object[]{loadingHomeRepository, completableEmitter}, 1616712016, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), -1616712016);
            throw null;
        }
        ColorUtils(new Object[]{loadingHomeRepository, completableEmitter}, 1616712016, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), -1616712016);
        int i3 = IsEnabledMessage + 53;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    public static /* synthetic */ IsFlutterHomeAvailableResponse ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsFlutterHomeAvailableResponse isFlutterHomeAvailableResponseColorUtils = ColorUtils(th);
        int i4 = IsEnabledMessage + 3;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return isFlutterHomeAvailableResponseColorUtils;
        }
        throw null;
    }
}
