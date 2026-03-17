package br.com.xpinc.stock.widget.feedbacktoast;

import com.google.android.material.snackbar.ContentViewCallback;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/google/android/material/snackbar/ContentViewCallback;", "ColorUtilsCompanion", "()Lcom/google/android/material/snackbar/ContentViewCallback;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FeedbackToastViewKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final ContentViewCallback ColorUtilsCompanion() {
        int i = 2 % 2;
        ContentViewCallback contentViewCallback = new ContentViewCallback() { // from class: br.com.xpinc.stock.widget.feedbacktoast.FeedbackToastViewKt$emptyCallback$1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // com.google.android.material.snackbar.ContentViewCallback
            public final void animateContentOut(int p0, int p1) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 95;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
            }

            @Override // com.google.android.material.snackbar.ContentViewCallback
            public final void animateContentIn(int p0, int p1) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 9;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
            }
        };
        int i2 = FlutterError + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return contentViewCallback;
    }
}
