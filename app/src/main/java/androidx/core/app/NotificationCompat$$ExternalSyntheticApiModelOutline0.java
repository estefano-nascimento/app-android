package androidx.core.app;

import android.app.Notification;
import android.app.job.JobWorkItem;
import android.content.Intent;
import android.content.res.AssetManager;
import android.graphics.RenderNode;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.graphics.text.LineBreakConfig;
import android.os.LocaleList;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.LocaleSpan;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import android.view.inputmethod.EditorBoundsInfo;
import java.io.File;
import java.io.FileDescriptor;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class NotificationCompat$$ExternalSyntheticApiModelOutline0 {
    public static /* synthetic */ void ColorUtils() {
    }

    public static /* synthetic */ void IsEnabledMessageCompanion() {
    }

    public static /* synthetic */ EditorBoundsInfo.Builder hb_() {
        return new EditorBoundsInfo.Builder();
    }

    public static /* bridge */ /* synthetic */ ContentCaptureSession gZ_(Object obj) {
        return (ContentCaptureSession) obj;
    }

    public static /* bridge */ /* synthetic */ AutofillId gY_(Object obj) {
        return (AutofillId) obj;
    }

    public static /* synthetic */ LocaleSpan gX_(LocaleList localeList) {
        return new LocaleSpan(localeList);
    }

    public static /* synthetic */ BoringLayout ColorUtilsCompanion(CharSequence charSequence, TextPaint textPaint, int i, Layout.Alignment alignment, float f, float f2, BoringLayout.Metrics metrics, boolean z, TextUtils.TruncateAt truncateAt, int i2, boolean z2) {
        return new BoringLayout(charSequence, textPaint, i, alignment, f, f2, metrics, z, truncateAt, i2, z2);
    }

    public static /* synthetic */ LocaleList gV_(Locale[] localeArr) {
        return new LocaleList(localeArr);
    }

    public static /* synthetic */ LineBreakConfig.Builder gR_() {
        return new LineBreakConfig.Builder();
    }

    public static /* synthetic */ FontVariationAxis gQ_(String str, float f) {
        return new FontVariationAxis(str, f);
    }

    public static /* synthetic */ Typeface.Builder gO_(FileDescriptor fileDescriptor) {
        return new Typeface.Builder(fileDescriptor);
    }

    public static /* synthetic */ Typeface.Builder gN_(File file) {
        return new Typeface.Builder(file);
    }

    public static /* synthetic */ Typeface.Builder gL_(AssetManager assetManager, String str) {
        return new Typeface.Builder(assetManager, str);
    }

    public static /* synthetic */ RenderNode gK_(String str) {
        return new RenderNode(str);
    }

    public static /* synthetic */ JobWorkItem gH_(Intent intent) {
        return new JobWorkItem(intent);
    }

    public static /* bridge */ /* synthetic */ Notification.MessagingStyle gF_(Object obj) {
        return (Notification.MessagingStyle) obj;
    }
}
