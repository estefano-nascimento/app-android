package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation;

import android.content.res.Resources;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/ToOtherOwnershipTransferenceUIModel;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/IToOtherOwnershipTransferenceUIModel;", "Landroid/content/res/Resources;", "p0", "<init>", "(Landroid/content/res/Resources;)V", "", "", "ColorUtils", "(Ljava/lang/Throwable;)Ljava/lang/String;", "ColorUtilsCompanion", "Landroid/content/res/Resources;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ToOtherOwnershipTransferenceUIModel implements IToOtherOwnershipTransferenceUIModel {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Resources IsEnabledMessage;

    @Inject
    public ToOtherOwnershipTransferenceUIModel(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        this.IsEnabledMessage = resources;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0025  */
    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.IToOtherOwnershipTransferenceUIModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String ColorUtils(java.lang.Throwable r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            boolean r2 = r5 instanceof br.com.xpinc.finance.transference.service.model.TransferenceRequestException
            r3 = 1
            r2 = r2 ^ r3
            if (r2 == r3) goto L25
            int r2 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceUIModel.IsEnabledMessageCompanion
            int r2 = r2 + 33
            int r3 = r2 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceUIModel.IsEnabledMessage = r3
            int r2 = r2 % r0
            br.com.xpinc.finance.transference.service.model.TransferenceRequestException r5 = (br.com.xpinc.finance.transference.service.model.TransferenceRequestException) r5
            java.util.List r5 = r5.getErrorMessages()
            java.lang.Object r5 = kotlin.collections.CollectionsKt.firstOrNull(r5)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L30
        L25:
            android.content.res.Resources r5 = r4.IsEnabledMessage
            int r2 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.R.string.ColorUtilsCompanion
            java.lang.String r5 = r5.getString(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r1)
        L30:
            int r1 = br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceUIModel.IsEnabledMessageCompanion
            int r1 = r1 + 105
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceUIModel.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L3c
            return r5
        L3c:
            r5 = 0
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceUIModel.ColorUtils(java.lang.Throwable):java.lang.String");
    }
}
