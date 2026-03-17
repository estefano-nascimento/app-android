package androidx.browser.browseractions;

import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.browser.R;
import androidx.core.widget.TextViewCompat;
import com.dynatrace.android.callback.Callback;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
class BrowserActionsFallbackMenuUi implements AdapterView.OnItemClickListener {
    private final List<BrowserActionItem> ColorUtils;
    private BrowserActionsFallbackMenuDialog ColorUtilsCompanion;
    final Uri FlutterError;
    final Context IsEnabledMessage;
    BrowserActionsFallMenuUiListener IsEnabledMessageCompanion;

    interface BrowserActionsFallMenuUiListener {
    }

    /* JADX INFO: renamed from: androidx.browser.browseractions.BrowserActionsFallbackMenuUi$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ BrowserActionsFallbackMenuUi ColorUtilsCompanion;

        @Override // java.lang.Runnable
        public void run() {
            ((ClipboardManager) this.ColorUtilsCompanion.IsEnabledMessage.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("url", this.ColorUtilsCompanion.FlutterError.toString()));
            Toast.makeText(this.ColorUtilsCompanion.IsEnabledMessage, this.ColorUtilsCompanion.IsEnabledMessage.getString(R.string.IsEnabledMessage), 0).show();
        }
    }

    /* JADX INFO: renamed from: androidx.browser.browseractions.BrowserActionsFallbackMenuUi$2, reason: invalid class name */
    class AnonymousClass2 implements DialogInterface.OnShowListener {
        final /* synthetic */ View ColorUtils;
        final /* synthetic */ BrowserActionsFallbackMenuUi IsEnabledMessageCompanion;

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            if (this.IsEnabledMessageCompanion.IsEnabledMessageCompanion == null) {
                return;
            }
            BrowserActionsFallMenuUiListener browserActionsFallMenuUiListener = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
        }
    }

    /* JADX INFO: renamed from: androidx.browser.browseractions.BrowserActionsFallbackMenuUi$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        final /* synthetic */ TextView FlutterError;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Callback.onClick_enter(view);
            try {
                if (TextViewCompat.FlutterError(this.FlutterError) == Integer.MAX_VALUE) {
                    this.FlutterError.setMaxLines(1);
                    this.FlutterError.setEllipsize(TextUtils.TruncateAt.END);
                } else {
                    this.FlutterError.setMaxLines(Integer.MAX_VALUE);
                    this.FlutterError.setEllipsize(null);
                }
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        Callback.onItemClick_enter(view, i);
        try {
            BrowserActionItem browserActionItem = this.ColorUtils.get(i);
            PendingIntent pendingIntent = browserActionItem.FlutterError;
            if (pendingIntent == null) {
                throw new IllegalStateException("Can't call getAction on BrowserActionItem with null action.");
            }
            if (pendingIntent != null) {
                try {
                    PendingIntent pendingIntent2 = browserActionItem.FlutterError;
                    if (pendingIntent2 == null) {
                        throw new IllegalStateException("Can't call getAction on BrowserActionItem with null action.");
                    }
                    pendingIntent2.send();
                } catch (PendingIntent.CanceledException unused) {
                }
            } else if (browserActionItem.ColorUtilsCompanion != null) {
                browserActionItem.ColorUtilsCompanion.run();
            }
            BrowserActionsFallbackMenuDialog browserActionsFallbackMenuDialog = this.ColorUtilsCompanion;
            if (browserActionsFallbackMenuDialog == null) {
                return;
            }
            browserActionsFallbackMenuDialog.dismiss();
        } finally {
            Callback.onItemClick_exit();
        }
    }
}
