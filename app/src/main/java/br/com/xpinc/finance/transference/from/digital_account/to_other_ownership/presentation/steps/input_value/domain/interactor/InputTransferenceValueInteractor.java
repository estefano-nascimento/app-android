package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.interactor;

import br.com.xpinc.finance.extensions.FinanceDateExtKt;
import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.finance.remoteconfig.transfer.IDuplicityFeatureToggle;
import br.com.xpinc.finance.remoteconfig.transfer.model.DuplicityException;
import br.com.xpinc.finance.transference.commons.model.InputTransferenceValue;
import br.com.xpinc.finance.transference.commons.model.OperationType;
import br.com.xpinc.finance.transference.commons.pattern.builder.ITransferenceBuilder;
import br.com.xpinc.finance.transference.commons.pattern.command.IDigitalAccountOperationTypeValidationCommand;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.IUsingXPAccountTransferenceBuilder;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.data.repository.IInputTransferenceValueStepRepository;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.BusinessDayValidation;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.Calendar;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.InputValue;
import br.com.xpinc.financecomponenents.patterns.IDateHelper;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalance;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.Date;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.signers.Ed25519ctxSigner;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0003\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u00162\u0006\u0010\u0003\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001dJ\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u00162\u0006\u0010\u0003\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016H\u0016¢\u0006\u0004\b\u001f\u0010 J#\u0010\u001f\u001a\u00020\u001a2\b\u0010\u0003\u001a\u0004\u0018\u00010!2\b\u0010\u0005\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b\u001f\u0010#J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020$0\u0016H\u0016¢\u0006\u0004\b\u0018\u0010 R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010%R\u0014\u0010(\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010*R\u0014\u0010\u001b\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010+R\u0014\u0010.\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010)\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010/R\u0016\u0010,\u001a\u00020!8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b(\u00100"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/interactor/InputTransferenceValueInteractor;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/interactor/IInputTransferenceValueInteractor;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/data/repository/IInputTransferenceValueStepRepository;", "p0", "Lbr/com/xpinc/finance/remoteconfig/transfer/IDuplicityFeatureToggle;", "p1", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Ljava/util/Date;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/BusinessDayValidation;", "p2", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalance;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/InputValue;", "p3", "Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;", "p4", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;", "p5", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IDigitalAccountOperationTypeValidationCommand;", "p6", "<init>", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/data/repository/IInputTransferenceValueStepRepository;Lbr/com/xpinc/finance/remoteconfig/transfer/IDuplicityFeatureToggle;Lbr/com/xpinc/financecomponenents/patterns/IMapper;Lbr/com/xpinc/financecomponenents/patterns/IMapper;Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;Lbr/com/xpinc/finance/transference/commons/pattern/command/IDigitalAccountOperationTypeValidationCommand;)V", "Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;", "Lio/reactivex/Single;", "Lbr/com/xpinc/finance/transference/commons/model/OperationType;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/commons/model/InputTransferenceValue;)Lio/reactivex/Single;", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/commons/model/OperationType;)Lio/reactivex/Completable;", "(Ljava/util/Date;)Lio/reactivex/Single;", "FlutterError", "IsEnabledMessage", "()Lio/reactivex/Single;", "", "", "(Ljava/lang/Double;Ljava/lang/String;)Lio/reactivex/Completable;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/Calendar;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/data/repository/IInputTransferenceValueStepRepository;", "ToggleMessageCompanion", "Lbr/com/xpinc/finance/remoteconfig/transfer/IDuplicityFeatureToggle;", "ColorUtils", "Messages_gKt", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IDateHelper;", "ToggleMessage", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IDigitalAccountOperationTypeValidationCommand;", "D"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputTransferenceValueInteractor implements IInputTransferenceValueInteractor {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public double ToggleMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IMapper<AccountBalance, InputValue> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IDateHelper IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IDigitalAccountOperationTypeValidationCommand Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IInputTransferenceValueStepRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final IMapper<Date, BusinessDayValidation> FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final IUsingXPAccountTransferenceBuilder WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final IDuplicityFeatureToggle ColorUtils;

    public static /* synthetic */ Object FlutterError(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i2;
        int i9 = (~(i7 | i8)) | i6;
        int i10 = ~(i4 | i2);
        int i11 = i9 | i10;
        int i12 = ~i6;
        int i13 = (~(i12 | i2)) | (~(i12 | i4)) | i10;
        int i14 = (~(i7 | i2)) | (~(i8 | i4));
        int i15 = i4 + i2 + i5 + (1040777104 * i3) + ((-1861505373) * i);
        int i16 = i15 * i15;
        int i17 = (i4 * (-1036928585)) + 527892480 + ((-1036928585) * i2) + ((-562525036) * i11) + (562525036 * i13) + ((-281262518) * i14) + ((-1318191104) * i5) + (1608515584 * i3) + ((-1123418112) * i) + ((-2114519040) * i16);
        int i18 = (i4 * 1703033811) + 1712528133 + (i2 * 1703033811) + (i11 * 1508) + (i13 * (-1508)) + (i14 * 754) + (i5 * 1703034565) + (i3 * (-2114876976)) + (i * 1880022383) + (i16 * (-720175104));
        int i19 = i17 + (i18 * i18 * (-739180544));
        if (i19 == 1) {
            final InputTransferenceValueInteractor inputTransferenceValueInteractor = (InputTransferenceValueInteractor) objArr[0];
            int i20 = 2 % 2;
            Single<AccountBalance> singleFlutterError = inputTransferenceValueInteractor.ColorUtilsCompanion.FlutterError();
            final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i21 = 2 % 2;
                    int i22 = IsEnabledMessage + 75;
                    ColorUtils = i22 % 128;
                    int i23 = i22 % 2;
                    InputValue inputValueColorUtilsCompanion = InputTransferenceValueInteractor.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (AccountBalance) obj);
                    int i24 = IsEnabledMessage + 79;
                    ColorUtils = i24 % 128;
                    if (i24 % 2 == 0) {
                        int i25 = 18 / 0;
                    }
                    return inputValueColorUtilsCompanion;
                }
            };
            SingleSource map = singleFlutterError.map(new Function() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor$$ExternalSyntheticLambda1
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    int i21 = 2 % 2;
                    int i22 = IsEnabledMessage + 83;
                    ColorUtilsCompanion = i22 % 128;
                    int i23 = i22 % 2;
                    InputValue inputValueIsEnabledMessage = InputTransferenceValueInteractor.IsEnabledMessage(function1, obj);
                    int i24 = ColorUtilsCompanion + 93;
                    IsEnabledMessage = i24 % 128;
                    if (i24 % 2 == 0) {
                        return inputValueIsEnabledMessage;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
            Intrinsics.checkNotNullExpressionValue(map, "");
            int i21 = WakelockPlusApi + 65;
            WakelockPlusApiCompanion = i21 % 128;
            int i22 = i21 % 2;
            return map;
        }
        if (i19 != 2) {
            return FlutterError(objArr);
        }
        final InputTransferenceValueInteractor inputTransferenceValueInteractor2 = (InputTransferenceValueInteractor) objArr[0];
        final Date date = (Date) objArr[1];
        int i23 = 2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i24 = 2 % 2;
                int i25 = FlutterError + 65;
                IsEnabledMessage = i25 % 128;
                int i26 = i25 % 2;
                BusinessDayValidation businessDayValidationColorUtils = InputTransferenceValueInteractor.ColorUtils(this.ColorUtils, date);
                int i27 = FlutterError + 125;
                IsEnabledMessage = i27 % 128;
                int i28 = i27 % 2;
                return businessDayValidationColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i24 = WakelockPlusApiCompanion + 89;
        WakelockPlusApi = i24 % 128;
        int i25 = i24 % 2;
        return singleFromCallable;
    }

    @Inject
    public InputTransferenceValueInteractor(IInputTransferenceValueStepRepository iInputTransferenceValueStepRepository, IDuplicityFeatureToggle iDuplicityFeatureToggle, IMapper<Date, BusinessDayValidation> iMapper, IMapper<AccountBalance, InputValue> iMapper2, IDateHelper iDateHelper, IUsingXPAccountTransferenceBuilder iUsingXPAccountTransferenceBuilder, IDigitalAccountOperationTypeValidationCommand iDigitalAccountOperationTypeValidationCommand) {
        Intrinsics.checkNotNullParameter(iInputTransferenceValueStepRepository, "");
        Intrinsics.checkNotNullParameter(iDuplicityFeatureToggle, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(iMapper2, "");
        Intrinsics.checkNotNullParameter(iDateHelper, "");
        Intrinsics.checkNotNullParameter(iUsingXPAccountTransferenceBuilder, "");
        Intrinsics.checkNotNullParameter(iDigitalAccountOperationTypeValidationCommand, "");
        this.ColorUtilsCompanion = iInputTransferenceValueStepRepository;
        this.ColorUtils = iDuplicityFeatureToggle;
        this.FlutterError = iMapper;
        this.IsEnabledMessage = iMapper2;
        this.IsEnabledMessageCompanion = iDateHelper;
        this.WakelockPlusApiCompanion = iUsingXPAccountTransferenceBuilder;
        this.Messages_gKt = iDigitalAccountOperationTypeValidationCommand;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        InputTransferenceValueInteractor inputTransferenceValueInteractor = (InputTransferenceValueInteractor) objArr[0];
        InputTransferenceValue inputTransferenceValue = (InputTransferenceValue) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 81;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(inputTransferenceValue, "");
            inputTransferenceValueInteractor.Messages_gKt.ColorUtilsCompanion(inputTransferenceValueInteractor.ToggleMessage).ColorUtilsCompanion(inputTransferenceValue);
            throw null;
        }
        Intrinsics.checkNotNullParameter(inputTransferenceValue, "");
        Single<OperationType> singleColorUtilsCompanion = inputTransferenceValueInteractor.Messages_gKt.ColorUtilsCompanion(inputTransferenceValueInteractor.ToggleMessage).ColorUtilsCompanion(inputTransferenceValue);
        int i3 = WakelockPlusApi + 13;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 39 / 0;
        }
        return singleColorUtilsCompanion;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor
    public final Completable IsEnabledMessageCompanion(final OperationType p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Completable completableFromCallable = Completable.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object objIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 77;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    objIsEnabledMessageCompanion = InputTransferenceValueInteractor.IsEnabledMessageCompanion(p0, this);
                    int i4 = 32 / 0;
                } else {
                    objIsEnabledMessageCompanion = InputTransferenceValueInteractor.IsEnabledMessageCompanion(p0, this);
                }
                int i5 = ColorUtilsCompanion + 109;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 94 / 0;
                }
                return objIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFromCallable, "");
        int i2 = WakelockPlusApiCompanion + 115;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return completableFromCallable;
        }
        throw null;
    }

    private static final Object IsEnabledMessage(OperationType operationType, InputTransferenceValueInteractor inputTransferenceValueInteractor) {
        String schedulingDate;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(operationType, "");
        Intrinsics.checkNotNullParameter(inputTransferenceValueInteractor, "");
        if (operationType instanceof OperationType.Request) {
            int i4 = WakelockPlusApi + 61;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            schedulingDate = null;
        } else {
            if (!(operationType instanceof OperationType.Schedule)) {
                StringBuilder sb = new StringBuilder("You shall not pass! Unknown operationType ");
                sb.append(operationType);
                throw new IllegalArgumentException(sb.toString());
            }
            schedulingDate = ((OperationType.Schedule) operationType).getSchedulingDate();
        }
        ITransferenceBuilder iTransferenceBuilderColorUtilsCompanion = inputTransferenceValueInteractor.WakelockPlusApiCompanion.ColorUtils(operationType.getAmount()).ColorUtilsCompanion(schedulingDate);
        int i6 = WakelockPlusApi + 109;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 48 / 0;
        }
        return iTransferenceBuilderColorUtilsCompanion;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor
    public final Single<BusinessDayValidation> IsEnabledMessageCompanion(final Date p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<BusinessDayValidation> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 105;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                BusinessDayValidation businessDayValidationColorUtilsCompanion = InputTransferenceValueInteractor.ColorUtilsCompanion(p0);
                int i5 = ColorUtilsCompanion + 67;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return businessDayValidationColorUtilsCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = WakelockPlusApiCompanion + 97;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 76 / 0;
        }
        return singleFromCallable;
    }

    private static final BusinessDayValidation ToggleMessage(Date date) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        Intrinsics.checkNotNullExpressionValue(timeZone, "");
        BusinessDayValidation businessDayValidation = new BusinessDayValidation(FinanceDateExtKt.ColorUtilsCompanion(date, null, "yyyy-MM-dd", timeZone, 1), false);
        int i2 = WakelockPlusApi + 91;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return businessDayValidation;
        }
        throw null;
    }

    private static final BusinessDayValidation FlutterError(InputTransferenceValueInteractor inputTransferenceValueInteractor, Date date) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 77;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(inputTransferenceValueInteractor, "");
            Intrinsics.checkNotNullParameter(date, "");
            inputTransferenceValueInteractor.FlutterError.IsEnabledMessageCompanion(date);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(inputTransferenceValueInteractor, "");
        Intrinsics.checkNotNullParameter(date, "");
        BusinessDayValidation businessDayValidationIsEnabledMessageCompanion = inputTransferenceValueInteractor.FlutterError.IsEnabledMessageCompanion(date);
        int i3 = WakelockPlusApi + 67;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return businessDayValidationIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static final InputValue ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 75;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (InputValue) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final InputValue IsEnabledMessage(InputTransferenceValueInteractor inputTransferenceValueInteractor, AccountBalance accountBalance) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 101;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(inputTransferenceValueInteractor, "");
            Intrinsics.checkNotNullParameter(accountBalance, "");
            inputTransferenceValueInteractor.ToggleMessage = FinanceStringExtKt.IsEnabledMessage(accountBalance.getAmount());
            inputTransferenceValueInteractor.IsEnabledMessage.IsEnabledMessageCompanion(accountBalance);
            throw null;
        }
        Intrinsics.checkNotNullParameter(inputTransferenceValueInteractor, "");
        Intrinsics.checkNotNullParameter(accountBalance, "");
        inputTransferenceValueInteractor.ToggleMessage = FinanceStringExtKt.IsEnabledMessage(accountBalance.getAmount());
        InputValue inputValueIsEnabledMessageCompanion = inputTransferenceValueInteractor.IsEnabledMessage.IsEnabledMessageCompanion(accountBalance);
        int i3 = WakelockPlusApiCompanion + 105;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return inputValueIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor
    public final Completable IsEnabledMessage(Double p0, String p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 21;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        if (!this.ColorUtils.ColorUtilsCompanion()) {
            Completable completableError = Completable.error(new DuplicityException());
            Intrinsics.checkNotNull(completableError);
            return completableError;
        }
        int i4 = WakelockPlusApi + 83;
        WakelockPlusApiCompanion = i4 % 128;
        String strIsEnabledMessageCompanion = null;
        if (i4 % 2 == 0) {
            strIsEnabledMessageCompanion.hashCode();
            throw null;
        }
        if (p0 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        IInputTransferenceValueStepRepository iInputTransferenceValueStepRepository = this.ColorUtilsCompanion;
        double dDoubleValue = p0.doubleValue();
        if (p1 != null) {
            int i5 = WakelockPlusApi + 71;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            strIsEnabledMessageCompanion = FinanceDateExtKt.IsEnabledMessageCompanion(p1, null, "dd/MM/yyyy", "yyyy-MM-dd", null, null, 25);
        }
        return iInputTransferenceValueStepRepository.FlutterError(dDoubleValue, strIsEnabledMessageCompanion);
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor
    public final Single<Calendar> ColorUtilsCompanion() {
        int i = 2 % 2;
        IDateHelper iDateHelper = this.IsEnabledMessageCompanion;
        Object obj = null;
        final Date dateColorUtils = FinanceDateExtKt.ColorUtils(FinanceDateExtKt.ColorUtilsCompanion(iDateHelper.IsEnabledMessage(iDateHelper.ColorUtilsCompanion()), null, null, null, 7), "dd/MM/yyyy");
        Single<Calendar> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.interactor.InputTransferenceValueInteractor$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 45;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Calendar calendarIsEnabledMessage = InputTransferenceValueInteractor.IsEnabledMessage(dateColorUtils);
                int i5 = IsEnabledMessageCompanion + 19;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return calendarIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = WakelockPlusApiCompanion + 57;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return singleFromCallable;
        }
        obj.hashCode();
        throw null;
    }

    private static final Calendar ColorUtils(Date date) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(date, "");
        Calendar calendar = new Calendar(date, date, null, 4, null);
        int i2 = WakelockPlusApi + 53;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return calendar;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor
    public final Single<BusinessDayValidation> FlutterError(Date p0) {
        Object[] objArr = {this, p0};
        int iIsEnabledMessage = Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage();
        return (Single) FlutterError(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 1290622746, objArr, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -1290622744, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), iIsEnabledMessage);
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor
    public final Single<OperationType> ColorUtilsCompanion(InputTransferenceValue p0) {
        Object[] objArr = {this, p0};
        int iIsEnabledMessage = Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage();
        return (Single) FlutterError(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -1133180567, objArr, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 1133180567, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), iIsEnabledMessage);
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.interactor.IInputTransferenceValueInteractor
    public final Single<InputValue> IsEnabledMessage() {
        Object[] objArr = {this};
        int iIsEnabledMessage = Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage();
        return (Single) FlutterError(Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), -1902890020, objArr, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 1902890021, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), iIsEnabledMessage);
    }

    public static /* synthetic */ InputValue IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 17;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        InputValue inputValueColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = WakelockPlusApiCompanion + 7;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 76 / 0;
        }
        return inputValueColorUtilsCompanion;
    }

    public static /* synthetic */ BusinessDayValidation ColorUtilsCompanion(Date date) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        BusinessDayValidation businessDayValidationToggleMessage = ToggleMessage(date);
        int i4 = WakelockPlusApi + 3;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return businessDayValidationToggleMessage;
        }
        throw null;
    }

    public static /* synthetic */ BusinessDayValidation ColorUtils(InputTransferenceValueInteractor inputTransferenceValueInteractor, Date date) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(inputTransferenceValueInteractor, date);
        }
        FlutterError(inputTransferenceValueInteractor, date);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Calendar IsEnabledMessage(Date date) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Calendar calendarColorUtils = ColorUtils(date);
        if (i3 == 0) {
            int i4 = 70 / 0;
        }
        return calendarColorUtils;
    }

    public static /* synthetic */ InputValue ColorUtilsCompanion(InputTransferenceValueInteractor inputTransferenceValueInteractor, AccountBalance accountBalance) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 9;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        InputValue inputValueIsEnabledMessage = IsEnabledMessage(inputTransferenceValueInteractor, accountBalance);
        int i4 = WakelockPlusApiCompanion + 5;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return inputValueIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(OperationType operationType, InputTransferenceValueInteractor inputTransferenceValueInteractor) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(operationType, inputTransferenceValueInteractor);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Object objIsEnabledMessage = IsEnabledMessage(operationType, inputTransferenceValueInteractor);
        int i3 = WakelockPlusApi + 37;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return objIsEnabledMessage;
    }
}
