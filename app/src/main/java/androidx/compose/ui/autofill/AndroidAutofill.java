package androidx.compose.ui.autofill;

import android.view.View;
import android.view.autofill.AutofillManager;
import androidx.compose.ui.graphics.Api26Bitmap$$ExternalSyntheticApiModelOutline0;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\r\u0010\u0012"}, d2 = {"Landroidx/compose/ui/autofill/AndroidAutofill;", "Landroidx/compose/ui/autofill/Autofill;", "Landroid/view/View;", "p0", "Landroidx/compose/ui/autofill/AutofillTree;", "p1", "<init>", "(Landroid/view/View;Landroidx/compose/ui/autofill/AutofillTree;)V", "Landroid/view/autofill/AutofillManager;", "ColorUtilsCompanion", "Landroid/view/autofill/AutofillManager;", "da_", "()Landroid/view/autofill/AutofillManager;", "ColorUtils", "Landroidx/compose/ui/autofill/AutofillTree;", "IsEnabledMessage", "()Landroidx/compose/ui/autofill/AutofillTree;", "Landroid/view/View;", "()Landroid/view/View;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidAutofill implements Autofill {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AutofillTree IsEnabledMessage;
    private final AutofillManager ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final View IsEnabledMessageCompanion;

    public AndroidAutofill(View view, AutofillTree autofillTree) {
        this.IsEnabledMessageCompanion = view;
        this.IsEnabledMessage = autofillTree;
        AutofillManager autofillManagerDv_ = Api26Bitmap$$ExternalSyntheticApiModelOutline0.dv_(view.getContext().getSystemService(Api26Bitmap$$ExternalSyntheticApiModelOutline0.IsEnabledMessageCompanion()));
        if (autofillManagerDv_ == null) {
            throw new IllegalStateException("Autofill service could not be located.".toString());
        }
        this.ColorUtilsCompanion = autofillManagerDv_;
        view.setImportantForAutofill(1);
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final View getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final AutofillTree getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: da_, reason: from getter */
    public final AutofillManager getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
