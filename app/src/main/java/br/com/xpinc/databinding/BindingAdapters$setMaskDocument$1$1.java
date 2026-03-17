package br.com.xpinc.databinding;

import android.text.Editable;
import android.text.TextWatcher;
import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import com.dynatrace.android.agent.Global;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ/\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u000f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00148\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015"}, d2 = {"Lbr/com/xpinc/databinding/BindingAdapters$setMaskDocument$1$1;", "Landroid/text/TextWatcher;", "", "p0", "", "p1", "p2", "p3", "", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "FlutterError", "Z", "ColorUtils", "IsEnabledMessageCompanion", "", "Ljava/lang/String;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapters$setMaskDocument$1$1 implements TextWatcher {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public String IsEnabledMessage;
    final /* synthetic */ String ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public boolean ColorUtils;
    final /* synthetic */ String IsEnabledMessage;
    public boolean IsEnabledMessageCompanion;

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.ColorUtils) {
            return;
        }
        this.ColorUtils = true;
        String strColorUtils = FinanceStringExtKt.ColorUtils(FinanceStringExtKt.ColorUtilsCompanion(p0.toString()), FinanceStringExtKt.ColorUtilsCompanion(p0.toString()).length() > 11 ? this.IsEnabledMessage : this.ColorUtilsCompanion);
        if (!StringsKt.endsWith$default(strColorUtils, ".", false, 2, (Object) null)) {
            int i4 = ToggleMessageCompanion + 55;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0 ? !StringsKt.endsWith$default(strColorUtils, Global.HYPHEN, false, 2, (Object) null) : !StringsKt.endsWith$default(strColorUtils, Global.HYPHEN, false, 5, (Object) null)) {
                if (!StringsKt.endsWith$default(strColorUtils, "/", false, 2, (Object) null)) {
                    this.IsEnabledMessage = strColorUtils;
                    p0.clear();
                    p0.insert(0, this.IsEnabledMessage);
                }
            }
        }
        this.ColorUtils = false;
        int i5 = ToggleMessageCompanion + 125;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 97;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        boolean z = false;
        if (p2 > p3) {
            int i2 = WakelockPlusApiCompanion + 29;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                z = true;
            }
        }
        this.IsEnabledMessageCompanion = z;
        int i3 = ToggleMessageCompanion + 59;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }
}
