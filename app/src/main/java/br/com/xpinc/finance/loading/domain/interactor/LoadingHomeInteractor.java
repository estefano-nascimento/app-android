package br.com.xpinc.finance.loading.domain.interactor;

import br.com.xpinc.finance.loading.data.repository.ILoadingHomeRepository;
import br.com.xpinc.finance.loading.domain.model.FinanceNavigationEnum;
import br.com.xpinc.finance.loading.domain.usecase.INavigationUseCase;
import br.com.xpinc.finance.loading.presentation.model.FinanceNavigationType;
import br.com.xpinc.mobile.commons.session.infoaccount.provider.domain.InfoDigitalAccountProvider;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/finance/loading/domain/interactor/LoadingHomeInteractor;", "Lbr/com/xpinc/finance/loading/domain/interactor/ILoadingHomeInteractor;", "Lbr/com/xpinc/finance/loading/data/repository/ILoadingHomeRepository;", "p0", "Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/domain/InfoDigitalAccountProvider;", "p1", "Lbr/com/xpinc/finance/loading/domain/usecase/INavigationUseCase;", "p2", "<init>", "(Lbr/com/xpinc/finance/loading/data/repository/ILoadingHomeRepository;Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/domain/InfoDigitalAccountProvider;Lbr/com/xpinc/finance/loading/domain/usecase/INavigationUseCase;)V", "Lio/reactivex/Completable;", "ColorUtils", "()Lio/reactivex/Completable;", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/loading/presentation/model/FinanceNavigationType;", "FlutterError", "()Lio/reactivex/Single;", "Lbr/com/xpinc/finance/loading/data/repository/ILoadingHomeRepository;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/session/infoaccount/provider/domain/InfoDigitalAccountProvider;", "IsEnabledMessage", "Lbr/com/xpinc/finance/loading/domain/usecase/INavigationUseCase;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LoadingHomeInteractor implements ILoadingHomeInteractor {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final InfoDigitalAccountProvider ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ILoadingHomeRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final INavigationUseCase IsEnabledMessageCompanion;

    @Inject
    public LoadingHomeInteractor(ILoadingHomeRepository iLoadingHomeRepository, InfoDigitalAccountProvider infoDigitalAccountProvider, INavigationUseCase iNavigationUseCase) {
        Intrinsics.checkNotNullParameter(iLoadingHomeRepository, "");
        Intrinsics.checkNotNullParameter(infoDigitalAccountProvider, "");
        Intrinsics.checkNotNullParameter(iNavigationUseCase, "");
        this.ColorUtilsCompanion = iLoadingHomeRepository;
        this.ColorUtils = infoDigitalAccountProvider;
        this.IsEnabledMessageCompanion = iNavigationUseCase;
    }

    @Override // br.com.xpinc.finance.loading.domain.interactor.ILoadingHomeInteractor
    public final Completable ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Completable completableIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        int i4 = ColorUtils + 49;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 17 / 0;
        }
        return completableIsEnabledMessageCompanion;
    }

    private static final FinanceNavigationType FlutterError(FinanceNavigationEnum financeNavigationEnum) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(financeNavigationEnum, "");
            FinanceNavigationType.Companion companion = FinanceNavigationType.INSTANCE;
            return FinanceNavigationType.Companion.FlutterError(financeNavigationEnum);
        }
        Intrinsics.checkNotNullParameter(financeNavigationEnum, "");
        FinanceNavigationType.Companion companion2 = FinanceNavigationType.INSTANCE;
        FinanceNavigationType.Companion.FlutterError(financeNavigationEnum);
        throw null;
    }

    private static final FinanceNavigationType IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        FinanceNavigationType financeNavigationType = (FinanceNavigationType) function1.invoke(obj);
        int i3 = IsEnabledMessageCompanion + 103;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 44 / 0;
        }
        return financeNavigationType;
    }

    @Override // br.com.xpinc.finance.loading.domain.interactor.ILoadingHomeInteractor
    public final Single<FinanceNavigationType> FlutterError() {
        int i = 2 % 2;
        Single<FinanceNavigationEnum> singleIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.loading.domain.interactor.LoadingHomeInteractor$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 43;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FinanceNavigationType financeNavigationTypeIsEnabledMessage = LoadingHomeInteractor.IsEnabledMessage((FinanceNavigationEnum) obj);
                int i5 = IsEnabledMessage + 45;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return financeNavigationTypeIsEnabledMessage;
                }
                throw null;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.finance.loading.domain.interactor.LoadingHomeInteractor$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 77;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return LoadingHomeInteractor.ColorUtilsCompanion(function12, obj);
                }
                LoadingHomeInteractor.ColorUtilsCompanion(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    public static /* synthetic */ FinanceNavigationType ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FinanceNavigationType financeNavigationTypeIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = ColorUtils + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return financeNavigationTypeIsEnabledMessage;
    }

    public static /* synthetic */ FinanceNavigationType IsEnabledMessage(FinanceNavigationEnum financeNavigationEnum) {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FinanceNavigationType financeNavigationTypeFlutterError = FlutterError(financeNavigationEnum);
        if (i3 == 0) {
            int i4 = 38 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 25;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return financeNavigationTypeFlutterError;
    }
}
