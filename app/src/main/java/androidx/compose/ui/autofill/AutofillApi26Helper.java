package androidx.compose.ui.autofill;

import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\fJ#\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u001e"}, d2 = {"Landroidx/compose/ui/autofill/AutofillApi26Helper;", "", "<init>", "()V", "Landroid/view/ViewStructure;", "p0", "Landroid/view/autofill/AutofillId;", "db_", "(Landroid/view/ViewStructure;)Landroid/view/autofill/AutofillId;", "Landroid/view/autofill/AutofillValue;", "", "dc_", "(Landroid/view/autofill/AutofillValue;)Z", "dd_", "de_", "df_", "", "", "p1", "", "ColorUtilsCompanion", "(Landroid/view/ViewStructure;[Ljava/lang/String;)V", "", "p2", "dg_", "(Landroid/view/ViewStructure;Landroid/view/autofill/AutofillId;I)V", "FlutterError", "(Landroid/view/ViewStructure;I)V", "", "dh_", "(Landroid/view/autofill/AutofillValue;)Ljava/lang/CharSequence;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AutofillApi26Helper {
    public static final AutofillApi26Helper INSTANCE = new AutofillApi26Helper();

    private AutofillApi26Helper() {
    }

    public final void dg_(ViewStructure p0, AutofillId p1, int p2) {
        p0.setAutofillId(p1, p2);
    }

    public final AutofillId db_(ViewStructure p0) {
        return p0.getAutofillId();
    }

    public final void FlutterError(ViewStructure p0, int p1) {
        p0.setAutofillType(p1);
    }

    public final void ColorUtilsCompanion(ViewStructure p0, String[] p1) {
        p0.setAutofillHints(p1);
    }

    public final boolean de_(AutofillValue p0) {
        return p0.isText();
    }

    public final boolean dc_(AutofillValue p0) {
        return p0.isDate();
    }

    public final boolean dd_(AutofillValue p0) {
        return p0.isList();
    }

    public final boolean df_(AutofillValue p0) {
        return p0.isToggle();
    }

    public final CharSequence dh_(AutofillValue p0) {
        return p0.getTextValue();
    }
}
