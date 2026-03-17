package androidx.core.view;

import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class DragStartHelper$$ExternalSyntheticLambda0 implements View.OnLongClickListener {
    public final /* synthetic */ DragStartHelper IsEnabledMessageCompanion;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        DragStartHelper dragStartHelper = this.IsEnabledMessageCompanion;
        if (dragStartHelper.FlutterError) {
            return true;
        }
        boolean zIsEnabledMessageCompanion = dragStartHelper.ColorUtils.IsEnabledMessageCompanion();
        dragStartHelper.FlutterError = zIsEnabledMessageCompanion;
        return zIsEnabledMessageCompanion;
    }
}
