package br.com.xpinc.finance.financecomponents.extensions;

import android.app.Activity;
import br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO;
import com.xpinc.soma.alerts.SomaAlert;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/app/Activity;", "Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO;", "p0", "", "ColorUtilsCompanion", "(Landroid/app/Activity;Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SomaAlertExtKt {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public static final void ColorUtilsCompanion(Activity activity, SomaAlertVO somaAlertVO) {
        String message;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(activity, "");
            Intrinsics.checkNotNullParameter(somaAlertVO, "");
            SomaAlert.Companion companion = SomaAlert.INSTANCE;
            boolean z = somaAlertVO instanceof SomaAlertVO.SomaAlertResVO;
            throw null;
        }
        Intrinsics.checkNotNullParameter(activity, "");
        Intrinsics.checkNotNullParameter(somaAlertVO, "");
        SomaAlert.Companion companion2 = SomaAlert.INSTANCE;
        if (!(!(somaAlertVO instanceof SomaAlertVO.SomaAlertResVO))) {
            String string = activity.getString(((SomaAlertVO.SomaAlertResVO) somaAlertVO).getMessageRes());
            int i3 = FlutterError + 81;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 5 % 2;
            }
            message = string;
        } else {
            if (!(somaAlertVO instanceof SomaAlertVO.SomaAlertTextVO)) {
                throw new NoWhenBranchMatchedException();
            }
            int i5 = FlutterError + 49;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            message = ((SomaAlertVO.SomaAlertTextVO) somaAlertVO).getMessage();
        }
        Intrinsics.checkNotNull(message);
        SomaAlert.Companion.IsEnabledMessage(activity, null, message, somaAlertVO.getMode(), somaAlertVO.getGravity(), somaAlertVO.getDuration(), false, 66).show();
    }
}
