package androidx.compose.ui.text.android;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001a\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001b"}, d2 = {"Landroidx/compose/ui/text/android/BoringLayoutFactory;", "", "<init>", "()V", "", "p0", "Landroid/text/TextPaint;", "p1", "", "p2", "Landroid/text/BoringLayout$Metrics;", "p3", "Landroid/text/Layout$Alignment;", "p4", "", "p5", "p6", "Landroid/text/TextUtils$TruncateAt;", "p7", "p8", "Landroid/text/BoringLayout;", "IsEnabledMessage", "(Ljava/lang/CharSequence;Landroid/text/TextPaint;ILandroid/text/BoringLayout$Metrics;Landroid/text/Layout$Alignment;ZZLandroid/text/TextUtils$TruncateAt;I)Landroid/text/BoringLayout;", "IsEnabledMessageCompanion", "(Landroid/text/BoringLayout;)Z", "Landroid/text/TextDirectionHeuristic;", "ColorUtilsCompanion", "(Ljava/lang/CharSequence;Landroid/text/TextPaint;Landroid/text/TextDirectionHeuristic;)Landroid/text/BoringLayout$Metrics;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BoringLayoutFactory {
    public static final BoringLayoutFactory INSTANCE = new BoringLayoutFactory();

    private BoringLayoutFactory() {
    }

    public static BoringLayout.Metrics ColorUtilsCompanion(CharSequence p0, TextPaint p1, TextDirectionHeuristic p2) {
        if (Build.VERSION.SDK_INT >= 33) {
            return BoringLayoutFactory33.IsEnabledMessageCompanion(p0, p1, p2);
        }
        return BoringLayoutFactoryDefault.IsEnabledMessage(p0, p1, p2);
    }

    public static BoringLayout IsEnabledMessage(CharSequence p0, TextPaint p1, int p2, BoringLayout.Metrics p3, Layout.Alignment p4, boolean p5, boolean p6, TextUtils.TruncateAt p7, int p8) {
        if (p2 < 0) {
            throw new IllegalArgumentException("negative width".toString());
        }
        if (p8 < 0) {
            throw new IllegalArgumentException("negative ellipsized width".toString());
        }
        if (Build.VERSION.SDK_INT >= 33) {
            return BoringLayoutFactory33.IsEnabledMessageCompanion(p0, p1, p2, p4, p3, p5, p6, p7, p8);
        }
        return BoringLayoutFactoryDefault.ColorUtilsCompanion(p0, p1, p2, p4, p3, p5, p7, p8);
    }

    public static boolean IsEnabledMessageCompanion(BoringLayout p0) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        BoringLayoutFactory33 boringLayoutFactory33 = BoringLayoutFactory33.INSTANCE;
        return BoringLayoutFactory33.IsEnabledMessageCompanion(p0);
    }
}
