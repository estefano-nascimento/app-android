package br.com.xpinc.finance.activation.termsandcondition.domain;

import br.com.xpinc.finance.activation.termsandcondition.domain.model.DigitalAccountActivationAuthType;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAction;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAndCondition;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.TermAndConditionContent;
import br.com.xpinc.finance.activation.termsandcondition.domain.usecase.IActivateDigitalAccountV1UseCase;
import br.com.xpinc.finance.activation.termsandcondition.domain.usecase.IActivateDigitalAccountV2UseCase;
import br.com.xpinc.finance.activation.termsandcondition.domain.usecase.IDigitalActivationTermsAndConditionsUseCase;
import br.com.xpinc.financecomponenents.otp.IRxOtpStopWatch;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda41;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00102\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00170\u00102\b\u0010\u0003\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0013\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0010H\u0016¢\u0006\u0004\b\u001f\u0010\u0014R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010 R\u0014\u0010\u001f\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010!R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\"R\u0014\u0010\u001b\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010#"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/domain/DigitalAccountTermsAndConditionsInteractor;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/IDigitalAccountTermsAndConditionsInteractor;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/IActivateDigitalAccountV1UseCase;", "p0", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/IActivateDigitalAccountV2UseCase;", "p1", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/IDigitalActivationTermsAndConditionsUseCase;", "p2", "Lbr/com/xpinc/financecomponenents/otp/IRxOtpStopWatch;", "p3", "<init>", "(Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/IActivateDigitalAccountV1UseCase;Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/IActivateDigitalAccountV2UseCase;Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/IDigitalActivationTermsAndConditionsUseCase;Lbr/com/xpinc/financecomponenents/otp/IRxOtpStopWatch;)V", "", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAction;", "ColorUtils", "(Ljava/lang/String;)Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAction;", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndCondition;", "IsEnabledMessage", "()Lio/reactivex/Single;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndConditionContent;", "(Ljava/lang/String;)Lio/reactivex/Single;", "", "Lio/reactivex/Completable;", "ColorUtilsCompanion", "(Z)Lio/reactivex/Completable;", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Completable;", "(Ljava/lang/Boolean;)Lio/reactivex/Single;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/DigitalAccountActivationAuthType;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/IActivateDigitalAccountV1UseCase;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/IActivateDigitalAccountV2UseCase;", "Lbr/com/xpinc/finance/activation/termsandcondition/domain/usecase/IDigitalActivationTermsAndConditionsUseCase;", "Lbr/com/xpinc/financecomponenents/otp/IRxOtpStopWatch;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountTermsAndConditionsInteractor implements IDigitalAccountTermsAndConditionsInteractor {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IActivateDigitalAccountV1UseCase IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IRxOtpStopWatch FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IActivateDigitalAccountV2UseCase IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IDigitalActivationTermsAndConditionsUseCase ColorUtilsCompanion;

    public static /* synthetic */ Object FlutterError(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~(i7 | i6);
        int i9 = ~i6;
        int i10 = i8 | (~(i9 | i4));
        int i11 = ~(i9 | i3);
        int i12 = i10 | i11;
        int i13 = ~i4;
        int i14 = i11 | (~(i13 | i3));
        int i15 = (~(i6 | i7 | i13)) | (~(i13 | i9 | i3));
        int i16 = i4 + i3 + i5 + ((-1369571145) * i2) + ((-720088171) * i);
        int i17 = i16 * i16;
        int i18 = (((-954023988) * i4) - 252706816) + ((-260227018) * i3) + ((-346898485) * i12) + (i14 * 346898485) + (346898485 * i15) + ((-607125504) * i5) + (565182464 * i2) + (1611661312 * i) + ((-409206784) * i17);
        int i19 = ((i4 * (-1931095572)) - 2087550970) + (i3 * (-1931094842)) + (i12 * (-365)) + (i14 * 365) + (i15 * 365) + (i5 * (-1931095207)) + (i2 * (-789048161)) + (i * 356376013) + (i17 * 423362560);
        int i20 = i18 + (i19 * i19 * (-1901854720));
        return i20 != 1 ? i20 != 2 ? FlutterError(objArr) : ColorUtilsCompanion(objArr) : ColorUtils(objArr);
    }

    @Inject
    public DigitalAccountTermsAndConditionsInteractor(IActivateDigitalAccountV1UseCase iActivateDigitalAccountV1UseCase, IActivateDigitalAccountV2UseCase iActivateDigitalAccountV2UseCase, IDigitalActivationTermsAndConditionsUseCase iDigitalActivationTermsAndConditionsUseCase, IRxOtpStopWatch iRxOtpStopWatch) {
        Intrinsics.checkNotNullParameter(iActivateDigitalAccountV1UseCase, "");
        Intrinsics.checkNotNullParameter(iActivateDigitalAccountV2UseCase, "");
        Intrinsics.checkNotNullParameter(iDigitalActivationTermsAndConditionsUseCase, "");
        Intrinsics.checkNotNullParameter(iRxOtpStopWatch, "");
        this.IsEnabledMessage = iActivateDigitalAccountV1UseCase;
        this.IsEnabledMessageCompanion = iActivateDigitalAccountV2UseCase;
        this.ColorUtilsCompanion = iDigitalActivationTermsAndConditionsUseCase;
        this.FlutterError = iRxOtpStopWatch;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.domain.IDigitalAccountTermsAndConditionsInteractor
    public final TermAction ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        TermAction termActionIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0);
        int i4 = ToggleMessage + 115;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return termActionIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        DigitalAccountTermsAndConditionsInteractor digitalAccountTermsAndConditionsInteractor = (DigitalAccountTermsAndConditionsInteractor) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            digitalAccountTermsAndConditionsInteractor.ColorUtilsCompanion.IsEnabledMessageCompanion();
            throw null;
        }
        Single<List<TermAndCondition>> singleIsEnabledMessageCompanion = digitalAccountTermsAndConditionsInteractor.ColorUtilsCompanion.IsEnabledMessageCompanion();
        int i3 = ToggleMessage + 65;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return singleIsEnabledMessageCompanion;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.domain.IDigitalAccountTermsAndConditionsInteractor
    public final Single<TermAndConditionContent> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<TermAndConditionContent> singleColorUtils = this.ColorUtilsCompanion.ColorUtils(p0);
        int i4 = IsEnabledMessageCompanion + 45;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtils;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.domain.IDigitalAccountTermsAndConditionsInteractor
    public final Completable ColorUtilsCompanion(boolean p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
        }
        int i3 = 83 / 0;
        return this.ColorUtilsCompanion.ColorUtilsCompanion(p0);
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.domain.IDigitalAccountTermsAndConditionsInteractor
    public final Completable FlutterError(String p0, String p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Completable completableMergeArray = Completable.mergeArray(this.IsEnabledMessageCompanion.ColorUtils(p0, p1), this.ColorUtilsCompanion.ColorUtilsCompanion().onErrorComplete());
        Intrinsics.checkNotNullExpressionValue(completableMergeArray, "");
        int i4 = ToggleMessage + 87;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return completableMergeArray;
    }

    private static final SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 35;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 12 / 0;
        }
        return singleSource;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.domain.IDigitalAccountTermsAndConditionsInteractor
    public final Single<Boolean> IsEnabledMessage(Boolean p0) {
        int i = 2 % 2;
        Single<Boolean> singleFlutterError = this.IsEnabledMessage.FlutterError(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.DigitalAccountTermsAndConditionsInteractor$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 29;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtilsCompanion = DigitalAccountTermsAndConditionsInteractor.ColorUtilsCompanion(this.FlutterError, (Boolean) obj);
                int i5 = ColorUtils + 99;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceColorUtilsCompanion;
            }
        };
        Single singleFlatMap = singleFlutterError.flatMap(new Function() { // from class: br.com.xpinc.finance.activation.termsandcondition.domain.DigitalAccountTermsAndConditionsInteractor$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 73;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceFlutterError = DigitalAccountTermsAndConditionsInteractor.FlutterError(function1, obj);
                int i5 = IsEnabledMessage + 101;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = IsEnabledMessageCompanion + 69;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return singleFlatMap;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleSource FlutterError(DigitalAccountTermsAndConditionsInteractor digitalAccountTermsAndConditionsInteractor, Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsInteractor, "");
        Intrinsics.checkNotNullParameter(bool, "");
        Single singleDefault = digitalAccountTermsAndConditionsInteractor.ColorUtilsCompanion.ColorUtilsCompanion().onErrorComplete().toSingleDefault(bool);
        int i4 = ToggleMessage + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return singleDefault;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        DigitalAccountTermsAndConditionsInteractor digitalAccountTermsAndConditionsInteractor = (DigitalAccountTermsAndConditionsInteractor) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsInteractor, "");
            Intrinsics.checkNotNullParameter(bool, "");
            return digitalAccountTermsAndConditionsInteractor.ColorUtilsCompanion.ColorUtilsCompanion().onErrorComplete().toSingleDefault(bool);
        }
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsInteractor, "");
        Intrinsics.checkNotNullParameter(bool, "");
        digitalAccountTermsAndConditionsInteractor.ColorUtilsCompanion.ColorUtilsCompanion().onErrorComplete().toSingleDefault(bool);
        throw null;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.domain.IDigitalAccountTermsAndConditionsInteractor
    public final Single<DigitalAccountActivationAuthType> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Single<DigitalAccountActivationAuthType> singleIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 29;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return singleIsEnabledMessage;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(function1, obj);
            throw null;
        }
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i3 = ToggleMessage + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceIsEnabledMessage;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.domain.IDigitalAccountTermsAndConditionsInteractor
    public final Single<List<TermAndCondition>> IsEnabledMessage() {
        Object[] objArr = {this};
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        return (Single) FlutterError(objArr, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 1901890064, -1901890063, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion);
    }

    private static final SingleSource ColorUtils(DigitalAccountTermsAndConditionsInteractor digitalAccountTermsAndConditionsInteractor, Boolean bool) {
        Object[] objArr = {digitalAccountTermsAndConditionsInteractor, bool};
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        return (SingleSource) FlutterError(objArr, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 18130690, -18130690, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion);
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        Object[] objArr = {function1, obj};
        int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        return (SingleSource) FlutterError(objArr, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 1035747189, -1035747187, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion);
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(DigitalAccountTermsAndConditionsInteractor digitalAccountTermsAndConditionsInteractor, Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessageCompanion = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iIsEnabledMessageCompanion2 = StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion();
        SingleSource singleSource = (SingleSource) FlutterError(new Object[]{digitalAccountTermsAndConditionsInteractor, bool}, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), 18130690, -18130690, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion2);
        int i3 = IsEnabledMessageCompanion + 101;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return singleSource;
    }

    public static /* synthetic */ SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        if (i3 == 0) {
            int i4 = 99 / 0;
        }
        return singleSourceColorUtilsCompanion;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(DigitalAccountTermsAndConditionsInteractor digitalAccountTermsAndConditionsInteractor, Boolean bool) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(digitalAccountTermsAndConditionsInteractor, bool);
        int i4 = IsEnabledMessageCompanion + 45;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSourceFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
