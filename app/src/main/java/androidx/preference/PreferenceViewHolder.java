package androidx.preference;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class PreferenceViewHolder extends RecyclerView.ViewHolder {
    final Drawable ColorUtils;
    ColorStateList ColorUtilsCompanion;
    boolean FlutterError;
    private final SparseArray<View> IsEnabledMessage;
    boolean IsEnabledMessageCompanion;

    PreferenceViewHolder(View view) {
        super(view);
        SparseArray<View> sparseArray = new SparseArray<>(4);
        this.IsEnabledMessage = sparseArray;
        TextView textView = (TextView) view.findViewById(android.R.id.title);
        sparseArray.put(android.R.id.title, textView);
        sparseArray.put(android.R.id.summary, view.findViewById(android.R.id.summary));
        sparseArray.put(android.R.id.icon, view.findViewById(android.R.id.icon));
        sparseArray.put(R.id.ColorUtils, view.findViewById(R.id.ColorUtils));
        sparseArray.put(android.R.id.icon_frame, view.findViewById(android.R.id.icon_frame));
        this.ColorUtils = view.getBackground();
        if (textView != null) {
            this.ColorUtilsCompanion = textView.getTextColors();
        }
    }

    public final View FlutterError(int i) {
        View view = this.IsEnabledMessage.get(i);
        if (view != null) {
            return view;
        }
        View viewFindViewById = this.itemView.findViewById(i);
        if (viewFindViewById != null) {
            this.IsEnabledMessage.put(i, viewFindViewById);
        }
        return viewFindViewById;
    }
}
