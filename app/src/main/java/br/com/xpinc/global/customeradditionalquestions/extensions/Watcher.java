package br.com.xpinc.global.customeradditionalquestions.extensions;

import android.text.Editable;
import android.widget.EditText;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/extensions/Watcher;", "Lbr/com/xpinc/global/customeradditionalquestions/extensions/BaseWatcher;", "Landroid/widget/EditText;", "p0", "<init>", "(Landroid/widget/EditText;)V", "", "", "p1", "p2", "p3", "", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "Ljava/lang/ref/WeakReference;", "FlutterError", "Ljava/lang/ref/WeakReference;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Watcher extends BaseWatcher {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final WeakReference<EditText> IsEnabledMessage;

    public Watcher(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "");
        this.IsEnabledMessage = new WeakReference<>(editText);
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.extensions.BaseWatcher, android.text.TextWatcher
    public final void afterTextChanged(Editable p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        EditText editText = this.IsEnabledMessage.get();
        if (editText == null) {
            return;
        }
        Watcher watcher = this;
        editText.removeTextChangedListener(watcher);
        String strIsEnabledMessage = IsEnabledMessage(p0.toString(), 200);
        editText.setText(strIsEnabledMessage);
        editText.setSelection(strIsEnabledMessage.length());
        editText.addTextChangedListener(watcher);
        int i4 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.extensions.BaseWatcher, android.text.TextWatcher
    public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.global.customeradditionalquestions.extensions.BaseWatcher, android.text.TextWatcher
    public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }
}
