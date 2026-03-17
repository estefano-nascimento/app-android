package br.com.xpinc.finance.transference.commons.pattern.command;

import android.content.res.Resources;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/pattern/command/GetDuplicityWarningBottomSheetCommand;", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IGetDuplicityWarningBottomSheetCommand;", "Landroid/content/res/Resources;", "p0", "<init>", "(Landroid/content/res/Resources;)V", "", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "IsEnabledMessage", "(Ljava/lang/String;)Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "FlutterError", "Landroid/content/res/Resources;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GetDuplicityWarningBottomSheetCommand implements IGetDuplicityWarningBottomSheetCommand {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Resources ColorUtils;

    @Inject
    public GetDuplicityWarningBottomSheetCommand(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        this.ColorUtils = resources;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    @Override // br.com.xpinc.finance.transference.commons.pattern.command.IGetDuplicityWarningBottomSheetCommand
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO IsEnabledMessage(java.lang.String r10) {
        /*
            r9 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.commons.pattern.command.GetDuplicityWarningBottomSheetCommand.ColorUtils
            int r2 = r1 + 85
            int r3 = r2 % 128
            br.com.xpinc.finance.transference.commons.pattern.command.GetDuplicityWarningBottomSheetCommand.IsEnabledMessage = r3
            int r2 = r2 % r0
            java.lang.String r2 = ""
            if (r10 == 0) goto L2a
            int r1 = r1 + 111
            int r3 = r1 % 128
            br.com.xpinc.finance.transference.commons.pattern.command.GetDuplicityWarningBottomSheetCommand.IsEnabledMessage = r3
            int r1 = r1 % r0
            android.content.res.Resources r0 = r9.ColorUtils
            int r1 = br.com.xpinc.finance.transference.commons.R.string.FlutterError
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r4 = 0
            r3[r4] = r10
            java.lang.String r10 = r0.getString(r1, r3)
            if (r10 != 0) goto L28
            goto L2a
        L28:
            r5 = r10
            goto L36
        L2a:
            android.content.res.Resources r10 = r9.ColorUtils
            int r0 = br.com.xpinc.finance.transference.commons.R.string.IsEnabledMessage
            java.lang.String r10 = r10.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r2)
            goto L28
        L36:
            android.content.res.Resources r10 = r9.ColorUtils
            int r0 = br.com.xpinc.finance.transference.commons.R.string.ColorUtilsCompanion
            java.lang.String r4 = r10.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            int r6 = br.com.xpinc.finance.transference.commons.R.string.ColorUtils
            int r7 = br.com.xpinc.finance.transference.commons.R.string.IsEnabledMessageCompanion
            int r8 = br.com.xpinc.finance.transference.commons.R.drawable.IsEnabledMessage
            br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO$Text r10 = new br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO$Text
            r3 = r10
            r3.<init>(r4, r5, r6, r7, r8)
            br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO r10 = (br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO) r10
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.commons.pattern.command.GetDuplicityWarningBottomSheetCommand.IsEnabledMessage(java.lang.String):br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO");
    }
}
