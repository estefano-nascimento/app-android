package br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.ProgressBar;
import android.widget.Toast;
import br.com.rico.mobile.R;
import br.com.xp.base.BaseActivity;
import br.com.xp.push.databinding.ActivityFullScreenPdfBinding;
import br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract;
import br.com.xp.push.pendingItem.fragments.pdf.presentation.normal.PdfViewPresenter;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.github.barteksc.pdfviewer.listener.OnErrorListener;
import com.github.barteksc.pdfviewer.listener.OnLoadCompleteListener;
import com.github.barteksc.pdfviewer.listener.OnPageScrollListener;
import com.github.barteksc.pdfviewer.listener.OnRenderListener;
import com.google.android.material.snackbar.Snackbar;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeKt;
import o.ICustomTabsService;
import o._CREATION;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 /2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001/B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u0013\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0016\u0010\u0017\u001a\u00020)8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010*R\u001b\u0010\u0014\u001a\u00020+8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010,\u001a\u0004\b-\u0010."}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/fullscreen/FullScreenPdfActivity;", "Lbr/com/xp/base/BaseActivity;", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IView;", "Lcom/github/barteksc/pdfviewer/listener/OnPageScrollListener;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Ljava/io/InputStream;", "FlutterError", "(Ljava/io/InputStream;)V", "", "IsEnabledMessage", "(F)V", "", "p1", "IsEnabledMessageCompanion", "ColorUtils", "showLoading", "hideLoadingNow", "ColorUtilsCompanion", "onDestroy", "", "(Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/normal/PdfViewPresenter;", "presenter", "Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/normal/PdfViewPresenter;", "getPresenter", "()Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/normal/PdfViewPresenter;", "setPresenter", "(Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/normal/PdfViewPresenter;)V", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "getReporter", "()Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "setReporter", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Landroid/content/Intent;", "Landroid/content/Intent;", "Lbr/com/xp/push/databinding/ActivityFullScreenPdfBinding;", "Lkotlin/Lazy;", "ToggleMessageCompanion", "()Lbr/com/xp/push/databinding/ActivityFullScreenPdfBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FullScreenPdfActivity extends BaseActivity implements PdfViewContract.IView, OnPageScrollListener {

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static char[] IsEnabledMessage;
    private static int WakelockPlusApiCompanion;
    private final Lazy ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Intent ColorUtilsCompanion = new Intent();

    @Inject
    public PdfViewPresenter presenter;

    @Inject
    public IReporter reporter;
    private static final byte[] $$c = {107, -28, -105, 108};
    private static final int $$d = 173;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {1, -118, ByteSourceJsonBootstrapper.UTF8_BOM_1, Ascii.DC4, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 60;
    private static int WakelockPlusApi = 0;
    private static int FlutterError = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r5, int r6, byte r7) {
        /*
            int r6 = r6 * 2
            int r0 = r6 + 1
            int r5 = r5 * 2
            int r5 = 3 - r5
            int r7 = r7 + 104
            byte[] r1 = br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfActivity.$$c
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L14
            r4 = r6
            r3 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r5 = r5 + 1
            if (r3 != r6) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L22:
            int r3 = r3 + 1
            r4 = r1[r5]
        L26:
            int r7 = r7 + r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfActivity.$$e(int, int, byte):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~(i7 | i2);
        int i9 = (~(i7 | i)) | i8;
        int i10 = ~i2;
        int i11 = ~i;
        int i12 = i9 | (~(i10 | i11 | i5));
        int i13 = ~(i7 | i10 | i11);
        int i14 = i10 | i5;
        int i15 = (~(i | i14)) | i13;
        int i16 = (~i14) | i8;
        int i17 = i5 + i2 + i6 + ((-327997910) * i3) + ((-604038433) * i4);
        int i18 = i17 * i17;
        int i19 = ((i5 * 234895570) - 128974848) + (234895570 * i2) + (i12 * 695176798) + (695176798 * i15) + ((-347588399) * i16) + (582483968 * i6) + (36700160 * i3) + ((-297271296) * i4) + (1302134784 * i18);
        int i20 = (i5 * (-238133666)) + 182491156 + (i2 * (-238133666)) + (i12 * (-1294)) + (i15 * (-1294)) + (i16 * 647) + (i6 * (-238134313)) + (i3 * (-1022231738)) + (i4 * 4118089) + (i18 * (-35979264));
        int i21 = i19 + (i20 * i20 * 1404239872);
        return i21 != 1 ? i21 != 2 ? i21 != 3 ? ColorUtils(objArr) : FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            int r6 = 25 - r6
            int r8 = r8 * 3
            int r8 = r8 + 4
            int r7 = r7 * 3
            int r7 = 73 - r7
            byte[] r0 = br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfActivity.$$a
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L2a
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L24:
            r4 = r0[r8]
            r5 = r3
            r3 = r8
            r8 = r4
            r4 = r5
        L2a:
            int r7 = r7 + r8
            int r8 = r3 + 1
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfActivity.a(int, short, int, java.lang.Object[]):void");
    }

    public FullScreenPdfActivity() {
        final FullScreenPdfActivity fullScreenPdfActivity = this;
        this.ColorUtils = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ActivityFullScreenPdfBinding>() { // from class: br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfActivity$special$$inlined$viewBinding$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            /* JADX WARN: Type inference failed for: r1v4, types: [androidx.viewbinding.ViewBinding, br.com.xp.push.databinding.ActivityFullScreenPdfBinding] */
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ActivityFullScreenPdfBinding invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 37;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    IsEnabledMessage();
                    throw null;
                }
                ?? IsEnabledMessage2 = IsEnabledMessage();
                int i3 = ColorUtils + 99;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return IsEnabledMessage2;
                }
                throw null;
            }

            private ActivityFullScreenPdfBinding IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 21;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    LayoutInflater layoutInflater = fullScreenPdfActivity.getLayoutInflater();
                    Intrinsics.checkNotNullExpressionValue(layoutInflater, "");
                    return ActivityFullScreenPdfBinding.IsEnabledMessage(layoutInflater);
                }
                LayoutInflater layoutInflater2 = fullScreenPdfActivity.getLayoutInflater();
                Intrinsics.checkNotNullExpressionValue(layoutInflater2, "");
                ActivityFullScreenPdfBinding.IsEnabledMessage(layoutInflater2);
                throw null;
            }
        });
    }

    /* JADX INFO: renamed from: br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/pdf/presentation/fullscreen/FullScreenPdfActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "p2", "", "p3", "p4", "Landroid/content/Intent;", "ColorUtils", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static Intent ColorUtils(Context context, String str, String str2, Boolean bool) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(context, "");
            Intent intentPutExtra = new Intent(context, (Class<?>) FullScreenPdfActivity.class).putExtra("pdf_url", str).putExtra("page_title", str2).putExtra("page_shared", bool);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = ColorUtils + 83;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 61 / 0;
            }
            return intentPutExtra;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final PdfViewPresenter getPresenter() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 63;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        PdfViewPresenter pdfViewPresenter = this.presenter;
        if (pdfViewPresenter != null) {
            int i4 = i2 + 117;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 38 / 0;
            }
            return pdfViewPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i6 = ColorUtilsCompanion + 111;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public final IReporter getReporter() {
        int i = 2 % 2;
        IReporter iReporter = this.reporter;
        if (iReporter != null) {
            int i2 = FlutterError + 15;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return iReporter;
            }
            throw null;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = ColorUtilsCompanion + 107;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        FullScreenPdfActivity fullScreenPdfActivity = (FullScreenPdfActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return (ActivityFullScreenPdfBinding) fullScreenPdfActivity.ColorUtils.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static void b(boolean z, int[] iArr, byte[] bArr, Object[] objArr) throws Throwable {
        int i;
        char[] cArr;
        char c;
        int length;
        char[] cArr2;
        int i2;
        int i3 = 2 % 2;
        _CREATION _creation = new _CREATION();
        int i4 = 0;
        int i5 = iArr[0];
        int i6 = 1;
        int i7 = iArr[1];
        int i8 = iArr[2];
        int i9 = iArr[3];
        char[] cArr3 = IsEnabledMessage;
        char c2 = '0';
        int i10 = 65429;
        if (cArr3 != null) {
            int i11 = $11 + 99;
            $10 = i11 % 128;
            if (i11 % 2 != 0) {
                length = cArr3.length;
                cArr2 = new char[length];
                i2 = 1;
            } else {
                length = cArr3.length;
                cArr2 = new char[length];
                i2 = 0;
            }
            while (i2 < length) {
                try {
                    Object[] objArr2 = new Object[i6];
                    objArr2[i4] = Integer.valueOf(cArr3[i2]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(515509154);
                    if (objColorUtils == null) {
                        byte b = (byte) i4;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.lastIndexOf("", c2, i4) + i10), Process.getGidForName("") + 3081, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 40, -452356506, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    cArr2[i2] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i2++;
                    i4 = 0;
                    i6 = 1;
                    c2 = '0';
                    i10 = 65429;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr3 = cArr2;
        }
        char[] cArr4 = new char[i7];
        System.arraycopy(cArr3, i5, cArr4, 0, i7);
        if (bArr != null) {
            int i12 = $10 + 37;
            $11 = i12 % 128;
            if (i12 % 2 == 0) {
                cArr = new char[i7];
                _creation.FlutterError = 0;
                c = 1;
            } else {
                cArr = new char[i7];
                _creation.FlutterError = 0;
                c = 0;
            }
            while (_creation.FlutterError < i7) {
                int i13 = $11 + 81;
                $10 = i13 % 128;
                int i14 = i13 % 2;
                if (bArr[_creation.FlutterError] == 1) {
                    int i15 = _creation.FlutterError;
                    Object[] objArr3 = {Integer.valueOf(cArr4[_creation.FlutterError]), Integer.valueOf(c)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-1316338894);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getEdgeSlop() >> 16), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 981, (ViewConfiguration.getTouchSlop() >> 8) + 48, 1245306614, false, $$e(b3, b4, (byte) (b4 + 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr[i15] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                    int i16 = $10 + 57;
                    $11 = i16 % 128;
                    if (i16 % 2 == 0) {
                        int i17 = 5 / 3;
                    }
                } else {
                    int i18 = _creation.FlutterError;
                    Object[] objArr4 = {Integer.valueOf(cArr4[_creation.FlutterError]), Integer.valueOf(c)};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(1757979146);
                    if (objColorUtils3 == null) {
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), 219 - Process.getGidForName(""), (ViewConfiguration.getPressedStateDuration() >> 16) + 27, -1820639282, false, "f", new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr[i18] = ((Character) ((Method) objColorUtils3).invoke(null, objArr4)).charValue();
                }
                c = cArr[_creation.FlutterError];
                Object[] objArr5 = {_creation, _creation};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1513402235);
                if (objColorUtils4 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = b5;
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (MotionEvent.axisFromString("") + 65429), 3080 - Gravity.getAbsoluteGravity(0, 0), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 40, 1584975169, false, $$e(b5, b6, (byte) (b6 + 2)), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
            }
            cArr4 = cArr;
        }
        if (i9 > 0) {
            char[] cArr5 = new char[i7];
            i = 0;
            System.arraycopy(cArr4, 0, cArr5, 0, i7);
            int i19 = i7 - i9;
            System.arraycopy(cArr5, 0, cArr4, i19, i9);
            System.arraycopy(cArr5, i9, cArr4, 0, i19);
        } else {
            i = 0;
        }
        if (z) {
            char[] cArr6 = new char[i7];
            while (true) {
                _creation.FlutterError = i;
                if (_creation.FlutterError >= i7) {
                    break;
                }
                cArr6[_creation.FlutterError] = cArr4[(i7 - _creation.FlutterError) - 1];
                i = _creation.FlutterError + 1;
            }
            cArr4 = cArr6;
        }
        if (i8 > 0) {
            int i20 = 0;
            while (true) {
                _creation.FlutterError = i20;
                if (_creation.FlutterError >= i7) {
                    break;
                }
                int i21 = $10 + 119;
                $11 = i21 % 128;
                if (i21 % 2 == 0) {
                    cArr4[_creation.FlutterError] = (char) (cArr4[_creation.FlutterError] >>> iArr[5]);
                    i20 = _creation.FlutterError % 1;
                } else {
                    cArr4[_creation.FlutterError] = (char) (cArr4[_creation.FlutterError] - iArr[2]);
                    i20 = _creation.FlutterError + 1;
                }
            }
        }
        objArr[0] = new String(cArr4);
    }

    private static final void FlutterError(FullScreenPdfActivity fullScreenPdfActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(fullScreenPdfActivity, "");
            fullScreenPdfActivity.finish();
        } else {
            Intrinsics.checkNotNullParameter(fullScreenPdfActivity, "");
            fullScreenPdfActivity.finish();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x009e  */
    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onCreate(android.os.Bundle r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1628
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfActivity.onCreate(android.os.Bundle):void");
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        FullScreenPdfActivity fullScreenPdfActivity = (FullScreenPdfActivity) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(fullScreenPdfActivity, "");
            fullScreenPdfActivity.hideLoadingNow();
            throw null;
        }
        Intrinsics.checkNotNullParameter(fullScreenPdfActivity, "");
        fullScreenPdfActivity.hideLoadingNow();
        int i3 = FlutterError + 17;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        FullScreenPdfActivity fullScreenPdfActivity = (FullScreenPdfActivity) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fullScreenPdfActivity, "");
        if (iIntValue == 1) {
            fullScreenPdfActivity.IsEnabledMessage(1.0f);
        }
        int i4 = FlutterError + 63;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final void IsEnabledMessageCompanion(FullScreenPdfActivity fullScreenPdfActivity, Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(fullScreenPdfActivity, "");
            fullScreenPdfActivity.hideLoadingNow();
            fullScreenPdfActivity.ColorUtils();
            IReporter reporter = fullScreenPdfActivity.getReporter();
            Intrinsics.checkNotNull(th);
            reporter.FlutterError(th);
            return;
        }
        Intrinsics.checkNotNullParameter(fullScreenPdfActivity, "");
        fullScreenPdfActivity.hideLoadingNow();
        fullScreenPdfActivity.ColorUtils();
        IReporter reporter2 = fullScreenPdfActivity.getReporter();
        Intrinsics.checkNotNull(th);
        reporter2.FlutterError(th);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract.IView
    public final void FlutterError(InputStream p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ((ActivityFullScreenPdfBinding) IsEnabledMessage(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{this}, -2013957870, NewCapturedTypeKt.IsEnabledMessage(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 2013957870, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils())).IsEnabledMessageCompanion.fromStream(p0).defaultPage(0).enableSwipe(true).onLoad(new OnLoadCompleteListener() { // from class: br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfActivity$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.github.barteksc.pdfviewer.listener.OnLoadCompleteListener
            public final void IsEnabledMessage(int i2) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 49;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                FullScreenPdfActivity.$r8$lambda$yPuRLaZaQTmbkJt4TLxT2fJC9B8(this.IsEnabledMessage, i2);
                int i6 = FlutterError + 1;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
        }).onRender(new OnRenderListener() { // from class: br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfActivity$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // com.github.barteksc.pdfviewer.listener.OnRenderListener
            public final void IsEnabledMessage(int i2) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 1;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                FullScreenPdfActivity.m369$r8$lambda$YsKQxG9SzciSIa0gWqoDYQ9JgE(this.IsEnabledMessageCompanion, i2);
                int i6 = ColorUtils + 67;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            }
        }).onError(new OnErrorListener() { // from class: br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfActivity$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // com.github.barteksc.pdfviewer.listener.OnErrorListener
            public final void ColorUtilsCompanion(Throwable th) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 59;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FullScreenPdfActivity.$r8$lambda$MN9tYP_dsZGVToDASEOyqm3RmRg(this.ColorUtilsCompanion, th);
                int i5 = FlutterError + 39;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        }).onPageScroll(this).load();
        int i2 = FlutterError + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private void IsEnabledMessage(float p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (p0 == 1.0f) {
            setResult(-1, this.ColorUtilsCompanion);
            int i4 = FlutterError + 79;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // com.github.barteksc.pdfviewer.listener.OnPageScrollListener
    public final void IsEnabledMessageCompanion(float f) {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(f);
        int i4 = FlutterError + 101;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract.IView
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Snackbar.make(((ActivityFullScreenPdfBinding) IsEnabledMessage(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{this}, -2013957870, NewCapturedTypeKt.IsEnabledMessage(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 2013957870, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils())).IsEnabledMessageCompanion, "Não foi possível abrir a visualização do arquivo", -1).show();
            int i3 = FlutterError + 93;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 0 / 0;
                return;
            }
            return;
        }
        Snackbar.make(((ActivityFullScreenPdfBinding) IsEnabledMessage(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{this}, -2013957870, NewCapturedTypeKt.IsEnabledMessage(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 2013957870, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils())).IsEnabledMessageCompanion, "Não foi possível abrir a visualização do arquivo", -1).show();
        throw null;
    }

    @Override // br.com.xp.base.BaseActivity, br.com.xp.base.BaseMvpView
    public final void showLoading() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ProgressBar progressBar = ((ActivityFullScreenPdfBinding) IsEnabledMessage(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{this}, -2013957870, NewCapturedTypeKt.IsEnabledMessage(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 2013957870, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils())).ColorUtils;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        int i4 = FlutterError + 47;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FullScreenPdfActivity fullScreenPdfActivity = (FullScreenPdfActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ProgressBar progressBar = ((ActivityFullScreenPdfBinding) IsEnabledMessage(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{fullScreenPdfActivity}, -2013957870, NewCapturedTypeKt.IsEnabledMessage(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 2013957870, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils())).ColorUtils;
        if (progressBar == null) {
            return null;
        }
        int i4 = ColorUtilsCompanion + 23;
        FlutterError = i4 % 128;
        progressBar.setVisibility(i4 % 2 != 0 ? 22 : 8);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e A[PHI: r1
      0x002e: PHI (r1v11 android.os.Bundle) = (r1v10 android.os.Bundle), (r1v13 android.os.Bundle) binds: [B:10:0x002c, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion() {
        /*
            r10 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfActivity.FlutterError
            int r1 = r1 + 121
            int r2 = r1 % 128
            br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfActivity.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            android.content.Intent r1 = r10.getIntent()
            r2 = 0
            if (r1 == 0) goto L3e
            int r3 = br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfActivity.ColorUtilsCompanion
            int r3 = r3 + 121
            int r4 = r3 % 128
            br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfActivity.FlutterError = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L28
            android.os.Bundle r1 = r1.getExtras()
            r3 = 88
            int r3 = r3 / r2
            if (r1 == 0) goto L3e
            goto L2e
        L28:
            android.os.Bundle r1 = r1.getExtras()
            if (r1 == 0) goto L3e
        L2e:
            java.lang.String r3 = "page_title"
            java.lang.String r1 = r1.getString(r3)
            int r3 = br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfActivity.ColorUtilsCompanion
            int r3 = r3 + 91
            int r4 = r3 % 128
            br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfActivity.FlutterError = r4
            int r3 = r3 % r0
            goto L3f
        L3e:
            r1 = 0
        L3f:
            r0 = 1
            java.lang.Object[] r4 = new java.lang.Object[r0]
            r4[r2] = r10
            int r3 = kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils()
            int r9 = kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils()
            int r6 = kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeKt.IsEnabledMessage()
            int r7 = kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils()
            r8 = 2013957870(0x780a8eee, float:1.1241186E34)
            r5 = -2013957870(0xffffffff87f57112, float:-3.692996E-34)
            java.lang.Object r0 = IsEnabledMessage(r3, r4, r5, r6, r7, r8, r9)
            br.com.xp.push.databinding.ActivityFullScreenPdfBinding r0 = (br.com.xp.push.databinding.ActivityFullScreenPdfBinding) r0
            android.widget.TextView r0 = r0.ToggleMessage
            if (r1 != 0) goto L66
            java.lang.String r1 = ""
        L66:
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r0.setText(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfActivity.ColorUtilsCompanion():void");
    }

    @Override // br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract.IView
    public final void FlutterError() {
        ActivityFullScreenPdfBinding activityFullScreenPdfBinding;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        Object[] objArr = new Object[1];
        if (i2 % 2 != 0) {
            objArr[0] = this;
            activityFullScreenPdfBinding = (ActivityFullScreenPdfBinding) IsEnabledMessage(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), objArr, -2013957870, NewCapturedTypeKt.IsEnabledMessage(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 2013957870, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
        } else {
            objArr[0] = this;
            activityFullScreenPdfBinding = (ActivityFullScreenPdfBinding) IsEnabledMessage(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), objArr, -2013957870, NewCapturedTypeKt.IsEnabledMessage(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 2013957870, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
        }
        activityFullScreenPdfBinding.ColorUtilsCompanion.setVisibility(0);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        getPresenter().detachView();
        super.onDestroy();
        int i4 = FlutterError + 119;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract.IView
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ((ActivityFullScreenPdfBinding) IsEnabledMessage(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{this}, -2013957870, NewCapturedTypeKt.IsEnabledMessage(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 2013957870, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils())).ColorUtilsCompanion.setVisibility(4);
        int i4 = ColorUtilsCompanion + 121;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
            int trimmedLength = TextUtils.getTrimmedLength("") + 872;
            int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0, 0) + 36;
            byte b = $$a[15];
            byte b2 = b;
            Object[] objArr2 = new Object[1];
            a(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(edgeSlop, trimmedLength, iLastIndexOf, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(true, new int[]{0, 22, 0, 0}, new byte[]{1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 1, 0, 1, 0, 1, 0, 0, 1}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(true, new int[]{22, 15, 0, 0}, new byte[]{1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 1, 1, 1}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
            int defaultSize = View.getDefaultSize(0, 0) + 872;
            int maximumDrawingCacheSize = 35 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
            byte[] bArr = $$a;
            byte b3 = (byte) (-bArr[23]);
            byte b4 = (byte) (-bArr[18]);
            Object[] objArr5 = new Object[1];
            a(b3, b4, (byte) (b4 << 2), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cMakeMeasureSpec, defaultSize, maximumDrawingCacheSize, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i4 = FlutterError + 107;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                int i6 = 873 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 35;
                Object[] objArr6 = new Object[1];
                a(r1[24], r1[0], (byte) (-$$a[34]), objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, i6, packedPositionType, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr7[2])[0];
            int i8 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i9 = ~iIdentityHashCode;
            int i10 = (((-772642228) + (((~((-521732847) | i9)) | (~((-633857687) | iIdentityHashCode))) * (-370))) + ((((~(iIdentityHashCode | (-521732847))) | (~(i9 | (-633857687)))) | (-1071638271)) * (-370))) - 624801639;
            int i11 = (i10 << 13) ^ i10;
            int i12 = i11 ^ (i11 >>> 17);
            ((int[]) objArr[0])[0] = i12 ^ (i12 << 5);
            int i13 = ColorUtilsCompanion + 105;
            FlutterError = i13 % 128;
            int i14 = i13 % 2;
        } else {
            Object[] objArr8 = new Object[1];
            b(false, new int[]{37, 16, 0, 9}, new byte[]{0, 1, 1, 1, 0, 0, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(true, new int[]{53, 16, 0, 16}, new byte[]{1, 1, 1, 0, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1, 1}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-877348516};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ImageFormat.getBitsPerPixel(0) + 1), 1188 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), TextUtils.lastIndexOf("", '0') + 34, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 744367399, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    int iMyTid = 872 - (Process.myTid() >> 22);
                    int scrollDefaultDelay = 35 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                    Object[] objArr12 = new Object[1];
                    a(r3[24], r3[0], (byte) (-$$a[34]), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c, iMyTid, scrollDefaultDelay, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), 1090 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 52 - (ViewConfiguration.getScrollBarSize() >> 8)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cAxisFromString = (char) (MotionEvent.axisFromString("") + 1);
                    int i15 = 873 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                    int offsetBefore = TextUtils.getOffsetBefore("", 0) + 35;
                    byte[] bArr2 = $$a;
                    byte b5 = bArr2[24];
                    byte b6 = bArr2[0];
                    byte b7 = (byte) (-bArr2[34]);
                    Object[] objArr14 = new Object[1];
                    a(b5, b6, b7, objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, i15, offsetBefore, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(true, new int[]{0, 22, 0, 0}, new byte[]{1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 1, 0, 1, 0, 1, 0, 0, 1}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(true, new int[]{22, 15, 0, 0}, new byte[]{1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 1, 1, 1}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        int i16 = 871 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                        int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 35;
                        byte[] bArr3 = $$a;
                        byte b8 = (byte) (-bArr3[23]);
                        byte b9 = (byte) (-bArr3[18]);
                        Object[] objArr17 = new Object[1];
                        a(b8, b9, (byte) (b9 << 2), objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), i16, iCombineMeasuredStates, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cBlue = (char) Color.blue(0);
                        int iIndexOf = TextUtils.indexOf("", "") + 872;
                        int i17 = 36 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                        byte b10 = $$a[15];
                        byte b11 = b10;
                        Object[] objArr18 = new Object[1];
                        a(b10, b11, b11, objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cBlue, iIndexOf, i17, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        int i18 = ((int[]) objArr[3])[0];
        int i19 = ((int[]) objArr[2])[0];
        if (i19 == i18) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i20 = ((int[]) objArr[0])[0];
            int i21 = ((int[]) objArr[2])[0];
            int i22 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i23 = (int) Runtime.getRuntime().totalMemory();
            int i24 = ~i23;
            int i25 = i20 + (-577120704) + (((~((-655949785) | i24)) | 499640748) * 226) + (((~(i24 | (-572003921))) | (~((-499640749) | i23)) | 415694884) * PaymentManager.ERROR_ADDRESS_UPDATED_TIME_OUT) + ((~(i23 | (-655949785))) * 113);
            int i26 = (i25 << 13) ^ i25;
            int i27 = i26 ^ (i26 >>> 17);
            ((int[]) objArr19[0])[0] = i27 ^ (i27 << 5);
            int i28 = FlutterError + 77;
            ColorUtilsCompanion = i28 % 128;
            int i29 = i28 % 2;
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i30 = FlutterError + 51;
            ColorUtilsCompanion = i30 % 128;
            int i31 = i30 % 2;
            int i32 = 0;
            while (i32 < strArr3.length) {
                arrayList.add(strArr3[i32]);
                i32++;
                int i33 = ColorUtilsCompanion + 45;
                FlutterError = i33 % 128;
                if (i33 % 2 != 0) {
                    int i34 = 3 % 3;
                }
            }
        }
        int[] iArr = new int[i19];
        int i35 = i19 - 1;
        iArr[i35] = 1;
        Toast.makeText((Context) null, iArr[((i19 * i35) % 2) - 1], 1).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i36 = ((int[]) objArr[0])[0];
        int i37 = ((int[]) objArr[2])[0];
        int i38 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int i39 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getDisplayMetrics().widthPixels;
        int i40 = ~i39;
        int i41 = i36 + (-666382204) + (((~(1069539042 | i40)) | 86051490) * 220) + (((~(i40 | 767400610)) | 388189922) * (-440)) + ((i39 | 1069539042) * 220);
        int i42 = (i41 << 13) ^ i41;
        int i43 = i42 ^ (i42 >>> 17);
        ((int[]) objArr20[0])[0] = i43 ^ (i43 << 5);
    }

    static void IsEnabledMessage() {
        IsEnabledMessage = new char[]{7784, 7738, 7732, 7728, 7690, 7685, 7732, 7729, 7726, 7723, 7739, 7709, 7693, 7724, 7699, 7700, 7739, 7729, 7725, 7734, 7732, 7738, 7791, 7732, 7734, 7731, 7725, 7739, 7742, 7686, 7686, 7737, 7729, 7724, 7733, 7739, 7733, 7786, 7735, 7703, 7709, 7739, 7723, 7726, 7729, 7732, 7734, 7736, 7734, 7734, 7706, 7696, 7739, 7791, 7737, 7732, 7684, 7688, 7728, 7735, 7689, 7741, 7723, 7731, 7731, 7724, 7732, 7737, 7739};
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 5;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract.IView
    public final void IsEnabledMessageCompanion(String p0, String p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 99;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 58 / 0;
        }
    }

    public final void setReporter(IReporter iReporter) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.reporter = iReporter;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setPresenter(PdfViewPresenter pdfViewPresenter) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pdfViewPresenter, "");
        this.presenter = pdfViewPresenter;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.base.BaseActivity, br.com.xp.base.BaseMvpView
    public final void hideLoadingNow() {
        IsEnabledMessage(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 1374045679, new Object[]{this}, -181142513, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), NewCapturedTypeKt.IsEnabledMessage(), 181142516, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_share_sheet_copied_text).substring(0, 4).length() + 1550487409);
    }

    private static final void ColorUtils(FullScreenPdfActivity fullScreenPdfActivity, int i) {
        IsEnabledMessage(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{fullScreenPdfActivity, Integer.valueOf(i)}, 2146434004, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -2146434003, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
    }

    private static final void ColorUtilsCompanion(FullScreenPdfActivity fullScreenPdfActivity) {
        IsEnabledMessage(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{fullScreenPdfActivity}, 1877424775, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -1877424773, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
    }

    private static /* synthetic */ void ColorUtilsCompanion(FullScreenPdfActivity fullScreenPdfActivity, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(fullScreenPdfActivity);
            Callback.onClick_exit();
            int i4 = FlutterError + 7;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 66 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final ActivityFullScreenPdfBinding ToggleMessageCompanion() {
        return (ActivityFullScreenPdfBinding) IsEnabledMessage(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{this}, -2013957870, NewCapturedTypeKt.IsEnabledMessage(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 2013957870, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
    }

    static {
        WakelockPlusApiCompanion = 1;
        IsEnabledMessage();
        INSTANCE = new Companion(null);
        int i = WakelockPlusApi + 75;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void $r8$lambda$yPuRLaZaQTmbkJt4TLxT2fJC9B8(FullScreenPdfActivity fullScreenPdfActivity, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 119;
        ColorUtilsCompanion = i3 % 128;
        Object[] objArr = new Object[1];
        if (i3 % 2 == 0) {
            objArr[0] = fullScreenPdfActivity;
            IsEnabledMessage(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), objArr, 1877424775, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -1877424773, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
            int i4 = 24 / 0;
        } else {
            objArr[0] = fullScreenPdfActivity;
            IsEnabledMessage(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), objArr, 1877424775, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -1877424773, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
        }
        int i5 = FlutterError + 29;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 36 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$YsKQxG9SzciSIa0gWqoD-YQ9JgE, reason: not valid java name */
    public static /* synthetic */ void m369$r8$lambda$YsKQxG9SzciSIa0gWqoDYQ9JgE(FullScreenPdfActivity fullScreenPdfActivity, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 13;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            IsEnabledMessage(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{fullScreenPdfActivity, Integer.valueOf(i)}, 2146434004, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -2146434003, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
        } else {
            IsEnabledMessage(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{fullScreenPdfActivity, Integer.valueOf(i)}, 2146434004, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -2146434003, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
            int i4 = 38 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$MN9tYP_dsZGVToDASEOyqm3RmRg(FullScreenPdfActivity fullScreenPdfActivity, Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(fullScreenPdfActivity, th);
        int i4 = FlutterError + 35;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$D_rs9YNYpa_BvHL2vAmm2KR7Kkw(FullScreenPdfActivity fullScreenPdfActivity, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(fullScreenPdfActivity, view);
        if (i3 != 0) {
            throw null;
        }
    }
}
