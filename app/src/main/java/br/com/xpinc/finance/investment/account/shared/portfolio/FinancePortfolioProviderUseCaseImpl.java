package br.com.xpinc.finance.investment.account.shared.portfolio;

import br.com.xpinc.finance.investment.account.shared.portfolio.FinancePortfolioException;
import br.com.xpinc.financecomponenents.patterns.SchedulerFacade;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.PortfolioProvider;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model.UserPortfolio;
import com.google.android.gms.internal.gtm.zznx;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000fR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/finance/investment/account/shared/portfolio/FinancePortfolioProviderUseCaseImpl;", "Lbr/com/xpinc/finance/investment/account/shared/portfolio/FinancePortfolioProviderUseCase;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/PortfolioProvider;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/PortfolioProvider;Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;)V", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/UserPortfolio;", "IsEnabledMessage", "()Lio/reactivex/Flowable;", "Lio/reactivex/Completable;", "ColorUtils", "()Lio/reactivex/Completable;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/PortfolioProvider;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/financecomponenents/patterns/SchedulerFacade;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinancePortfolioProviderUseCaseImpl implements FinancePortfolioProviderUseCase {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final PortfolioProvider ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SchedulerFacade IsEnabledMessage;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = ~(i4 | i6);
        int i11 = i9 | i10;
        int i12 = i9 | (~(i2 | i6)) | i10;
        int i13 = (~(i6 | i2 | i4)) | (~(i8 | (~i4)));
        int i14 = i2 + i4 + i3 + ((-2005657349) * i5) + (1476006321 * i);
        int i15 = i14 * i14;
        int i16 = ((583353605 * i2) - 1319501824) + (407026429 * i4) + ((-176327176) * i11) + (i12 * (-2059320060)) + ((-2059320060) * i13) + ((-1652293632) * i3) + ((-798228480) * i5) + ((-1404829696) * i) + ((-1043726336) * i15);
        int i17 = (i2 * 961754349) + 784684277 + (i4 * 961754277) + (i11 * (-72)) + (i12 * 36) + (i13 * 36) + (i3 * 961754313) + (i5 * (-1264871149)) + (i * 72538105) + (i15 * 798621696);
        return i16 + ((i17 * i17) * (-1437204480)) != 1 ? ColorUtils(objArr) : FlutterError(objArr);
    }

    @Inject
    public FinancePortfolioProviderUseCaseImpl(PortfolioProvider portfolioProvider, SchedulerFacade schedulerFacade) {
        Intrinsics.checkNotNullParameter(portfolioProvider, "");
        Intrinsics.checkNotNullParameter(schedulerFacade, "");
        this.ColorUtils = portfolioProvider;
        this.IsEnabledMessage = schedulerFacade;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/investment/account/shared/portfolio/FinancePortfolioProviderUseCaseImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final Publisher ColorUtils(UserPortfolio userPortfolio) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(userPortfolio, "");
        Flowable flowableNever = Flowable.never();
        int i4 = ColorUtilsCompanion + 17;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 95 / 0;
        }
        return flowableNever;
    }

    private static final Publisher FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i4 = FlutterError + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 63 / 0;
        }
        return publisher;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        FinancePortfolioProviderUseCaseImpl financePortfolioProviderUseCaseImpl = (FinancePortfolioProviderUseCaseImpl) objArr[0];
        int i = 2 % 2;
        Flowable<UserPortfolio> flowableSubscribeOn = financePortfolioProviderUseCaseImpl.ColorUtils.ColorUtils().subscribeOn(financePortfolioProviderUseCaseImpl.IsEnabledMessage.ColorUtils());
        Flowable<Long> flowableTimer = Flowable.timer(10L, TimeUnit.SECONDS, financePortfolioProviderUseCaseImpl.IsEnabledMessage.ColorUtilsCompanion());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.investment.account.shared.portfolio.FinancePortfolioProviderUseCaseImpl$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 71;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherFlutterError = FinancePortfolioProviderUseCaseImpl.FlutterError((UserPortfolio) obj);
                int i5 = IsEnabledMessage + 93;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return publisherFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Function<? super UserPortfolio, ? extends Publisher<V>> function = new Function() { // from class: br.com.xpinc.finance.investment.account.shared.portfolio.FinancePortfolioProviderUseCaseImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 95;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisher = (Publisher) FinancePortfolioProviderUseCaseImpl.ColorUtils(zznx.ColorUtils(), -1577393619, zznx.ColorUtils(), new Object[]{function1, obj}, 1577393620, zznx.ColorUtils(), zznx.ColorUtils());
                int i5 = FlutterError + 57;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return publisher;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        String simpleName = financePortfolioProviderUseCaseImpl.getClass().getSimpleName();
        StringBuilder sb = new StringBuilder();
        sb.append(simpleName);
        sb.append(" - listen()");
        Flowable<UserPortfolio> flowableTimeout = flowableSubscribeOn.timeout(flowableTimer, function, Flowable.error(new FinancePortfolioException.Timeout(sb.toString())));
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.finance.investment.account.shared.portfolio.FinancePortfolioProviderUseCaseImpl$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 107;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                Throwable th = (Throwable) obj;
                if (i3 % 2 == 0) {
                    FinancePortfolioProviderUseCaseImpl.IsEnabledMessage(th);
                    throw null;
                }
                Publisher publisherIsEnabledMessage = FinancePortfolioProviderUseCaseImpl.IsEnabledMessage(th);
                int i4 = FlutterError + 87;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return publisherIsEnabledMessage;
                }
                obj2.hashCode();
                throw null;
            }
        };
        Flowable<UserPortfolio> flowableOnErrorResumeNext = flowableTimeout.onErrorResumeNext(new Function() { // from class: br.com.xpinc.finance.investment.account.shared.portfolio.FinancePortfolioProviderUseCaseImpl$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 119;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherIsEnabledMessage = FinancePortfolioProviderUseCaseImpl.IsEnabledMessage(function12, obj);
                int i5 = IsEnabledMessage + 39;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return publisherIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableOnErrorResumeNext, "");
        int i2 = ColorUtilsCompanion + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 29 / 0;
        }
        return flowableOnErrorResumeNext;
    }

    private static final Publisher ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 17;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return publisher;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Publisher ColorUtils(Throwable th) {
        FinancePortfolioException.ItemLoadError itemLoadError;
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(th, "");
            boolean z = th instanceof FinancePortfolioException.Timeout;
            throw null;
        }
        Intrinsics.checkNotNullParameter(th, "");
        if (th instanceof FinancePortfolioException.Timeout) {
            int i3 = ColorUtilsCompanion + 61;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            itemLoadError = (FinancePortfolioException) th;
        } else {
            itemLoadError = new FinancePortfolioException.ItemLoadError(th);
        }
        return Flowable.error(itemLoadError);
    }

    @Override // br.com.xpinc.finance.investment.account.shared.portfolio.FinancePortfolioProviderUseCase
    public final Completable ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Completable completableSubscribeOn = this.ColorUtils.IsEnabledMessageCompanion().subscribeOn(this.IsEnabledMessage.ColorUtils());
        Intrinsics.checkNotNullExpressionValue(completableSubscribeOn, "");
        int i4 = FlutterError + 31;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return completableSubscribeOn;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherFlutterError = FlutterError(function1, obj);
        int i4 = FlutterError + 65;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 4 / 0;
        }
        return publisherFlutterError;
    }

    @Override // br.com.xpinc.finance.investment.account.shared.portfolio.FinancePortfolioProviderUseCase
    public final Flowable<UserPortfolio> IsEnabledMessage() {
        return (Flowable) ColorUtils(zznx.ColorUtils(), 16293907, zznx.ColorUtils(), new Object[]{this}, -16293907, zznx.ColorUtils(), zznx.ColorUtils());
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtils + 119;
        ToggleMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ Publisher IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return (Publisher) ColorUtils(zznx.ColorUtils(), -1577393619, zznx.ColorUtils(), new Object[]{function1, obj}, 1577393620, zznx.ColorUtils(), zznx.ColorUtils());
    }

    public static /* synthetic */ Publisher IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(function1, obj);
            throw null;
        }
        Publisher publisherColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i3 = FlutterError + 83;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return publisherColorUtilsCompanion;
    }

    public static /* synthetic */ Publisher FlutterError(UserPortfolio userPortfolio) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherColorUtils = ColorUtils(userPortfolio);
        int i4 = FlutterError + 95;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return publisherColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Publisher IsEnabledMessage(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Publisher publisherColorUtils = ColorUtils(th);
        int i3 = FlutterError + 43;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return publisherColorUtils;
    }
}
