package br.com.xpinc.finance.transference.commons.pattern.command;

import android.content.res.Resources;
import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO;
import br.com.xpinc.finance.transference.commons.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\nR\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/pattern/command/GetOverdraftWarningBottomSheetCommand;", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IGetOverdraftWarningBottomSheetCommand;", "Landroid/content/res/Resources;", "p0", "<init>", "(Landroid/content/res/Resources;)V", "", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO$Text;", "FlutterError", "(Ljava/lang/String;)Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO$Text;", "()Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO$Text;", "IsEnabledMessageCompanion", "Landroid/content/res/Resources;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GetOverdraftWarningBottomSheetCommand implements IGetOverdraftWarningBottomSheetCommand {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Resources FlutterError;

    @Inject
    public GetOverdraftWarningBottomSheetCommand(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        this.FlutterError = resources;
    }

    @Override // br.com.xpinc.finance.transference.commons.pattern.command.IGetOverdraftWarningBottomSheetCommand
    public final /* synthetic */ WarningBottomSheetVO ColorUtils(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        WarningBottomSheetVO.Text textFlutterError = FlutterError(str);
        int i4 = ColorUtils + 125;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return textFlutterError;
    }

    @Override // br.com.xpinc.finance.transference.commons.pattern.command.IGetOverdraftWarningBottomSheetCommand
    public final /* synthetic */ WarningBottomSheetVO ColorUtilsCompanion() {
        WarningBottomSheetVO.Text textFlutterError;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            textFlutterError = FlutterError();
            int i3 = 10 / 0;
        } else {
            textFlutterError = FlutterError();
        }
        int i4 = IsEnabledMessage + 115;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return textFlutterError;
        }
        throw null;
    }

    private WarningBottomSheetVO.Text FlutterError(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String string = this.FlutterError.getString(R.string._CREATION);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.FlutterError.getString(R.string.CoroutineDebuggingKt, p0);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        WarningBottomSheetVO.Text text = new WarningBottomSheetVO.Text(string, string2, R.string.ICustomTabsServiceDefault, R.string.ICustomTabsCallbackStubProxy, R.drawable.IsEnabledMessage);
        int i2 = ColorUtils + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return text;
    }

    private WarningBottomSheetVO.Text FlutterError() {
        int i = 2 % 2;
        String string = this.FlutterError.getString(R.string._BOUNDARY);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = this.FlutterError.getString(R.string.ArtificialStackFrames);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        WarningBottomSheetVO.Text text = new WarningBottomSheetVO.Text(string, string2, R.string.ICustomTabsCallbackDefault, R.string.ICustomTabsCallback, R.drawable.IsEnabledMessage);
        int i2 = IsEnabledMessage + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return text;
    }
}
