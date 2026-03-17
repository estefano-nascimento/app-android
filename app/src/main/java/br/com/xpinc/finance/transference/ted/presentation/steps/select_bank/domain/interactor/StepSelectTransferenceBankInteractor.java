package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor;

import br.com.xpinc.finance.transference.service.model.TEDBanksResponse;
import br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.data.repository.IStepSelectTransferenceBankRepository;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankListable;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankOption;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.List;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0010\u0010\u0013J#\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\r2\u0006\u0010\u0003\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R&\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000e\u0010\u001c"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/interactor/StepSelectTransferenceBankInteractor;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/interactor/IStepSelectTransferenceBankInteractor;", "Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/transference/service/model/TEDBanksResponse;", "", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankListable;", "p1", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/data/repository/IStepSelectTransferenceBankRepository;", "p2", "<init>", "(Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;Lbr/com/xpinc/financecomponenents/patterns/IMapper;Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/data/repository/IStepSelectTransferenceBankRepository;)V", "Lio/reactivex/Single;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankOption;", "Lio/reactivex/Completable;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankOption;)Lio/reactivex/Completable;", "Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterResultVO;", "ColorUtils", "(Lbr/com/xpinc/mobile/filters/simple/SomaXpSimpleFilterResultVO;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "FlutterError", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/data/repository/IStepSelectTransferenceBankRepository;", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepSelectTransferenceBankInteractor implements IStepSelectTransferenceBankInteractor {
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IMapper<TEDBanksResponse, List<BankListable>> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public List<? extends BankListable> IsEnabledMessageCompanion;
    private final IStepSelectTransferenceBankRepository FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ITransferenceUsingAgencyAndAccountBuilder IsEnabledMessage;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i2;
        int i8 = ~i6;
        int i9 = (~(i7 | i8)) | (~(i7 | i3)) | (~(i8 | i3));
        int i10 = ~i3;
        int i11 = (~(i10 | i2)) | (~(i8 | i2));
        int i12 = ~(i8 | i7 | i10);
        int i13 = i3 + i2 + i + ((-2109949842) * i5) + (2078889904 * i4);
        int i14 = i13 * i13;
        int i15 = ((-1963971821) * i3) + 932184064 + (61854959 * i2) + (1134570258 * i9) + (i11 * (-1134570258)) + ((-1134570258) * i12) + (1196425216 * i) + (610271232 * i5) + (922746880 * i4) + (671350784 * i14);
        int i16 = (i3 * (-573803825)) + 196542130 + (i2 * (-573802789)) + (i9 * AppToAppConstants.ERROR_AUTH_CODE_EXPIRED) + (i11 * 518) + (i12 * 518) + (i * (-573803307)) + (i5 * (-843101306)) + (i4 * (-1524517520)) + (i14 * 458489856);
        int i17 = i15 + (i16 * i16 * 64749568);
        if (i17 == 1) {
            Function1 function1 = (Function1) objArr[0];
            Object obj = objArr[1];
            int i18 = 2 % 2;
            int i19 = IsEnabledMessage + 11;
            WakelockPlusApiCompanion = i19 % 128;
            int i20 = i19 % 2;
            List listIsEnabledMessage = IsEnabledMessage(function1, obj);
            int i21 = WakelockPlusApiCompanion + 37;
            IsEnabledMessage = i21 % 128;
            int i22 = i21 % 2;
            return listIsEnabledMessage;
        }
        if (i17 != 2) {
            return ColorUtilsCompanion(objArr);
        }
        StepSelectTransferenceBankInteractor stepSelectTransferenceBankInteractor = (StepSelectTransferenceBankInteractor) objArr[0];
        List<? extends BankListable> list = (List) objArr[1];
        int i23 = 2 % 2;
        int i24 = IsEnabledMessage + 33;
        WakelockPlusApiCompanion = i24 % 128;
        int i25 = i24 % 2;
        Intrinsics.checkNotNullParameter(stepSelectTransferenceBankInteractor, "");
        stepSelectTransferenceBankInteractor.IsEnabledMessageCompanion = list;
        Unit unit = Unit.INSTANCE;
        int i26 = WakelockPlusApiCompanion + 77;
        IsEnabledMessage = i26 % 128;
        int i27 = i26 % 2;
        return unit;
    }

    @Inject
    public StepSelectTransferenceBankInteractor(ITransferenceUsingAgencyAndAccountBuilder iTransferenceUsingAgencyAndAccountBuilder, IMapper<TEDBanksResponse, List<BankListable>> iMapper, IStepSelectTransferenceBankRepository iStepSelectTransferenceBankRepository) {
        Intrinsics.checkNotNullParameter(iTransferenceUsingAgencyAndAccountBuilder, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(iStepSelectTransferenceBankRepository, "");
        this.IsEnabledMessage = iTransferenceUsingAgencyAndAccountBuilder;
        this.ColorUtilsCompanion = iMapper;
        this.FlutterError = iStepSelectTransferenceBankRepository;
        this.IsEnabledMessageCompanion = CollectionsKt.emptyList();
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StepSelectTransferenceBankInteractor stepSelectTransferenceBankInteractor = (StepSelectTransferenceBankInteractor) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepSelectTransferenceBankInteractor, "");
            return stepSelectTransferenceBankInteractor.IsEnabledMessageCompanion;
        }
        Intrinsics.checkNotNullParameter(stepSelectTransferenceBankInteractor, "");
        List<? extends BankListable> list = stepSelectTransferenceBankInteractor.IsEnabledMessageCompanion;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor.IStepSelectTransferenceBankInteractor
    public final Single<List<BankListable>> ColorUtilsCompanion() {
        int i = 2 % 2;
        Single<List<BankListable>> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor.StepSelectTransferenceBankInteractor$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 15;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                List listFlutterError = StepSelectTransferenceBankInteractor.FlutterError(this.ColorUtilsCompanion);
                int i5 = ColorUtils + 55;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return listFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = WakelockPlusApiCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return singleFromCallable;
    }

    private static final List IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanion + 43;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor.IStepSelectTransferenceBankInteractor
    public final Single<List<BankListable>> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Single<TEDBanksResponse> singleColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion();
        final StepSelectTransferenceBankInteractor$getBankList$1 stepSelectTransferenceBankInteractor$getBankList$1 = new StepSelectTransferenceBankInteractor$getBankList$1(this.ColorUtilsCompanion);
        Single<R> map = singleColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor.StepSelectTransferenceBankInteractor$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                List list;
                int i2 = 2 % 2;
                int i3 = FlutterError + 9;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {stepSelectTransferenceBankInteractor$getBankList$1, obj};
                    list = (List) StepSelectTransferenceBankInteractor.IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), -1961929542, 1961929543, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), objArr);
                    int i4 = 47 / 0;
                } else {
                    Object[] objArr2 = {stepSelectTransferenceBankInteractor$getBankList$1, obj};
                    list = (List) StepSelectTransferenceBankInteractor.IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), -1961929542, 1961929543, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), objArr2);
                }
                int i5 = FlutterError + 53;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return list;
                }
                throw null;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor.StepSelectTransferenceBankInteractor$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 87;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StepSelectTransferenceBankInteractor.ColorUtilsCompanion(this.ColorUtils, (List) obj);
                int i5 = ColorUtilsCompanion + 99;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        };
        Single<List<BankListable>> singleDoOnSuccess = map.doOnSuccess(new Consumer() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor.StepSelectTransferenceBankInteractor$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 25;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    StepSelectTransferenceBankInteractor.FlutterError(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                StepSelectTransferenceBankInteractor.FlutterError(function1, obj);
                int i4 = IsEnabledMessageCompanion + 77;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 42 / 0;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDoOnSuccess, "");
        int i2 = IsEnabledMessage + 49;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 71 / 0;
        }
        return singleDoOnSuccess;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor.IStepSelectTransferenceBankInteractor
    public final Completable IsEnabledMessageCompanion(final BankOption p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableFromCallable = Completable.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor.StepSelectTransferenceBankInteractor$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 87;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object objColorUtils = StepSelectTransferenceBankInteractor.ColorUtils(this.ColorUtils, p0);
                int i5 = ColorUtilsCompanion + 47;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return objColorUtils;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFromCallable, "");
        int i2 = IsEnabledMessage + 65;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return completableFromCallable;
    }

    private static final Object ColorUtilsCompanion(StepSelectTransferenceBankInteractor stepSelectTransferenceBankInteractor, BankOption bankOption) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepSelectTransferenceBankInteractor, "");
        Intrinsics.checkNotNullParameter(bankOption, "");
        ITransferenceUsingAgencyAndAccountBuilder iTransferenceUsingAgencyAndAccountBuilderColorUtilsCompanion = stepSelectTransferenceBankInteractor.IsEnabledMessage.IsEnabledMessage(Long.parseLong(bankOption.getBankCode())).ColorUtilsCompanion(bankOption.getName());
        int i4 = WakelockPlusApiCompanion + 43;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iTransferenceUsingAgencyAndAccountBuilderColorUtilsCompanion;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor.IStepSelectTransferenceBankInteractor
    public final Single<List<BankListable>> ColorUtils(final SomaXpSimpleFilterResultVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<List<BankListable>> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor.StepSelectTransferenceBankInteractor$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 11;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StepSelectTransferenceBankInteractor stepSelectTransferenceBankInteractor = this.IsEnabledMessage;
                if (i4 != 0) {
                    return StepSelectTransferenceBankInteractor.IsEnabledMessageCompanion(stepSelectTransferenceBankInteractor, p0);
                }
                StepSelectTransferenceBankInteractor.IsEnabledMessageCompanion(stepSelectTransferenceBankInteractor, p0);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = WakelockPlusApiCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return singleFromCallable;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0067 A[PHI: r3 r5
      0x0067: PHI (r3v6 java.lang.Object) = (r3v5 java.lang.Object), (r3v8 java.lang.Object) binds: [B:13:0x0065, B:10:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x0067: PHI (r5v7 java.lang.String) = (r5v6 java.lang.String), (r5v15 java.lang.String) binds: [B:13:0x0065, B:10:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.util.List FlutterError(br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor.StepSelectTransferenceBankInteractor r8, br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            java.util.List<? extends br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankListable> r8 = r8.IsEnabledMessageCompanion
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r8 = r8.iterator()
        L1a:
            boolean r3 = r8.hasNext()
            r4 = 1
            r3 = r3 ^ r4
            if (r3 == 0) goto L25
            java.util.List r2 = (java.util.List) r2
            return r2
        L25:
            int r3 = br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor.StepSelectTransferenceBankInteractor.WakelockPlusApiCompanion
            int r3 = r3 + 37
            int r5 = r3 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor.StepSelectTransferenceBankInteractor.IsEnabledMessage = r5
            int r3 = r3 % r0
            if (r3 == 0) goto L4e
            java.lang.Object r3 = r8.next()
            r5 = r3
            br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankListable r5 = (br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankListable) r5
            java.lang.String r5 = r5.getName()
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            java.lang.String r5 = br.com.xpinc.finance.extensions.FinanceStringExtKt.FlutterError(r5)
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            java.lang.String r6 = r9.getQuery()
            r7 = 72
            int r7 = r7 / 0
            if (r6 != 0) goto L68
            goto L67
        L4e:
            java.lang.Object r3 = r8.next()
            r5 = r3
            br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankListable r5 = (br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankListable) r5
            java.lang.String r5 = r5.getName()
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            java.lang.String r5 = br.com.xpinc.finance.extensions.FinanceStringExtKt.FlutterError(r5)
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            java.lang.String r6 = r9.getQuery()
            if (r6 != 0) goto L68
        L67:
            r6 = r1
        L68:
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            java.lang.String r6 = br.com.xpinc.finance.extensions.FinanceStringExtKt.FlutterError(r6)
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            boolean r4 = kotlin.text.StringsKt.contains(r5, r6, r4)
            if (r4 == 0) goto L1a
            int r4 = br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor.StepSelectTransferenceBankInteractor.IsEnabledMessage
            int r4 = r4 + 103
            int r5 = r4 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor.StepSelectTransferenceBankInteractor.WakelockPlusApiCompanion = r5
            int r4 = r4 % r0
            r2.add(r3)
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor.StepSelectTransferenceBankInteractor.FlutterError(br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor.StepSelectTransferenceBankInteractor, br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO):java.util.List");
    }

    private static final List ColorUtilsCompanion(StepSelectTransferenceBankInteractor stepSelectTransferenceBankInteractor) {
        Object[] objArr = {stepSelectTransferenceBankInteractor};
        return (List) IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), 1368115113, -1368115113, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), objArr);
    }

    private static final Unit FlutterError(StepSelectTransferenceBankInteractor stepSelectTransferenceBankInteractor, List list) {
        Object[] objArr = {stepSelectTransferenceBankInteractor, list};
        return (Unit) IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), 809703826, -809703824, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), objArr);
    }

    public static /* synthetic */ List ColorUtilsCompanion(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        return (List) IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), -1961929542, 1961929543, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), objArr);
    }

    public static /* synthetic */ Object ColorUtils(StepSelectTransferenceBankInteractor stepSelectTransferenceBankInteractor, BankOption bankOption) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtilsCompanion = ColorUtilsCompanion(stepSelectTransferenceBankInteractor, bankOption);
        int i4 = IsEnabledMessage + 49;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objColorUtilsCompanion;
    }

    public static /* synthetic */ List FlutterError(StepSelectTransferenceBankInteractor stepSelectTransferenceBankInteractor) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = ErrorTypeConstructor.ColorUtils();
        List list = (List) IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), 1368115113, -1368115113, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), iColorUtils, new Object[]{stepSelectTransferenceBankInteractor});
        int i4 = WakelockPlusApiCompanion + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
        return list;
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(StepSelectTransferenceBankInteractor stepSelectTransferenceBankInteractor, SomaXpSimpleFilterResultVO somaXpSimpleFilterResultVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List listFlutterError = FlutterError(stepSelectTransferenceBankInteractor, somaXpSimpleFilterResultVO);
        int i4 = WakelockPlusApiCompanion + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return listFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StepSelectTransferenceBankInteractor stepSelectTransferenceBankInteractor, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Object[] objArr = {stepSelectTransferenceBankInteractor, list};
            return (Unit) IsEnabledMessageCompanion(ErrorTypeConstructor.ColorUtils(), 809703826, -809703824, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), objArr);
        }
        int iColorUtils = ErrorTypeConstructor.ColorUtils();
        throw null;
    }
}
