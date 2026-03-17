package br.com.xpinc.finance.transference.ted.domain.mapper;

import android.content.res.Resources;
import br.com.xpinc.finance.navigations.deeplinks.transference.BankContactsHubDeeplink;
import br.com.xpinc.finance.navigations.deeplinks.transference.model.BankContactsLobbyType;
import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Request;
import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Response;
import br.com.xpinc.finance.transference.service.model.WithdrawalStatus;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder;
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
import com.qualtrics.digital.AbstractC0374c;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\f\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\f\u0010\u0010J'\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/domain/mapper/ReceiptMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Response;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "Landroid/content/res/Resources;", "p0", "Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "p1", "", "p2", "<init>", "(Landroid/content/res/Resources;Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;Ljava/lang/String;)V", "FlutterError", "(Lbr/com/xpinc/finance/transference/service/model/TransferenceUsingAgencyAndAccountV2Response;)Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "", "Lbr/com/xpinc/finance/transference/service/model/WithdrawalStatus;", "(I)Lbr/com/xpinc/finance/transference/service/model/WithdrawalStatus;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/service/model/WithdrawalStatus;II)Ljava/lang/String;", "(Lbr/com/xpinc/finance/transference/service/model/WithdrawalStatus;)Ljava/lang/String;", "Landroid/content/res/Resources;", "ColorUtils", "Lbr/com/xpinc/finance/transference/ted/domain/pattern/ITransferenceUsingAgencyAndAccountBuilder;", "IsEnabledMessage", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ReceiptMapper implements IMapper<TransferenceUsingAgencyAndAccountV2Response, ReceiptVO> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ITransferenceUsingAgencyAndAccountBuilder IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Resources ColorUtils;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i4;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = ~i3;
        int i11 = ~(i10 | i8);
        int i12 = i9 | i11 | (~(i4 | i3 | i5));
        int i13 = i7 | i10;
        int i14 = i9 | (~i13) | i11;
        int i15 = (~(i5 | i3)) | (~(i13 | i8)) | (~(i4 | i5));
        int i16 = i4 + i3 + i6 + ((-298151579) * i) + ((-427515960) * i2);
        int i17 = i16 * i16;
        int i18 = (i4 * (-431502880)) + 875560960 + ((-431502880) * i3) + ((-1881159201) * i12) + ((-532648894) * i14) + (1881159201 * i15) + (1449656320 * i6) + ((-16252928) * i) + (423624704 * i2) + (1109590016 * i17);
        int i19 = ((i4 * (-2003555040)) - 1632655964) + (i3 * (-2003555040)) + (i12 * (-423)) + (i14 * 846) + (i15 * 423) + (i6 * (-2003554617)) + (i * 1812671363) + (i2 * (-1519508360)) + (i17 * (-1288372224));
        switch (i18 + (i19 * i19 * (-1796407296))) {
            case 1:
                ReceiptMapper receiptMapper = (ReceiptMapper) objArr[0];
                WithdrawalStatus withdrawalStatus = (WithdrawalStatus) objArr[1];
                ReceiptVOText.Builder builder = (ReceiptVOText.Builder) objArr[2];
                int i20 = 2 % 2;
                int i21 = IsEnabledMessage + 71;
                ColorUtilsCompanion = i21 % 128;
                int i22 = i21 % 2;
                Intrinsics.checkNotNullParameter(receiptMapper, "");
                Intrinsics.checkNotNullParameter(withdrawalStatus, "");
                Intrinsics.checkNotNullParameter(builder, "");
                builder.setTitleText(receiptMapper.IsEnabledMessageCompanion(withdrawalStatus, R.string.ICustomTabsServiceStub, R.string.ICustomTabsCallback_Parcel));
                builder.setHeaderText(receiptMapper.ColorUtils.getString(R.string.IPostMessageService, receiptMapper.IsEnabledMessageCompanion(withdrawalStatus, R.string.INotificationSideChannel, R.string.AudioAttributesCompatParcelizer)));
                Unit unit = Unit.INSTANCE;
                int i23 = IsEnabledMessage + 19;
                ColorUtilsCompanion = i23 % 128;
                int i24 = i23 % 2;
                return unit;
            case 2:
                return ColorUtils(objArr);
            case 3:
                return IsEnabledMessage(objArr);
            case 4:
                return FlutterError(objArr);
            case 5:
                return ColorUtilsCompanion(objArr);
            case 6:
                return ToggleMessageCompanion(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    @Inject
    public ReceiptMapper(Resources resources, ITransferenceUsingAgencyAndAccountBuilder iTransferenceUsingAgencyAndAccountBuilder, String str) {
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(iTransferenceUsingAgencyAndAccountBuilder, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils = resources;
        this.IsEnabledMessage = iTransferenceUsingAgencyAndAccountBuilder;
        this.FlutterError = str;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        ReceiptMapper receiptMapper = (ReceiptMapper) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i2 % 128;
        TransferenceUsingAgencyAndAccountV2Response transferenceUsingAgencyAndAccountV2Response = (TransferenceUsingAgencyAndAccountV2Response) obj;
        if (i2 % 2 != 0) {
            return receiptMapper.FlutterError(transferenceUsingAgencyAndAccountV2Response);
        }
        receiptMapper.FlutterError(transferenceUsingAgencyAndAccountV2Response);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0042 A[PHI: r0
      0x0042: PHI (r0v2 java.lang.String) = (r0v1 java.lang.String), (r0v11 java.lang.String) binds: [B:8:0x0040, B:5:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Response r19, br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper r20, br.com.xpinc.finance.transference.service.model.WithdrawalStatus r21, br.com.xpinc.financecomponenents.success.model.ReceiptVOInfo.Builder r22) {
        /*
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = 2
            int r5 = r4 % r4
            int r5 = br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper.ColorUtilsCompanion
            int r5 = r5 + 25
            int r6 = r5 % 128
            br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper.IsEnabledMessage = r6
            int r5 = r5 % r4
            r6 = 1
            r7 = 0
            java.lang.String r8 = ""
            if (r5 != 0) goto L30
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r8)
            java.lang.String r0 = r19.getDateTime()
            r5 = 35
            int r5 = r5 / r7
            if (r0 == 0) goto L78
            goto L42
        L30:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r8)
            java.lang.String r0 = r19.getDateTime()
            if (r0 == 0) goto L78
        L42:
            android.content.res.Resources r5 = r1.ColorUtils
            int r15 = br.com.xpinc.finance.transference.ted.R.string.INotificationSideChannel_Parcel
            int r9 = br.com.xpinc.finance.transference.ted.R.string.IEngagementSignalsCallback_Parcel
            int r10 = br.com.xpinc.finance.transference.ted.R.string.IPostMessageServiceDefault
            java.lang.String r16 = r1.IsEnabledMessageCompanion(r2, r9, r10)
            r10 = 0
            r11 = 0
            java.lang.String r12 = "dd/MM/yyyy"
            r13 = 0
            r14 = 0
            r17 = 27
            r9 = r0
            r18 = r15
            r15 = r17
            java.lang.String r17 = br.com.xpinc.finance.extensions.FinanceDateExtKt.IsEnabledMessageCompanion(r9, r10, r11, r12, r13, r14, r15)
            java.lang.String r12 = "HH:mm:ss"
            r15 = 27
            java.lang.String r0 = br.com.xpinc.finance.extensions.FinanceDateExtKt.IsEnabledMessageCompanion(r9, r10, r11, r12, r13, r14, r15)
            r9 = 3
            java.lang.Object[] r9 = new java.lang.Object[r9]
            r9[r7] = r16
            r9[r6] = r17
            r9[r4] = r0
            r0 = r18
            java.lang.String r0 = r5.getString(r0, r9)
            if (r0 != 0) goto L8f
        L78:
            android.content.res.Resources r0 = r1.ColorUtils
            int r5 = br.com.xpinc.finance.transference.ted.R.string.read
            int r9 = br.com.xpinc.finance.transference.ted.R.string.IEngagementSignalsCallback_Parcel
            int r10 = br.com.xpinc.finance.transference.ted.R.string.IPostMessageServiceDefault
            java.lang.String r1 = r1.IsEnabledMessageCompanion(r2, r9, r10)
            java.lang.Object[] r2 = new java.lang.Object[r6]
            r2[r7] = r1
            java.lang.String r0 = r0.getString(r5, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r8)
        L8f:
            r3.setText(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            int r1 = br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper.IsEnabledMessage
            int r1 = r1 + 57
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper.ColorUtilsCompanion = r2
            int r1 = r1 % r4
            if (r1 != 0) goto La0
            return r0
        La0:
            r0 = 0
            r0.hashCode()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper.ColorUtils(br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Response, br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper, br.com.xpinc.finance.transference.service.model.WithdrawalStatus, br.com.xpinc.financecomponenents.success.model.ReceiptVOInfo$Builder):kotlin.Unit");
    }

    private static final Unit ColorUtilsCompanion(ReceiptMapper receiptMapper, WithdrawalStatus withdrawalStatus, ReceiptVOStatus.Builder builder) {
        ReceiptVOStatusIcon.Clock clock;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(receiptMapper, "");
        Intrinsics.checkNotNullParameter(withdrawalStatus, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setTitle(receiptMapper.ColorUtils.getString(R.string.ITrustedWebActivityServiceStubProxy));
        builder.setDescription(receiptMapper.IsEnabledMessageCompanion(withdrawalStatus));
        if (withdrawalStatus == WithdrawalStatus.Sent) {
            int i4 = IsEnabledMessage + 97;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            clock = ReceiptVOStatusIcon.Check.INSTANCE;
        } else {
            clock = ReceiptVOStatusIcon.Clock.INSTANCE;
        }
        builder.setIcon(clock);
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtils(ReceiptMapper receiptMapper, ReceiptVOAction.Builder builder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(receiptMapper, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(receiptMapper.ColorUtils.getString(R.string.Messages_gKt));
        builder.setIcon(R.drawable.IsEnabledMessage);
        builder.setActionToTake(new BankContactsHubDeeplink(receiptMapper.FlutterError, BankContactsLobbyType.TRANSFERENCE_LOBBY).FlutterError());
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 64 / 0;
        }
        return unit;
    }

    private static final Unit ColorUtils(ReceiptMapper receiptMapper, TransferenceUsingAgencyAndAccountV2Response transferenceUsingAgencyAndAccountV2Response, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(receiptMapper, "");
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountV2Response, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(receiptMapper.ColorUtils.getString(R.string.ITrustedWebActivityServiceStub));
        builder.setValue(transferenceUsingAgencyAndAccountV2Response.getAmount());
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ToggleMessage(ReceiptMapper receiptMapper, TransferenceUsingAgencyAndAccountV2Response transferenceUsingAgencyAndAccountV2Response, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(receiptMapper, "");
            Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountV2Response, "");
            Intrinsics.checkNotNullParameter(builder, "");
            builder.setLabel(receiptMapper.ColorUtils.getString(R.string.IEngagementSignalsCallbackStub));
            builder.setValue(transferenceUsingAgencyAndAccountV2Response.getBeneficiaryName());
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(receiptMapper, "");
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountV2Response, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(receiptMapper.ColorUtils.getString(R.string.IEngagementSignalsCallbackStub));
        builder.setValue(transferenceUsingAgencyAndAccountV2Response.getBeneficiaryName());
        int i3 = 67 / 0;
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtils(ReceiptMapper receiptMapper, WithdrawalStatus withdrawalStatus, TransferenceUsingAgencyAndAccountV2Response transferenceUsingAgencyAndAccountV2Response, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(receiptMapper, "");
        Intrinsics.checkNotNullParameter(withdrawalStatus, "");
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountV2Response, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(receiptMapper.IsEnabledMessageCompanion(withdrawalStatus, R.string.ICustomTabsService, R.string.ICustomTabsCallbackStub));
        builder.setValue(transferenceUsingAgencyAndAccountV2Response.getProcessDate());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ReceiptMapper receiptMapper = (ReceiptMapper) objArr[0];
        String str = (String) objArr[1];
        Receipt.Builder builder = (Receipt.Builder) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(receiptMapper, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(builder, "");
            builder.setLabel(receiptMapper.ColorUtils.getString(R.string._BOUNDARY));
            builder.setValue(str);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(receiptMapper, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(receiptMapper.ColorUtils.getString(R.string._BOUNDARY));
        builder.setValue(str);
        int i3 = 70 / 0;
        return Unit.INSTANCE;
    }

    private static final Unit IsEnabledMessage(ReceiptMapper receiptMapper, String str, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(receiptMapper, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(builder, "");
            builder.setLabel(receiptMapper.ColorUtils.getString(R.string.ArtificialStackFrames));
            builder.setValue(str);
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(receiptMapper, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(receiptMapper.ColorUtils.getString(R.string.ArtificialStackFrames));
        builder.setValue(str);
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit ToggleMessage(ReceiptMapper receiptMapper, String str, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(receiptMapper, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(receiptMapper.ColorUtils.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0));
        builder.setValue(str);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ColorUtilsCompanion(ReceiptMapper receiptMapper, TransferenceUsingAgencyAndAccountV2Request transferenceUsingAgencyAndAccountV2Request, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(receiptMapper, "");
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountV2Request, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(receiptMapper.ColorUtils.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda1));
        builder.setValue(transferenceUsingAgencyAndAccountV2Request.getBeneficiary().getAgencyCode());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ReceiptMapper receiptMapper = (ReceiptMapper) objArr[0];
        TransferenceUsingAgencyAndAccountV2Request transferenceUsingAgencyAndAccountV2Request = (TransferenceUsingAgencyAndAccountV2Request) objArr[1];
        Receipt.Builder builder = (Receipt.Builder) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(receiptMapper, "");
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountV2Request, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(receiptMapper.ColorUtils.getString(R.string.WakelockPlusApiCompanioncodec2));
        builder.setValue(transferenceUsingAgencyAndAccountV2Request.getBeneficiary().getAccount());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessage(ReceiptMapper receiptMapper, TransferenceUsingAgencyAndAccountV2Response transferenceUsingAgencyAndAccountV2Response, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(receiptMapper, "");
            Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountV2Response, "");
            Intrinsics.checkNotNullParameter(builder, "");
            builder.setLabel(receiptMapper.ColorUtils.getString(R.string.ITrustedWebActivityCallback));
            builder.setValue(transferenceUsingAgencyAndAccountV2Response.getCorrelationId());
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(receiptMapper, "");
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountV2Response, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(receiptMapper.ColorUtils.getString(R.string.ITrustedWebActivityCallback));
        builder.setValue(transferenceUsingAgencyAndAccountV2Response.getCorrelationId());
        Unit unit2 = Unit.INSTANCE;
        int i3 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        throw null;
    }

    private static final Unit IsEnabledMessage(final TransferenceUsingAgencyAndAccountV2Request transferenceUsingAgencyAndAccountV2Request, final ReceiptMapper receiptMapper, final TransferenceUsingAgencyAndAccountV2Response transferenceUsingAgencyAndAccountV2Response, final WithdrawalStatus withdrawalStatus, final String str, Receipts receipts) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountV2Request, "");
        Intrinsics.checkNotNullParameter(receiptMapper, "");
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountV2Response, "");
        Intrinsics.checkNotNullParameter(withdrawalStatus, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(receipts, "");
        receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper$$ExternalSyntheticLambda7
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 107;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    ReceiptMapper.ColorUtilsCompanion(this.ColorUtilsCompanion, transferenceUsingAgencyAndAccountV2Response, (Receipt.Builder) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = ReceiptMapper.ColorUtilsCompanion(this.ColorUtilsCompanion, transferenceUsingAgencyAndAccountV2Response, (Receipt.Builder) obj);
                int i4 = IsEnabledMessage + 65;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtilsCompanion;
            }
        });
        receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper$$ExternalSyntheticLambda8
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 13;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = ReceiptMapper.IsEnabledMessageCompanion(this.FlutterError, transferenceUsingAgencyAndAccountV2Response, (Receipt.Builder) obj);
                int i5 = IsEnabledMessage + 45;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper$$ExternalSyntheticLambda9
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 99;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    ReceiptMapper.IsEnabledMessage(this.ColorUtilsCompanion, withdrawalStatus, transferenceUsingAgencyAndAccountV2Response, (Receipt.Builder) obj);
                    throw null;
                }
                Unit unitIsEnabledMessage = ReceiptMapper.IsEnabledMessage(this.ColorUtilsCompanion, withdrawalStatus, transferenceUsingAgencyAndAccountV2Response, (Receipt.Builder) obj);
                int i4 = IsEnabledMessageCompanion + 75;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessage;
            }
        });
        final String receiptComment = transferenceUsingAgencyAndAccountV2Request.getReceiptComment();
        if (receiptComment != null) {
            receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper$$ExternalSyntheticLambda10
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 11;
                    IsEnabledMessage = i3 % 128;
                    if (i3 % 2 == 0) {
                        ReceiptMapper.IsEnabledMessageCompanion(this.ColorUtils, receiptComment, (Receipt.Builder) obj);
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                    Unit unitIsEnabledMessageCompanion = ReceiptMapper.IsEnabledMessageCompanion(this.ColorUtils, receiptComment, (Receipt.Builder) obj);
                    int i4 = IsEnabledMessageCompanion + 81;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    return unitIsEnabledMessageCompanion;
                }
            });
            int i2 = ColorUtilsCompanion + 121;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        }
        final String document = transferenceUsingAgencyAndAccountV2Request.getBeneficiary().getDocument();
        if (document != null) {
            receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper$$ExternalSyntheticLambda11
                private static int ColorUtils = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 89;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    ReceiptMapper receiptMapper2 = this.IsEnabledMessage;
                    if (i6 == 0) {
                        return ReceiptMapper.ColorUtilsCompanion(receiptMapper2, document, (Receipt.Builder) obj);
                    }
                    ReceiptMapper.ColorUtilsCompanion(receiptMapper2, document, (Receipt.Builder) obj);
                    throw null;
                }
            });
            int i4 = IsEnabledMessage + 71;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper$$ExternalSyntheticLambda12
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 91;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                ReceiptMapper receiptMapper2 = this.ColorUtilsCompanion;
                if (i8 == 0) {
                    return ReceiptMapper.ColorUtils(receiptMapper2, str, (Receipt.Builder) obj);
                }
                Unit unitColorUtils = ReceiptMapper.ColorUtils(receiptMapper2, str, (Receipt.Builder) obj);
                int i9 = 42 / 0;
                return unitColorUtils;
            }
        });
        receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper$$ExternalSyntheticLambda13
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 69;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                ReceiptMapper receiptMapper2 = this.FlutterError;
                if (i8 != 0) {
                    return ReceiptMapper.ColorUtils(receiptMapper2, transferenceUsingAgencyAndAccountV2Request, (Receipt.Builder) obj);
                }
                Unit unitColorUtils = ReceiptMapper.ColorUtils(receiptMapper2, transferenceUsingAgencyAndAccountV2Request, (Receipt.Builder) obj);
                int i9 = 36 / 0;
                return unitColorUtils;
            }
        });
        receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper$$ExternalSyntheticLambda14
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 17;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 == 0) {
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unit = (Unit) ReceiptMapper.FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1462255909, -1462255905, AbstractC0374c.IsEnabledMessage(), new Object[]{this.FlutterError, transferenceUsingAgencyAndAccountV2Request, (Receipt.Builder) obj}, AbstractC0374c.IsEnabledMessage());
                int i8 = ColorUtils + 125;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                return unit;
            }
        });
        receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 3;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                Unit unitFlutterError = ReceiptMapper.FlutterError(this.ColorUtils, transferenceUsingAgencyAndAccountV2Response, (Receipt.Builder) obj);
                int i9 = ColorUtilsCompanion + 67;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                return unitFlutterError;
            }
        });
        return Unit.INSTANCE;
    }

    private static final Unit IsEnabledMessage(final TransferenceUsingAgencyAndAccountV2Response transferenceUsingAgencyAndAccountV2Response, final ReceiptMapper receiptMapper, final WithdrawalStatus withdrawalStatus, final TransferenceUsingAgencyAndAccountV2Request transferenceUsingAgencyAndAccountV2Request, final String str, ReceiptVOSections.Builder builder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountV2Response, "");
        Intrinsics.checkNotNullParameter(receiptMapper, "");
        Intrinsics.checkNotNullParameter(withdrawalStatus, "");
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountV2Request, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.paymentInfo(new Function1() { // from class: br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 85;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = ReceiptMapper.IsEnabledMessageCompanion(transferenceUsingAgencyAndAccountV2Response, receiptMapper, withdrawalStatus, (ReceiptVOInfo.Builder) obj);
                int i5 = ColorUtils + 33;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        builder.paymentStatus(new Function1() { // from class: br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 57;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = ReceiptMapper.ColorUtils(this.ColorUtils, withdrawalStatus, (ReceiptVOStatus.Builder) obj);
                int i5 = IsEnabledMessageCompanion + 29;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        });
        builder.callToAction(new Function1() { // from class: br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 111;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ReceiptMapper receiptMapper2 = this.IsEnabledMessageCompanion;
                ReceiptVOAction.Builder builder2 = (ReceiptVOAction.Builder) obj;
                if (i4 != 0) {
                    return ReceiptMapper.IsEnabledMessageCompanion(receiptMapper2, builder2);
                }
                ReceiptMapper.IsEnabledMessageCompanion(receiptMapper2, builder2);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        builder.receipts(new Function1() { // from class: br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper$$ExternalSyntheticLambda5
            private static int Messages_gKt = 0;
            private static int ToggleMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = Messages_gKt + 95;
                ToggleMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = ReceiptMapper.ColorUtils(transferenceUsingAgencyAndAccountV2Request, receiptMapper, transferenceUsingAgencyAndAccountV2Response, withdrawalStatus, str, (Receipts) obj);
                int i5 = ToggleMessage + 47;
                Messages_gKt = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        });
        Unit unit = Unit.INSTANCE;
        int i2 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        WithdrawalStatus withdrawalStatus;
        int iIntValue = ((Number) objArr[0]).intValue();
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        if (iIntValue == 1) {
            withdrawalStatus = WithdrawalStatus.Sent;
        } else if (iIntValue != 2) {
            int i5 = i3 + 125;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                withdrawalStatus = WithdrawalStatus.Undefined;
                int i6 = 44 / 0;
            } else {
                withdrawalStatus = WithdrawalStatus.Undefined;
            }
        } else {
            withdrawalStatus = WithdrawalStatus.Scheduled;
        }
        int i7 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 != 0) {
            return withdrawalStatus;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final String IsEnabledMessageCompanion(WithdrawalStatus p0, int p1, int p2) {
        int i = 2 % 2;
        Resources resources = this.ColorUtils;
        int i2 = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        if (i2 != 1) {
            int i3 = IsEnabledMessage;
            int i4 = i3 + 11;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (i2 == 2) {
                p1 = p2;
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                int i6 = i3 + 87;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = R.string.ToggleMessage;
                    throw null;
                }
                p1 = R.string.ToggleMessage;
                int i8 = ColorUtilsCompanion + 75;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
            }
        }
        String string = resources.getString(p1);
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    private final String IsEnabledMessageCompanion(WithdrawalStatus p0) {
        int i;
        int i2 = 2 % 2;
        Resources resources = this.ColorUtils;
        int i3 = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        if (i3 == 1) {
            i = R.string.ICustomTabsCallbackStubProxy;
        } else if (i3 != 2) {
            int i4 = ColorUtilsCompanion;
            int i5 = i4 + 51;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            int i7 = i4 + 93;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = R.string.ICustomTabsService_Parcel;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            i = R.string.ICustomTabsService_Parcel;
        } else {
            i = R.string.ICustomTabsServiceDefault;
        }
        String string = resources.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    private ReceiptVO FlutterError(final TransferenceUsingAgencyAndAccountV2Response p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final TransferenceUsingAgencyAndAccountV2Request transferenceUsingAgencyAndAccountV2RequestColorUtils = this.IsEnabledMessage.ColorUtils();
        final String strFlutterError = this.IsEnabledMessage.FlutterError();
        final WithdrawalStatus withdrawalStatus = (WithdrawalStatus) FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -1512696879, 1512696882, AbstractC0374c.IsEnabledMessage(), new Object[]{Integer.valueOf(p0.getStatus())}, AbstractC0374c.IsEnabledMessage());
        ReceiptVO.Companion companion = ReceiptVO.INSTANCE;
        ReceiptVO.Builder builder = new ReceiptVO.Builder();
        builder.usingAs(new Function1() { // from class: br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 95;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    ReceiptMapper.ColorUtilsCompanion(this.ColorUtilsCompanion, withdrawalStatus, (ReceiptVOText.Builder) obj);
                    throw null;
                }
                Unit unitColorUtilsCompanion = ReceiptMapper.ColorUtilsCompanion(this.ColorUtilsCompanion, withdrawalStatus, (ReceiptVOText.Builder) obj);
                int i4 = IsEnabledMessage + 45;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 11 / 0;
                }
                return unitColorUtilsCompanion;
            }
        });
        builder.withSections(new Function1() { // from class: br.com.xpinc.finance.transference.ted.domain.mapper.ReceiptMapper$$ExternalSyntheticLambda6
            private static int Messages_gKt = 1;
            private static int ToggleMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = Messages_gKt + 67;
                ToggleMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    obj2.hashCode();
                    throw null;
                }
                Unit unit = (Unit) ReceiptMapper.FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -471777227, 471777233, AbstractC0374c.IsEnabledMessage(), new Object[]{p0, this, withdrawalStatus, transferenceUsingAgencyAndAccountV2RequestColorUtils, strFlutterError, (ReceiptVOSections.Builder) obj}, AbstractC0374c.IsEnabledMessage());
                int i4 = Messages_gKt + 111;
                ToggleMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return unit;
                }
                obj2.hashCode();
                throw null;
            }
        });
        ReceiptVO receiptVOBuild = builder.build();
        int i2 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return receiptVOBuild;
        }
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        TransferenceUsingAgencyAndAccountV2Response transferenceUsingAgencyAndAccountV2Response = (TransferenceUsingAgencyAndAccountV2Response) objArr[0];
        ReceiptMapper receiptMapper = (ReceiptMapper) objArr[1];
        WithdrawalStatus withdrawalStatus = (WithdrawalStatus) objArr[2];
        TransferenceUsingAgencyAndAccountV2Request transferenceUsingAgencyAndAccountV2Request = (TransferenceUsingAgencyAndAccountV2Request) objArr[3];
        String str = (String) objArr[4];
        ReceiptVOSections.Builder builder = (ReceiptVOSections.Builder) objArr[5];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(transferenceUsingAgencyAndAccountV2Response, receiptMapper, withdrawalStatus, transferenceUsingAgencyAndAccountV2Request, str, builder);
        int i4 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ReceiptMapper receiptMapper = (ReceiptMapper) objArr[0];
        TransferenceUsingAgencyAndAccountV2Request transferenceUsingAgencyAndAccountV2Request = (TransferenceUsingAgencyAndAccountV2Request) objArr[1];
        Receipt.Builder builder = (Receipt.Builder) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -783155486, 783155488, AbstractC0374c.IsEnabledMessage(), new Object[]{receiptMapper, transferenceUsingAgencyAndAccountV2Request, builder}, AbstractC0374c.IsEnabledMessage());
        int i4 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [br.com.xpinc.financecomponenents.success.model.ReceiptVO, java.lang.Object] */
    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ ReceiptVO IsEnabledMessageCompanion(TransferenceUsingAgencyAndAccountV2Response transferenceUsingAgencyAndAccountV2Response) {
        ?? FlutterError = FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -1928431415, 1928431420, AbstractC0374c.IsEnabledMessage(), new Object[]{this, transferenceUsingAgencyAndAccountV2Response}, AbstractC0374c.IsEnabledMessage());
        return FlutterError;
    }

    private static final Unit FlutterError(ReceiptMapper receiptMapper, TransferenceUsingAgencyAndAccountV2Request transferenceUsingAgencyAndAccountV2Request, Receipt.Builder builder) {
        return (Unit) FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -783155486, 783155488, AbstractC0374c.IsEnabledMessage(), new Object[]{receiptMapper, transferenceUsingAgencyAndAccountV2Request, builder}, AbstractC0374c.IsEnabledMessage());
    }

    private static final Unit FlutterError(ReceiptMapper receiptMapper, String str, Receipt.Builder builder) {
        return (Unit) FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -1943636879, 1943636879, AbstractC0374c.IsEnabledMessage(), new Object[]{receiptMapper, str, builder}, AbstractC0374c.IsEnabledMessage());
    }

    private static final Unit IsEnabledMessageCompanion(ReceiptMapper receiptMapper, WithdrawalStatus withdrawalStatus, ReceiptVOText.Builder builder) {
        return (Unit) FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1284001997, -1284001996, AbstractC0374c.IsEnabledMessage(), new Object[]{receiptMapper, withdrawalStatus, builder}, AbstractC0374c.IsEnabledMessage());
    }

    private static WithdrawalStatus FlutterError(int p0) {
        return (WithdrawalStatus) FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -1512696879, 1512696882, AbstractC0374c.IsEnabledMessage(), new Object[]{Integer.valueOf(p0)}, AbstractC0374c.IsEnabledMessage());
    }

    public static /* synthetic */ Unit ColorUtils(TransferenceUsingAgencyAndAccountV2Response transferenceUsingAgencyAndAccountV2Response, ReceiptMapper receiptMapper, WithdrawalStatus withdrawalStatus, TransferenceUsingAgencyAndAccountV2Request transferenceUsingAgencyAndAccountV2Request, String str, ReceiptVOSections.Builder builder) {
        return (Unit) FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -471777227, 471777233, AbstractC0374c.IsEnabledMessage(), new Object[]{transferenceUsingAgencyAndAccountV2Response, receiptMapper, withdrawalStatus, transferenceUsingAgencyAndAccountV2Request, str, builder}, AbstractC0374c.IsEnabledMessage());
    }

    public static /* synthetic */ Unit FlutterError(ReceiptMapper receiptMapper, TransferenceUsingAgencyAndAccountV2Response transferenceUsingAgencyAndAccountV2Response, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(receiptMapper, transferenceUsingAgencyAndAccountV2Response, builder);
        }
        IsEnabledMessage(receiptMapper, transferenceUsingAgencyAndAccountV2Response, builder);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(ReceiptMapper receiptMapper, TransferenceUsingAgencyAndAccountV2Request transferenceUsingAgencyAndAccountV2Request, Receipt.Builder builder) {
        return (Unit) FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1462255909, -1462255905, AbstractC0374c.IsEnabledMessage(), new Object[]{receiptMapper, transferenceUsingAgencyAndAccountV2Request, builder}, AbstractC0374c.IsEnabledMessage());
    }

    public static /* synthetic */ Unit ColorUtils(TransferenceUsingAgencyAndAccountV2Request transferenceUsingAgencyAndAccountV2Request, ReceiptMapper receiptMapper, TransferenceUsingAgencyAndAccountV2Response transferenceUsingAgencyAndAccountV2Response, WithdrawalStatus withdrawalStatus, String str, Receipts receipts) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(transferenceUsingAgencyAndAccountV2Request, receiptMapper, transferenceUsingAgencyAndAccountV2Response, withdrawalStatus, str, receipts);
        int i4 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(ReceiptMapper receiptMapper, TransferenceUsingAgencyAndAccountV2Response transferenceUsingAgencyAndAccountV2Response, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(receiptMapper, transferenceUsingAgencyAndAccountV2Response, builder);
        int i4 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessage(ReceiptMapper receiptMapper, WithdrawalStatus withdrawalStatus, TransferenceUsingAgencyAndAccountV2Response transferenceUsingAgencyAndAccountV2Response, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(receiptMapper, withdrawalStatus, transferenceUsingAgencyAndAccountV2Response, builder);
        if (i3 != 0) {
            int i4 = 52 / 0;
        }
        int i5 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit ColorUtils(ReceiptMapper receiptMapper, WithdrawalStatus withdrawalStatus, ReceiptVOStatus.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(receiptMapper, withdrawalStatus, builder);
        if (i3 != 0) {
            int i4 = 53 / 0;
        }
        int i5 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 66 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(ReceiptMapper receiptMapper, String str, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -1943636879, 1943636879, AbstractC0374c.IsEnabledMessage(), new Object[]{receiptMapper, str, builder}, AbstractC0374c.IsEnabledMessage());
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(ReceiptMapper receiptMapper, String str, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(receiptMapper, str, builder);
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(receiptMapper, str, builder);
        int i3 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(ReceiptMapper receiptMapper, WithdrawalStatus withdrawalStatus, ReceiptVOText.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) FlutterError(AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1284001997, -1284001996, AbstractC0374c.IsEnabledMessage(), new Object[]{receiptMapper, withdrawalStatus, builder}, AbstractC0374c.IsEnabledMessage());
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(ReceiptMapper receiptMapper, TransferenceUsingAgencyAndAccountV2Request transferenceUsingAgencyAndAccountV2Request, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(receiptMapper, transferenceUsingAgencyAndAccountV2Request, builder);
        int i4 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(ReceiptMapper receiptMapper, ReceiptVOAction.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(receiptMapper, builder);
        int i4 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(TransferenceUsingAgencyAndAccountV2Response transferenceUsingAgencyAndAccountV2Response, ReceiptMapper receiptMapper, WithdrawalStatus withdrawalStatus, ReceiptVOInfo.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(transferenceUsingAgencyAndAccountV2Response, receiptMapper, withdrawalStatus, builder);
        }
        ColorUtils(transferenceUsingAgencyAndAccountV2Response, receiptMapper, withdrawalStatus, builder);
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[WithdrawalStatus.values().length];
            try {
                iArr[WithdrawalStatus.Sent.ordinal()] = 1;
                int i = IsEnabledMessageCompanion + 97;
                FlutterError = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WithdrawalStatus.Scheduled.ordinal()] = 2;
                int i4 = IsEnabledMessageCompanion + 113;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 4 / 2;
                } else {
                    int i6 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WithdrawalStatus.Undefined.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ Unit ColorUtils(ReceiptMapper receiptMapper, String str, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ToggleMessage(receiptMapper, str, builder);
            throw null;
        }
        Unit unitToggleMessage = ToggleMessage(receiptMapper, str, builder);
        int i3 = IsEnabledMessage + 55;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unitToggleMessage;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(ReceiptMapper receiptMapper, TransferenceUsingAgencyAndAccountV2Response transferenceUsingAgencyAndAccountV2Response, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(receiptMapper, transferenceUsingAgencyAndAccountV2Response, builder);
            throw null;
        }
        Unit unitColorUtils = ColorUtils(receiptMapper, transferenceUsingAgencyAndAccountV2Response, builder);
        int i3 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtils;
    }
}
