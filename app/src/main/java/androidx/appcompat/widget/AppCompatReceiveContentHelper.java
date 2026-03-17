package androidx.appcompat.widget;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes2.dex */
final class AppCompatReceiveContentHelper {
    private AppCompatReceiveContentHelper() {
    }

    static boolean FlutterError(TextView textView, int i) {
        if (Build.VERSION.SDK_INT >= 31 || ViewCompat.ICustomTabsCallback(textView) == null || !(i == 16908322 || i == 16908337)) {
            return false;
        }
        ClipboardManager clipboardManager = (ClipboardManager) textView.getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            ViewCompat.ColorUtilsCompanion(textView, new ContentInfoCompat.Builder(primaryClip, 1).IsEnabledMessageCompanion(i != 16908322 ? 1 : 0).IsEnabledMessageCompanion());
        }
        return true;
    }

    static boolean ColorUtilsCompanion(View view, DragEvent dragEvent) {
        Activity activityIsEnabledMessageCompanion;
        if (Build.VERSION.SDK_INT >= 31 || Build.VERSION.SDK_INT < 24 || dragEvent.getLocalState() != null || ViewCompat.ICustomTabsCallback(view) == null || (activityIsEnabledMessageCompanion = IsEnabledMessageCompanion(view)) == null) {
            return false;
        }
        if (dragEvent.getAction() == 1) {
            return !(view instanceof TextView);
        }
        if (dragEvent.getAction() == 3) {
            if (view instanceof TextView) {
                return OnDropApi24Impl.IsEnabledMessage(dragEvent, (TextView) view, activityIsEnabledMessageCompanion);
            }
            return OnDropApi24Impl.IsEnabledMessageCompanion(dragEvent, view, activityIsEnabledMessageCompanion);
        }
        return false;
    }

    static final class OnDropApi24Impl {
        private OnDropApi24Impl() {
        }

        static boolean IsEnabledMessage(DragEvent dragEvent, TextView textView, Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
            textView.beginBatchEdit();
            try {
                Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
                ViewCompat.ColorUtilsCompanion(textView, new ContentInfoCompat.Builder(dragEvent.getClipData(), 3).IsEnabledMessageCompanion());
                textView.endBatchEdit();
                return true;
            } catch (Throwable th) {
                textView.endBatchEdit();
                throw th;
            }
        }

        static boolean IsEnabledMessageCompanion(DragEvent dragEvent, View view, Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            ViewCompat.ColorUtilsCompanion(view, new ContentInfoCompat.Builder(dragEvent.getClipData(), 3).IsEnabledMessageCompanion());
            return true;
        }
    }

    static Activity IsEnabledMessageCompanion(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }
}
