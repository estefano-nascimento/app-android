package br.com.xpinc.widgets.shared.util;

import android.text.Editable;
import android.widget.EditText;
import br.com.xpinc.mobile.commons.extensions.MasksUtilsKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\b\u001a\u0006*\u00020\u00070\u00072\u0006\u0010\u0003\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017"}, d2 = {"Lbr/com/xpinc/widgets/shared/util/MoneyTextWatcher;", "Lbr/com/xpinc/widgets/shared/util/SimpleTextWatcher;", "Landroid/text/Editable;", "p0", "", "afterTextChanged", "(Landroid/text/Editable;)V", "", "IsEnabledMessage", "(Ljava/lang/String;)Ljava/lang/String;", "", "ColorUtils", "(Ljava/lang/String;)D", "Lkotlin/Function1;", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function1;", "Ljava/text/NumberFormat;", "IsEnabledMessageCompanion", "Ljava/text/NumberFormat;", "FlutterError", "D", "Ljava/lang/ref/WeakReference;", "Landroid/widget/EditText;", "Ljava/lang/ref/WeakReference;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MoneyTextWatcher extends SimpleTextWatcher {
    private static int FlutterError = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final double IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function1<String, Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final WeakReference<EditText> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final NumberFormat FlutterError;

    @Override // br.com.xpinc.widgets.shared.util.SimpleTextWatcher, android.text.TextWatcher
    public final void afterTextChanged(Editable p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion.get();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        EditText editText = this.ColorUtilsCompanion.get();
        if (editText == null) {
            int i3 = FlutterError + 119;
            ToggleMessage = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 60 / 0;
                return;
            }
            return;
        }
        MoneyTextWatcher moneyTextWatcher = this;
        editText.removeTextChangedListener(moneyTextWatcher);
        editText.setText(IsEnabledMessage(editText.getText().toString()));
        editText.setSelection(editText.getText().toString().length());
        editText.addTextChangedListener(moneyTextWatcher);
        this.IsEnabledMessage.invoke(MasksUtilsKt.ColorUtils(p0.toString()));
        int i5 = ToggleMessage + 123;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 23 / 0;
        }
    }

    private final String IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.FlutterError.format(ColorUtils(p0));
        int i4 = ToggleMessage + 107;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 92 / 0;
        }
        return str;
    }

    private final double ColorUtils(String p0) {
        int i = 2 % 2;
        String strReplace = new Regex("[^\\d]").replace(p0, "");
        if (strReplace.length() > 0) {
            int i2 = FlutterError + 83;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            return Double.parseDouble(strReplace) / this.IsEnabledMessageCompanion;
        }
        int i4 = ToggleMessage + 71;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }
}
