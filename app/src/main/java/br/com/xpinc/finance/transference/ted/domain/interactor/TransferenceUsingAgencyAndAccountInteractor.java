package br.com.xpinc.finance.transference.ted.domain.interactor;

import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Request;
import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Response;
import br.com.xpinc.finance.transference.ted.data.repository.ITransferenceUsingAgencyAndAccountRepository;
import br.com.xpinc.finance.transference.ted.domain.model.ContactBankData;
import br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.AccountType;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001BK\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0014\u0010\u0011\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001cR \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/domain/interactor/TransferenceUsingAgencyAndAccountInteractor;", "Lbr/com/xpinc/finance/transference/ted/domain/interactor/ITransferenceUsingAgencyAndAccountInteractor;", "Lbr/com/xpinc/finance/transference/ted/data/repository/ITransferenceUsingAgencyAndAccountRepository;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Response;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "p1", "Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "p2", "Lbr/com/xpinc/finance/transference/ted/domain/model/ContactBankData;", "p3", "Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Request;", "p4", "<init>", "(Lbr/com/xpinc/finance/transference/ted/data/repository/ITransferenceUsingAgencyAndAccountRepository;Lbr/com/xpinc/financecomponenents/patterns/IMapper;Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;Lbr/com/xpinc/finance/transference/ted/domain/model/ContactBankData;Lbr/com/xpinc/financecomponenents/patterns/IMapper;)V", "Lio/reactivex/Single;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "Lio/reactivex/Completable;", "IsEnabledMessage", "()Lio/reactivex/Completable;", "FlutterError", "Lbr/com/xpinc/finance/transference/ted/data/repository/ITransferenceUsingAgencyAndAccountRepository;", "ColorUtils", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "Lbr/com/xpinc/finance/transference/ted/domain/model/ContactBankData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferenceUsingAgencyAndAccountInteractor implements ITransferenceUsingAgencyAndAccountInteractor {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IMapper<TransferenceUsingAgencyAndAccountV2Request, TransferenceUsingAgencyAndAccountV2Request> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IMapper<TransferenceUsingAgencyAndAccountV2Response, ReceiptVO> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ITransferenceUsingAgencyAndAccountRepository ColorUtils;
    private final ContactBankData IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ITransferenceUsingAgencyAndAccountBuilder ColorUtilsCompanion;

    @Inject
    public TransferenceUsingAgencyAndAccountInteractor(ITransferenceUsingAgencyAndAccountRepository iTransferenceUsingAgencyAndAccountRepository, IMapper<TransferenceUsingAgencyAndAccountV2Response, ReceiptVO> iMapper, ITransferenceUsingAgencyAndAccountBuilder iTransferenceUsingAgencyAndAccountBuilder, ContactBankData contactBankData, IMapper<TransferenceUsingAgencyAndAccountV2Request, TransferenceUsingAgencyAndAccountV2Request> iMapper2) {
        Intrinsics.checkNotNullParameter(iTransferenceUsingAgencyAndAccountRepository, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(iTransferenceUsingAgencyAndAccountBuilder, "");
        Intrinsics.checkNotNullParameter(iMapper2, "");
        this.ColorUtils = iTransferenceUsingAgencyAndAccountRepository;
        this.FlutterError = iMapper;
        this.ColorUtilsCompanion = iTransferenceUsingAgencyAndAccountBuilder;
        this.IsEnabledMessage = contactBankData;
        this.IsEnabledMessageCompanion = iMapper2;
    }

    private static final ReceiptVO ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 79;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (ReceiptVO) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.domain.interactor.ITransferenceUsingAgencyAndAccountInteractor
    public final Single<ReceiptVO> ColorUtilsCompanion() {
        int i = 2 % 2;
        Single<TransferenceUsingAgencyAndAccountV2Response> singleIsEnabledMessage = this.ColorUtils.IsEnabledMessage(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this.ColorUtilsCompanion.ColorUtils()));
        final TransferenceUsingAgencyAndAccountInteractor$requestTransferenceUsingAgencyAndAccount$1 transferenceUsingAgencyAndAccountInteractor$requestTransferenceUsingAgencyAndAccount$1 = new TransferenceUsingAgencyAndAccountInteractor$requestTransferenceUsingAgencyAndAccount$1(this.FlutterError);
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.finance.transference.ted.domain.interactor.TransferenceUsingAgencyAndAccountInteractor$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 55;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ReceiptVO receiptVOIsEnabledMessage = TransferenceUsingAgencyAndAccountInteractor.IsEnabledMessage(transferenceUsingAgencyAndAccountInteractor$requestTransferenceUsingAgencyAndAccount$1, obj);
                if (i4 == 0) {
                    int i5 = 37 / 0;
                }
                return receiptVOIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApiCompanion + 65;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Object ColorUtilsCompanion(TransferenceUsingAgencyAndAccountInteractor transferenceUsingAgencyAndAccountInteractor, ContactBankData contactBankData) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountInteractor, "");
        Intrinsics.checkNotNullParameter(contactBankData, "");
        ITransferenceUsingAgencyAndAccountBuilder iTransferenceUsingAgencyAndAccountBuilderIsEnabledMessage = transferenceUsingAgencyAndAccountInteractor.ColorUtilsCompanion.Messages_gKt(contactBankData.getFullName()).IsEnabledMessage(contactBankData.getTaxIdNumber()).ColorUtilsCompanion(contactBankData.getBankName()).IsEnabledMessage(contactBankData.getBankCode());
        AccountType.Companion companion = AccountType.INSTANCE;
        ITransferenceUsingAgencyAndAccountBuilder iTransferenceUsingAgencyAndAccountBuilderColorUtils = iTransferenceUsingAgencyAndAccountBuilderIsEnabledMessage.IsEnabledMessageCompanion(AccountType.Companion.ColorUtilsCompanion(contactBankData.getAccountType())).FlutterError(contactBankData.getAgency()).ColorUtils(contactBankData.getAccountNumber());
        int i4 = WakelockPlusApiCompanion + 13;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iTransferenceUsingAgencyAndAccountBuilderColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.domain.interactor.ITransferenceUsingAgencyAndAccountInteractor
    public final Completable IsEnabledMessage() {
        Completable completableFromCallable;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        final ContactBankData contactBankData = this.IsEnabledMessage;
        if (contactBankData != null && (completableFromCallable = Completable.fromCallable(new Callable() { // from class: br.com.xpinc.finance.transference.ted.domain.interactor.TransferenceUsingAgencyAndAccountInteractor$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 103;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                Object objFlutterError = TransferenceUsingAgencyAndAccountInteractor.FlutterError(this.IsEnabledMessageCompanion, contactBankData);
                int i7 = FlutterError + 89;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                return objFlutterError;
            }
        })) != null) {
            return completableFromCallable;
        }
        Completable completableComplete = Completable.complete();
        Intrinsics.checkNotNullExpressionValue(completableComplete, "");
        int i4 = WakelockPlusApiCompanion + 43;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return completableComplete;
    }

    public static /* synthetic */ Object FlutterError(TransferenceUsingAgencyAndAccountInteractor transferenceUsingAgencyAndAccountInteractor, ContactBankData contactBankData) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(transferenceUsingAgencyAndAccountInteractor, contactBankData);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Object objColorUtilsCompanion = ColorUtilsCompanion(transferenceUsingAgencyAndAccountInteractor, contactBankData);
        int i3 = ToggleMessageCompanion + 115;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 37 / 0;
        }
        return objColorUtilsCompanion;
    }

    public static /* synthetic */ ReceiptVO IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ReceiptVO receiptVOColorUtils = ColorUtils(function1, obj);
        int i4 = WakelockPlusApiCompanion + 107;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return receiptVOColorUtils;
    }
}
