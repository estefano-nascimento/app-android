package br.com.xpinc.mobile.commons.session.portfolio.provider.data.repository;

import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.portfolio.provider.data.repository.model.NoCustomerPortfolioException;
import br.com.xpinc.mobile.commons.session.portfolio.provider.data.service.UserPortfolioAPIService;
import br.com.xpinc.mobile.commons.session.portfolio.provider.data.service.WlUserPortfolioAPIService;
import br.com.xpinc.mobile.commons.session.portfolio.provider.data.service.model.UserPortfolioResponse;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model.UserPortfolio;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model.WLMyPortfolioSummary;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \"2\u00020\u0001:\u0001\"B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001cR\u0014\u0010\u0018\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010 "}, d2 = {"Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/repository/PortfolioRepositoryImpl;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/repository/PortfolioRepository;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/UserPortfolioAPIService;", "p0", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/WlUserPortfolioAPIService;", "p1", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p2", "Lio/reactivex/Scheduler;", "p3", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p4", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p5", "<init>", "(Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/UserPortfolioAPIService;Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/WlUserPortfolioAPIService;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Lio/reactivex/Scheduler;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;)V", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/UserPortfolio;", "IsEnabledMessageCompanion", "()Lio/reactivex/Flowable;", "ColorUtilsCompanion", "Lio/reactivex/Completable;", "IsEnabledMessage", "()Lio/reactivex/Completable;", "FlutterError", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/UserPortfolioAPIService;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/WlUserPortfolioAPIService;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Lio/reactivex/Scheduler;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "Messages_gKt", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PortfolioRepositoryImpl implements PortfolioRepository {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private final IReporter ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final FirebaseRemoteConfig Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final UserPortfolioAPIService IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Scheduler FlutterError;
    private final CustomerCache IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final WlUserPortfolioAPIService ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i5;
        int i8 = ~(i7 | i2 | i3);
        int i9 = (~((~i3) | i2)) | (~(i2 | i5));
        int i10 = i2 + i5 + i4 + (32217706 * i) + (238734613 * i6);
        int i11 = i10 * i10;
        int i12 = (((-3446596) * i2) - 528416768) + (677943110 * i5) + (i8 * 1806788795) + ((-1806788795) * i7) + (1806788795 * i9) + ((-1810235392) * i4) + ((-154927104) * i) + ((-131989504) * i6) + ((-1876361216) * i11);
        int i13 = ((i2 * 1127137324) - 440746823) + (i5 * 1127135646) + (i8 * 839) + (i7 * (-839)) + (i9 * 839) + (i4 * 1127136485) + (i * 976419026) + (i6 * 1106960329) + (i11 * 279773184);
        if (i12 + (i13 * i13 * (-1943076864)) != 1) {
            return FlutterError(objArr);
        }
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i14 = 2 % 2;
        int i15 = Messages_gKt + 93;
        ToggleMessage = i15 % 128;
        int i16 = i15 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        UserPortfolio userPortfolio = (UserPortfolio) function1.invoke(obj);
        int i17 = Messages_gKt + 51;
        ToggleMessage = i17 % 128;
        int i18 = i17 % 2;
        return userPortfolio;
    }

    @Inject
    public PortfolioRepositoryImpl(UserPortfolioAPIService userPortfolioAPIService, WlUserPortfolioAPIService wlUserPortfolioAPIService, CustomerCache customerCache, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, IReporter iReporter, FirebaseRemoteConfig firebaseRemoteConfig) {
        Intrinsics.checkNotNullParameter(userPortfolioAPIService, "");
        Intrinsics.checkNotNullParameter(wlUserPortfolioAPIService, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        this.IsEnabledMessage = userPortfolioAPIService;
        this.ColorUtilsCompanion = wlUserPortfolioAPIService;
        this.IsEnabledMessageCompanion = customerCache;
        this.FlutterError = scheduler;
        this.ColorUtils = iReporter;
        this.Messages_gKt = firebaseRemoteConfig;
    }

    @Override // br.com.xpinc.mobile.commons.session.portfolio.provider.data.repository.PortfolioRepository
    public final Flowable<UserPortfolio> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Flowable<UserPortfolio> flowableAndThen = IsEnabledMessage().andThen(ColorUtilsCompanion());
            Intrinsics.checkNotNullExpressionValue(flowableAndThen, "");
            return flowableAndThen;
        }
        Intrinsics.checkNotNullExpressionValue(IsEnabledMessage().andThen(ColorUtilsCompanion()), "");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final UserPortfolio ColorUtils(WLMyPortfolioSummary wLMyPortfolioSummary) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(wLMyPortfolioSummary, "");
        UserPortfolio userPortfolio = wLMyPortfolioSummary.toUserPortfolio();
        int i4 = Messages_gKt + 77;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return userPortfolio;
    }

    private static final UserPortfolio ColorUtils(Function1 function1, Object obj) {
        UserPortfolio userPortfolio;
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            userPortfolio = (UserPortfolio) function1.invoke(obj);
            int i3 = 48 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            userPortfolio = (UserPortfolio) function1.invoke(obj);
        }
        int i4 = ToggleMessage + 113;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
        return userPortfolio;
    }

    private static final UserPortfolio IsEnabledMessage(UserPortfolioResponse userPortfolioResponse) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(userPortfolioResponse, "");
            userPortfolioResponse.toUserPortfolio();
            throw null;
        }
        Intrinsics.checkNotNullParameter(userPortfolioResponse, "");
        UserPortfolio userPortfolio = userPortfolioResponse.toUserPortfolio();
        int i3 = Messages_gKt + 87;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return userPortfolio;
        }
        throw null;
    }

    private final Flowable<UserPortfolio> ColorUtilsCompanion() {
        Flowable<UserPortfolio> flowable;
        int i = 2 % 2;
        int i2 = Messages_gKt + 3;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0 ? !(!StringsKt.isBlank(this.IsEnabledMessageCompanion.ColorUtilsCompanion())) : (!StringsKt.isBlank(this.IsEnabledMessageCompanion.ColorUtilsCompanion()))) {
            Flowable<UserPortfolio> flowableError = Flowable.error(new NoCustomerPortfolioException(null, 1, null));
            Intrinsics.checkNotNull(flowableError);
            return flowableError;
        }
        int i3 = Messages_gKt + 93;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            this.Messages_gKt.getBoolean("is_my_portfolio_summary_api_wl_enabled");
            throw null;
        }
        if (this.Messages_gKt.getBoolean("is_my_portfolio_summary_api_wl_enabled")) {
            Single<WLMyPortfolioSummary> singleColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(this.Messages_gKt.getBoolean("investments_portfolio_get_risk_data"));
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.session.portfolio.provider.data.repository.PortfolioRepositoryImpl$$ExternalSyntheticLambda0
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 45;
                    FlutterError = i5 % 128;
                    WLMyPortfolioSummary wLMyPortfolioSummary = (WLMyPortfolioSummary) obj;
                    Object[] objArr = new Object[1];
                    if (i5 % 2 != 0) {
                        objArr[0] = wLMyPortfolioSummary;
                        throw null;
                    }
                    objArr[0] = wLMyPortfolioSummary;
                    UserPortfolio userPortfolio = (UserPortfolio) PortfolioRepositoryImpl.ColorUtilsCompanion(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 2028370685, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -2028370685, objArr, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
                    int i6 = IsEnabledMessageCompanion + 107;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                    return userPortfolio;
                }
            };
            flowable = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.mobile.commons.session.portfolio.provider.data.repository.PortfolioRepositoryImpl$$ExternalSyntheticLambda1
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 83;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    UserPortfolio userPortfolioIsEnabledMessageCompanion = PortfolioRepositoryImpl.IsEnabledMessageCompanion(function1, obj);
                    int i7 = FlutterError + 13;
                    ColorUtils = i7 % 128;
                    int i8 = i7 % 2;
                    return userPortfolioIsEnabledMessageCompanion;
                }
            }).toFlowable();
        } else {
            Single<UserPortfolioResponse> singleFlutterError = this.IsEnabledMessage.FlutterError();
            final Function1 function12 = new Function1() { // from class: br.com.xpinc.mobile.commons.session.portfolio.provider.data.repository.PortfolioRepositoryImpl$$ExternalSyntheticLambda2
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 49;
                    IsEnabledMessageCompanion = i5 % 128;
                    Object obj2 = null;
                    UserPortfolioResponse userPortfolioResponse = (UserPortfolioResponse) obj;
                    if (i5 % 2 != 0) {
                        PortfolioRepositoryImpl.FlutterError(userPortfolioResponse);
                        obj2.hashCode();
                        throw null;
                    }
                    UserPortfolio userPortfolioFlutterError = PortfolioRepositoryImpl.FlutterError(userPortfolioResponse);
                    int i6 = FlutterError + 25;
                    IsEnabledMessageCompanion = i6 % 128;
                    if (i6 % 2 == 0) {
                        return userPortfolioFlutterError;
                    }
                    obj2.hashCode();
                    throw null;
                }
            };
            flowable = singleFlutterError.map(new Function() { // from class: br.com.xpinc.mobile.commons.session.portfolio.provider.data.repository.PortfolioRepositoryImpl$$ExternalSyntheticLambda3
                private static int ColorUtils = 1;
                private static int ColorUtilsCompanion;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 101;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    UserPortfolio userPortfolioIsEnabledMessage = PortfolioRepositoryImpl.IsEnabledMessage(function12, obj);
                    int i7 = ColorUtils + 103;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    return userPortfolioIsEnabledMessage;
                }
            }).toFlowable();
        }
        Intrinsics.checkNotNull(flowable);
        return flowable;
    }

    @Override // br.com.xpinc.mobile.commons.session.portfolio.provider.data.repository.PortfolioRepository
    public final Completable IsEnabledMessage() {
        Completable completableIgnoreElement;
        int i = 2 % 2;
        if (!(!StringsKt.isBlank(this.IsEnabledMessageCompanion.ColorUtilsCompanion()))) {
            Completable completableError = Completable.error(new NoCustomerPortfolioException(null, 1, null));
            Intrinsics.checkNotNull(completableError);
            return completableError;
        }
        if (!(!this.Messages_gKt.getBoolean("is_my_portfolio_summary_api_wl_enabled"))) {
            int i2 = Messages_gKt + 3;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            completableIgnoreElement = this.ColorUtilsCompanion.ColorUtilsCompanion(this.Messages_gKt.getBoolean("investments_portfolio_get_risk_data")).observeOn(this.FlutterError).ignoreElement();
            int i4 = ToggleMessage + 33;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        } else {
            completableIgnoreElement = this.IsEnabledMessage.FlutterError().observeOn(this.FlutterError).ignoreElement();
        }
        Intrinsics.checkNotNull(completableIgnoreElement);
        return completableIgnoreElement;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/repository/PortfolioRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        WLMyPortfolioSummary wLMyPortfolioSummary = (WLMyPortfolioSummary) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        UserPortfolio userPortfolioColorUtils = ColorUtils(wLMyPortfolioSummary);
        int i4 = ToggleMessage + 57;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return userPortfolioColorUtils;
        }
        throw null;
    }

    private static final UserPortfolio ColorUtilsCompanion(Function1 function1, Object obj) {
        return (UserPortfolio) ColorUtilsCompanion(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 2074283528, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -2074283527, new Object[]{function1, obj}, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    static {
        int i = WakelockPlusApi + 119;
        ToggleMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ UserPortfolio FlutterError(WLMyPortfolioSummary wLMyPortfolioSummary) {
        return (UserPortfolio) ColorUtilsCompanion(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 2028370685, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -2028370685, new Object[]{wLMyPortfolioSummary}, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
    }

    public static /* synthetic */ UserPortfolio IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 89;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        UserPortfolio userPortfolio = (UserPortfolio) ColorUtilsCompanion(DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), 2074283528, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils(), -2074283527, new Object[]{function1, obj}, DaggerAppComponent.RedemptionFlowActivitySubcomponentImpl.ValuePickerFragmentSubcomponentImpl.ColorUtils());
        int i3 = Messages_gKt + 109;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return userPortfolio;
    }

    public static /* synthetic */ UserPortfolio IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        UserPortfolio userPortfolioColorUtils = ColorUtils(function1, obj);
        int i4 = ToggleMessage + 11;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return userPortfolioColorUtils;
    }

    public static /* synthetic */ UserPortfolio FlutterError(UserPortfolioResponse userPortfolioResponse) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(userPortfolioResponse);
        }
        IsEnabledMessage(userPortfolioResponse);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
