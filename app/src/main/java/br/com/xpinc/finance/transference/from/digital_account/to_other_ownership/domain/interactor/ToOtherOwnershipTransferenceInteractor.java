package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.interactor;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.data.IToThirdPartyTransferenceRepository;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.model.UsingAnXPAccount;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.IUsingXPAccountTransferenceBuilder;
import br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountRequest;
import br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountResponse;
import br.com.xpinc.financecomponenents.otp.OtpProvider;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001BW\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\r0\n\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\n¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR\u0014\u0010\u0015\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR&\u0010\u001a\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\r0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010 R \u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010 "}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/interactor/ToOtherOwnershipTransferenceInteractor;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/interactor/IToOtherOwnershipTransferenceInteractor;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/data/IToThirdPartyTransferenceRepository;", "p0", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;", "p1", "Lbr/com/xpinc/financecomponenents/otp/OtpProvider;", "p2", "Ljava/util/UUID;", "p3", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountResponse;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "p4", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/model/UsingAnXPAccount;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountRequest;", "p5", "<init>", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/data/IToThirdPartyTransferenceRepository;Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;Lbr/com/xpinc/financecomponenents/otp/OtpProvider;Ljava/util/UUID;Lbr/com/xpinc/financecomponenents/patterns/IMapper;Lbr/com/xpinc/financecomponenents/patterns/IMapper;)V", "Lio/reactivex/Single;", "FlutterError", "()Lio/reactivex/Single;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/data/IToThirdPartyTransferenceRepository;", "IsEnabledMessage", "ColorUtils", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;", "Lbr/com/xpinc/financecomponenents/otp/OtpProvider;", "ColorUtilsCompanion", "WakelockPlusApi", "Ljava/util/UUID;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "WakelockPlusApiCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ToOtherOwnershipTransferenceInteractor implements IToOtherOwnershipTransferenceInteractor {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IUsingXPAccountTransferenceBuilder IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IMapper<UsingAnXPAccount, TransferenceToOtherXPAccountRequest> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IMapper<XPDigitalAccountBody<TransferenceToOtherXPAccountResponse>, ReceiptVO> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final OtpProvider ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IToThirdPartyTransferenceRepository IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final UUID FlutterError;

    @Inject
    public ToOtherOwnershipTransferenceInteractor(IToThirdPartyTransferenceRepository iToThirdPartyTransferenceRepository, IUsingXPAccountTransferenceBuilder iUsingXPAccountTransferenceBuilder, OtpProvider otpProvider, UUID uuid, IMapper<XPDigitalAccountBody<TransferenceToOtherXPAccountResponse>, ReceiptVO> iMapper, IMapper<UsingAnXPAccount, TransferenceToOtherXPAccountRequest> iMapper2) {
        Intrinsics.checkNotNullParameter(iToThirdPartyTransferenceRepository, "");
        Intrinsics.checkNotNullParameter(iUsingXPAccountTransferenceBuilder, "");
        Intrinsics.checkNotNullParameter(otpProvider, "");
        Intrinsics.checkNotNullParameter(uuid, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(iMapper2, "");
        this.IsEnabledMessage = iToThirdPartyTransferenceRepository;
        this.IsEnabledMessageCompanion = iUsingXPAccountTransferenceBuilder;
        this.ColorUtilsCompanion = otpProvider;
        this.FlutterError = uuid;
        this.ColorUtils = iMapper;
        this.WakelockPlusApiCompanion = iMapper2;
    }

    private static final SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = Messages_gKt + 45;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.interactor.IToOtherOwnershipTransferenceInteractor
    public final Single<ReceiptVO> FlutterError() {
        int i = 2 % 2;
        Single<String> singleColorUtils = this.ColorUtilsCompanion.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.interactor.ToOtherOwnershipTransferenceInteractor$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 55;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    ToOtherOwnershipTransferenceInteractor.ColorUtilsCompanion(this.ColorUtils, (String) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                SingleSource singleSourceColorUtilsCompanion = ToOtherOwnershipTransferenceInteractor.ColorUtilsCompanion(this.ColorUtils, (String) obj);
                int i4 = IsEnabledMessage + 41;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return singleSourceColorUtilsCompanion;
            }
        };
        Single singleFlatMap = singleColorUtils.flatMap(new Function() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.interactor.ToOtherOwnershipTransferenceInteractor$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 7;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    ToOtherOwnershipTransferenceInteractor.IsEnabledMessage(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                SingleSource singleSourceIsEnabledMessage = ToOtherOwnershipTransferenceInteractor.IsEnabledMessage(function1, obj);
                int i4 = FlutterError + 43;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return singleSourceIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = Messages_gKt + 65;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return singleFlatMap;
    }

    private static final ReceiptVO ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        ReceiptVO receiptVO = (ReceiptVO) function1.invoke(obj);
        int i4 = ToggleMessageCompanion + 17;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return receiptVO;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final SingleSource FlutterError(ToOtherOwnershipTransferenceInteractor toOtherOwnershipTransferenceInteractor, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(toOtherOwnershipTransferenceInteractor, "");
        Intrinsics.checkNotNullParameter(str, "");
        IUsingXPAccountTransferenceBuilder iUsingXPAccountTransferenceBuilder = toOtherOwnershipTransferenceInteractor.IsEnabledMessageCompanion;
        String string = toOtherOwnershipTransferenceInteractor.FlutterError.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        iUsingXPAccountTransferenceBuilder.FlutterError(string);
        iUsingXPAccountTransferenceBuilder.IsEnabledMessageCompanion(str);
        Single<XPDigitalAccountBody<TransferenceToOtherXPAccountResponse>> singleIsEnabledMessageCompanion = toOtherOwnershipTransferenceInteractor.IsEnabledMessage.IsEnabledMessageCompanion(toOtherOwnershipTransferenceInteractor.WakelockPlusApiCompanion.IsEnabledMessageCompanion(iUsingXPAccountTransferenceBuilder.IsEnabledMessageCompanion()));
        final ToOtherOwnershipTransferenceInteractor$execute$1$1 toOtherOwnershipTransferenceInteractor$execute$1$1 = new ToOtherOwnershipTransferenceInteractor$execute$1$1(toOtherOwnershipTransferenceInteractor.ColorUtils);
        SingleSource map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.interactor.ToOtherOwnershipTransferenceInteractor$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 11;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                ReceiptVO receiptVOColorUtilsCompanion = ToOtherOwnershipTransferenceInteractor.ColorUtilsCompanion(toOtherOwnershipTransferenceInteractor$execute$1$1, obj);
                if (i4 == 0) {
                    int i5 = 75 / 0;
                }
                return receiptVOColorUtilsCompanion;
            }
        });
        int i2 = ToggleMessageCompanion + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(function1, obj);
        int i4 = ToggleMessageCompanion + 15;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceFlutterError;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(ToOtherOwnershipTransferenceInteractor toOtherOwnershipTransferenceInteractor, String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(toOtherOwnershipTransferenceInteractor, str);
        }
        FlutterError(toOtherOwnershipTransferenceInteractor, str);
        throw null;
    }

    public static /* synthetic */ ReceiptVO ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(function1, obj);
            throw null;
        }
        ReceiptVO receiptVOColorUtils = ColorUtils(function1, obj);
        int i3 = Messages_gKt + 45;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return receiptVOColorUtils;
    }
}
