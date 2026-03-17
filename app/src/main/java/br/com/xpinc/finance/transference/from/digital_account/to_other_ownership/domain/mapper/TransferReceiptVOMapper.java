package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.mapper;

import android.content.res.Resources;
import br.com.xpinc.finance.extensions.FinanceDateExtKt;
import br.com.xpinc.finance.navigations.deeplinks.transference.BankContactsHubDeeplink;
import br.com.xpinc.finance.navigations.deeplinks.transference.model.BankContactsLobbyType;
import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.R;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.model.UsingAnXPAccount;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.pattern.IUsingXPAccountTransferenceBuilder;
import br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountResponse;
import br.com.xpinc.finance.transference.service.model.WithdrawalStatus;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financecomponenents.success.model.Receipt;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOAction;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOInfo;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOSections;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOStatus;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOStatusIcon;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOText;
import br.com.xpinc.financecomponenents.success.model.Receipts;
import com.appsamurai.storyly.exoplayer2.core.drm.DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B!\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0014\u0010\u0011\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/mapper/TransferReceiptVOMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceToOtherXPAccountResponse;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "Landroid/content/res/Resources;", "p0", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;", "p1", "", "p2", "<init>", "(Landroid/content/res/Resources;Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;Ljava/lang/String;)V", "FlutterError", "(Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountBody;)Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "Lbr/com/xpinc/finance/transference/service/model/WithdrawalStatus;", "", "ColorUtils", "(Lbr/com/xpinc/finance/transference/service/model/WithdrawalStatus;II)Ljava/lang/String;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/service/model/WithdrawalStatus;)Ljava/lang/String;", "Landroid/content/res/Resources;", "IsEnabledMessage", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/domain/pattern/IUsingXPAccountTransferenceBuilder;", "IsEnabledMessageCompanion", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferReceiptVOMapper implements IMapper<XPDigitalAccountBody<TransferenceToOtherXPAccountResponse>, ReceiptVO> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Resources IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IUsingXPAccountTransferenceBuilder ColorUtils;
    private final String IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i2;
        int i9 = ~i6;
        int i10 = (~(i7 | i9)) | i8;
        int i11 = ~(i9 | i8 | i7);
        int i12 = i2 + i + i5 + ((-112346298) * i4) + (505796074 * i3);
        int i13 = i12 * i12;
        int i14 = ((1543607772 * i2) - 1525940224) + (1734765094 * i) + (i7 * 95578661) + ((-95578661) * i10) + (95578661 * i11) + (1639186432 * i5) + (859308032 * i4) + (310902784 * i3) + (417529856 * i13);
        int i15 = (i2 * (-1233303660)) + 1670658458 + (i * (-1233302158)) + (i7 * 751) + (i10 * (-751)) + (i11 * 751) + (i5 * (-1233302909)) + (i4 * 1075253458) + (i3 * 745806526) + (i13 * 1512636416);
        int i16 = i14 + (i15 * i15 * (-1737162752));
        if (i16 == 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i16 == 2) {
            return ColorUtils(objArr);
        }
        if (i16 == 3) {
            return FlutterError(objArr);
        }
        if (i16 != 4) {
            return i16 != 5 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr);
        }
        TransferReceiptVOMapper transferReceiptVOMapper = (TransferReceiptVOMapper) objArr[0];
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) objArr[1];
        UsingAnXPAccount usingAnXPAccount = (UsingAnXPAccount) objArr[2];
        WithdrawalStatus withdrawalStatus = (WithdrawalStatus) objArr[3];
        Receipts receipts = (Receipts) objArr[4];
        int i17 = 2 % 2;
        int i18 = ColorUtils + 73;
        ColorUtilsCompanion = i18 % 128;
        int i19 = i18 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(transferReceiptVOMapper, xPDigitalAccountBody, usingAnXPAccount, withdrawalStatus, receipts);
        int i20 = ColorUtilsCompanion + 93;
        ColorUtils = i20 % 128;
        int i21 = i20 % 2;
        return unitIsEnabledMessage;
    }

    @Inject
    public TransferReceiptVOMapper(Resources resources, IUsingXPAccountTransferenceBuilder iUsingXPAccountTransferenceBuilder, String str) {
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(iUsingXPAccountTransferenceBuilder, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessage = resources;
        this.ColorUtils = iUsingXPAccountTransferenceBuilder;
        this.IsEnabledMessageCompanion = str;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ ReceiptVO IsEnabledMessageCompanion(XPDigitalAccountBody<TransferenceToOtherXPAccountResponse> xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ReceiptVO receiptVOFlutterError = FlutterError(xPDigitalAccountBody);
        if (i3 == 0) {
            int i4 = 89 / 0;
        }
        int i5 = ColorUtilsCompanion + 41;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return receiptVOFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(TransferReceiptVOMapper transferReceiptVOMapper, WithdrawalStatus withdrawalStatus, ReceiptVOText.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferReceiptVOMapper, "");
        Intrinsics.checkNotNullParameter(withdrawalStatus, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setTitleText(transferReceiptVOMapper.ColorUtils(withdrawalStatus, R.string.ICustomTabsCallbackDefault, R.string.WakelockPlusApiCompanionExternalSyntheticLambda1));
        builder.setHeaderText(transferReceiptVOMapper.IsEnabledMessage.getString(R.string.ICustomTabsCallback, transferReceiptVOMapper.ColorUtils(withdrawalStatus, R.string.ITrustedWebActivityCallback, R.string.IPostMessageServiceStub)));
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 59;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(TransferReceiptVOMapper transferReceiptVOMapper, WithdrawalStatus withdrawalStatus, XPDigitalAccountBody xPDigitalAccountBody, ReceiptVOInfo.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferReceiptVOMapper, "");
        Intrinsics.checkNotNullParameter(withdrawalStatus, "");
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setText(transferReceiptVOMapper.IsEnabledMessage.getString(R.string.ITrustedWebActivityCallbackDefault, transferReceiptVOMapper.ColorUtils(withdrawalStatus, R.string._CREATION, R.string.ICustomTabsService), FinanceDateExtKt.IsEnabledMessageCompanion(((TransferenceToOtherXPAccountResponse) xPDigitalAccountBody.getResult()).getDateTime(), null, null, "dd/MM/yyyy", null, null, 27), FinanceDateExtKt.IsEnabledMessageCompanion(((TransferenceToOtherXPAccountResponse) xPDigitalAccountBody.getResult()).getDateTime(), null, null, "HH:mm:ss", null, null, 27)));
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 55;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(TransferReceiptVOMapper transferReceiptVOMapper, WithdrawalStatus withdrawalStatus, ReceiptVOStatus.Builder builder) {
        ReceiptVOStatusIcon.Clock clock;
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferReceiptVOMapper, "");
        Intrinsics.checkNotNullParameter(withdrawalStatus, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setTitle(transferReceiptVOMapper.IsEnabledMessage.getString(R.string.IEngagementSignalsCallbackStubProxy));
        builder.setDescription(transferReceiptVOMapper.ColorUtilsCompanion(withdrawalStatus));
        if (withdrawalStatus == WithdrawalStatus.Sent) {
            int i4 = ColorUtils + 39;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            clock = ReceiptVOStatusIcon.Check.INSTANCE;
        } else {
            clock = ReceiptVOStatusIcon.Clock.INSTANCE;
        }
        builder.setIcon(clock);
        Unit unit = Unit.INSTANCE;
        int i6 = ColorUtilsCompanion + 81;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 79 / 0;
        }
        return unit;
    }

    private static final Unit FlutterError(TransferReceiptVOMapper transferReceiptVOMapper, ReceiptVOAction.Builder builder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transferReceiptVOMapper, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(transferReceiptVOMapper.IsEnabledMessage.getString(R.string.IsEnabledMessageCompanion));
        builder.setIcon(R.drawable.ColorUtils);
        builder.setActionToTake(new BankContactsHubDeeplink(transferReceiptVOMapper.IsEnabledMessageCompanion, BankContactsLobbyType.TRANSFERENCE_LOBBY).FlutterError());
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtils + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final Unit FlutterError(TransferReceiptVOMapper transferReceiptVOMapper, XPDigitalAccountBody xPDigitalAccountBody, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferReceiptVOMapper, "");
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(transferReceiptVOMapper.IsEnabledMessage.getString(R.string.IPostMessageService));
        builder.setValue(((TransferenceToOtherXPAccountResponse) xPDigitalAccountBody.getResult()).getAmount());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 17;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit WakelockPlusApiCompanion(TransferReceiptVOMapper transferReceiptVOMapper, UsingAnXPAccount usingAnXPAccount, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(transferReceiptVOMapper, "");
            Intrinsics.checkNotNullParameter(usingAnXPAccount, "");
            Intrinsics.checkNotNullParameter(builder, "");
            builder.setLabel(transferReceiptVOMapper.IsEnabledMessage.getString(R.string.ICustomTabsServiceDefault));
            builder.setValue(usingAnXPAccount.getBeneficiaryInformation().getName());
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(transferReceiptVOMapper, "");
        Intrinsics.checkNotNullParameter(usingAnXPAccount, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(transferReceiptVOMapper.IsEnabledMessage.getString(R.string.ICustomTabsServiceDefault));
        builder.setValue(usingAnXPAccount.getBeneficiaryInformation().getName());
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final Unit IsEnabledMessage(TransferReceiptVOMapper transferReceiptVOMapper, WithdrawalStatus withdrawalStatus, XPDigitalAccountBody xPDigitalAccountBody, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferReceiptVOMapper, "");
        Intrinsics.checkNotNullParameter(withdrawalStatus, "");
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(transferReceiptVOMapper.ColorUtils(withdrawalStatus, R.string.WakelockPlusApiCompanionExternalSyntheticLambda0, R.string.ArtificialStackFrames));
        builder.setValue(((TransferenceToOtherXPAccountResponse) xPDigitalAccountBody.getResult()).getProcessDate());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ToggleMessage(TransferReceiptVOMapper transferReceiptVOMapper, UsingAnXPAccount usingAnXPAccount, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferReceiptVOMapper, "");
        Intrinsics.checkNotNullParameter(usingAnXPAccount, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(transferReceiptVOMapper.IsEnabledMessage.getString(R.string.ToggleMessageCompanion));
        builder.setValue(usingAnXPAccount.getBeneficiaryInformation().getDocument());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 77 / 0;
        }
        return unit;
    }

    private static final Unit ToggleMessageCompanion(TransferReceiptVOMapper transferReceiptVOMapper, UsingAnXPAccount usingAnXPAccount, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferReceiptVOMapper, "");
        Intrinsics.checkNotNullParameter(usingAnXPAccount, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(transferReceiptVOMapper.IsEnabledMessage.getString(R.string.Messages_gKt));
        builder.setValue(usingAnXPAccount.getBeneficiaryInformation().getBankInformation().getName());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit Messages_gKt(TransferReceiptVOMapper transferReceiptVOMapper, UsingAnXPAccount usingAnXPAccount, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferReceiptVOMapper, "");
        Intrinsics.checkNotNullParameter(usingAnXPAccount, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(transferReceiptVOMapper.IsEnabledMessage.getString(R.string.WakelockPlusApiCompanion));
        builder.setValue(usingAnXPAccount.getBeneficiaryInformation().getBankInformation().getBranch());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 3 / 0;
        }
        return unit;
    }

    private static final Unit WakelockPlusApi(TransferReceiptVOMapper transferReceiptVOMapper, UsingAnXPAccount usingAnXPAccount, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferReceiptVOMapper, "");
        Intrinsics.checkNotNullParameter(usingAnXPAccount, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(transferReceiptVOMapper.IsEnabledMessage.getString(R.string.IsEnabledMessage));
        builder.setValue(usingAnXPAccount.getBeneficiaryInformation().getBankInformation().getAccount());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 77;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessage(TransferReceiptVOMapper transferReceiptVOMapper, XPDigitalAccountBody xPDigitalAccountBody, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferReceiptVOMapper, "");
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(transferReceiptVOMapper.IsEnabledMessage.getString(R.string.ICustomTabsService_Parcel));
        builder.setValue(((TransferenceToOtherXPAccountResponse) xPDigitalAccountBody.getResult()).getCorrelationId());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 5;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessage(final TransferReceiptVOMapper transferReceiptVOMapper, final XPDigitalAccountBody xPDigitalAccountBody, final UsingAnXPAccount usingAnXPAccount, final WithdrawalStatus withdrawalStatus, Receipts receipts) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transferReceiptVOMapper, "");
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        Intrinsics.checkNotNullParameter(usingAnXPAccount, "");
        Intrinsics.checkNotNullParameter(withdrawalStatus, "");
        Intrinsics.checkNotNullParameter(receipts, "");
        receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.mapper.TransferReceiptVOMapper$$ExternalSyntheticLambda10
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 103;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = TransferReceiptVOMapper.ColorUtils(this.IsEnabledMessageCompanion, xPDigitalAccountBody, (Receipt.Builder) obj);
                int i5 = ColorUtils + 55;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        });
        receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.mapper.TransferReceiptVOMapper$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 17;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    TransferReceiptVOMapper.FlutterError(this.FlutterError, usingAnXPAccount, (Receipt.Builder) obj);
                    throw null;
                }
                Unit unitFlutterError = TransferReceiptVOMapper.FlutterError(this.FlutterError, usingAnXPAccount, (Receipt.Builder) obj);
                int i4 = ColorUtilsCompanion + 109;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitFlutterError;
                }
                obj2.hashCode();
                throw null;
            }
        });
        receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.mapper.TransferReceiptVOMapper$$ExternalSyntheticLambda12
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 31;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {this.ColorUtilsCompanion, withdrawalStatus, xPDigitalAccountBody, (Receipt.Builder) obj};
                    int iIsEnabledMessage = DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage();
                    return (Unit) TransferReceiptVOMapper.IsEnabledMessage(450790712, -450790712, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), objArr, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage);
                }
                Object[] objArr2 = {this.ColorUtilsCompanion, withdrawalStatus, xPDigitalAccountBody, (Receipt.Builder) obj};
                int iIsEnabledMessage2 = DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage();
                throw null;
            }
        });
        receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.mapper.TransferReceiptVOMapper$$ExternalSyntheticLambda13
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 101;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Object[] objArr = {this.ColorUtils, usingAnXPAccount, (Receipt.Builder) obj};
                    int iIsEnabledMessage = DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage();
                    unit = (Unit) TransferReceiptVOMapper.IsEnabledMessage(265861504, -265861503, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), objArr, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage);
                    int i4 = 19 / 0;
                } else {
                    Object[] objArr2 = {this.ColorUtils, usingAnXPAccount, (Receipt.Builder) obj};
                    int iIsEnabledMessage2 = DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage();
                    unit = (Unit) TransferReceiptVOMapper.IsEnabledMessage(265861504, -265861503, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), objArr2, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage2);
                }
                int i5 = IsEnabledMessageCompanion + 3;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unit;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.mapper.TransferReceiptVOMapper$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 9;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    Object[] objArr = {this.IsEnabledMessageCompanion, usingAnXPAccount, (Receipt.Builder) obj};
                    int iIsEnabledMessage = DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage();
                    throw null;
                }
                Object[] objArr2 = {this.IsEnabledMessageCompanion, usingAnXPAccount, (Receipt.Builder) obj};
                int iIsEnabledMessage2 = DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage();
                Unit unit = (Unit) TransferReceiptVOMapper.IsEnabledMessage(-954215268, 954215273, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), objArr2, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage2);
                int i4 = IsEnabledMessage + 95;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        });
        receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.mapper.TransferReceiptVOMapper$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 27;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr = {this.ColorUtilsCompanion, usingAnXPAccount, (Receipt.Builder) obj};
                int iIsEnabledMessage = DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage();
                Unit unit = (Unit) TransferReceiptVOMapper.IsEnabledMessage(1952537591, -1952537588, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), objArr, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage);
                int i5 = FlutterError + 69;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        });
        receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.mapper.TransferReceiptVOMapper$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 49;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = TransferReceiptVOMapper.ColorUtilsCompanion(this.IsEnabledMessageCompanion, usingAnXPAccount, (Receipt.Builder) obj);
                int i5 = IsEnabledMessage + 13;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        });
        receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.mapper.TransferReceiptVOMapper$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 49;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = TransferReceiptVOMapper.IsEnabledMessageCompanion(this.ColorUtils, xPDigitalAccountBody, (Receipt.Builder) obj);
                int i5 = IsEnabledMessage + 3;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtilsCompanion + 19;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final TransferReceiptVOMapper transferReceiptVOMapper = (TransferReceiptVOMapper) objArr[0];
        final WithdrawalStatus withdrawalStatus = (WithdrawalStatus) objArr[1];
        final XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) objArr[2];
        final UsingAnXPAccount usingAnXPAccount = (UsingAnXPAccount) objArr[3];
        ReceiptVOSections.Builder builder = (ReceiptVOSections.Builder) objArr[4];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transferReceiptVOMapper, "");
        Intrinsics.checkNotNullParameter(withdrawalStatus, "");
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        Intrinsics.checkNotNullParameter(usingAnXPAccount, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.paymentInfo(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.mapper.TransferReceiptVOMapper$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 69;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    unitIsEnabledMessageCompanion = TransferReceiptVOMapper.IsEnabledMessageCompanion(this.ColorUtilsCompanion, withdrawalStatus, xPDigitalAccountBody, (ReceiptVOInfo.Builder) obj);
                    int i4 = 16 / 0;
                } else {
                    unitIsEnabledMessageCompanion = TransferReceiptVOMapper.IsEnabledMessageCompanion(this.ColorUtilsCompanion, withdrawalStatus, xPDigitalAccountBody, (ReceiptVOInfo.Builder) obj);
                }
                int i5 = IsEnabledMessage + 109;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        builder.paymentStatus(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.mapper.TransferReceiptVOMapper$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 53;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                TransferReceiptVOMapper transferReceiptVOMapper2 = this.ColorUtils;
                if (i4 == 0) {
                    return TransferReceiptVOMapper.ColorUtils(transferReceiptVOMapper2, withdrawalStatus, (ReceiptVOStatus.Builder) obj);
                }
                Unit unitColorUtils = TransferReceiptVOMapper.ColorUtils(transferReceiptVOMapper2, withdrawalStatus, (ReceiptVOStatus.Builder) obj);
                int i5 = 40 / 0;
                return unitColorUtils;
            }
        });
        builder.callToAction(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.mapper.TransferReceiptVOMapper$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 103;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = TransferReceiptVOMapper.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (ReceiptVOAction.Builder) obj);
                int i5 = ColorUtilsCompanion + 87;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        });
        builder.receipts(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.mapper.TransferReceiptVOMapper$$ExternalSyntheticLambda7
            private static int IsEnabledMessage = 0;
            private static int WakelockPlusApiCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 105;
                WakelockPlusApiCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object[] objArr2 = {this.ColorUtils, xPDigitalAccountBody, usingAnXPAccount, withdrawalStatus, (Receipts) obj};
                int iIsEnabledMessage = DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage();
                Unit unit = (Unit) TransferReceiptVOMapper.IsEnabledMessage(-1014627165, 1014627169, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), objArr2, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage);
                int i5 = WakelockPlusApiCompanion + 91;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        });
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtilsCompanion + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 72 / 0;
        }
        return unit;
    }

    private final String ColorUtils(WithdrawalStatus p0, int p1, int p2) {
        int i = 2 % 2;
        Resources resources = this.IsEnabledMessage;
        int i2 = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        if (i2 != 1) {
            int i3 = ColorUtils;
            int i4 = i3 + 123;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (i2 != 2) {
                int i6 = i3 + 105;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                p1 = R.string.ToggleMessage;
            } else {
                p1 = p2;
            }
        }
        String string = resources.getString(p1);
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i8 = ColorUtils + 103;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return string;
    }

    private final String ColorUtilsCompanion(WithdrawalStatus p0) {
        int i;
        int i2 = 2 % 2;
        Resources resources = this.IsEnabledMessage;
        int i3 = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        if (i3 != 1) {
            int i4 = ColorUtilsCompanion + 47;
            int i5 = i4 % 128;
            ColorUtils = i5;
            int i6 = i4 % 2;
            if (i3 != 2) {
                int i7 = i5 + 61;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i = R.string.CoroutineDebuggingKt;
            } else {
                i = R.string.WakelockPlusApiCodec;
            }
        } else {
            i = R.string.WakelockPlusApiCompanioncodec2;
        }
        String string = resources.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    private ReceiptVO FlutterError(final XPDigitalAccountBody<TransferenceToOtherXPAccountResponse> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final UsingAnXPAccount usingAnXPAccountIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion();
        WithdrawalStatus.Companion companion = WithdrawalStatus.INSTANCE;
        final WithdrawalStatus withdrawalStatusColorUtilsCompanion = WithdrawalStatus.Companion.ColorUtilsCompanion(p0.getResult().getStatus());
        ReceiptVO.Companion companion2 = ReceiptVO.INSTANCE;
        ReceiptVO.Builder builder = new ReceiptVO.Builder();
        builder.usingAs(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.mapper.TransferReceiptVOMapper$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 97;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                TransferReceiptVOMapper transferReceiptVOMapper = this.FlutterError;
                if (i4 != 0) {
                    return TransferReceiptVOMapper.IsEnabledMessageCompanion(transferReceiptVOMapper, withdrawalStatusColorUtilsCompanion, (ReceiptVOText.Builder) obj);
                }
                Unit unitIsEnabledMessageCompanion = TransferReceiptVOMapper.IsEnabledMessageCompanion(transferReceiptVOMapper, withdrawalStatusColorUtilsCompanion, (ReceiptVOText.Builder) obj);
                int i5 = 96 / 0;
                return unitIsEnabledMessageCompanion;
            }
        });
        builder.withSections(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.mapper.TransferReceiptVOMapper$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int ToggleMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ToggleMessage + 65;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = TransferReceiptVOMapper.FlutterError(this.IsEnabledMessageCompanion, withdrawalStatusColorUtilsCompanion, p0, usingAnXPAccountIsEnabledMessageCompanion, (ReceiptVOSections.Builder) obj);
                int i5 = ColorUtils + 53;
                ToggleMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        });
        ReceiptVO receiptVOBuild = builder.build();
        int i2 = ColorUtilsCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return receiptVOBuild;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        TransferReceiptVOMapper transferReceiptVOMapper = (TransferReceiptVOMapper) objArr[0];
        UsingAnXPAccount usingAnXPAccount = (UsingAnXPAccount) objArr[1];
        Receipt.Builder builder = (Receipt.Builder) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(transferReceiptVOMapper, usingAnXPAccount, builder);
        int i4 = ColorUtilsCompanion + 117;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessageCompanion;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        TransferReceiptVOMapper transferReceiptVOMapper = (TransferReceiptVOMapper) objArr[0];
        UsingAnXPAccount usingAnXPAccount = (UsingAnXPAccount) objArr[1];
        Receipt.Builder builder = (Receipt.Builder) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(transferReceiptVOMapper, usingAnXPAccount, builder);
        int i4 = ColorUtilsCompanion + 115;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return unitMessages_gKt;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TransferReceiptVOMapper transferReceiptVOMapper = (TransferReceiptVOMapper) objArr[0];
        UsingAnXPAccount usingAnXPAccount = (UsingAnXPAccount) objArr[1];
        Receipt.Builder builder = (Receipt.Builder) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(transferReceiptVOMapper, usingAnXPAccount, builder);
        int i4 = ColorUtils + 121;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessage;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        TransferReceiptVOMapper transferReceiptVOMapper = (TransferReceiptVOMapper) objArr[0];
        WithdrawalStatus withdrawalStatus = (WithdrawalStatus) objArr[1];
        XPDigitalAccountBody xPDigitalAccountBody = (XPDigitalAccountBody) objArr[2];
        Receipt.Builder builder = (Receipt.Builder) objArr[3];
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(transferReceiptVOMapper, withdrawalStatus, xPDigitalAccountBody, builder);
        }
        IsEnabledMessage(transferReceiptVOMapper, withdrawalStatus, xPDigitalAccountBody, builder);
        throw null;
    }

    private static final Unit IsEnabledMessage(TransferReceiptVOMapper transferReceiptVOMapper, WithdrawalStatus withdrawalStatus, XPDigitalAccountBody xPDigitalAccountBody, UsingAnXPAccount usingAnXPAccount, ReceiptVOSections.Builder builder) {
        Object[] objArr = {transferReceiptVOMapper, withdrawalStatus, xPDigitalAccountBody, usingAnXPAccount, builder};
        int iIsEnabledMessage = DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage();
        return (Unit) IsEnabledMessage(-1017139277, 1017139279, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), objArr, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage);
    }

    public static /* synthetic */ Unit FlutterError(TransferReceiptVOMapper transferReceiptVOMapper, XPDigitalAccountBody xPDigitalAccountBody, UsingAnXPAccount usingAnXPAccount, WithdrawalStatus withdrawalStatus, Receipts receipts) {
        Object[] objArr = {transferReceiptVOMapper, xPDigitalAccountBody, usingAnXPAccount, withdrawalStatus, receipts};
        int iIsEnabledMessage = DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage();
        return (Unit) IsEnabledMessage(-1014627165, 1014627169, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), objArr, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(TransferReceiptVOMapper transferReceiptVOMapper, WithdrawalStatus withdrawalStatus, XPDigitalAccountBody xPDigitalAccountBody, Receipt.Builder builder) {
        Object[] objArr = {transferReceiptVOMapper, withdrawalStatus, xPDigitalAccountBody, builder};
        int iIsEnabledMessage = DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage();
        return (Unit) IsEnabledMessage(450790712, -450790712, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), objArr, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(TransferReceiptVOMapper transferReceiptVOMapper, WithdrawalStatus withdrawalStatus, XPDigitalAccountBody xPDigitalAccountBody, ReceiptVOInfo.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(transferReceiptVOMapper, withdrawalStatus, xPDigitalAccountBody, builder);
        int i4 = ColorUtilsCompanion + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit ColorUtils(TransferReceiptVOMapper transferReceiptVOMapper, UsingAnXPAccount usingAnXPAccount, Receipt.Builder builder) {
        Object[] objArr = {transferReceiptVOMapper, usingAnXPAccount, builder};
        int iIsEnabledMessage = DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage();
        return (Unit) IsEnabledMessage(265861504, -265861503, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), objArr, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(TransferReceiptVOMapper transferReceiptVOMapper, UsingAnXPAccount usingAnXPAccount, Receipt.Builder builder) {
        Object[] objArr = {transferReceiptVOMapper, usingAnXPAccount, builder};
        int iIsEnabledMessage = DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage();
        return (Unit) IsEnabledMessage(-954215268, 954215273, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), objArr, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage);
    }

    public static /* synthetic */ Unit ColorUtils(TransferReceiptVOMapper transferReceiptVOMapper, WithdrawalStatus withdrawalStatus, ReceiptVOStatus.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(transferReceiptVOMapper, withdrawalStatus, builder);
        int i4 = ColorUtilsCompanion + 3;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(TransferReceiptVOMapper transferReceiptVOMapper, ReceiptVOAction.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(transferReceiptVOMapper, builder);
        if (i3 != 0) {
            int i4 = 58 / 0;
        }
        int i5 = ColorUtils + 103;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 54 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ Unit IsEnabledMessage(TransferReceiptVOMapper transferReceiptVOMapper, UsingAnXPAccount usingAnXPAccount, Receipt.Builder builder) {
        Object[] objArr = {transferReceiptVOMapper, usingAnXPAccount, builder};
        int iIsEnabledMessage = DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage();
        return (Unit) IsEnabledMessage(1952537591, -1952537588, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), objArr, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), iIsEnabledMessage);
    }

    public static /* synthetic */ Unit FlutterError(TransferReceiptVOMapper transferReceiptVOMapper, UsingAnXPAccount usingAnXPAccount, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return WakelockPlusApiCompanion(transferReceiptVOMapper, usingAnXPAccount, builder);
        }
        WakelockPlusApiCompanion(transferReceiptVOMapper, usingAnXPAccount, builder);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(TransferReceiptVOMapper transferReceiptVOMapper, WithdrawalStatus withdrawalStatus, XPDigitalAccountBody xPDigitalAccountBody, UsingAnXPAccount usingAnXPAccount, ReceiptVOSections.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessage = DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage();
            int iIsEnabledMessage2 = DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iIsEnabledMessage3 = DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage();
        int iIsEnabledMessage4 = DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage();
        Unit unit = (Unit) IsEnabledMessage(-1017139277, 1017139279, DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), DefaultDrmSessionManager$ReferenceCountListenerImpl$$ExternalSyntheticLambda0.IsEnabledMessage(), new Object[]{transferReceiptVOMapper, withdrawalStatus, xPDigitalAccountBody, usingAnXPAccount, builder}, iIsEnabledMessage4, iIsEnabledMessage3);
        int i3 = ColorUtilsCompanion + 13;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 38 / 0;
        }
        return unit;
    }

    public static /* synthetic */ Unit ColorUtils(TransferReceiptVOMapper transferReceiptVOMapper, XPDigitalAccountBody xPDigitalAccountBody, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(transferReceiptVOMapper, xPDigitalAccountBody, builder);
        int i4 = ColorUtils + 121;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(TransferReceiptVOMapper transferReceiptVOMapper, UsingAnXPAccount usingAnXPAccount, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            WakelockPlusApi(transferReceiptVOMapper, usingAnXPAccount, builder);
            obj.hashCode();
            throw null;
        }
        Unit unitWakelockPlusApi = WakelockPlusApi(transferReceiptVOMapper, usingAnXPAccount, builder);
        int i3 = ColorUtilsCompanion + 85;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return unitWakelockPlusApi;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[WithdrawalStatus.values().length];
            try {
                iArr[WithdrawalStatus.Sent.ordinal()] = 1;
                int i = ColorUtilsCompanion + 43;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WithdrawalStatus.Scheduled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WithdrawalStatus.Undefined.ordinal()] = 3;
                int i4 = IsEnabledMessage + 21;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i7 = ColorUtilsCompanion + 109;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(TransferReceiptVOMapper transferReceiptVOMapper, XPDigitalAccountBody xPDigitalAccountBody, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(transferReceiptVOMapper, xPDigitalAccountBody, builder);
        if (i3 == 0) {
            int i4 = 26 / 0;
        }
        int i5 = ColorUtils + 67;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(TransferReceiptVOMapper transferReceiptVOMapper, WithdrawalStatus withdrawalStatus, ReceiptVOText.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(transferReceiptVOMapper, withdrawalStatus, builder);
        }
        IsEnabledMessage(transferReceiptVOMapper, withdrawalStatus, builder);
        throw null;
    }
}
