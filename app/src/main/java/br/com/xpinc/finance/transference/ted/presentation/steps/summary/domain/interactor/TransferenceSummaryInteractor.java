package br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.interactor;

import br.com.xp.repository.BuildConfig;
import br.com.xpinc.finance.extensions.FinanceDateExtKt;
import br.com.xpinc.finance.transference.service.model.AccountDetailsResponse;
import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Request;
import br.com.xpinc.finance.transference.ted.data.repository.ITransferenceUsingAgencyAndAccountRepository;
import br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder;
import br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.model.TransferenceSummary;
import br.com.xpinc.financecomponenents.patterns.IDateHelper;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0019R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001eR\u0014\u0010\u001c\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001fR\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010 "}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/interactor/TransferenceSummaryInteractor;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/interactor/ITransferenceSummaryInteractor;", "Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;", "p1", "", "p2", "Lbr/com/xpinc/finance/transference/ted/data/repository/ITransferenceUsingAgencyAndAccountRepository;", "p3", "", "p4", "<init>", "(Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;Ljava/lang/String;Lbr/com/xpinc/finance/transference/ted/data/repository/ITransferenceUsingAgencyAndAccountRepository;Z)V", "Lio/reactivex/Completable;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lio/reactivex/Completable;", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/model/TransferenceSummary;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/service/model/AccountDetailsResponse;", "", "FlutterError", "(Lbr/com/xpinc/finance/transference/service/model/AccountDetailsResponse;)V", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/model/TransferenceSummary;", "IsEnabledMessage", "Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "ColorUtils", "Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;", "Ljava/lang/String;", "Lbr/com/xpinc/finance/transference/ted/data/repository/ITransferenceUsingAgencyAndAccountRepository;", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferenceSummaryInteractor implements ITransferenceSummaryInteractor {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IDateHelper IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ITransferenceUsingAgencyAndAccountRepository ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ITransferenceUsingAgencyAndAccountBuilder FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i5;
        int i9 = (~(i7 | i8)) | (~(i8 | i));
        int i10 = ~i;
        int i11 = i9 | (~(i10 | i6 | i5));
        int i12 = i6 | i5;
        int i13 = i10 | i12;
        int i14 = (~(i | i6)) | (~i12);
        int i15 = i6 + i5 + i3 + (1068639271 * i2) + ((-1919980423) * i4);
        int i16 = i15 * i15;
        int i17 = ((i6 * 1648758371) - 594280448) + (1648758371 * i5) + (i11 * (-226102882)) + ((-226102882) * i13) + (226102882 * i14) + (1422655488 * i3) + ((-1693188096) * i2) + (611057664 * i4) + ((-810221568) * i16);
        int i18 = (i6 * 982247175) + 1844138806 + (i5 * 982247175) + (i11 * (-762)) + (i13 * (-762)) + (i14 * 762) + (i3 * 982246413) + (i2 * 1533776379) + (i4 * 1016546853) + (i16 * (-1070530560));
        int i19 = i17 + (i18 * i18 * 1708326912);
        return i19 != 1 ? i19 != 2 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr) : ColorUtils(objArr);
    }

    @Inject
    public TransferenceSummaryInteractor(ITransferenceUsingAgencyAndAccountBuilder iTransferenceUsingAgencyAndAccountBuilder, IDateHelper iDateHelper, String str, ITransferenceUsingAgencyAndAccountRepository iTransferenceUsingAgencyAndAccountRepository, boolean z) {
        Intrinsics.checkNotNullParameter(iTransferenceUsingAgencyAndAccountBuilder, "");
        Intrinsics.checkNotNullParameter(iDateHelper, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(iTransferenceUsingAgencyAndAccountRepository, "");
        this.FlutterError = iTransferenceUsingAgencyAndAccountBuilder;
        this.IsEnabledMessageCompanion = iDateHelper;
        this.IsEnabledMessage = str;
        this.ColorUtils = iTransferenceUsingAgencyAndAccountRepository;
        this.ColorUtilsCompanion = z;
    }

    public static final /* synthetic */ void ColorUtilsCompanion(TransferenceSummaryInteractor transferenceSummaryInteractor, AccountDetailsResponse accountDetailsResponse) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        transferenceSummaryInteractor.FlutterError(accountDetailsResponse);
        int i4 = WakelockPlusApi + 83;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.interactor.ITransferenceSummaryInteractor
    public final Completable ColorUtilsCompanion(final String p0) {
        int i = 2 % 2;
        Completable completableFromCallable = Completable.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.interactor.TransferenceSummaryInteractor$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 103;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    TransferenceSummaryInteractor.ColorUtilsCompanion(this.ColorUtils, p0);
                    throw null;
                }
                Object objColorUtilsCompanion = TransferenceSummaryInteractor.ColorUtilsCompanion(this.ColorUtils, p0);
                int i4 = IsEnabledMessageCompanion + 53;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return objColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFromCallable, "");
        int i2 = WakelockPlusApi + 55;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return completableFromCallable;
        }
        throw null;
    }

    private static final Object IsEnabledMessageCompanion(TransferenceSummaryInteractor transferenceSummaryInteractor, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferenceSummaryInteractor, "");
        ITransferenceUsingAgencyAndAccountBuilder iTransferenceUsingAgencyAndAccountBuilderIsEnabledMessageCompanion = transferenceSummaryInteractor.FlutterError.IsEnabledMessageCompanion(str);
        int i4 = WakelockPlusApiCompanion + 47;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return iTransferenceUsingAgencyAndAccountBuilderIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static final SingleSource ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = WakelockPlusApiCompanion + 107;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return singleSource;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.interactor.ITransferenceSummaryInteractor
    public final Single<TransferenceSummary> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Single singleJust = Single.just(Boolean.valueOf(this.ColorUtilsCompanion));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.interactor.TransferenceSummaryInteractor$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 95;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtils = TransferenceSummaryInteractor.ColorUtils(this.IsEnabledMessage, (Boolean) obj);
                if (i4 == 0) {
                    int i5 = 53 / 0;
                }
                return singleSourceColorUtils;
            }
        };
        Single<TransferenceSummary> singleFlatMap = singleJust.flatMap(new Function() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.interactor.TransferenceSummaryInteractor$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 121;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtils = TransferenceSummaryInteractor.ColorUtils(function1, obj);
                int i5 = IsEnabledMessage + 29;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 20 / 0;
                }
                return singleSourceColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = WakelockPlusApi + 45;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleFlatMap;
    }

    private static final SingleSource ColorUtilsCompanion(final TransferenceSummaryInteractor transferenceSummaryInteractor, Boolean bool) {
        Single singleJust;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferenceSummaryInteractor, "");
        Intrinsics.checkNotNullParameter(bool, "");
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            Single<AccountDetailsResponse> singleColorUtilsCompanion = transferenceSummaryInteractor.ColorUtils.ColorUtilsCompanion();
            final TransferenceSummaryInteractor$buildUI$1$1 transferenceSummaryInteractor$buildUI$1$1 = new TransferenceSummaryInteractor$buildUI$1$1(transferenceSummaryInteractor);
            Single<AccountDetailsResponse> singleDoOnSuccess = singleColorUtilsCompanion.doOnSuccess(new Consumer() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.interactor.TransferenceSummaryInteractor$$ExternalSyntheticLambda1
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 111;
                    FlutterError = i5 % 128;
                    if (i5 % 2 == 0) {
                        TransferenceSummaryInteractor.ColorUtils(new Object[]{transferenceSummaryInteractor$buildUI$1$1, obj}, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1637790196, -1637790195);
                    } else {
                        TransferenceSummaryInteractor.ColorUtils(new Object[]{transferenceSummaryInteractor$buildUI$1$1, obj}, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1637790196, -1637790195);
                        throw null;
                    }
                }
            });
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.interactor.TransferenceSummaryInteractor$$ExternalSyntheticLambda2
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 35;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    TransferenceSummary transferenceSummaryFlutterError = TransferenceSummaryInteractor.FlutterError(this.ColorUtilsCompanion, (AccountDetailsResponse) obj);
                    int i7 = IsEnabledMessage + 63;
                    IsEnabledMessageCompanion = i7 % 128;
                    if (i7 % 2 != 0) {
                        return transferenceSummaryFlutterError;
                    }
                    throw null;
                }
            };
            singleJust = singleDoOnSuccess.map(new Function() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.interactor.TransferenceSummaryInteractor$$ExternalSyntheticLambda3
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    TransferenceSummary transferenceSummary;
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 97;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        transferenceSummary = (TransferenceSummary) TransferenceSummaryInteractor.ColorUtils(new Object[]{function1, obj}, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 379340964, -379340962);
                        int i6 = 52 / 0;
                    } else {
                        transferenceSummary = (TransferenceSummary) TransferenceSummaryInteractor.ColorUtils(new Object[]{function1, obj}, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 379340964, -379340962);
                    }
                    int i7 = IsEnabledMessageCompanion + 45;
                    ColorUtilsCompanion = i7 % 128;
                    if (i7 % 2 == 0) {
                        int i8 = 53 / 0;
                    }
                    return transferenceSummary;
                }
            });
        } else {
            if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
                throw new NoWhenBranchMatchedException();
            }
            int i4 = WakelockPlusApi + 105;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                Single.just(transferenceSummaryInteractor.FlutterError());
                throw null;
            }
            singleJust = Single.just(transferenceSummaryInteractor.FlutterError());
        }
        return singleJust;
    }

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApi + 95;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final TransferenceSummary IsEnabledMessageCompanion(TransferenceSummaryInteractor transferenceSummaryInteractor, AccountDetailsResponse accountDetailsResponse) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(transferenceSummaryInteractor, "");
            Intrinsics.checkNotNullParameter(accountDetailsResponse, "");
            return transferenceSummaryInteractor.FlutterError();
        }
        Intrinsics.checkNotNullParameter(transferenceSummaryInteractor, "");
        Intrinsics.checkNotNullParameter(accountDetailsResponse, "");
        transferenceSummaryInteractor.FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        TransferenceSummary transferenceSummary = (TransferenceSummary) function1.invoke(obj);
        int i4 = WakelockPlusApi + 11;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 67 / 0;
        }
        return transferenceSummary;
    }

    private final void FlutterError(AccountDetailsResponse p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.FlutterError.Messages_gKt(p0.getPersonalInformation().getName()).IsEnabledMessage(p0.getPersonalInformation().getDocument());
            int i3 = 56 / 0;
        } else {
            this.FlutterError.Messages_gKt(p0.getPersonalInformation().getName()).IsEnabledMessage(p0.getPersonalInformation().getDocument());
        }
        int i4 = WakelockPlusApi + 89;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final TransferenceSummary FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        TransferenceUsingAgencyAndAccountV2Request transferenceUsingAgencyAndAccountV2RequestColorUtils = this.FlutterError.ColorUtils();
        String name = transferenceUsingAgencyAndAccountV2RequestColorUtils.getBeneficiary().getName();
        String document = transferenceUsingAgencyAndAccountV2RequestColorUtils.getBeneficiary().getDocument();
        String strFlutterError = this.FlutterError.FlutterError();
        String agencyCode = transferenceUsingAgencyAndAccountV2RequestColorUtils.getBeneficiary().getAgencyCode();
        String account = transferenceUsingAgencyAndAccountV2RequestColorUtils.getBeneficiary().getAccount();
        String schedulingDate = transferenceUsingAgencyAndAccountV2RequestColorUtils.getSchedulingDate();
        if (schedulingDate == null) {
            int i4 = WakelockPlusApiCompanion + 121;
            WakelockPlusApi = i4 % 128;
            schedulingDate = FinanceDateExtKt.ColorUtilsCompanion((i4 % 2 != 0 ? this.IsEnabledMessageCompanion : this.IsEnabledMessageCompanion).ColorUtilsCompanion(), null, "dd/MM/yyyy", null, 5);
        }
        TransferenceSummary transferenceSummary = new TransferenceSummary(name, strFlutterError, document, agencyCode, account, transferenceUsingAgencyAndAccountV2RequestColorUtils.getAmount(), schedulingDate, this.IsEnabledMessage, this.FlutterError.IsEnabledMessageCompanion());
        int i5 = WakelockPlusApi + 11;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 21 / 0;
        }
        return transferenceSummary;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (TransferenceSummary) ColorUtils(new Object[]{function1, obj}, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1959283717, -1959283717);
        }
        Object[] objArr2 = {function1, obj};
        int i3 = 61 / 0;
        return (TransferenceSummary) ColorUtils(objArr2, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1959283717, -1959283717);
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        int i4 = WakelockPlusApiCompanion + 85;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final TransferenceSummary FlutterError(Function1 function1, Object obj) {
        return (TransferenceSummary) ColorUtils(new Object[]{function1, obj}, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 1959283717, -1959283717);
    }

    public static /* synthetic */ SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceToggleMessage = ToggleMessage(function1, obj);
        int i4 = WakelockPlusApi + 105;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceToggleMessage;
    }

    public static /* synthetic */ TransferenceSummary FlutterError(TransferenceSummaryInteractor transferenceSummaryInteractor, AccountDetailsResponse accountDetailsResponse) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(transferenceSummaryInteractor, accountDetailsResponse);
        }
        IsEnabledMessageCompanion(transferenceSummaryInteractor, accountDetailsResponse);
        throw null;
    }

    public static /* synthetic */ TransferenceSummary IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return (TransferenceSummary) ColorUtils(new Object[]{function1, obj}, BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), BuildConfig.ColorUtilsCompanion(), 379340964, -379340962);
    }

    public static /* synthetic */ SingleSource ColorUtils(TransferenceSummaryInteractor transferenceSummaryInteractor, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(transferenceSummaryInteractor, bool);
        int i4 = WakelockPlusApiCompanion + 9;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceColorUtilsCompanion;
    }

    public static /* synthetic */ Object ColorUtilsCompanion(TransferenceSummaryInteractor transferenceSummaryInteractor, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 13;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessageCompanion = IsEnabledMessageCompanion(transferenceSummaryInteractor, str);
        int i4 = WakelockPlusApiCompanion + 51;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return objIsEnabledMessageCompanion;
        }
        throw null;
    }
}
