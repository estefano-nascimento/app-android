package br.com.xpinc.global.customeradditionalquestions.extensions;

import android.text.Editable;
import android.widget.EditText;
import com.google.firebase.dynamiclinks.DynamicLink;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/extensions/CurrencyWatcher;", "Lbr/com/xpinc/global/customeradditionalquestions/extensions/BaseWatcher;", "Landroid/widget/EditText;", "p0", "<init>", "(Landroid/widget/EditText;)V", "", "", "p1", "p2", "p3", "", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "ColorUtilsCompanion", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/Locale;", "IsEnabledMessageCompanion", "Ljava/util/Locale;", "FlutterError", "Ljava/lang/ref/WeakReference;", "ColorUtils", "Ljava/lang/ref/WeakReference;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CurrencyWatcher extends BaseWatcher {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final WeakReference<EditText> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Locale FlutterError;

    public CurrencyWatcher(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "");
        this.FlutterError = new Locale(DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, "BR");
        this.IsEnabledMessageCompanion = new WeakReference<>(editText);
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.extensions.BaseWatcher, android.text.TextWatcher
    public final void afterTextChanged(Editable p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessageCompanion.get();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        EditText editText = this.IsEnabledMessageCompanion.get();
        if (editText == null) {
            return;
        }
        CurrencyWatcher currencyWatcher = this;
        editText.removeTextChangedListener(currencyWatcher);
        String strColorUtilsCompanion = ColorUtilsCompanion(IsEnabledMessage(p0.toString(), 23));
        editText.setText(strColorUtilsCompanion);
        editText.setSelection(strColorUtilsCompanion.length());
        editText.addTextChangedListener(currencyWatcher);
        int i3 = ColorUtilsCompanion + 9;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 23 / 0;
        }
    }

    private final String ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = NumberFormat.getCurrencyInstance(this.FlutterError).format(EditTextExtKt.ColorUtils(p0, this.FlutterError));
        Intrinsics.checkNotNullExpressionValue(str, "");
        String strReplace$default = StringsKt.replace$default(str, "$", "$ ", false, 4, (Object) null);
        int i4 = FlutterError + 63;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strReplace$default;
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.extensions.BaseWatcher, android.text.TextWatcher
    public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.extensions.BaseWatcher, android.text.TextWatcher
    public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }
}
