package br.com.xpinc.widgets.core.extensions;

import android.text.Editable;
import android.text.TextWatcher;
import br.com.xpinc.mobile.commons.extensions.StringExtKt;
import com.dynatrace.android.agent.Global;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0014\u001a\u00020\u000f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0016\u0010\u0010\u001a\u00020\u00158\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016"}, d2 = {"Lbr/com/xpinc/widgets/core/extensions/TextInputEditTextExtKt$setMaskForAccount$1;", "Landroid/text/TextWatcher;", "", "p0", "", "p1", "p2", "p3", "", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "IsEnabledMessage", "Z", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "ColorUtils", "", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TextInputEditTextExtKt$setMaskForAccount$1 implements TextWatcher {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    final /* synthetic */ String ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public String IsEnabledMessage;
    final /* synthetic */ String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public boolean ColorUtils;

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 9;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (!this.ColorUtilsCompanion) {
            int i5 = i2 + 51;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            if (p0 == null || p0.length() != 1) {
                this.ColorUtilsCompanion = true;
                String strIsEnabledMessageCompanion = StringExtKt.IsEnabledMessageCompanion(String.valueOf(p0));
                String str = this.ColorUtils;
                ArrayList arrayList = new ArrayList(strIsEnabledMessageCompanion.length());
                for (int i7 = 0; i7 < strIsEnabledMessageCompanion.length(); i7++) {
                    arrayList.add(str);
                }
                String strIsEnabledMessageCompanion2 = StringExtKt.IsEnabledMessageCompanion(StringExtKt.IsEnabledMessageCompanion(String.valueOf(p0)), StringsKt.removePrefix(CollectionsKt.joinToString$default(arrayList, "", null, this.FlutterError, 0, null, null, 58, null), (CharSequence) this.ColorUtils));
                if (!StringsKt.endsWith$default(strIsEnabledMessageCompanion2, Global.HYPHEN, false, 2, (Object) null)) {
                    int i8 = WakelockPlusApiCompanion + 97;
                    ToggleMessageCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    this.IsEnabledMessage = strIsEnabledMessageCompanion2;
                    if (p0 != null) {
                        p0.clear();
                    }
                    if (p0 != null) {
                        p0.insert(0, this.IsEnabledMessage);
                    }
                }
                this.ColorUtilsCompanion = false;
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
        boolean z;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        if (p2 > p3) {
            int i3 = i2 + 83;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            z = true;
        } else {
            int i5 = i2 + 111;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            z = false;
        }
        this.ColorUtils = z;
        int i7 = ToggleMessageCompanion + 47;
        WakelockPlusApiCompanion = i7 % 128;
        int i8 = i7 % 2;
    }
}
