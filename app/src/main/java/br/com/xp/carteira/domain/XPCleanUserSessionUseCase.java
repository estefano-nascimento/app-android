package br.com.xp.carteira.domain;

import br.com.xpinc.mobile.commons.flutter.initialization.FlutterEngineManager;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.auth.domain.CleanUserSession;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.stock.exchange.data.ExchangeOrderDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import io.reactivex.Completable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.rxkotlin.DisposableKt;
import io.reactivex.rxkotlin.SubscribersKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0017\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0013\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001d"}, d2 = {"Lbr/com/xp/carteira/domain/XPCleanUserSessionUseCase;", "Lbr/com/xpinc/mobile/commons/session/auth/domain/CleanUserSession;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p0", "Lbr/com/xpinc/stock/exchange/data/ExchangeOrderDataSource;", "p1", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "p2", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p3", "Lio/reactivex/Scheduler;", "p4", "Lio/reactivex/disposables/CompositeDisposable;", "p5", "<init>", "(Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Lbr/com/xpinc/stock/exchange/data/ExchangeOrderDataSource;Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lio/reactivex/Scheduler;Lio/reactivex/disposables/CompositeDisposable;)V", "", "FlutterError", "()V", "ColorUtils", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/exchange/data/ExchangeOrderDataSource;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "IsEnabledMessage", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lio/reactivex/Scheduler;", "Lio/reactivex/disposables/CompositeDisposable;", "WakelockPlusApi"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPCleanUserSessionUseCase implements CleanUserSession {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CustomerCache IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ExchangeQuoteDataSource IsEnabledMessage;
    private final ExchangeOrderDataSource FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CompositeDisposable WakelockPlusApi;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final IReporter ColorUtilsCompanion;

    @Inject
    public XPCleanUserSessionUseCase(CustomerCache customerCache, ExchangeOrderDataSource exchangeOrderDataSource, ExchangeQuoteDataSource exchangeQuoteDataSource, IReporter iReporter, Scheduler scheduler, CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(exchangeOrderDataSource, "");
        Intrinsics.checkNotNullParameter(exchangeQuoteDataSource, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(compositeDisposable, "");
        this.IsEnabledMessageCompanion = customerCache;
        this.FlutterError = exchangeOrderDataSource;
        this.IsEnabledMessage = exchangeQuoteDataSource;
        this.ColorUtilsCompanion = iReporter;
        this.ColorUtils = scheduler;
        this.WakelockPlusApi = compositeDisposable;
    }

    @Override // br.com.xpinc.mobile.commons.session.auth.domain.CleanUserSession
    public final void FlutterError() {
        int i = 2 % 2;
        ColorUtils();
        this.IsEnabledMessageCompanion.FlutterError();
        FlutterEngineManager.INSTANCE.clean(new XPCleanUserSessionUseCase$cleanSession$1(this.ColorUtilsCompanion));
        int i2 = WakelockPlusApi + 109;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtils(XPCleanUserSessionUseCase xPCleanUserSessionUseCase, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPCleanUserSessionUseCase, "");
        Intrinsics.checkNotNullParameter(th, "");
        xPCleanUserSessionUseCase.ColorUtilsCompanion.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 95;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        Completable completableAndThen = this.FlutterError.ColorUtilsCompanion().andThen(this.IsEnabledMessage.ToggleMessage());
        Intrinsics.checkNotNullExpressionValue(completableAndThen, "");
        DisposableKt.addTo(SubscribersKt.subscribeBy$default(completableAndThen, new Function1() { // from class: br.com.xp.carteira.domain.XPCleanUserSessionUseCase$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 21;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$QtmLDDbEC2fF_XgG3kYN8iN7THk = XPCleanUserSessionUseCase.$r8$lambda$QtmLDDbEC2fF_XgG3kYN8iN7THk(this.IsEnabledMessageCompanion, (Throwable) obj);
                int i5 = IsEnabledMessage + 83;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit$r8$lambda$QtmLDDbEC2fF_XgG3kYN8iN7THk;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }, (Function0) null, 2, (Object) null), this.WakelockPlusApi);
        int i2 = WakelockPlusApi + 91;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$QtmLDDbEC2fF_XgG3kYN8iN7THk(XPCleanUserSessionUseCase xPCleanUserSessionUseCase, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 49;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(xPCleanUserSessionUseCase, th);
        int i4 = WakelockPlusApi + 107;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }
}
