package androidx.compose.ui.autofill;

import android.view.ViewStructure;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJE\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J;\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u00142\b\u0010\r\u001a\u0004\u0018\u00010\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016"}, d2 = {"Landroidx/compose/ui/autofill/AutofillApi23Helper;", "", "<init>", "()V", "Landroid/view/ViewStructure;", "p0", "", "p1", "ColorUtils", "(Landroid/view/ViewStructure;I)I", "IsEnabledMessage", "(Landroid/view/ViewStructure;I)Landroid/view/ViewStructure;", "p2", "p3", "p4", "p5", "p6", "", "FlutterError", "(Landroid/view/ViewStructure;IIIIII)V", "", "IsEnabledMessageCompanion", "(Landroid/view/ViewStructure;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AutofillApi23Helper {
    public static final AutofillApi23Helper INSTANCE = new AutofillApi23Helper();

    private AutofillApi23Helper() {
    }

    public final ViewStructure IsEnabledMessage(ViewStructure p0, int p1) {
        return p0.newChild(p1);
    }

    public final int ColorUtils(ViewStructure p0, int p1) {
        return p0.addChildCount(p1);
    }

    public final void IsEnabledMessageCompanion(ViewStructure p0, int p1, String p2, String p3, String p4) {
        p0.setId(p1, p2, p3, p4);
    }

    public final void FlutterError(ViewStructure p0, int p1, int p2, int p3, int p4, int p5, int p6) {
        p0.setDimens(p1, p2, p3, p4, p5, p6);
    }
}
