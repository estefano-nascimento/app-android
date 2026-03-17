package br.com.xpinc.pdfviewer.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.ViewFlipper;
import androidx.documentfile.provider.DocumentFile;
import br.com.xpinc.mobile.commons.extensions.ActivityExtensionsKt;
import br.com.xpinc.mobile.commons.mvp.BaseActivity;
import br.com.xpinc.mobile.commons.pdfviewer.R;
import br.com.xpinc.mobile.commons.pdfviewer.databinding.ActivityIncomePdfBinding;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pdfviewer.domain.PDFViewerContract;
import br.com.xpinc.pdfviewer.domain.PDFViewerNavigation;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemDialogInfoUIModel;
import br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity$$ExternalSyntheticLambda1;
import com.dynatrace.android.callback.Callback;
import com.github.barteksc.pdfviewer.listener.OnErrorListener;
import com.github.barteksc.pdfviewer.listener.OnLoadCompleteListener;
import com.google.android.gms.internal.gtm.zzqq;
import com.google.common.base.Ascii;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;
import o.ToggleMessage;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 ?2\u00020\u00012\u00020\u0002:\u0001?B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u001f\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0007H\u0014¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020$H\u0016¢\u0006\u0004\b\u0011\u0010%J\u0017\u0010\"\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\"\u0010&R\"\u0010(\u001a\u00020'8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0016\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0019\u0010<R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0018\u0010<R\u0016\u0010\u0018\u001a\u00020=8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0014\u0010>"}, d2 = {"Lbr/com/xpinc/pdfviewer/presentation/PDFViewerActivity;", "Lbr/com/xpinc/mobile/commons/mvp/BaseActivity;", "Lbr/com/xpinc/pdfviewer/domain/PDFViewerContract$IView;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "", "p1", "Landroid/content/Intent;", "p2", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroidx/documentfile/provider/DocumentFile;", "IsEnabledMessage", "(Landroidx/documentfile/provider/DocumentFile;)V", "", "FlutterError", "(Landroidx/documentfile/provider/DocumentFile;Ljava/lang/String;)V", "Messages_gKt", "WakelockPlusApiCompanion", "IsEnabledMessageCompanion", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "onBackPressed", "onDestroy", "ColorUtilsCompanion", "ToggleMessage", "Landroid/net/Uri;", "(Landroid/net/Uri;)V", "(Z)I", "Lbr/com/xpinc/pdfviewer/presentation/PDFViewerPresenter;", "presenter", "Lbr/com/xpinc/pdfviewer/presentation/PDFViewerPresenter;", "getPresenter", "()Lbr/com/xpinc/pdfviewer/presentation/PDFViewerPresenter;", "setPresenter", "(Lbr/com/xpinc/pdfviewer/presentation/PDFViewerPresenter;)V", "Lbr/com/xpinc/pdfviewer/domain/PDFViewerNavigation;", "navigation", "Lbr/com/xpinc/pdfviewer/domain/PDFViewerNavigation;", "getNavigation", "()Lbr/com/xpinc/pdfviewer/domain/PDFViewerNavigation;", "setNavigation", "(Lbr/com/xpinc/pdfviewer/domain/PDFViewerNavigation;)V", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "getReporter", "()Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "setReporter", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Ljava/lang/String;", "Lbr/com/xpinc/mobile/commons/pdfviewer/databinding/ActivityIncomePdfBinding;", "Lbr/com/xpinc/mobile/commons/pdfviewer/databinding/ActivityIncomePdfBinding;", "Companion__"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PDFViewerActivity extends BaseActivity implements PDFViewerContract.IView {

    /* JADX INFO: renamed from: Companion__, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static long IsEnabledMessage;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public String FlutterError = "";

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ActivityIncomePdfBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public String ColorUtils;

    @Inject
    public PDFViewerNavigation navigation;

    @Inject
    public PDFViewerPresenter presenter;

    @Inject
    public IReporter reporter;
    private static final byte[] $$h = {91, -10, 103, -36};
    private static final int $$i = 35;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$d = {124, 80, -92, 124, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$e = 100;
    private static int WakelockPlusApi = 1;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$j(byte r6, int r7, int r8) {
        /*
            int r8 = r8 * 3
            int r8 = r8 + 4
            byte[] r0 = br.com.xpinc.pdfviewer.presentation.PDFViewerActivity.$$h
            int r7 = r7 * 4
            int r7 = r7 + 109
            int r6 = r6 * 4
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r8
            r4 = r2
            goto L2d
        L16:
            r3 = r2
            r5 = r8
            r8 = r7
            r7 = r5
        L1a:
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r3
            r3 = r7
            r7 = r4
            r4 = r5
        L2d:
            int r7 = -r7
            int r8 = r8 + r7
            int r7 = r3 + 1
            r3 = r4
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pdfviewer.presentation.PDFViewerActivity.$$j(byte, int, int):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~(i7 | i4);
        int i9 = ~i4;
        int i10 = i8 | (~(i9 | i3 | i5));
        int i11 = ~(i7 | i9);
        int i12 = (~i5) | i9;
        int i13 = i11 | (~i12);
        int i14 = ~(i12 | i3);
        int i15 = i3 + i4 + i + ((-1261570137) * i6) + (2040842291 * i2);
        int i16 = i15 * i15;
        int i17 = ((i3 * (-750812765)) - 1471086592) + ((-750812765) * i4) + (1493335646 * i10) + ((-1308296004) * i13) + ((-1493335646) * i14) + (742522880 * i) + ((-1928462336) * i6) + (1629880320 * i2) + (2096168960 * i16);
        int i18 = ((i3 * 1408203179) - 1033136887) + (i4 * 1408203179) + (i10 * (-338)) + (i13 * (-676)) + (i14 * 338) + (i * 1408202841) + (i6 * (-1046847217)) + (i2 * (-121732677)) + (i16 * 1741225984);
        switch (i17 + (i18 * i18 * 838795264)) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                return IsEnabledMessage(objArr);
            case 4:
                return FlutterError(objArr);
            case 5:
                return ToggleMessageCompanion(objArr);
            case 6:
                PDFViewerActivity pDFViewerActivity = (PDFViewerActivity) objArr[0];
                int i19 = 2 % 2;
                int i20 = Messages_gKt + 117;
                ToggleMessage = i20 % 128;
                int i21 = i20 % 2;
                ActivityExtensionsKt.FlutterError(pDFViewerActivity);
                int i22 = Messages_gKt + 5;
                ToggleMessage = i22 % 128;
                int i23 = i22 % 2;
                return null;
            default:
                return ColorUtils(objArr);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0024 -> B:23:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(short r6, byte r7, byte r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 3
            int r7 = 73 - r7
            int r6 = r6 + 4
            byte[] r0 = br.com.xpinc.pdfviewer.presentation.PDFViewerActivity.$$d
            int r8 = 25 - r8
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L12
            r3 = r8
            r4 = r2
            goto L2a
        L12:
            r3 = r2
        L13:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            int r6 = r6 + 1
            if (r3 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L24:
            r4 = r0[r6]
            r5 = r3
            r3 = r7
            r7 = r4
            r4 = r5
        L2a:
            int r7 = -r7
            int r7 = r7 + r3
            r3 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pdfviewer.presentation.PDFViewerActivity.c(short, byte, byte, java.lang.Object[]):void");
    }

    /* JADX INFO: renamed from: br.com.xpinc.pdfviewer.presentation.PDFViewerActivity$Companion__, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lbr/com/xpinc/pdfviewer/presentation/PDFViewerActivity$Companion;", "", "<init>", "()V", "BUNDLE_PDF_URL", "", "BUNDLE_PAGE_TITLE", "BUNDLE_DARK_THEME", "REQUEST_CODE_DOCUMENT_TREE", "", "newInstance", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "url", "title", "isDarkTheme", "", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Landroid/content/Intent;", "pdfviewer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static /* synthetic */ Intent IsEnabledMessageCompanion(Context context, String str, String str2) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 121;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intent intentColorUtils = ColorUtils(context, str, str2, Boolean.TRUE);
            int i4 = FlutterError + 103;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return intentColorUtils;
        }

        private static Intent ColorUtils(Context context, String str, String str2, Boolean bool) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(context, "");
            Intent intentPutExtra = new Intent(context, (Class<?>) PDFViewerActivity.class).putExtra("pdf_url", str).putExtra("page_title", str2).putExtra("dark_theme", bool);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = FlutterError + 35;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return intentPutExtra;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final PDFViewerPresenter getPresenter() {
        int i = 2 % 2;
        PDFViewerPresenter pDFViewerPresenter = this.presenter;
        Object obj = null;
        if (pDFViewerPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = ToggleMessage + 33;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        if (i2 % 2 != 0) {
            int i4 = 21 / 0;
        }
        int i5 = i3 + 49;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return pDFViewerPresenter;
        }
        obj.hashCode();
        throw null;
    }

    public final PDFViewerNavigation getNavigation() {
        int i = 2 % 2;
        PDFViewerNavigation pDFViewerNavigation = this.navigation;
        if (pDFViewerNavigation != null) {
            int i2 = ToggleMessage + 1;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            return pDFViewerNavigation;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = ToggleMessage + 71;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final IReporter getReporter() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 71;
        Messages_gKt = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        IReporter iReporter = this.reporter;
        if (iReporter != null) {
            int i4 = i2 + 29;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            return iReporter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i6 = ToggleMessage + 123;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
        return null;
    }

    private static void d(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        ToggleMessage toggleMessage = new ToggleMessage();
        toggleMessage.IsEnabledMessage = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        int i3 = $10 + 85;
        $11 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 2 / 5;
        }
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            int i5 = $11 + 89;
            $10 = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = toggleMessage.IsEnabledMessageCompanion;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[toggleMessage.IsEnabledMessageCompanion]), toggleMessage, toggleMessage};
                    Object objColorUtils = ICustomTabsService.ColorUtils(1141310207);
                    if (objColorUtils == null) {
                        byte b = (byte) 0;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (View.MeasureSpec.getSize(0) + 56295), 1479 - ((byte) KeyEvent.getModifierMetaStateMask()), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 35, -1078681797, false, $$j(b, b2, b2), new Class[]{Integer.TYPE, Object.class, Object.class});
                    }
                    jArr[i6] = ((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue() % (IsEnabledMessage / (-6171705376137800136L));
                    try {
                        Object[] objArr3 = {toggleMessage, toggleMessage};
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(-77753429);
                        if (objColorUtils2 == null) {
                            byte b3 = (byte) 0;
                            byte b4 = (byte) (b3 + 1);
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), TextUtils.indexOf("", "", 0) + 703, (ViewConfiguration.getJumpTapTimeout() >> 16) + 35, 15601263, false, $$j(b3, b4, (byte) (b4 - 1)), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objColorUtils2).invoke(null, objArr3);
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } catch (Throwable th2) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 == null) {
                        throw th2;
                    }
                    throw cause2;
                }
            } else {
                int i7 = toggleMessage.IsEnabledMessageCompanion;
                try {
                    Object[] objArr4 = {Integer.valueOf(cArr[toggleMessage.IsEnabledMessageCompanion]), toggleMessage, toggleMessage};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(1141310207);
                    if (objColorUtils3 == null) {
                        byte b5 = (byte) 0;
                        byte b6 = b5;
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 56295), 1480 - View.resolveSizeAndState(0, 0, 0), TextUtils.indexOf("", "", 0, 0) + 36, -1078681797, false, $$j(b5, b6, b6), new Class[]{Integer.TYPE, Object.class, Object.class});
                    }
                    jArr[i7] = ((Long) ((Method) objColorUtils3).invoke(null, objArr4)).longValue() ^ (IsEnabledMessage ^ (-6171705376137800136L));
                    Object[] objArr5 = {toggleMessage, toggleMessage};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(-77753429);
                    if (objColorUtils4 == null) {
                        byte b7 = (byte) 0;
                        byte b8 = (byte) (b7 + 1);
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ExpandableListView.getPackedPositionGroup(0L), 703 - (ViewConfiguration.getFadingEdgeLength() >> 16), 'S' - AndroidCharacter.getMirror('0'), 15601263, false, $$j(b7, b8, (byte) (b8 - 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils4).invoke(null, objArr5);
                } catch (Throwable th3) {
                    Throwable cause3 = th3.getCause();
                    if (cause3 == null) {
                        throw th3;
                    }
                    throw cause3;
                }
            }
        }
        char[] cArr2 = new char[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            int i8 = $10 + 41;
            $11 = i8 % 128;
            int i9 = i8 % 2;
            cArr2[toggleMessage.IsEnabledMessageCompanion] = (char) jArr[toggleMessage.IsEnabledMessageCompanion];
            Object[] objArr6 = {toggleMessage, toggleMessage};
            Object objColorUtils5 = ICustomTabsService.ColorUtils(-77753429);
            if (objColorUtils5 == null) {
                byte b9 = (byte) 0;
                byte b10 = (byte) (b9 + 1);
                objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) View.resolveSizeAndState(0, 0, 0), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 703, (Process.myTid() >> 22) + 35, 15601263, false, $$j(b9, b10, (byte) (b10 - 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils5).invoke(null, objArr6);
        }
        objArr[0] = new String(cArr2);
    }

    private static final void IsEnabledMessageCompanion(PDFViewerActivity pDFViewerActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pDFViewerActivity, "");
        pDFViewerActivity.getPresenter().ColorUtils(pDFViewerActivity.FlutterError);
        int i4 = ToggleMessage + 79;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 22 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0028 A[PHI: r2
      0x0028: PHI (r2v5 android.content.Intent) = (r2v4 android.content.Intent), (r2v41 android.content.Intent) binds: [B:69:0x0026, B:66:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x003e  */
    @Override // br.com.xpinc.mobile.commons.mvp.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onCreate(android.os.Bundle r18) {
        /*
            Method dump skipped, instruction units count: 353
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pdfviewer.presentation.PDFViewerActivity.onCreate(android.os.Bundle):void");
    }

    private static final void FlutterError(PDFViewerActivity pDFViewerActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pDFViewerActivity, "");
            PDFViewerPresenter.FlutterError(zzqq.ColorUtilsCompanion(), new Object[]{pDFViewerActivity.getPresenter(), pDFViewerActivity.ColorUtils, pDFViewerActivity.FlutterError}, zzqq.ColorUtilsCompanion(), 2021725310, -2021725306, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
        } else {
            Intrinsics.checkNotNullParameter(pDFViewerActivity, "");
            PDFViewerPresenter.FlutterError(zzqq.ColorUtilsCompanion(), new Object[]{pDFViewerActivity.getPresenter(), pDFViewerActivity.ColorUtils, pDFViewerActivity.FlutterError}, zzqq.ColorUtilsCompanion(), 2021725310, -2021725306, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        PDFViewerActivity pDFViewerActivity = (PDFViewerActivity) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int iIntValue2 = ((Number) objArr[2]).intValue();
        Intent intent = (Intent) objArr[3];
        int i = 2 % 2;
        int i2 = ToggleMessage + 19;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            super.onActivityResult(iIntValue, iIntValue2, intent);
            pDFViewerActivity.getPresenter().ColorUtilsCompanion(iIntValue, iIntValue2, intent);
            int i3 = 51 / 0;
            return null;
        }
        super.onActivityResult(iIntValue, iIntValue2, intent);
        pDFViewerActivity.getPresenter().ColorUtilsCompanion(iIntValue, iIntValue2, intent);
        return null;
    }

    private static final void IsEnabledMessage(PDFViewerActivity pDFViewerActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pDFViewerActivity, "");
        pDFViewerActivity.IsEnabledMessage();
        int i4 = Messages_gKt + 61;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void IsEnabledMessage(PDFViewerActivity pDFViewerActivity, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pDFViewerActivity, "");
            pDFViewerActivity.IsEnabledMessage();
            pDFViewerActivity.Messages_gKt();
            IReporter reporter = pDFViewerActivity.getReporter();
            Intrinsics.checkNotNull(th);
            reporter.FlutterError(th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(pDFViewerActivity, "");
        pDFViewerActivity.IsEnabledMessage();
        pDFViewerActivity.Messages_gKt();
        IReporter reporter2 = pDFViewerActivity.getReporter();
        Intrinsics.checkNotNull(th);
        reporter2.FlutterError(th);
        int i3 = Messages_gKt + 83;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void WakelockPlusApi(PDFViewerActivity pDFViewerActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pDFViewerActivity, "");
            pDFViewerActivity.IsEnabledMessage();
            throw null;
        }
        Intrinsics.checkNotNullParameter(pDFViewerActivity, "");
        pDFViewerActivity.IsEnabledMessage();
        int i3 = ToggleMessage + 11;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        PDFViewerActivity pDFViewerActivity = (PDFViewerActivity) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pDFViewerActivity, "");
        pDFViewerActivity.IsEnabledMessage();
        pDFViewerActivity.Messages_gKt();
        IReporter reporter = pDFViewerActivity.getReporter();
        Intrinsics.checkNotNull(th);
        reporter.FlutterError(th);
        int i4 = ToggleMessage + 35;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    @Override // br.com.xpinc.pdfviewer.domain.PDFViewerContract.IView
    public final void IsEnabledMessage(DocumentFile p0) throws FileNotFoundException {
        int i = 2 % 2;
        int i2 = ToggleMessage + 61;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ActivityIncomePdfBinding activityIncomePdfBinding = this.IsEnabledMessageCompanion;
        ActivityIncomePdfBinding activityIncomePdfBinding2 = null;
        if (activityIncomePdfBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityIncomePdfBinding = null;
        }
        activityIncomePdfBinding.WakelockPlusApiCompanion.setDisplayedChild(1);
        InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(p0.FlutterError());
        ActivityIncomePdfBinding activityIncomePdfBinding3 = this.IsEnabledMessageCompanion;
        if (activityIncomePdfBinding3 == null) {
            int i4 = ToggleMessage + 83;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = Messages_gKt + 105;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
        } else {
            activityIncomePdfBinding2 = activityIncomePdfBinding3;
        }
        activityIncomePdfBinding2.ColorUtils.fromStream(inputStreamOpenInputStream).defaultPage(0).enableSwipe(true).onLoad(new OnLoadCompleteListener() { // from class: br.com.xpinc.pdfviewer.presentation.PDFViewerActivity$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // com.github.barteksc.pdfviewer.listener.OnLoadCompleteListener
            public final void IsEnabledMessage(int i8) {
                int i9 = 2 % 2;
                int i10 = ColorUtils + 113;
                ColorUtilsCompanion = i10 % 128;
                int i11 = i10 % 2;
                PDFViewerActivity.ColorUtilsCompanion(this.FlutterError);
                if (i11 == 0) {
                    throw null;
                }
            }
        }).onError(new OnErrorListener() { // from class: br.com.xpinc.pdfviewer.presentation.PDFViewerActivity$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // com.github.barteksc.pdfviewer.listener.OnErrorListener
            public final void ColorUtilsCompanion(Throwable th) {
                int i8 = 2 % 2;
                int i9 = FlutterError + 55;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                PDFViewerActivity.ColorUtils(this.ColorUtils, th);
                if (i10 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }).load();
    }

    @Override // br.com.xpinc.pdfviewer.domain.PDFViewerContract.IView
    public final void FlutterError(DocumentFile p0, String p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            getNavigation().IsEnabledMessageCompanion(this, p0, p1);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        getNavigation().IsEnabledMessageCompanion(this, p0, p1);
        int i3 = ToggleMessage + 45;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 77 / 0;
        }
    }

    @Override // br.com.xpinc.pdfviewer.domain.PDFViewerContract.IView
    public final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        String string = getString(R.string.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        ColorUtils(string, string2);
        int i4 = Messages_gKt + 109;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 68 / 0;
        }
    }

    @Override // br.com.xpinc.pdfviewer.domain.PDFViewerContract.IView
    public final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            String string = getString(R.string.ColorUtils);
            Intrinsics.checkNotNullExpressionValue(string, "");
            String string2 = getString(R.string.ColorUtilsCompanion);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            ColorUtils(string, string2);
            int i3 = ToggleMessage + 85;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        String string3 = getString(R.string.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        String string4 = getString(R.string.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        ColorUtils(string3, string4);
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.pdfviewer.domain.PDFViewerContract.IView
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 103;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        String string = getString(R.string.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = getString(R.string.FlutterError);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        ColorUtils(string, string2);
        int i4 = Messages_gKt + 31;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.mvp.BaseActivity, br.com.xpinc.mobile.commons.mvp.BaseMvpView
    public final void ColorUtils() {
        int i = 2 % 2;
        ActivityIncomePdfBinding activityIncomePdfBinding = this.IsEnabledMessageCompanion;
        if (activityIncomePdfBinding == null) {
            int i2 = ToggleMessage + 111;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityIncomePdfBinding = null;
        }
        activityIncomePdfBinding.WakelockPlusApiCompanion.setDisplayedChild(0);
        int i4 = Messages_gKt + 45;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private void ColorUtils(String p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        ActivityIncomePdfBinding activityIncomePdfBinding = this.IsEnabledMessageCompanion;
        ActivityIncomePdfBinding activityIncomePdfBinding2 = null;
        if (activityIncomePdfBinding == null) {
            int i2 = Messages_gKt + 9;
            ToggleMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityIncomePdfBinding = null;
        }
        ViewFlipper viewFlipper = activityIncomePdfBinding.WakelockPlusApiCompanion;
        ActivityIncomePdfBinding activityIncomePdfBinding3 = this.IsEnabledMessageCompanion;
        if (activityIncomePdfBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityIncomePdfBinding3 = null;
        }
        activityIncomePdfBinding3.IsEnabledMessage.ColorUtils.setText(p0);
        ActivityIncomePdfBinding activityIncomePdfBinding4 = this.IsEnabledMessageCompanion;
        if (activityIncomePdfBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityIncomePdfBinding4 = null;
        }
        activityIncomePdfBinding4.IsEnabledMessage.IsEnabledMessage.setText(p1);
        ActivityIncomePdfBinding activityIncomePdfBinding5 = this.IsEnabledMessageCompanion;
        if (activityIncomePdfBinding5 == null) {
            int i3 = ToggleMessage + 73;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i4 != 0) {
                throw null;
            }
        } else {
            activityIncomePdfBinding2 = activityIncomePdfBinding5;
        }
        activityIncomePdfBinding2.WakelockPlusApiCompanion.setDisplayedChild(2);
        int i5 = ToggleMessage + 107;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ToggleMessageCompanion(java.lang.Object[] r5) {
        /*
            r0 = 0
            r5 = r5[r0]
            br.com.xpinc.pdfviewer.presentation.PDFViewerActivity r5 = (br.com.xpinc.pdfviewer.presentation.PDFViewerActivity) r5
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.pdfviewer.presentation.PDFViewerActivity.Messages_gKt
            int r2 = r2 + 81
            int r3 = r2 % 128
            br.com.xpinc.pdfviewer.presentation.PDFViewerActivity.ToggleMessage = r3
            int r2 = r2 % r1
            r4 = 0
            if (r2 != 0) goto L1c
            br.com.xpinc.mobile.commons.pdfviewer.databinding.ActivityIncomePdfBinding r5 = r5.IsEnabledMessageCompanion
            r2 = 45
            int r2 = r2 / r0
            if (r5 != 0) goto L2d
            goto L20
        L1c:
            br.com.xpinc.mobile.commons.pdfviewer.databinding.ActivityIncomePdfBinding r5 = r5.IsEnabledMessageCompanion
            if (r5 != 0) goto L2d
        L20:
            int r3 = r3 + 49
            int r5 = r3 % 128
            br.com.xpinc.pdfviewer.presentation.PDFViewerActivity.Messages_gKt = r5
            int r3 = r3 % r1
            java.lang.String r5 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r5 = r4
        L2d:
            android.widget.ViewFlipper r5 = r5.WakelockPlusApiCompanion
            r0 = 1
            r5.setDisplayedChild(r0)
            int r5 = br.com.xpinc.pdfviewer.presentation.PDFViewerActivity.Messages_gKt
            int r5 = r5 + 39
            int r0 = r5 % 128
            br.com.xpinc.pdfviewer.presentation.PDFViewerActivity.ToggleMessage = r0
            int r5 = r5 % r1
            if (r5 == 0) goto L3f
            return r4
        L3f:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pdfviewer.presentation.PDFViewerActivity.ToggleMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    @Override // br.com.xpinc.pdfviewer.domain.PDFViewerContract.IView
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 117;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        ActivityIncomePdfBinding activityIncomePdfBinding = this.IsEnabledMessageCompanion;
        if (activityIncomePdfBinding == null) {
            int i5 = i2 + 21;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 == 0) {
                int i7 = 88 / 0;
            }
            activityIncomePdfBinding = null;
        }
        activityIncomePdfBinding.IsEnabledMessageCompanion.setVisibility(0);
    }

    @Override // br.com.xpinc.mobile.commons.mvp.BaseActivity, android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() == 16908332) {
            int i4 = ToggleMessage + 83;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                overridePendingTransition(R.anim.FlutterError, R.anim.IsEnabledMessage);
                finish();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            overridePendingTransition(R.anim.FlutterError, R.anim.IsEnabledMessage);
            finish();
        }
        boolean zOnOptionsItemSelected = super.onOptionsItemSelected(item);
        int i5 = Messages_gKt + 1;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return zOnOptionsItemSelected;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 97;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            finish();
            overridePendingTransition(R.anim.FlutterError, R.anim.IsEnabledMessage);
            int i3 = 74 / 0;
        } else {
            finish();
            overridePendingTransition(R.anim.FlutterError, R.anim.IsEnabledMessage);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        getPresenter().FlutterError();
        super.onDestroy();
        int i4 = ToggleMessage + 83;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 42 / 0;
        }
    }

    @Override // br.com.xpinc.pdfviewer.domain.PDFViewerContract.IView
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 119;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        ActivityIncomePdfBinding activityIncomePdfBinding = this.IsEnabledMessageCompanion;
        if (activityIncomePdfBinding == null) {
            int i5 = i2 + 123;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i7 = Messages_gKt + 39;
            ToggleMessage = i7 % 128;
            int i8 = i7 % 2;
            activityIncomePdfBinding = null;
        }
        activityIncomePdfBinding.IsEnabledMessageCompanion.setVisibility(4);
    }

    @Override // br.com.xpinc.pdfviewer.domain.PDFViewerContract.IView
    public final void IsEnabledMessage(Uri p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 35;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            getPresenter().ColorUtilsCompanion(this.ColorUtils, this.FlutterError, p0);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            getPresenter().ColorUtilsCompanion(this.ColorUtils, this.FlutterError, p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static int ColorUtilsCompanion(boolean p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 81;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        if (p0) {
            int i5 = i2 + 11;
            ToggleMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return R.style.FlutterError;
            }
            int i6 = 11 / 0;
            return R.style.FlutterError;
        }
        int i7 = R.style.IsEnabledMessage;
        int i8 = ToggleMessage + 51;
        Messages_gKt = i8 % 128;
        int i9 = i8 % 2;
        return i7;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) throws Throwable {
        Object[] objArr2;
        int i = 0;
        PDFViewerActivity pDFViewerActivity = (PDFViewerActivity) objArr[0];
        int i2 = 2 % 2;
        super.attachBaseContext((Context) objArr[1]);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cArgb = (char) Color.argb(0, 0, 0, 0);
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 872;
            int iCombineMeasuredStates = 35 - View.combineMeasuredStates(0, 0);
            byte[] bArr = $$d;
            byte b = bArr[8];
            byte b2 = bArr[15];
            Object[] objArr3 = new Object[1];
            c(b, b2, b2, objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cArgb, iMakeMeasureSpec, iCombineMeasuredStates, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        d(MotionEvent.axisFromString("") + 5210, new char[]{58267, 63437, 52012, 56963, 45809, 34350, 39304, 28091, 16733, 21672, 10414, 15482, 6063, 60172, 65360, 53928, 42503, 47696, 36308, 24846, 30061, 18652}, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        d(1319 - KeyEvent.getDeadChar(0, 0), new char[]{58271, 59057, 59861, 60671, 63253, 64092, 64884, 51129, 51879, 52676, 53264, 56099, 56903, 41324, 43965}, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char jumpTapTimeout = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
            int iRed = Color.red(0) + 872;
            int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 35;
            byte[] bArr2 = $$d;
            Object[] objArr6 = new Object[1];
            c(bArr2[12], bArr2[18], bArr2[23], objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(jumpTapTimeout, iRed, scrollBarSize, -1719256914, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
                int iLastIndexOf = 871 - TextUtils.lastIndexOf("", '0');
                int i3 = 35 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                byte b3 = (byte) ($$e & 184);
                byte[] bArr3 = $$d;
                Object[] objArr7 = new Object[1];
                c(b3, bArr3[11], bArr3[7], objArr7);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, iLastIndexOf, i3, 1224434860, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr8[2])[0];
            int i5 = ((int[]) objArr8[3])[0];
            String[] strArr = (String[]) objArr8[1];
            int i6 = (int) Runtime.getRuntime().totalMemory();
            int i7 = 1862492640 + (((~(i6 | 117524704)) | (-1038065829)) * (-465)) + ((117524704 | (~((-1038065829) | i6))) * 930) + ((i6 | (-954114053)) * 465) + 1244065940;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr2[0])[0] = i9 ^ (i9 << 5);
        } else {
            Object[] objArr9 = new Object[1];
            d((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 55763, new char[]{58256, 14920, 20522, 28386, 33944, 41609, 63849, 5969, 11525, 19391, 24983, 49042, 54893, 60473, 2581, 8394}, objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.copy).substring(0, 3).codePointAt(1) + 25606, new char[]{58259, 34795, 11125, 52939, 29274, 5594, 47408, 23728, 49178, 27526, 3867, 45717, 22213, 64100, 40440, 324}, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, pDFViewerActivity)).intValue();
            try {
                Object[] objArr11 = {-628024447};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1), 1188 - View.combineMeasuredStates(0, 0), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 32, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, 1244065940, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char defaultSize = (char) View.getDefaultSize(0, 0);
                    int doubleTapTimeout = 872 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    int maximumDrawingCacheSize = 35 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    byte b4 = (byte) ($$e & 184);
                    byte[] bArr4 = $$d;
                    Object[] objArr13 = new Object[1];
                    c(b4, bArr4[11], bArr4[7], objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(defaultSize, doubleTapTimeout, maximumDrawingCacheSize, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), 1090 - (ViewConfiguration.getPressedStateDuration() >> 16), 52 - (Process.myTid() >> 22)), Boolean.TYPE});
                }
                Object[] objArr14 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                    int iLastIndexOf2 = 871 - TextUtils.lastIndexOf("", '0');
                    int iLastIndexOf3 = TextUtils.lastIndexOf("", '0') + 36;
                    byte b5 = (byte) ($$e & 184);
                    byte[] bArr5 = $$d;
                    Object[] objArr15 = new Object[1];
                    c(b5, bArr5[11], bArr5[7], objArr15);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, iLastIndexOf2, iLastIndexOf3, 1224434860, false, (String) objArr15[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr14);
                try {
                    Object[] objArr16 = new Object[1];
                    d(5209 - (ViewConfiguration.getScrollDefaultDelay() >> 16), new char[]{58267, 63437, 52012, 56963, 45809, 34350, 39304, 28091, 16733, 21672, 10414, 15482, 6063, 60172, 65360, 53928, 42503, 47696, 36308, 24846, 30061, 18652}, objArr16);
                    Class<?> cls3 = Class.forName((String) objArr16[0]);
                    Object[] objArr17 = new Object[1];
                    d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1284, new char[]{58271, 59057, 59861, 60671, 63253, 64092, 64884, 51129, 51879, 52676, 53264, 56099, 56903, 41324, 43965}, objArr17);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr17[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cIndexOf = (char) TextUtils.indexOf("", "", 0);
                        int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 873;
                        int tapTimeout = 35 - (ViewConfiguration.getTapTimeout() >> 16);
                        byte[] bArr6 = $$d;
                        Object[] objArr18 = new Object[1];
                        c(bArr6[12], bArr6[18], bArr6[23], objArr18);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, bitsPerPixel, tapTimeout, -1719256914, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
                        int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 872;
                        int maximumDrawingCacheSize2 = 35 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        byte[] bArr7 = $$d;
                        byte b6 = bArr7[8];
                        byte b7 = bArr7[15];
                        Object[] objArr19 = new Object[1];
                        c(b6, b7, b7, objArr19);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity, keyRepeatTimeout, maximumDrawingCacheSize2, 573025130, false, (String) objArr19[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr2 = objArr14;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        if (((int[]) objArr2[2])[0] == ((int[]) objArr2[3])[0]) {
            Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i10 = ((int[]) objArr2[0])[0];
            int i11 = ((int[]) objArr2[2])[0];
            int i12 = ((int[]) objArr2[3])[0];
            String[] strArr2 = (String[]) objArr2[1];
            int i13 = i10 + ((((~((-274207747) | r2)) | 679919872) * 501) - 120976230) + ((~((~Process.myUid()) | (-274207747))) * 501);
            int i14 = (i13 << 13) ^ i13;
            int i15 = i14 ^ (i14 >>> 17);
            ((int[]) objArr20[0])[0] = i15 ^ (i15 << 5);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr2[1];
        if (strArr3 != null) {
            int i16 = ToggleMessage + 19;
            int i17 = i16 % 128;
            Messages_gKt = i17;
            int i18 = 2;
            int i19 = i16 % 2;
            int i20 = i17 + 7;
            ToggleMessage = i20 % 128;
            int i21 = i20 % 2;
            while (i < strArr3.length) {
                int i22 = Messages_gKt + 103;
                ToggleMessage = i22 % 128;
                if (i22 % i18 == 0) {
                    arrayList.add(strArr3[i]);
                    i += 126;
                } else {
                    arrayList.add(strArr3[i]);
                    i++;
                }
                int i23 = ToggleMessage + 63;
                Messages_gKt = i23 % 128;
                int i24 = i23 % 2;
                i18 = 2;
            }
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        PDFViewerActivity pDFViewerActivity = (PDFViewerActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(pDFViewerActivity);
            Callback.onClick_exit();
            int i4 = Messages_gKt + 109;
            ToggleMessage = i4 % 128;
            Object obj = null;
            if (i4 % 2 != 0) {
                return null;
            }
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        PDFViewerActivity pDFViewerActivity = (PDFViewerActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                FlutterError(pDFViewerActivity);
                Callback.onClick_exit();
                return null;
            }
            FlutterError(pDFViewerActivity);
            Callback.onClick_exit();
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static void WakelockPlusApi() {
        IsEnabledMessage = -4163651429910055486L;
    }

    @Override // br.com.xpinc.mobile.commons.mvp.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        ColorUtils(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_input_title).substring(0, 5).codePointAt(2) + 1098773742, new Object[]{this, context}, StockTradingOrderDetailActivity$$ExternalSyntheticLambda1.ColorUtilsCompanion(), -77279897, 77279899, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.mobile.commons.mvp.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 7;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            int i4 = 98 / 0;
        }
        int i5 = Messages_gKt + 91;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 8 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.mvp.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = ToggleMessage + 53;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.mvp.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.pdfviewer.domain.PDFViewerContract.IView
    public final void ToggleMessage() {
        int i = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 56355984;
        ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), new Object[]{this}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 1996158064, -1996158058, i, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }

    public final void setReporter(IReporter iReporter) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.reporter = iReporter;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setPresenter(PDFViewerPresenter pDFViewerPresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pDFViewerPresenter, "");
        this.presenter = pDFViewerPresenter;
        int i4 = ToggleMessage + 121;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setNavigation(PDFViewerNavigation pDFViewerNavigation) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 29;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pDFViewerNavigation, "");
        this.navigation = pDFViewerNavigation;
        int i4 = Messages_gKt + 31;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 62 / 0;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onActivityResult(int p0, int p1, Intent p2) {
        Object[] objArr = {this, Integer.valueOf(p0), Integer.valueOf(p1), p2};
        ColorUtils(StockTradingOrderDetailActivity$$ExternalSyntheticLambda1.ColorUtilsCompanion(), objArr, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 1421421082, -1421421078, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 435334910, StockTradingOrderDetailActivity$$ExternalSyntheticLambda1.ColorUtilsCompanion());
    }

    @Override // br.com.xpinc.mobile.commons.mvp.BaseActivity
    public final void IsEnabledMessage() {
        int i = 1320913034 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion;
        ColorUtils((-1257728147) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(14), new Object[]{this}, StockTradingOrderDetailActivity$$ExternalSyntheticLambda1.ColorUtilsCompanion(), 1304508390, -1304508385, i, StockTradingOrderDetailActivity$$ExternalSyntheticLambda1.ColorUtilsCompanion());
    }

    private static final void FlutterError(PDFViewerActivity pDFViewerActivity, Throwable th) {
        int iIsEnabledMessageCompanion = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
        ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), new Object[]{pDFViewerActivity, th}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 1546457159, -1546457156, iIsEnabledMessageCompanion, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }

    private static /* synthetic */ void ColorUtils(PDFViewerActivity pDFViewerActivity, View view) {
        int iIsEnabledMessageCompanion = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
        ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), new Object[]{pDFViewerActivity, view}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), -175919475, 175919475, iIsEnabledMessageCompanion, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }

    private static /* synthetic */ void FlutterError(PDFViewerActivity pDFViewerActivity, View view) {
        int iIsEnabledMessageCompanion = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
        ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), new Object[]{pDFViewerActivity, view}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), -263384562, 263384563, iIsEnabledMessageCompanion, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }

    static {
        WakelockPlusApiCompanion = 0;
        WakelockPlusApi();
        INSTANCE = new Companion(null);
        int i = WakelockPlusApi + 105;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(PDFViewerActivity pDFViewerActivity, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(pDFViewerActivity, th);
        if (i3 != 0) {
            throw null;
        }
        int i4 = Messages_gKt + 121;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(PDFViewerActivity pDFViewerActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(pDFViewerActivity);
        int i4 = Messages_gKt + 17;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessage(PDFViewerActivity pDFViewerActivity, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
        ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), new Object[]{pDFViewerActivity, view}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), -175919475, 175919475, iIsEnabledMessageCompanion, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
        int i4 = Messages_gKt + 71;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtils(PDFViewerActivity pDFViewerActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(pDFViewerActivity);
        int i4 = ToggleMessage + 25;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtils(PDFViewerActivity pDFViewerActivity, Throwable th) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
        ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), new Object[]{pDFViewerActivity, th}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 1546457159, -1546457156, iIsEnabledMessageCompanion, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
        int i4 = ToggleMessage + 103;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 79 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(PDFViewerActivity pDFViewerActivity, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessageCompanion = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
            ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), new Object[]{pDFViewerActivity, view}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), -263384562, 263384563, iIsEnabledMessageCompanion, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iIsEnabledMessageCompanion2 = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
        ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), new Object[]{pDFViewerActivity, view}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), -263384562, 263384563, iIsEnabledMessageCompanion2, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
        int i3 = Messages_gKt + 99;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }
}
