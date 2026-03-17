package br.com.xpinc.mobile.commons.session.portfolio.firestore;

import br.com.xpinc.mobile.commons.exceptionhandler.R;
import br.com.xpinc.mobile.commons.firestore.IFirestore;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.portfolio.fallback.UserPortfolioFallback;
import br.com.xpinc.mobile.commons.session.portfolio.provider.data.repository.PortfolioRepository;
import com.google.firebase.firestore.DocumentSnapshot;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.Arrays;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 !2\u00020\u0001:\u0001!BE\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f\u0012\b\b\u0001\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0018\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u001a\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010 "}, d2 = {"Lbr/com/xpinc/mobile/commons/session/portfolio/firestore/PortfolioFirebaseWorkerImpl;", "Lbr/com/xpinc/mobile/commons/session/portfolio/firestore/PortfolioFirebaseWorker;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/repository/PortfolioRepository;", "p0", "Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p3", "Lbr/com/xpinc/mobile/commons/session/portfolio/fallback/UserPortfolioFallback;", "p4", "Lio/reactivex/Scheduler;", "p5", "p6", "<init>", "(Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/repository/PortfolioRepository;Lbr/com/xpinc/mobile/commons/firestore/IFirestore;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Lbr/com/xpinc/mobile/commons/session/portfolio/fallback/UserPortfolioFallback;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;)V", "", "IsEnabledMessage", "()Z", "", "FlutterError", "()V", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/repository/PortfolioRepository;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/commons/session/portfolio/fallback/UserPortfolioFallback;", "ColorUtils", "Lio/reactivex/Scheduler;", "ColorUtilsCompanion", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PortfolioFirebaseWorkerImpl implements PortfolioFirebaseWorker {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private final Scheduler ColorUtils;
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CompositeDisposable WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final PortfolioRepository FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IReporter IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final UserPortfolioFallback IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i5);
        int i9 = (~(i7 | i6)) | i8;
        int i10 = ~i5;
        int i11 = ~i6;
        int i12 = i9 | (~(i10 | i11 | i2));
        int i13 = ~(i7 | i10 | i11);
        int i14 = i10 | i2;
        int i15 = (~(i6 | i14)) | i13;
        int i16 = (~i14) | i8;
        int i17 = i2 + i5 + i + ((-327997910) * i3) + ((-604038433) * i4);
        int i18 = i17 * i17;
        int i19 = ((i2 * 234895570) - 128974848) + (234895570 * i5) + (i12 * 695176798) + (695176798 * i15) + ((-347588399) * i16) + (582483968 * i) + (36700160 * i3) + ((-297271296) * i4) + (1302134784 * i18);
        int i20 = (i2 * (-238133666)) + 182491156 + (i5 * (-238133666)) + (i12 * (-1294)) + (i15 * (-1294)) + (i16 * 647) + (i * (-238134313)) + (i3 * (-1022231738)) + (i4 * 4118089) + (i18 * (-35979264));
        int i21 = i19 + (i20 * i20 * 1404239872);
        if (i21 != 1) {
            return i21 != 2 ? IsEnabledMessage(objArr) : ColorUtils(objArr);
        }
        final PortfolioFirebaseWorkerImpl portfolioFirebaseWorkerImpl = (PortfolioFirebaseWorkerImpl) objArr[0];
        int i22 = 2 % 2;
        CompositeDisposable compositeDisposable = portfolioFirebaseWorkerImpl.WakelockPlusApiCompanion;
        Completable completableSubscribeOn = portfolioFirebaseWorkerImpl.FlutterError.IsEnabledMessage().observeOn(portfolioFirebaseWorkerImpl.ColorUtils).subscribeOn(portfolioFirebaseWorkerImpl.ColorUtilsCompanion);
        Action action = new Action() { // from class: br.com.xpinc.mobile.commons.session.portfolio.firestore.PortfolioFirebaseWorkerImpl$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i23 = 2 % 2;
                int i24 = ColorUtils + 7;
                IsEnabledMessageCompanion = i24 % 128;
                int i25 = i24 % 2;
                PortfolioFirebaseWorkerImpl.IsEnabledMessageCompanion();
                int i26 = IsEnabledMessageCompanion + 65;
                ColorUtils = i26 % 128;
                int i27 = i26 % 2;
            }
        };
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.session.portfolio.firestore.PortfolioFirebaseWorkerImpl$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i23 = 2 % 2;
                int i24 = IsEnabledMessage + 33;
                ColorUtilsCompanion = i24 % 128;
                int i25 = i24 % 2;
                PortfolioFirebaseWorkerImpl portfolioFirebaseWorkerImpl2 = this.ColorUtils;
                Throwable th = (Throwable) obj;
                if (i25 != 0) {
                    return PortfolioFirebaseWorkerImpl.FlutterError(portfolioFirebaseWorkerImpl2, th);
                }
                PortfolioFirebaseWorkerImpl.FlutterError(portfolioFirebaseWorkerImpl2, th);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        boolean zColorUtilsCompanion = compositeDisposable.ColorUtilsCompanion(completableSubscribeOn.subscribe(action, new Consumer() { // from class: br.com.xpinc.mobile.commons.session.portfolio.firestore.PortfolioFirebaseWorkerImpl$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i23 = 2 % 2;
                int i24 = ColorUtils + 41;
                IsEnabledMessageCompanion = i24 % 128;
                int i25 = i24 % 2;
                PortfolioFirebaseWorkerImpl.IsEnabledMessageCompanion(function1, obj);
                int i26 = ColorUtils + 17;
                IsEnabledMessageCompanion = i26 % 128;
                if (i26 % 2 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i23 = Messages_gKt + 69;
        ToggleMessageCompanion = i23 % 128;
        int i24 = i23 % 2;
        return Boolean.valueOf(zColorUtilsCompanion);
    }

    @Inject
    public PortfolioFirebaseWorkerImpl(PortfolioRepository portfolioRepository, IFirestore iFirestore, IReporter iReporter, CustomerCache customerCache, UserPortfolioFallback userPortfolioFallback, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2) {
        Intrinsics.checkNotNullParameter(portfolioRepository, "");
        Intrinsics.checkNotNullParameter(iFirestore, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(userPortfolioFallback, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        this.FlutterError = portfolioRepository;
        this.IsEnabledMessage = iReporter;
        this.IsEnabledMessageCompanion = userPortfolioFallback;
        this.ColorUtils = scheduler;
        this.ColorUtilsCompanion = scheduler2;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.WakelockPlusApiCompanion = compositeDisposable;
        String str = String.format("xpSummaryUpdate/%s", Arrays.copyOf(new Object[]{customerCache.ColorUtilsCompanion()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "");
        Flowable<DocumentSnapshot> flowableIsEnabledMessage = iFirestore.IsEnabledMessage(str);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.session.portfolio.firestore.PortfolioFirebaseWorkerImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = FlutterError + 31;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    return (Unit) PortfolioFirebaseWorkerImpl.IsEnabledMessageCompanion(R.style.IsEnabledMessage(), 1886003834, R.style.IsEnabledMessage(), R.style.IsEnabledMessage(), new Object[]{this.IsEnabledMessageCompanion}, -1886003832, R.style.IsEnabledMessage());
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Consumer<? super DocumentSnapshot> consumer = new Consumer() { // from class: br.com.xpinc.mobile.commons.session.portfolio.firestore.PortfolioFirebaseWorkerImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 71;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    PortfolioFirebaseWorkerImpl.FlutterError(function1, obj);
                    throw null;
                }
                PortfolioFirebaseWorkerImpl.FlutterError(function1, obj);
                int i3 = ColorUtils + 13;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
        };
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.mobile.commons.session.portfolio.firestore.PortfolioFirebaseWorkerImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i = 2 % 2;
                int i2 = ColorUtils + 21;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    PortfolioFirebaseWorkerImpl.ColorUtils(this.IsEnabledMessage, (Throwable) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtils = PortfolioFirebaseWorkerImpl.ColorUtils(this.IsEnabledMessage, (Throwable) obj);
                int i3 = IsEnabledMessageCompanion + 23;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return unitColorUtils;
            }
        };
        Disposable disposableSubscribe = flowableIsEnabledMessage.subscribe(consumer, new Consumer() { // from class: br.com.xpinc.mobile.commons.session.portfolio.firestore.PortfolioFirebaseWorkerImpl$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 15;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                PortfolioFirebaseWorkerImpl.ColorUtilsCompanion(function12, obj);
                if (i3 == 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        if (disposableSubscribe != null) {
            compositeDisposable.ColorUtilsCompanion(disposableSubscribe);
            int i = ToggleMessageCompanion + 91;
            Messages_gKt = i % 128;
            int i2 = i % 2;
            int i3 = 2 % 2;
        }
        int i4 = Messages_gKt + 19;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/portfolio/firestore/PortfolioFirebaseWorkerImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 3;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 37;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 1 / 0;
        }
    }

    private static final Unit IsEnabledMessage(PortfolioFirebaseWorkerImpl portfolioFirebaseWorkerImpl) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(portfolioFirebaseWorkerImpl, "");
        ((Boolean) IsEnabledMessageCompanion(R.style.IsEnabledMessage(), 2082629561, R.style.IsEnabledMessage(), R.style.IsEnabledMessage(), new Object[]{portfolioFirebaseWorkerImpl}, -2082629560, R.style.IsEnabledMessage())).booleanValue();
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 9;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 22 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        ToggleMessageCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = Messages_gKt + 69;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static final Unit IsEnabledMessage(PortfolioFirebaseWorkerImpl portfolioFirebaseWorkerImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(portfolioFirebaseWorkerImpl, "");
        portfolioFirebaseWorkerImpl.IsEnabledMessageCompanion.IsEnabledMessage();
        IReporter iReporter = portfolioFirebaseWorkerImpl.IsEnabledMessage;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 27;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final void Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            int i3 = 64 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        }
        int i4 = ToggleMessageCompanion + 71;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessageCompanion(PortfolioFirebaseWorkerImpl portfolioFirebaseWorkerImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(portfolioFirebaseWorkerImpl, "");
        portfolioFirebaseWorkerImpl.IsEnabledMessageCompanion.IsEnabledMessage();
        IReporter iReporter = portfolioFirebaseWorkerImpl.IsEnabledMessage;
        Intrinsics.checkNotNull(th);
        iReporter.FlutterError(th);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 85;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // br.com.xpinc.mobile.commons.session.portfolio.firestore.PortfolioFirebaseWorker
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApiCompanion.dispose();
        int i4 = ToggleMessageCompanion + 71;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        PortfolioFirebaseWorkerImpl portfolioFirebaseWorkerImpl = (PortfolioFirebaseWorkerImpl) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 63;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(portfolioFirebaseWorkerImpl);
        int i4 = Messages_gKt + 91;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    private final boolean IsEnabledMessage() {
        return ((Boolean) IsEnabledMessageCompanion(R.style.IsEnabledMessage(), 2082629561, R.style.IsEnabledMessage(), R.style.IsEnabledMessage(), new Object[]{this}, -2082629560, R.style.IsEnabledMessage())).booleanValue();
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        IsEnabledMessageCompanion(R.style.IsEnabledMessage(), 419929868, R.style.IsEnabledMessage(), R.style.IsEnabledMessage(), new Object[]{function1, obj}, -419929868, R.style.IsEnabledMessage());
    }

    static {
        int i = WakelockPlusApi + 113;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        if (i3 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(PortfolioFirebaseWorkerImpl portfolioFirebaseWorkerImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(portfolioFirebaseWorkerImpl, th);
        int i4 = ToggleMessageCompanion + 37;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(R.style.IsEnabledMessage(), 419929868, R.style.IsEnabledMessage(), R.style.IsEnabledMessage(), new Object[]{function1, obj}, -419929868, R.style.IsEnabledMessage());
        int i4 = ToggleMessageCompanion + 3;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Messages_gKt(function1, obj);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(PortfolioFirebaseWorkerImpl portfolioFirebaseWorkerImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(portfolioFirebaseWorkerImpl, th);
        int i4 = ToggleMessageCompanion + 9;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(PortfolioFirebaseWorkerImpl portfolioFirebaseWorkerImpl) {
        return (Unit) IsEnabledMessageCompanion(R.style.IsEnabledMessage(), 1886003834, R.style.IsEnabledMessage(), R.style.IsEnabledMessage(), new Object[]{portfolioFirebaseWorkerImpl}, -1886003832, R.style.IsEnabledMessage());
    }
}
