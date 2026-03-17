package br.com.xpinc.finance.activation.advertisement.data.repository;

import br.com.xpinc.finance.activation.advertisement.domain.boundaries.IDigitalAccountBannerRepository;
import br.com.xpinc.finance.activation.advertisement.domain.model.DigitalAccountBanner;
import br.com.xpinc.finance.activation.service.IActivationRequestHandler;
import br.com.xpinc.finance.activation.service.model.BannerResponse;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.observable.ObservableAutoConnect;
import io.reactivex.plugins.RxJavaPlugins;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR%\u0010\u000f\u001a\f\u0012\b\u0012\u0006*\u00020\u00060\u00060\u000e8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/data/repository/DigitalAccountBannerRepository;", "Lbr/com/xpinc/finance/activation/advertisement/domain/boundaries/IDigitalAccountBannerRepository;", "Lbr/com/xpinc/finance/activation/service/IActivationRequestHandler;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/activation/service/model/BannerResponse;", "Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountBanner;", "p1", "<init>", "(Lbr/com/xpinc/finance/activation/service/IActivationRequestHandler;Lbr/com/xpinc/financecomponenents/patterns/IMapper;)V", "Lio/reactivex/Single;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lio/reactivex/Observable;", "IsEnabledMessage", "Lkotlin/Lazy;", "ColorUtilsCompanion", "()Lio/reactivex/Observable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountBannerRepository implements IDigitalAccountBannerRepository {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final Lazy IsEnabledMessage;
    private final IMapper<BannerResponse, DigitalAccountBanner> IsEnabledMessageCompanion;

    @Inject
    public DigitalAccountBannerRepository(final IActivationRequestHandler iActivationRequestHandler, IMapper<BannerResponse, DigitalAccountBanner> iMapper) {
        Intrinsics.checkNotNullParameter(iActivationRequestHandler, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.IsEnabledMessageCompanion = iMapper;
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.activation.advertisement.data.repository.DigitalAccountBannerRepository$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 125;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Observable observableIsEnabledMessageCompanion = DigitalAccountBannerRepository.IsEnabledMessageCompanion(iActivationRequestHandler, this);
                int i4 = IsEnabledMessageCompanion + 97;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return observableIsEnabledMessageCompanion;
            }
        });
    }

    private final Observable<DigitalAccountBanner> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Observable<DigitalAccountBanner> observable = (Observable) this.IsEnabledMessage.getValue();
        int i4 = FlutterError + 117;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 61 / 0;
        }
        return observable;
    }

    private static final DigitalAccountBanner IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        DigitalAccountBanner digitalAccountBanner = (DigitalAccountBanner) function1.invoke(obj);
        int i4 = ColorUtils + 17;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return digitalAccountBanner;
        }
        throw null;
    }

    private static final Observable FlutterError(IActivationRequestHandler iActivationRequestHandler, DigitalAccountBannerRepository digitalAccountBannerRepository) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(iActivationRequestHandler, "");
        Intrinsics.checkNotNullParameter(digitalAccountBannerRepository, "");
        Single<BannerResponse> singleIsEnabledMessageCompanion = iActivationRequestHandler.IsEnabledMessageCompanion();
        final DigitalAccountBannerRepository$shared$2$1 digitalAccountBannerRepository$shared$2$1 = new DigitalAccountBannerRepository$shared$2$1(digitalAccountBannerRepository.IsEnabledMessageCompanion);
        Observable observableColorUtils = RxJavaPlugins.ColorUtils(new ObservableAutoConnect(singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.finance.activation.advertisement.data.repository.DigitalAccountBannerRepository$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 41;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                DigitalAccountBanner digitalAccountBannerFlutterError = DigitalAccountBannerRepository.FlutterError(digitalAccountBannerRepository$shared$2$1, obj);
                int i5 = ColorUtilsCompanion + 7;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return digitalAccountBannerFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).toObservable().replay(1), 1, Functions.IsEnabledMessageCompanion()));
        int i2 = FlutterError + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return observableColorUtils;
    }

    @Override // br.com.xpinc.finance.activation.advertisement.domain.boundaries.IDigitalAccountBannerRepository
    public final Single<DigitalAccountBanner> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Single<DigitalAccountBanner> singleFirstOrError = ColorUtilsCompanion().firstOrError();
        Intrinsics.checkNotNullExpressionValue(singleFirstOrError, "");
        int i4 = FlutterError + 15;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return singleFirstOrError;
    }

    public static /* synthetic */ Observable IsEnabledMessageCompanion(IActivationRequestHandler iActivationRequestHandler, DigitalAccountBannerRepository digitalAccountBannerRepository) {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Observable observableFlutterError = FlutterError(iActivationRequestHandler, digitalAccountBannerRepository);
        if (i3 != 0) {
            int i4 = 93 / 0;
        }
        return observableFlutterError;
    }

    public static /* synthetic */ DigitalAccountBanner FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountBanner digitalAccountBannerIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = ColorUtils + 17;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return digitalAccountBannerIsEnabledMessageCompanion;
        }
        throw null;
    }
}
