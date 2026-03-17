package br.com.xpinc.mobile.commons.extensions;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ/\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0010\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017"}, d2 = {"Lbr/com/xpinc/mobile/commons/extensions/MoneyWatcher;", "Landroid/text/TextWatcher;", "", "p0", "", "p1", "p2", "p3", "", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "Landroid/widget/EditText;", "ColorUtils", "Landroid/widget/EditText;", "ColorUtilsCompanion", "", "FlutterError", "Ljava/lang/String;", "Lbr/com/xpinc/mobile/commons/extensions/MoneyValueListener;", "Lbr/com/xpinc/mobile/commons/extensions/MoneyValueListener;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MoneyWatcher implements TextWatcher {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final EditText ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MoneyValueListener IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String ColorUtils;

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable p0) {
        String strIsEnabledMessage;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MoneyWatcher moneyWatcher = this;
        this.ColorUtilsCompanion.removeTextChangedListener(moneyWatcher);
        BigDecimal bigDecimalIsEnabledMessageCompanion = MoneyUtilsKt.IsEnabledMessageCompanion(p0.toString(), this.ColorUtils);
        if (bigDecimalIsEnabledMessageCompanion != null) {
            int i2 = IsEnabledMessage + 53;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                MoneyUtilsKt.IsEnabledMessage(bigDecimalIsEnabledMessageCompanion, this.ColorUtils);
                throw null;
            }
            strIsEnabledMessage = MoneyUtilsKt.IsEnabledMessage(bigDecimalIsEnabledMessageCompanion, this.ColorUtils);
        } else {
            strIsEnabledMessage = null;
        }
        this.ColorUtilsCompanion.setText(strIsEnabledMessage);
        if (strIsEnabledMessage != null) {
            int i3 = IsEnabledMessage + 13;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                this.ColorUtilsCompanion.setSelection(strIsEnabledMessage.length());
                throw null;
            }
            this.ColorUtilsCompanion.setSelection(strIsEnabledMessage.length());
        }
        this.ColorUtilsCompanion.addTextChangedListener(moneyWatcher);
        if (this.IsEnabledMessage != null && p0.length() > 0) {
            int i4 = IsEnabledMessageCompanion + 99;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.areEqual(MoneyUtilsKt.IsEnabledMessageCompanion(p0.toString(), this.ColorUtils), BigDecimal.ZERO);
        }
        int i6 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 94 / 0;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
