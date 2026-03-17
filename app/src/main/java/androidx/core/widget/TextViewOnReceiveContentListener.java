package androidx.core.widget;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.OnReceiveContentListener;
import com.dynatrace.android.agent.Global;

/* JADX INFO: loaded from: classes2.dex */
public final class TextViewOnReceiveContentListener implements OnReceiveContentListener {
    @Override // androidx.core.view.OnReceiveContentListener
    public final ContentInfoCompat ColorUtilsCompanion(View view, ContentInfoCompat contentInfoCompat) {
        if (contentInfoCompat.ColorUtilsCompanion() == 2) {
            return contentInfoCompat;
        }
        ClipData clipDataIsEnabledMessage = contentInfoCompat.IsEnabledMessage();
        int iColorUtils = contentInfoCompat.ColorUtils();
        TextView textView = (TextView) view;
        Editable editable = (Editable) textView.getText();
        Context context = textView.getContext();
        boolean z = false;
        for (int i = 0; i < clipDataIsEnabledMessage.getItemCount(); i++) {
            CharSequence charSequenceColorUtils = ColorUtils(context, clipDataIsEnabledMessage.getItemAt(i), iColorUtils);
            if (charSequenceColorUtils != null) {
                if (!z) {
                    ColorUtilsCompanion(editable, charSequenceColorUtils);
                    z = true;
                } else {
                    editable.insert(Selection.getSelectionEnd(editable), Global.NEWLINE);
                    editable.insert(Selection.getSelectionEnd(editable), charSequenceColorUtils);
                }
            }
        }
        return null;
    }

    private static CharSequence ColorUtils(Context context, ClipData.Item item, int i) {
        if ((i & 1) != 0) {
            CharSequence charSequenceCoerceToText = item.coerceToText(context);
            return charSequenceCoerceToText instanceof Spanned ? charSequenceCoerceToText.toString() : charSequenceCoerceToText;
        }
        return item.coerceToStyledText(context);
    }

    private static void ColorUtilsCompanion(Editable editable, CharSequence charSequence) {
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        int iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
        int iMax2 = Math.max(0, Math.max(selectionStart, selectionEnd));
        Selection.setSelection(editable, iMax2);
        editable.replace(iMax, iMax2, charSequence);
    }
}
