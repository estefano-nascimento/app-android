package br.com.xpinc.finance.transference.commons.pattern.command;

import android.content.res.Resources;
import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO;
import br.com.xpinc.finance.transference.commons.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ#\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\f\u0010\nR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/pattern/command/GetLimitsWarningBottomSheetCommand;", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IGetLimitsWarningBottomSheetCommand;", "Landroid/content/res/Resources;", "p0", "<init>", "(Landroid/content/res/Resources;)V", "", "p1", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "FlutterError", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Landroid/content/res/Resources;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GetLimitsWarningBottomSheetCommand implements IGetLimitsWarningBottomSheetCommand {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Resources ColorUtils;

    @Inject
    public GetLimitsWarningBottomSheetCommand(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        this.ColorUtils = resources;
    }

    @Override // br.com.xpinc.finance.transference.commons.pattern.command.IGetLimitsWarningBottomSheetCommand
    public final WarningBottomSheetVO IsEnabledMessage(String p0, String p1) {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (p0 == null) {
            p0 = this.ColorUtils.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda1);
            Intrinsics.checkNotNullExpressionValue(p0, "");
        }
        String str2 = p0;
        if (p1 == null) {
            int i4 = IsEnabledMessage;
            int i5 = i4 + 7;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 77;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            str = "";
        } else {
            str = p1;
        }
        return new WarningBottomSheetVO.Text(str2, str, R.string.ToggleMessage, R.string.ToggleMessageCompanion, R.drawable.IsEnabledMessage);
    }

    @Override // br.com.xpinc.finance.transference.commons.pattern.command.IGetLimitsWarningBottomSheetCommand
    public final WarningBottomSheetVO FlutterError(String p0, String p1) {
        int i = 2 % 2;
        if (p0 == null) {
            int i2 = IsEnabledMessage + 83;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            p0 = this.ColorUtils.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda0);
            Intrinsics.checkNotNullExpressionValue(p0, "");
        }
        WarningBottomSheetVO.Text text = new WarningBottomSheetVO.Text(p0, p1 == null ? "" : p1, R.string.WakelockPlusApiCodec, R.string.WakelockPlusApiCompanioncodec2, R.drawable.IsEnabledMessage);
        int i4 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return text;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    @Override // br.com.xpinc.finance.transference.commons.pattern.command.IGetLimitsWarningBottomSheetCommand
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO IsEnabledMessageCompanion(java.lang.String r10, java.lang.String r11) {
        /*
            r9 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.commons.pattern.command.GetLimitsWarningBottomSheetCommand.IsEnabledMessageCompanion
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.commons.pattern.command.GetLimitsWarningBottomSheetCommand.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L17
            r1 = 21
            int r1 = r1 / 0
            if (r10 != 0) goto L2d
            goto L19
        L17:
            if (r10 != 0) goto L2d
        L19:
            android.content.res.Resources r10 = r9.ColorUtils
            int r1 = br.com.xpinc.finance.transference.commons.R.string.Messages_gKt
            java.lang.String r10 = r10.getString(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r2)
            int r1 = br.com.xpinc.finance.transference.commons.pattern.command.GetLimitsWarningBottomSheetCommand.IsEnabledMessageCompanion
            int r1 = r1 + 29
            int r3 = r1 % 128
            br.com.xpinc.finance.transference.commons.pattern.command.GetLimitsWarningBottomSheetCommand.IsEnabledMessage = r3
            int r1 = r1 % r0
        L2d:
            r4 = r10
            if (r11 != 0) goto L32
            r5 = r2
            goto L33
        L32:
            r5 = r11
        L33:
            int r6 = br.com.xpinc.finance.transference.commons.R.string.WakelockPlusApiCompanion
            int r7 = br.com.xpinc.finance.transference.commons.R.string.WakelockPlusApi
            int r8 = br.com.xpinc.finance.transference.commons.R.drawable.IsEnabledMessage
            br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO$Text r10 = new br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO$Text
            r3 = r10
            r3.<init>(r4, r5, r6, r7, r8)
            br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO r10 = (br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO) r10
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.commons.pattern.command.GetLimitsWarningBottomSheetCommand.IsEnabledMessageCompanion(java.lang.String, java.lang.String):br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO");
    }
}
