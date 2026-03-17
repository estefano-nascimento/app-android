package br.com.xpinc.databinding;

import android.text.Editable;
import android.text.TextWatcher;
import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u00020\u000f*\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u000f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u0016\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018"}, d2 = {"Lbr/com/xpinc/databinding/BindingAdapters$setFormatAsBrPhone$1;", "Landroid/text/TextWatcher;", "", "p0", "", "p1", "p2", "p3", "", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "ColorUtilsCompanion", "(Ljava/lang/String;)Ljava/lang/String;", "", "IsEnabledMessageCompanion", "Z", "ColorUtils", "IsEnabledMessage", "FlutterError", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BindingAdapters$setFormatAsBrPhone$1 implements TextWatcher {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public boolean ColorUtils;
    public String FlutterError = "";

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public String IsEnabledMessage = "+55";

    BindingAdapters$setFormatAsBrPhone$1() {
        StringBuilder sb = new StringBuilder();
        sb.append("+55");
        sb.append(" (##) #####-####");
        this.ColorUtilsCompanion = sb.toString();
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0.length() <= 3) {
            int i2 = ToggleMessage + 33;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (!this.ColorUtils) {
                this.ColorUtils = true;
                p0.clear();
                p0.insert(0, this.IsEnabledMessage);
                this.ColorUtils = false;
                return;
            }
        }
        if (this.ColorUtils || this.IsEnabledMessageCompanion) {
            return;
        }
        int i3 = ToggleMessage + 57;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (Intrinsics.areEqual(this.ColorUtilsCompanion, "")) {
            return;
        }
        this.ColorUtils = true;
        if (this.IsEnabledMessageCompanion) {
            return;
        }
        this.FlutterError = FinanceStringExtKt.ColorUtils(ColorUtilsCompanion(StringsKt.replace$default(p0.toString(), this.IsEnabledMessage, "", false, 4, (Object) null)), this.ColorUtilsCompanion);
        p0.clear();
        p0.insert(0, this.FlutterError);
        this.ColorUtils = false;
    }

    private static String ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        String strReplace = new Regex("[^0-9]").replace(str, "");
        int i2 = ToggleMessage + 33;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return strReplace;
        }
        throw null;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
        boolean z;
        int i = 2 % 2;
        if (p2 > p3) {
            int i2 = ToggleMessageCompanion + 31;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            z = true;
        } else {
            z = false;
        }
        this.IsEnabledMessageCompanion = z;
        int i4 = ToggleMessage + 59;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
