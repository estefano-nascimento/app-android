package br.com.xpinc.pix.pix_charge.steps.summary.presentation;

import android.content.res.Resources;
import br.com.xpinc.finance.extensions.FinanceCurrencyExtKt;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import br.com.xpinc.pix.pix_charge.R;
import br.com.xpinc.pix.pix_charge.flow.domain.model.GenerateQrCodeRequest;
import br.com.xpinc.pix.pix_charge.steps.summary.domain.model.PixChargeSummaryVO;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/steps/summary/presentation/PixChargeSummaryUIModel;", "Lbr/com/xpinc/pix/pix_charge/steps/summary/presentation/IPixChargeSummaryUIModel;", "Landroid/content/res/Resources;", "p0", "Lbr/com/xpinc/pix/pix_charge/flow/domain/model/GenerateQrCodeRequest;", "p1", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p2", "<init>", "(Landroid/content/res/Resources;Lbr/com/xpinc/pix/pix_charge/flow/domain/model/GenerateQrCodeRequest;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "Lbr/com/xpinc/pix/pix_charge/steps/summary/domain/model/PixChargeSummaryVO;", "ColorUtils", "()Lbr/com/xpinc/pix/pix_charge/steps/summary/domain/model/PixChargeSummaryVO;", "", "", "ColorUtilsCompanion", "(Ljava/lang/Double;)Ljava/lang/String;", "FlutterError", "Landroid/content/res/Resources;", "IsEnabledMessage", "Lbr/com/xpinc/pix/pix_charge/flow/domain/model/GenerateQrCodeRequest;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixChargeSummaryUIModel implements IPixChargeSummaryUIModel {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CustomerCache IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Resources IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final GenerateQrCodeRequest FlutterError;

    @Inject
    public PixChargeSummaryUIModel(Resources resources, GenerateQrCodeRequest generateQrCodeRequest, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(generateQrCodeRequest, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.IsEnabledMessage = resources;
        this.FlutterError = generateQrCodeRequest;
        this.IsEnabledMessageCompanion = customerCache;
    }

    @Override // br.com.xpinc.pix.pix_charge.steps.summary.presentation.IPixChargeSummaryUIModel
    public final PixChargeSummaryVO ColorUtils() {
        int i = 2 % 2;
        String string = this.IsEnabledMessage.getString(R.string.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String strIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        if (strIsEnabledMessageCompanion == null) {
            Customer customerColorUtils = this.IsEnabledMessageCompanion.ColorUtils();
            if (customerColorUtils != null) {
                int i2 = ColorUtilsCompanion + 53;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                strIsEnabledMessageCompanion = customerColorUtils.getName();
                int i4 = ColorUtilsCompanion + 13;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 5 % 2;
                }
            } else {
                strIsEnabledMessageCompanion = null;
            }
            if (strIsEnabledMessageCompanion == null) {
                strIsEnabledMessageCompanion = this.IsEnabledMessage.getString(R.string.Messages_gKt);
                Intrinsics.checkNotNullExpressionValue(strIsEnabledMessageCompanion, "");
                int i6 = ColorUtilsCompanion + 87;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
        }
        String str = strIsEnabledMessageCompanion;
        String string2 = this.IsEnabledMessage.getString(R.string.FlutterError, this.FlutterError.getMaskedKey());
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String string3 = this.IsEnabledMessage.getString(R.string.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        return new PixChargeSummaryVO(string, str, string2, string3, ColorUtilsCompanion(this.FlutterError.getAmount()), this.FlutterError.getDescription(), false, 64, null);
    }

    private final String ColorUtilsCompanion(Double p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (p0 != null) {
            int i4 = i2 + 79;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            if (!Intrinsics.areEqual(p0, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
                String strIsEnabledMessage = FinanceCurrencyExtKt.IsEnabledMessage(p0.doubleValue(), null, null, 3);
                int i6 = IsEnabledMessageCompanion + 111;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return strIsEnabledMessage;
            }
        }
        String string = this.IsEnabledMessage.getString(R.string.IsEnabledMessageCompanion);
        Intrinsics.checkNotNull(string);
        return string;
    }
}
