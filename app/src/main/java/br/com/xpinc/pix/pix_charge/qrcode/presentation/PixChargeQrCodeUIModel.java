package br.com.xpinc.pix.pix_charge.qrcode.presentation;

import android.content.res.Resources;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import br.com.xpinc.pix.pix_charge.R;
import br.com.xpinc.pix.pix_charge.flow.domain.model.QrCodeData;
import br.com.xpinc.pix.pix_charge.qrcode.domain.model.QrCodeToShareVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\r\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/PixChargeQrCodeUIModel;", "Lbr/com/xpinc/pix/pix_charge/qrcode/presentation/IPixChargeQrCodeUIModel;", "Landroid/content/res/Resources;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "<init>", "(Landroid/content/res/Resources;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "Lbr/com/xpinc/pix/pix_charge/flow/domain/model/QrCodeData;", "Lbr/com/xpinc/pix/pix_charge/qrcode/domain/model/QrCodeToShareVO;", "ColorUtils", "(Lbr/com/xpinc/pix/pix_charge/flow/domain/model/QrCodeData;)Lbr/com/xpinc/pix/pix_charge/qrcode/domain/model/QrCodeToShareVO;", "", "FlutterError", "()Ljava/lang/String;", "", "(Ljava/lang/Double;)Ljava/lang/String;", "Landroid/content/res/Resources;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixChargeQrCodeUIModel implements IPixChargeQrCodeUIModel {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Resources IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CustomerCache IsEnabledMessage;

    @Inject
    public PixChargeQrCodeUIModel(Resources resources, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.IsEnabledMessageCompanion = resources;
        this.IsEnabledMessage = customerCache;
    }

    @Override // br.com.xpinc.pix.pix_charge.qrcode.presentation.IPixChargeQrCodeUIModel
    public final QrCodeToShareVO ColorUtils(QrCodeData p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String strIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion();
        if (strIsEnabledMessageCompanion == null) {
            int i4 = FlutterError + 91;
            ColorUtilsCompanion = i4 % 128;
            Object obj = null;
            if (i4 % 2 != 0) {
                this.IsEnabledMessage.ColorUtils();
                obj.hashCode();
                throw null;
            }
            Customer customerColorUtils = this.IsEnabledMessage.ColorUtils();
            strIsEnabledMessageCompanion = customerColorUtils != null ? customerColorUtils.getName() : null;
            if (strIsEnabledMessageCompanion == null) {
                strIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.getString(R.string.Messages_gKt);
                Intrinsics.checkNotNullExpressionValue(strIsEnabledMessageCompanion, "");
                int i5 = FlutterError + 13;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 3 / 5;
                }
            }
        }
        return new QrCodeToShareVO(strIsEnabledMessageCompanion, FlutterError(p0.getAmount()), p0.getMaskedKey(), p0.getDescription(), false, 16, null);
    }

    @Override // br.com.xpinc.pix.pix_charge.qrcode.presentation.IPixChargeQrCodeUIModel
    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            String string = this.IsEnabledMessageCompanion.getString(R.string.ColorUtils);
            Intrinsics.checkNotNullExpressionValue(string, "");
            return string;
        }
        Intrinsics.checkNotNullExpressionValue(this.IsEnabledMessageCompanion.getString(R.string.ColorUtils), "");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String FlutterError(java.lang.Double r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeUIModel.ColorUtilsCompanion
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeUIModel.FlutterError = r2
            int r1 = r1 % r0
            r1 = 0
            if (r5 == 0) goto L28
            int r2 = r2 + 93
            int r3 = r2 % 128
            br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeUIModel.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            r2 = 0
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r2)
            if (r2 != 0) goto L28
            double r2 = r5.doubleValue()
            r5 = 3
            java.lang.String r5 = br.com.xpinc.finance.extensions.FinanceCurrencyExtKt.IsEnabledMessage(r2, r1, r1, r5)
            goto L33
        L28:
            android.content.res.Resources r5 = r4.IsEnabledMessageCompanion
            int r2 = br.com.xpinc.pix.pix_charge.R.string.IsEnabledMessageCompanion
            java.lang.String r5 = r5.getString(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
        L33:
            int r2 = br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeUIModel.ColorUtilsCompanion
            int r2 = r2 + 113
            int r3 = r2 % 128
            br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeUIModel.FlutterError = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L3f
            return r5
        L3f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeUIModel.FlutterError(java.lang.Double):java.lang.String");
    }
}
