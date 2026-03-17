package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ResourceCursorAdapter extends CursorAdapter {
    private int ArtificialStackFrames;
    private int IsEnabledMessage;
    private LayoutInflater WakelockPlusApiCompanionExternalSyntheticLambda1;

    @Deprecated
    public ResourceCursorAdapter(Context context, int i) {
        super(context, null, true);
        this.IsEnabledMessage = i;
        this.ArtificialStackFrames = i;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    public View IsEnabledMessageCompanion(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1.inflate(this.ArtificialStackFrames, viewGroup, false);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    public final View ColorUtilsCompanion(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1.inflate(this.IsEnabledMessage, viewGroup, false);
    }
}
