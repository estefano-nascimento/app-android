package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.mapper;

import android.content.Context;
import br.com.xpinc.finance.navigations.deeplinks.transference.TEFDeeplink;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.R;
import br.com.xpinc.finance.transference.service.model.Person;
import br.com.xpinc.finance.transference.service.model.ToThirdPartyAccountWithdrawalResponse;
import br.com.xpinc.finance.transference.service.model.WithdrawalStatus;
import br.com.xpinc.financecomponenents.success.model.Receipt;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOAction;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOInfo;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOSections;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOStatus;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOStatusIcon;
import br.com.xpinc.financecomponenents.success.model.ReceiptVOText;
import br.com.xpinc.financecomponenents.success.model.Receipts;
import br.com.xpinc.mobile.commons.documentfile.data.DocumentFileRepositoryImpl_Factory;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/mapper/ReceiptBuilder;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/mapper/IReceiptBuilder;", "Landroid/content/Context;", "p0", "", "p1", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "Lbr/com/xpinc/finance/transference/service/model/WithdrawalStatus;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/service/model/WithdrawalStatus;Landroid/content/Context;)Ljava/lang/String;", "ColorUtilsCompanion", "Landroid/content/Context;", "FlutterError", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ReceiptBuilder implements IReceiptBuilder {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Context IsEnabledMessageCompanion;
    private final String FlutterError;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = ~(i | i6);
        int i11 = i9 | i10;
        int i12 = i9 | (~(i3 | i6)) | i10;
        int i13 = (~(i6 | i3 | i)) | (~(i8 | (~i)));
        int i14 = i3 + i + i2 + ((-2005657349) * i5) + (1476006321 * i4);
        int i15 = i14 * i14;
        int i16 = ((583353605 * i3) - 1319501824) + (407026429 * i) + ((-176327176) * i11) + (i12 * (-2059320060)) + ((-2059320060) * i13) + ((-1652293632) * i2) + ((-798228480) * i5) + ((-1404829696) * i4) + ((-1043726336) * i15);
        int i17 = (i3 * 961754349) + 784684277 + (i * 961754277) + (i11 * (-72)) + (i12 * 36) + (i13 * 36) + (i2 * 961754313) + (i5 * (-1264871149)) + (i4 * 72538105) + (i15 * 798621696);
        switch (i16 + (i17 * i17 * (-1437204480))) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return IsEnabledMessage(objArr);
            case 4:
                return ColorUtils(objArr);
            case 5:
                return ToggleMessageCompanion(objArr);
            case 6:
                return Messages_gKt(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    @Inject
    public ReceiptBuilder(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = context;
        this.FlutterError = str;
    }

    private static final Unit ColorUtilsCompanion(WithdrawalStatus withdrawalStatus, ReceiptBuilder receiptBuilder, ReceiptVOText.Builder builder) {
        String string;
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(withdrawalStatus, "");
        Intrinsics.checkNotNullParameter(receiptBuilder, "");
        Intrinsics.checkNotNullParameter(builder, "");
        Object obj = null;
        if (withdrawalStatus == WithdrawalStatus.Scheduled) {
            int i4 = IsEnabledMessage + 9;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                receiptBuilder.IsEnabledMessageCompanion.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda1);
                throw null;
            }
            string = receiptBuilder.IsEnabledMessageCompanion.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda1);
        } else {
            string = receiptBuilder.IsEnabledMessageCompanion.getString(R.string.ICustomTabsCallbackDefault);
        }
        builder.setTitleText(string);
        builder.setHeaderText(receiptBuilder.IsEnabledMessageCompanion.getString(R.string.ICustomTabsCallback));
        Unit unit = Unit.INSTANCE;
        int i5 = ColorUtils + 61;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ToThirdPartyAccountWithdrawalResponse toThirdPartyAccountWithdrawalResponse = (ToThirdPartyAccountWithdrawalResponse) objArr[0];
        ReceiptVOInfo.Builder builder = (ReceiptVOInfo.Builder) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(toThirdPartyAccountWithdrawalResponse, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setText(toThirdPartyAccountWithdrawalResponse.getRequestInfo().getDescription());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 109;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessage(ReceiptBuilder receiptBuilder, WithdrawalStatus withdrawalStatus, ReceiptVOStatus.Builder builder) {
        ReceiptVOStatusIcon.Clock clock;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(receiptBuilder, "");
        Intrinsics.checkNotNullParameter(withdrawalStatus, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setTitle(receiptBuilder.IsEnabledMessageCompanion.getString(R.string.IEngagementSignalsCallbackStubProxy));
        builder.setDescription((String) IsEnabledMessageCompanion(-2097548887, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 2097548888, new Object[]{withdrawalStatus, receiptBuilder.IsEnabledMessageCompanion}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage()));
        if (withdrawalStatus == WithdrawalStatus.Sent) {
            int i4 = IsEnabledMessage + 107;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            clock = ReceiptVOStatusIcon.Check.INSTANCE;
        } else {
            clock = ReceiptVOStatusIcon.Clock.INSTANCE;
        }
        builder.setIcon(clock);
        return Unit.INSTANCE;
    }

    private static final Unit IsEnabledMessage(ReceiptBuilder receiptBuilder, ReceiptVOAction.Builder builder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(receiptBuilder, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(receiptBuilder.IsEnabledMessageCompanion.getString(R.string.IsEnabledMessageCompanion));
        builder.setIcon(R.drawable.ColorUtils);
        builder.setActionToTake(new TEFDeeplink(receiptBuilder.FlutterError).IsEnabledMessageCompanion());
        Unit unit = Unit.INSTANCE;
        int i2 = IsEnabledMessage + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 60 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ReceiptBuilder receiptBuilder = (ReceiptBuilder) objArr[0];
        ToThirdPartyAccountWithdrawalResponse toThirdPartyAccountWithdrawalResponse = (ToThirdPartyAccountWithdrawalResponse) objArr[1];
        Receipt.Builder builder = (Receipt.Builder) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(receiptBuilder, "");
            Intrinsics.checkNotNullParameter(toThirdPartyAccountWithdrawalResponse, "");
            Intrinsics.checkNotNullParameter(builder, "");
            builder.setLabel(receiptBuilder.IsEnabledMessageCompanion.getString(R.string._BOUNDARY));
            builder.setValue(toThirdPartyAccountWithdrawalResponse.getAmount());
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(receiptBuilder, "");
        Intrinsics.checkNotNullParameter(toThirdPartyAccountWithdrawalResponse, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(receiptBuilder.IsEnabledMessageCompanion.getString(R.string._BOUNDARY));
        builder.setValue(toThirdPartyAccountWithdrawalResponse.getAmount());
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessage + 23;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final Unit ColorUtils(ReceiptBuilder receiptBuilder, ToThirdPartyAccountWithdrawalResponse toThirdPartyAccountWithdrawalResponse, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(receiptBuilder, "");
        Intrinsics.checkNotNullParameter(toThirdPartyAccountWithdrawalResponse, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(receiptBuilder.IsEnabledMessageCompanion.getString(R.string.IEngagementSignalsCallback_Parcel));
        builder.setValue(toThirdPartyAccountWithdrawalResponse.getDate());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 79;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit WakelockPlusApiCodec(ReceiptBuilder receiptBuilder, Person person, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(receiptBuilder, "");
            Intrinsics.checkNotNullParameter(person, "");
            Intrinsics.checkNotNullParameter(builder, "");
            builder.setLabel(receiptBuilder.IsEnabledMessageCompanion.getString(R.string.ToggleMessageCompanion));
            builder.setValue(person.getDocument());
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(receiptBuilder, "");
        Intrinsics.checkNotNullParameter(person, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(receiptBuilder.IsEnabledMessageCompanion.getString(R.string.ToggleMessageCompanion));
        builder.setValue(person.getDocument());
        int i3 = 33 / 0;
        return Unit.INSTANCE;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(ReceiptBuilder receiptBuilder, Person person, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(receiptBuilder, "");
        Intrinsics.checkNotNullParameter(person, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(receiptBuilder.IsEnabledMessageCompanion.getString(R.string.WakelockPlusApiCompanion));
        builder.setValue(person.getAgencyCode());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 1;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit _BOUNDARY(ReceiptBuilder receiptBuilder, Person person, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(receiptBuilder, "");
            Intrinsics.checkNotNullParameter(person, "");
            Intrinsics.checkNotNullParameter(builder, "");
            builder.setLabel(receiptBuilder.IsEnabledMessageCompanion.getString(R.string.IsEnabledMessage));
            builder.setValue(person.getAccountCode());
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(receiptBuilder, "");
        Intrinsics.checkNotNullParameter(person, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(receiptBuilder.IsEnabledMessageCompanion.getString(R.string.IsEnabledMessage));
        builder.setValue(person.getAccountCode());
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessage + 107;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private static final Unit ColorUtilsCompanion(final ReceiptBuilder receiptBuilder, final Person person, Receipts receipts, Receipt.Builder builder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(receiptBuilder, "");
        Intrinsics.checkNotNullParameter(person, "");
        Intrinsics.checkNotNullParameter(receipts, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(receiptBuilder.IsEnabledMessageCompanion.getString(R.string.Messages_gKt));
        builder.setValue(person.getBankName());
        receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.mapper.ReceiptBuilder$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 3;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Unit) ReceiptBuilder.IsEnabledMessageCompanion(-971836579, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 971836584, new Object[]{this.ColorUtilsCompanion, person, (Receipt.Builder) obj}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
                }
                throw null;
            }
        });
        receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.mapper.ReceiptBuilder$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 99;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ReceiptBuilder receiptBuilder2 = this.IsEnabledMessageCompanion;
                if (i4 != 0) {
                    return ReceiptBuilder.IsEnabledMessageCompanion(receiptBuilder2, person, (Receipt.Builder) obj);
                }
                ReceiptBuilder.IsEnabledMessageCompanion(receiptBuilder2, person, (Receipt.Builder) obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtils + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 98 / 0;
        }
        return unit;
    }

    private static final Unit WakelockPlusApiCompanion(ReceiptBuilder receiptBuilder, Person person, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(receiptBuilder, "");
        Intrinsics.checkNotNullParameter(person, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(receiptBuilder.IsEnabledMessageCompanion.getString(R.string.ICustomTabsCallback_Parcel));
        builder.setValue(person.getName());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 81;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit Messages_gKt(ReceiptBuilder receiptBuilder, Person person, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(receiptBuilder, "");
            Intrinsics.checkNotNullParameter(person, "");
            Intrinsics.checkNotNullParameter(builder, "");
            builder.setLabel(receiptBuilder.IsEnabledMessageCompanion.getString(R.string.ToggleMessageCompanion));
            builder.setValue(person.getDocument());
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(receiptBuilder, "");
        Intrinsics.checkNotNullParameter(person, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(receiptBuilder.IsEnabledMessageCompanion.getString(R.string.ToggleMessageCompanion));
        builder.setValue(person.getDocument());
        Unit unit2 = Unit.INSTANCE;
        int i3 = ColorUtils + 39;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 37 / 0;
        }
        return unit2;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda1(ReceiptBuilder receiptBuilder, Person person, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(receiptBuilder, "");
        Intrinsics.checkNotNullParameter(person, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(receiptBuilder.IsEnabledMessageCompanion.getString(R.string.Messages_gKt));
        builder.setValue(person.getBankName());
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 7;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit WakelockPlusApiCompanioncodec2(ReceiptBuilder receiptBuilder, Person person, Receipt.Builder builder) {
        Unit unit;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(receiptBuilder, "");
            Intrinsics.checkNotNullParameter(person, "");
            Intrinsics.checkNotNullParameter(builder, "");
            builder.setLabel(receiptBuilder.IsEnabledMessageCompanion.getString(R.string.WakelockPlusApiCompanion));
            builder.setValue(person.getAgencyCode());
            unit = Unit.INSTANCE;
            int i3 = 99 / 0;
        } else {
            Intrinsics.checkNotNullParameter(receiptBuilder, "");
            Intrinsics.checkNotNullParameter(person, "");
            Intrinsics.checkNotNullParameter(builder, "");
            builder.setLabel(receiptBuilder.IsEnabledMessageCompanion.getString(R.string.WakelockPlusApiCompanion));
            builder.setValue(person.getAgencyCode());
            unit = Unit.INSTANCE;
        }
        int i4 = ColorUtils + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ArtificialStackFrames(ReceiptBuilder receiptBuilder, Person person, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(receiptBuilder, "");
        Intrinsics.checkNotNullParameter(person, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setLabel(receiptBuilder.IsEnabledMessageCompanion.getString(R.string.IsEnabledMessage));
        builder.setValue(person.getAccountCode());
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ColorUtilsCompanion(final ToThirdPartyAccountWithdrawalResponse toThirdPartyAccountWithdrawalResponse, final ReceiptBuilder receiptBuilder, final Receipts receipts) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(toThirdPartyAccountWithdrawalResponse, "");
        Intrinsics.checkNotNullParameter(receiptBuilder, "");
        Intrinsics.checkNotNullParameter(receipts, "");
        receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.mapper.ReceiptBuilder$$ExternalSyntheticLambda9
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 21;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = ReceiptBuilder.IsEnabledMessage(this.IsEnabledMessage, toThirdPartyAccountWithdrawalResponse, (Receipt.Builder) obj);
                int i5 = IsEnabledMessageCompanion + 25;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessage;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.mapper.ReceiptBuilder$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 63;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) ReceiptBuilder.IsEnabledMessageCompanion(1980382998, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1980382992, new Object[]{this.IsEnabledMessage, toThirdPartyAccountWithdrawalResponse, (Receipt.Builder) obj}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
                int i5 = FlutterError + 65;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 65 / 0;
                }
                return unit;
            }
        });
        final Person beneficiary = toThirdPartyAccountWithdrawalResponse.getBeneficiary();
        if (beneficiary != null) {
            receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.mapper.ReceiptBuilder$$ExternalSyntheticLambda11
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 65;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    ReceiptBuilder receiptBuilder2 = this.ColorUtils;
                    if (i4 == 0) {
                        return ReceiptBuilder.IsEnabledMessage(receiptBuilder2, beneficiary, (Receipt.Builder) obj);
                    }
                    ReceiptBuilder.IsEnabledMessage(receiptBuilder2, beneficiary, (Receipt.Builder) obj);
                    throw null;
                }
            });
            receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.mapper.ReceiptBuilder$$ExternalSyntheticLambda12
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessage = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 123;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    ReceiptBuilder receiptBuilder2 = this.ColorUtils;
                    if (i4 != 0) {
                        return ReceiptBuilder.ColorUtils(receiptBuilder2, beneficiary, receipts, (Receipt.Builder) obj);
                    }
                    Unit unitColorUtils = ReceiptBuilder.ColorUtils(receiptBuilder2, beneficiary, receipts, (Receipt.Builder) obj);
                    int i5 = 58 / 0;
                    return unitColorUtils;
                }
            });
            final Person sender = toThirdPartyAccountWithdrawalResponse.getSender();
            if (sender != null) {
                receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.mapper.ReceiptBuilder$$ExternalSyntheticLambda13
                    private static int ColorUtilsCompanion = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i2 = 2 % 2;
                        int i3 = IsEnabledMessageCompanion + 61;
                        ColorUtilsCompanion = i3 % 128;
                        int i4 = i3 % 2;
                        Unit unitColorUtilsCompanion = ReceiptBuilder.ColorUtilsCompanion(this.ColorUtils, sender, (Receipt.Builder) obj);
                        int i5 = IsEnabledMessageCompanion + 61;
                        ColorUtilsCompanion = i5 % 128;
                        int i6 = i5 % 2;
                        return unitColorUtilsCompanion;
                    }
                });
                receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.mapper.ReceiptBuilder$$ExternalSyntheticLambda14
                    private static int ColorUtilsCompanion = 0;
                    private static int FlutterError = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i2 = 2 % 2;
                        int i3 = ColorUtilsCompanion + 25;
                        FlutterError = i3 % 128;
                        int i4 = i3 % 2;
                        Unit unitFlutterError = ReceiptBuilder.FlutterError(this.IsEnabledMessage, sender, (Receipt.Builder) obj);
                        int i5 = ColorUtilsCompanion + 83;
                        FlutterError = i5 % 128;
                        int i6 = i5 % 2;
                        return unitFlutterError;
                    }
                });
                receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.mapper.ReceiptBuilder$$ExternalSyntheticLambda15
                    private static int ColorUtilsCompanion = 1;
                    private static int FlutterError;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i2 = 2 % 2;
                        int i3 = FlutterError + 3;
                        ColorUtilsCompanion = i3 % 128;
                        if (i3 % 2 == 0) {
                            ReceiptBuilder.WakelockPlusApi(this.IsEnabledMessageCompanion, sender, (Receipt.Builder) obj);
                            throw null;
                        }
                        Unit unitWakelockPlusApi = ReceiptBuilder.WakelockPlusApi(this.IsEnabledMessageCompanion, sender, (Receipt.Builder) obj);
                        int i4 = ColorUtilsCompanion + 41;
                        FlutterError = i4 % 128;
                        int i5 = i4 % 2;
                        return unitWakelockPlusApi;
                    }
                });
                receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.mapper.ReceiptBuilder$$ExternalSyntheticLambda16
                    private static int ColorUtils = 1;
                    private static int ColorUtilsCompanion;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i2 = 2 % 2;
                        int i3 = ColorUtilsCompanion + 107;
                        ColorUtils = i3 % 128;
                        int i4 = i3 % 2;
                        Unit unit = (Unit) ReceiptBuilder.IsEnabledMessageCompanion(-168190742, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 168190742, new Object[]{this.IsEnabledMessageCompanion, sender, (Receipt.Builder) obj}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
                        int i5 = ColorUtils + 33;
                        ColorUtilsCompanion = i5 % 128;
                        int i6 = i5 % 2;
                        return unit;
                    }
                });
                receipts.IsEnabledMessageCompanion(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.mapper.ReceiptBuilder$$ExternalSyntheticLambda1
                    private static int FlutterError = 1;
                    private static int IsEnabledMessage;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i2 = 2 % 2;
                        int i3 = FlutterError + 115;
                        IsEnabledMessage = i3 % 128;
                        int i4 = i3 % 2;
                        Unit unitColorUtils = ReceiptBuilder.ColorUtils(this.ColorUtilsCompanion, sender, (Receipt.Builder) obj);
                        int i5 = FlutterError + 125;
                        IsEnabledMessage = i5 % 128;
                        int i6 = i5 % 2;
                        return unitColorUtils;
                    }
                });
            }
        }
        Unit unit = Unit.INSTANCE;
        int i2 = ColorUtils + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessageCompanion(final ToThirdPartyAccountWithdrawalResponse toThirdPartyAccountWithdrawalResponse, final ReceiptBuilder receiptBuilder, final WithdrawalStatus withdrawalStatus, ReceiptVOSections.Builder builder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(toThirdPartyAccountWithdrawalResponse, "");
        Intrinsics.checkNotNullParameter(receiptBuilder, "");
        Intrinsics.checkNotNullParameter(withdrawalStatus, "");
        Intrinsics.checkNotNullParameter(builder, "");
        builder.paymentInfo(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.mapper.ReceiptBuilder$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 7;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    ReceiptBuilder.IsEnabledMessageCompanion(toThirdPartyAccountWithdrawalResponse, (ReceiptVOInfo.Builder) obj);
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = ReceiptBuilder.IsEnabledMessageCompanion(toThirdPartyAccountWithdrawalResponse, (ReceiptVOInfo.Builder) obj);
                int i4 = IsEnabledMessage + 23;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
        builder.paymentStatus(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.mapper.ReceiptBuilder$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtilsCompanion;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 5;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    unitColorUtilsCompanion = ReceiptBuilder.ColorUtilsCompanion(this.IsEnabledMessageCompanion, withdrawalStatus, (ReceiptVOStatus.Builder) obj);
                    int i4 = 61 / 0;
                } else {
                    unitColorUtilsCompanion = ReceiptBuilder.ColorUtilsCompanion(this.IsEnabledMessageCompanion, withdrawalStatus, (ReceiptVOStatus.Builder) obj);
                }
                int i5 = IsEnabledMessage + 57;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        });
        builder.callToAction(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.mapper.ReceiptBuilder$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 113;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = ReceiptBuilder.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (ReceiptVOAction.Builder) obj);
                int i5 = ColorUtils + 85;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 65 / 0;
                }
                return unitColorUtilsCompanion;
            }
        });
        builder.receipts(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.mapper.ReceiptBuilder$$ExternalSyntheticLambda7
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 111;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    ReceiptBuilder.FlutterError(toThirdPartyAccountWithdrawalResponse, receiptBuilder, (Receipts) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitFlutterError = ReceiptBuilder.FlutterError(toThirdPartyAccountWithdrawalResponse, receiptBuilder, (Receipts) obj);
                int i4 = IsEnabledMessage + 21;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitFlutterError;
            }
        });
        Unit unit = Unit.INSTANCE;
        int i2 = IsEnabledMessage + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int i;
        int i2;
        WithdrawalStatus withdrawalStatus = (WithdrawalStatus) objArr[0];
        Context context = (Context) objArr[1];
        int i3 = 2 % 2;
        int i4 = ColorUtils + 95;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0 ? (i = WhenMappings.$EnumSwitchMapping$0[withdrawalStatus.ordinal()]) != 1 : (i = WhenMappings.$EnumSwitchMapping$0[withdrawalStatus.ordinal()]) != 0) {
            int i5 = IsEnabledMessage;
            int i6 = i5 + 11;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0 ? i == 2 : i == 5) {
                i2 = R.string.WakelockPlusApiCodec;
                int i7 = IsEnabledMessage + 1;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                int i9 = i5 + 31;
                ColorUtils = i9 % 128;
                if (i9 % 2 != 0) {
                    int i10 = R.string.CoroutineDebuggingKt;
                    throw null;
                }
                i2 = R.string.CoroutineDebuggingKt;
            }
        } else {
            i2 = R.string.WakelockPlusApiCompanioncodec2;
        }
        String string = context.getString(i2);
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i11 = ColorUtils + 89;
        IsEnabledMessage = i11 % 128;
        int i12 = i11 % 2;
        return string;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        ReceiptBuilder receiptBuilder = (ReceiptBuilder) objArr[0];
        ToThirdPartyAccountWithdrawalResponse toThirdPartyAccountWithdrawalResponse = (ToThirdPartyAccountWithdrawalResponse) objArr[1];
        Receipt.Builder builder = (Receipt.Builder) objArr[2];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(receiptBuilder, toThirdPartyAccountWithdrawalResponse, builder);
        }
        ColorUtils(receiptBuilder, toThirdPartyAccountWithdrawalResponse, builder);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        ReceiptBuilder receiptBuilder = (ReceiptBuilder) objArr[0];
        Person person = (Person) objArr[1];
        Receipt.Builder builder = (Receipt.Builder) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(receiptBuilder, person, builder);
        if (i3 == 0) {
            int i4 = 88 / 0;
        }
        int i5 = IsEnabledMessage + 93;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return unitWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        WithdrawalStatus withdrawalStatus = (WithdrawalStatus) objArr[0];
        ReceiptBuilder receiptBuilder = (ReceiptBuilder) objArr[1];
        ReceiptVOText.Builder builder = (ReceiptVOText.Builder) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(withdrawalStatus, receiptBuilder, builder);
        int i4 = IsEnabledMessage + 31;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        ReceiptBuilder receiptBuilder = (ReceiptBuilder) objArr[0];
        Person person = (Person) objArr[1];
        Receipt.Builder builder = (Receipt.Builder) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(receiptBuilder, person, builder);
        int i4 = ColorUtils + 45;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApiCompanioncodec2;
    }

    private static String IsEnabledMessageCompanion(WithdrawalStatus p0, Context p1) {
        return (String) IsEnabledMessageCompanion(-2097548887, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 2097548888, new Object[]{p0, p1}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
    }

    private static final Unit IsEnabledMessageCompanion(ReceiptBuilder receiptBuilder, ToThirdPartyAccountWithdrawalResponse toThirdPartyAccountWithdrawalResponse, Receipt.Builder builder) {
        return (Unit) IsEnabledMessageCompanion(766801503, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -766801499, new Object[]{receiptBuilder, toThirdPartyAccountWithdrawalResponse, builder}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
    }

    private static final Unit ColorUtilsCompanion(ToThirdPartyAccountWithdrawalResponse toThirdPartyAccountWithdrawalResponse, ReceiptVOInfo.Builder builder) {
        return (Unit) IsEnabledMessageCompanion(-439611151, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 439611153, new Object[]{toThirdPartyAccountWithdrawalResponse, builder}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(ReceiptBuilder receiptBuilder, Person person, Receipt.Builder builder) {
        return (Unit) IsEnabledMessageCompanion(-971836579, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 971836584, new Object[]{receiptBuilder, person, builder}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
    }

    public static /* synthetic */ Unit WakelockPlusApi(ReceiptBuilder receiptBuilder, Person person, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return WakelockPlusApiCompanionExternalSyntheticLambda1(receiptBuilder, person, builder);
        }
        WakelockPlusApiCompanionExternalSyntheticLambda1(receiptBuilder, person, builder);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(ToThirdPartyAccountWithdrawalResponse toThirdPartyAccountWithdrawalResponse, ReceiptVOInfo.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessage = DocumentFileRepositoryImpl_Factory.IsEnabledMessage();
        Unit unit = (Unit) IsEnabledMessageCompanion(-439611151, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 439611153, new Object[]{toThirdPartyAccountWithdrawalResponse, builder}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), iIsEnabledMessage);
        int i4 = IsEnabledMessage + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 15 / 0;
        }
        return unit;
    }

    public static /* synthetic */ Unit ToggleMessage(ReceiptBuilder receiptBuilder, Person person, Receipt.Builder builder) {
        return (Unit) IsEnabledMessageCompanion(-168190742, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 168190742, new Object[]{receiptBuilder, person, builder}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
    }

    public static /* synthetic */ Unit FlutterError(ReceiptBuilder receiptBuilder, ToThirdPartyAccountWithdrawalResponse toThirdPartyAccountWithdrawalResponse, Receipt.Builder builder) {
        return (Unit) IsEnabledMessageCompanion(1980382998, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -1980382992, new Object[]{receiptBuilder, toThirdPartyAccountWithdrawalResponse, builder}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(ReceiptBuilder receiptBuilder, Person person, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApiCompanion(receiptBuilder, person, builder);
        }
        WakelockPlusApiCompanion(receiptBuilder, person, builder);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(ReceiptBuilder receiptBuilder, Person person, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(receiptBuilder, person, builder);
        int i4 = IsEnabledMessage + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitMessages_gKt;
    }

    public static /* synthetic */ Unit FlutterError(WithdrawalStatus withdrawalStatus, ReceiptBuilder receiptBuilder, ReceiptVOText.Builder builder) {
        return (Unit) IsEnabledMessageCompanion(-1989368989, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), 1989368992, new Object[]{withdrawalStatus, receiptBuilder, builder}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage());
    }

    public static /* synthetic */ Unit IsEnabledMessage(ReceiptBuilder receiptBuilder, ToThirdPartyAccountWithdrawalResponse toThirdPartyAccountWithdrawalResponse, Receipt.Builder builder) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessage = DocumentFileRepositoryImpl_Factory.IsEnabledMessage();
            unit = (Unit) IsEnabledMessageCompanion(766801503, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -766801499, new Object[]{receiptBuilder, toThirdPartyAccountWithdrawalResponse, builder}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), iIsEnabledMessage);
            int i3 = 75 / 0;
        } else {
            int iIsEnabledMessage2 = DocumentFileRepositoryImpl_Factory.IsEnabledMessage();
            unit = (Unit) IsEnabledMessageCompanion(766801503, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), -766801499, new Object[]{receiptBuilder, toThirdPartyAccountWithdrawalResponse, builder}, DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), DocumentFileRepositoryImpl_Factory.IsEnabledMessage(), iIsEnabledMessage2);
        }
        int i4 = IsEnabledMessage + 87;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit ColorUtils(ReceiptBuilder receiptBuilder, Person person, Receipts receipts, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(receiptBuilder, person, receipts, builder);
        int i4 = IsEnabledMessage + 1;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(ReceiptBuilder receiptBuilder, Person person, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitArtificialStackFrames = ArtificialStackFrames(receiptBuilder, person, builder);
        int i4 = ColorUtils + 125;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitArtificialStackFrames;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(ReceiptBuilder receiptBuilder, WithdrawalStatus withdrawalStatus, ReceiptVOStatus.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(receiptBuilder, withdrawalStatus, builder);
        int i4 = IsEnabledMessage + 61;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(ToThirdPartyAccountWithdrawalResponse toThirdPartyAccountWithdrawalResponse, ReceiptBuilder receiptBuilder, Receipts receipts) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(toThirdPartyAccountWithdrawalResponse, receiptBuilder, receipts);
        if (i3 == 0) {
            int i4 = 75 / 0;
        }
        int i5 = ColorUtils + 59;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(ReceiptBuilder receiptBuilder, Person person, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unit_BOUNDARY = _BOUNDARY(receiptBuilder, person, builder);
        int i4 = IsEnabledMessage + 45;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit_BOUNDARY;
    }

    public static /* synthetic */ Unit ColorUtils(ToThirdPartyAccountWithdrawalResponse toThirdPartyAccountWithdrawalResponse, ReceiptBuilder receiptBuilder, WithdrawalStatus withdrawalStatus, ReceiptVOSections.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(toThirdPartyAccountWithdrawalResponse, receiptBuilder, withdrawalStatus, builder);
        if (i3 != 0) {
            int i4 = 76 / 0;
        }
        int i5 = ColorUtils + 57;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessageCompanion;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[WithdrawalStatus.values().length];
            try {
                iArr[WithdrawalStatus.Sent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WithdrawalStatus.Scheduled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WithdrawalStatus.Undefined.ordinal()] = 3;
                int i = IsEnabledMessage + 67;
                IsEnabledMessageCompanion = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = IsEnabledMessageCompanion + 93;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(ReceiptBuilder receiptBuilder, Person person, Receipt.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCodec = WakelockPlusApiCodec(receiptBuilder, person, builder);
        int i4 = IsEnabledMessage + 115;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return unitWakelockPlusApiCodec;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(ReceiptBuilder receiptBuilder, ReceiptVOAction.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(receiptBuilder, builder);
        }
        IsEnabledMessage(receiptBuilder, builder);
        throw null;
    }
}
