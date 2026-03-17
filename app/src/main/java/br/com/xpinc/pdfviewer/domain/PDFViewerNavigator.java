package br.com.xpinc.pdfviewer.domain;

import android.content.Context;
import android.content.Intent;
import androidx.documentfile.provider.DocumentFile;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/pdfviewer/domain/PDFViewerNavigator;", "Lbr/com/xpinc/pdfviewer/domain/PDFViewerNavigation;", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroidx/documentfile/provider/DocumentFile;", "p1", "", "p2", "", "IsEnabledMessageCompanion", "(Landroid/content/Context;Landroidx/documentfile/provider/DocumentFile;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PDFViewerNavigator implements PDFViewerNavigation {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    @Override // br.com.xpinc.pdfviewer.domain.PDFViewerNavigation
    public final void IsEnabledMessageCompanion(Context p0, DocumentFile p1, String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("application/pdf");
        intent.putExtra("android.intent.extra.STREAM", p1.FlutterError());
        intent.addFlags(1);
        p0.startActivity(Intent.createChooser(intent, p2));
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }
}
