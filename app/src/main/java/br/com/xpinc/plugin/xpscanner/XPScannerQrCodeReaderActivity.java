package br.com.xpinc.plugin.xpscanner;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import br.com.topaz.t.f;
import br.com.xpinc.credit.servicecore.R;
import br.com.xpinc.plugin.xpscanner.databinding.ActivityXpscannerQrcodeReaderBinding;
import br.com.xpinc.plugin.xpscanner.databinding.XpscannerCustomQrcodeReaderBinding;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.zxing.integration.android.IntentIntegrator;
import com.journeyapps.barcodescanner.BarcodeResult;
import com.journeyapps.barcodescanner.CaptureManager;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;
import com.journeyapps.barcodescanner.DecoratedBarcodeView.WrappedCallback;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanioncodec2;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\u0006*\u00020\u00040\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0011\u0010\rJ\u0019\u0010\u0012\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0003R\u001b\u0010\u0019\u001a\u00020\u00158CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001bR\u001b\u0010\u0005\u001a\u00020\u001c8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\u0012\u0010\u001dR\u0016\u0010\u0017\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001f"}, d2 = {"Lbr/com/xpinc/plugin/xpscanner/XPScannerQrCodeReaderActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/content/Intent;", "ColorUtils", "()Landroid/content/Intent;", "", "IsEnabledMessageCompanion", "onBackPressed", "Landroid/os/Bundle;", "p0", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "onPause", "onResume", "onSaveInstanceState", "ColorUtilsCompanion", "Messages_gKt", "WakelockPlusApiCompanion", "Lbr/com/xpinc/plugin/xpscanner/databinding/ActivityXpscannerQrcodeReaderBinding;", "Lkotlin/Lazy;", "IsEnabledMessage", "()Lbr/com/xpinc/plugin/xpscanner/databinding/ActivityXpscannerQrcodeReaderBinding;", "FlutterError", "Lcom/journeyapps/barcodescanner/CaptureManager;", "Lcom/journeyapps/barcodescanner/CaptureManager;", "Lbr/com/xpinc/plugin/xpscanner/databinding/XpscannerCustomQrcodeReaderBinding;", "()Lbr/com/xpinc/plugin/xpscanner/databinding/XpscannerCustomQrcodeReaderBinding;", "", "Z", "Companion_"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class XPScannerQrCodeReaderActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static char[] IsEnabledMessageCompanion;
    private static int Messages_gKt;
    private static boolean ToggleMessageCompanion;
    private static boolean WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0<ActivityXpscannerQrcodeReaderBinding>() { // from class: br.com.xpinc.plugin.xpscanner.XPScannerQrCodeReaderActivity$binding$2
        private static int $ColorUtilsCompanion = 0;
        private static int $IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ ActivityXpscannerQrcodeReaderBinding invoke() {
            ActivityXpscannerQrcodeReaderBinding activityXpscannerQrcodeReaderBindingColorUtilsCompanion;
            int i = 2 % 2;
            int i2 = $ColorUtilsCompanion + 55;
            $IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                activityXpscannerQrcodeReaderBindingColorUtilsCompanion = ColorUtilsCompanion();
                int i3 = 60 / 0;
            } else {
                activityXpscannerQrcodeReaderBindingColorUtilsCompanion = ColorUtilsCompanion();
            }
            int i4 = $ColorUtilsCompanion + 45;
            $IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return activityXpscannerQrcodeReaderBindingColorUtilsCompanion;
        }

        public final ActivityXpscannerQrcodeReaderBinding ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = $ColorUtilsCompanion + 53;
            $IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            ActivityXpscannerQrcodeReaderBinding activityXpscannerQrcodeReaderBindingFlutterError = ActivityXpscannerQrcodeReaderBinding.FlutterError(this.IsEnabledMessage.getLayoutInflater());
            int i4 = $ColorUtilsCompanion + 105;
            $IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return activityXpscannerQrcodeReaderBindingFlutterError;
        }

        {
            super(0);
        }
    });

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0<XpscannerCustomQrcodeReaderBinding>() { // from class: br.com.xpinc.plugin.xpscanner.XPScannerQrCodeReaderActivity$customQrCodeReaderBinding$2
        private static int $FlutterError = 1;
        private static int $IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ XpscannerCustomQrcodeReaderBinding invoke() {
            int i = 2 % 2;
            int i2 = $IsEnabledMessage + 117;
            $FlutterError = i2 % 128;
            int i3 = i2 % 2;
            XpscannerCustomQrcodeReaderBinding xpscannerCustomQrcodeReaderBindingFlutterError = FlutterError();
            int i4 = $IsEnabledMessage + 45;
            $FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return xpscannerCustomQrcodeReaderBindingFlutterError;
        }

        public final XpscannerCustomQrcodeReaderBinding FlutterError() {
            int i = 2 % 2;
            int i2 = $FlutterError + 57;
            $IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            XpscannerCustomQrcodeReaderBinding xpscannerCustomQrcodeReaderBindingFlutterError = XpscannerCustomQrcodeReaderBinding.FlutterError(XPScannerQrCodeReaderActivity.IsEnabledMessageCompanion(this.ColorUtils).ColorUtilsCompanion);
            int i4 = $FlutterError + 125;
            $IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return xpscannerCustomQrcodeReaderBindingFlutterError;
        }

        {
            super(0);
        }
    });

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private CaptureManager ColorUtilsCompanion;
    private static final byte[] $$c = {3, 73, -7, 50};
    private static final int $$d = 214;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {46, 95, -106, 16, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 118;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r7, byte r8, byte r9) {
        /*
            int r7 = r7 * 2
            int r7 = r7 + 4
            byte[] r0 = br.com.xpinc.plugin.xpscanner.XPScannerQrCodeReaderActivity.$$c
            int r9 = r9 * 3
            int r9 = r9 + 117
            int r8 = r8 * 3
            int r8 = r8 + 1
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L17
            r9 = r7
            r3 = r8
            r4 = r2
            goto L2b
        L17:
            r3 = r2
        L18:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            if (r4 != r8) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L25:
            r3 = r0[r7]
            r6 = r9
            r9 = r7
            r7 = r3
            r3 = r6
        L2b:
            int r7 = -r7
            int r9 = r9 + 1
            int r7 = r7 + r3
            r3 = r4
            r6 = r9
            r9 = r7
            r7 = r6
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.xpscanner.XPScannerQrCodeReaderActivity.$$e(byte, byte, byte):java.lang.String");
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~((~i4) | i7 | i3);
        int i9 = (~(i7 | (~i3))) | (~(i3 | i4));
        int i10 = (~(i4 | i)) | i3;
        int i11 = i3 + i + i6 + ((-407681510) * i5) + ((-298114539) * i2);
        int i12 = i11 * i11;
        int i13 = ((-1498977624) * i3) + 672923648 + (2103481690 * i) + (i8 * 346253991) + (346253991 * i9) + ((-346253991) * i10) + ((-1845231616) * i6) + ((-328728576) * i5) + ((-2108424192) * i2) + ((-1296629760) * i12);
        int i14 = ((i3 * 57881544) - 1472685786) + (i * 57881954) + (i8 * PaymentManager.ERROR_BILLING_ADDRESS_NOT_EXIST) + (i9 * PaymentManager.ERROR_BILLING_ADDRESS_NOT_EXIST) + (i10 * 205) + (i6 * 57881749) + (i5 * 289608994) + (i2 * 969284153) + (i12 * 813891584);
        int i15 = i13 + (i14 * i14 * 454098944);
        return i15 != 1 ? i15 != 2 ? i15 != 3 ? i15 != 4 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, byte r7, byte r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = br.com.xpinc.plugin.xpscanner.XPScannerQrCodeReaderActivity.$$a
            int r1 = r6 + 10
            int r7 = r7 * 3
            int r7 = r7 + 4
            int r8 = r8 * 3
            int r8 = 73 - r8
            byte[] r1 = new byte[r1]
            int r6 = r6 + 9
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r8
            r4 = r2
            r8 = r7
            goto L2e
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L25:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2e:
            int r7 = -r7
            int r7 = r7 + r3
            int r8 = r8 + 1
            r3 = r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.xpscanner.XPScannerQrCodeReaderActivity.a(int, byte, byte, java.lang.Object[]):void");
    }

    /* JADX INFO: renamed from: br.com.xpinc.plugin.xpscanner.XPScannerQrCodeReaderActivity$Companion_, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/plugin/xpscanner/XPScannerQrCodeReaderActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "Landroid/content/Intent;", "IsEnabledMessage", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static Intent IsEnabledMessage(Context p0, String p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intentPutExtra = new Intent(p0, (Class<?>) XPScannerQrCodeReaderActivity.class).putExtra("ACTION_DEEPLINK_EXTRA", p1);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = FlutterError + 89;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return intentPutExtra;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final /* synthetic */ ActivityXpscannerQrcodeReaderBinding IsEnabledMessageCompanion(XPScannerQrCodeReaderActivity xPScannerQrCodeReaderActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 19;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ActivityXpscannerQrcodeReaderBinding activityXpscannerQrcodeReaderBindingIsEnabledMessage = xPScannerQrCodeReaderActivity.IsEnabledMessage();
        int i4 = WakelockPlusApi + 7;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 75 / 0;
        }
        return activityXpscannerQrcodeReaderBindingIsEnabledMessage;
    }

    private final ActivityXpscannerQrcodeReaderBinding IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        ActivityXpscannerQrcodeReaderBinding activityXpscannerQrcodeReaderBinding = (ActivityXpscannerQrcodeReaderBinding) this.FlutterError.getValue();
        int i3 = ToggleMessage + 27;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return activityXpscannerQrcodeReaderBinding;
        }
        obj.hashCode();
        throw null;
    }

    private final XpscannerCustomQrcodeReaderBinding ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        XpscannerCustomQrcodeReaderBinding xpscannerCustomQrcodeReaderBinding = (XpscannerCustomQrcodeReaderBinding) this.ColorUtils.getValue();
        int i3 = ToggleMessage + 5;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 75 / 0;
        }
        return xpscannerCustomQrcodeReaderBinding;
    }

    private static void b(int[] iArr, int i, byte[] bArr, char[] cArr, Object[] objArr) throws Throwable {
        int length;
        char[] cArr2;
        int i2 = 2;
        int i3 = 2 % 2;
        WakelockPlusApiCompanioncodec2 wakelockPlusApiCompanioncodec2 = new WakelockPlusApiCompanioncodec2();
        char[] cArr3 = IsEnabledMessageCompanion;
        if (cArr3 != null) {
            int i4 = $10 + 21;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                length = cArr3.length;
                cArr2 = new char[length];
            } else {
                length = cArr3.length;
                cArr2 = new char[length];
            }
            int i5 = 0;
            while (i5 < length) {
                int i6 = $10 + 69;
                $11 = i6 % 128;
                int i7 = i6 % i2;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr3[i5])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(1327456273);
                    if (objColorUtils == null) {
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.getTrimmedLength("") + 37382), 2474 - View.resolveSizeAndState(0, 0, 0), TextUtils.getOffsetAfter("", 0) + 42, -1263731243, false, TtmlNode.TAG_P, new Class[]{Integer.TYPE});
                    }
                    cArr2[i5] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i5++;
                    i2 = 2;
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
        Object[] objArr3 = {Integer.valueOf(Messages_gKt)};
        Object objColorUtils2 = ICustomTabsService.ColorUtils(-753343651);
        if (objColorUtils2 == null) {
            byte b = (byte) 0;
            byte b2 = b;
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (1428 - TextUtils.lastIndexOf("", '0')), 574 - (ViewConfiguration.getEdgeSlop() >> 16), TextUtils.lastIndexOf("", '0') + 30, 682327705, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
        }
        int iIntValue = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
        int i8 = 278207165;
        if (!WakelockPlusApiCompanion) {
            if (!ToggleMessageCompanion) {
                wakelockPlusApiCompanioncodec2.IsEnabledMessage = iArr.length;
                char[] cArr4 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
                while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                    int i9 = $10 + 119;
                    $11 = i9 % 128;
                    int i10 = i9 % 2;
                    cArr4[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr3[iArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                    wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion++;
                }
                objArr[0] = new String(cArr4);
                return;
            }
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = cArr.length;
            char[] cArr5 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                int i11 = $11 + 89;
                $10 = i11 % 128;
                int i12 = i11 % 2;
                cArr5[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr3[cArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                Object[] objArr4 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(i8);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (View.MeasureSpec.getSize(0) + 46848), 74 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), Process.getGidForName("") + 31, -349796487, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
                i8 = 278207165;
            }
            objArr[0] = new String(cArr5);
            return;
        }
        int i13 = $10 + 39;
        $11 = i13 % 128;
        int i14 = i13 % 2;
        wakelockPlusApiCompanioncodec2.IsEnabledMessage = bArr.length;
        char[] cArr6 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
        wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
        int i15 = $10 + 49;
        $11 = i15 % 128;
        int i16 = i15 % 2;
        while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
            int i17 = $11 + 73;
            $10 = i17 % 128;
            if (i17 % 2 != 0) {
                cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr3[bArr[wakelockPlusApiCompanioncodec2.IsEnabledMessage >>> wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] >>> i] % iIntValue);
                try {
                    Object[] objArr5 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(278207165);
                    if (objColorUtils4 == null) {
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (46849 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), 74 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), AndroidCharacter.getMirror('0') - 18, -349796487, false, "y", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils4).invoke(null, objArr5);
                } catch (Throwable th2) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 == null) {
                        throw th2;
                    }
                    throw cause2;
                }
            } else {
                cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr3[bArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] + i] - iIntValue);
                Object[] objArr6 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils5 == null) {
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 46847), 73 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), 30 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), -349796487, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils5).invoke(null, objArr6);
            }
        }
        objArr[0] = new String(cArr6);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        WakelockPlusApi = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                WakelockPlusApiCompanion();
                super.onCreate(p0);
                setContentView(IsEnabledMessage().FlutterError());
                Messages_gKt();
                ColorUtilsCompanion(p0);
                int i3 = 75 / 0;
            } else {
                WakelockPlusApiCompanion();
                super.onCreate(p0);
                setContentView(IsEnabledMessage().FlutterError());
                Messages_gKt();
                ColorUtilsCompanion(p0);
            }
        } catch (Exception unused) {
            setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            finish();
        }
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
            int iCombineMeasuredStates = 872 - View.combineMeasuredStates(0, 0);
            int iIndexOf = TextUtils.indexOf("", "") + 35;
            byte[] bArr = $$a;
            byte b = bArr[23];
            byte b2 = bArr[15];
            Object[] objArr2 = new Object[1];
            a(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity, iCombineMeasuredStates, iIndexOf, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(3) + 28, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_prompt_message).substring(0, 4).length() + 123, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cMyPid = (char) (Process.myPid() >> 22);
            int i4 = 873 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
            int iIndexOf2 = 34 - TextUtils.indexOf((CharSequence) "", '0');
            byte b3 = $$a[15];
            Object[] objArr5 = new Object[1];
            a(b3, (byte) (b3 | 8), r0[18], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cMyPid, i4, iIndexOf2, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 872;
                int i5 = 36 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[18], bArr2[34], bArr2[11], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(modifierMetaStateMask, tapTimeout, i5, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            int i8 = ~iFreeMemory;
            int i9 = (-1438754388) + (((~((-626445151) | i8)) | (~((-529145383) | iFreeMemory))) * 1900) + (((~(i8 | 529145382)) | (~(iFreeMemory | 626445150))) * (-950)) + (((~(iFreeMemory | 529145382)) | (~(i8 | 626445150))) * 950) + 623335195;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_range_input_invalid_range_input).substring(7, 8).length() + 126, new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_scroll_to_earlier_years).substring(6, 8).length() + 125, new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-674153720};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), 1187 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), 33 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 623335195, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    int i12 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 873;
                    int iRgb = Color.rgb(0, 0, 0) + 16777251;
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[18], bArr3[34], bArr3[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize, i12, iRgb, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) Color.blue(0), Color.alpha(0) + 1090, 53 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cIndexOf = (char) TextUtils.indexOf("", "");
                    int deadChar = KeyEvent.getDeadChar(0, 0) + 872;
                    int jumpTapTimeout = 35 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr4[18], bArr4[34], bArr4[11], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, deadChar, jumpTapTimeout, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(null, 126 - TextUtils.indexOf((CharSequence) "", '0', 0), new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(null, View.resolveSize(0, 0) + 127, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
                        int capsMode = TextUtils.getCapsMode("", 0, 0) + 872;
                        int i13 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 35;
                        byte b4 = $$a[15];
                        Object[] objArr17 = new Object[1];
                        a(b4, (byte) (b4 | 8), r6[18], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSizeAndState, capsMode, i13, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char c = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                        int iArgb = 872 - Color.argb(0, 0, 0, 0);
                        int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 35;
                        byte[] bArr5 = $$a;
                        byte b5 = bArr5[23];
                        byte b6 = bArr5[15];
                        Object[] objArr18 = new Object[1];
                        a(b5, b6, b6, objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c, iArgb, iResolveOpacity, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
                } catch (Exception unused2) {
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
        int i14 = ((int[]) objArr[3])[0];
        int i15 = ((int[]) objArr[2])[0];
        if (i15 == i14) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i16 = ((int[]) objArr[0])[0];
            int i17 = ((int[]) objArr[2])[0];
            int i18 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int length = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_switch_to_input_mode).substring(23, 25).length() + 447813058;
            int i19 = ~length;
            int i20 = 705960148 + (((~((-134359558) | i19)) | (~(139606647 | length))) * 520);
            int i21 = ~((-139606648) | i19);
            int i22 = ~(length | 1015983885);
            int i23 = i16 + i20 + ((i21 | i22) * (-1040)) + ((i22 | (~(i19 | (-1015983886))) | 5247090) * 520);
            int i24 = (i23 << 13) ^ i23;
            int i25 = i24 ^ (i24 >>> 17);
            ((int[]) objArr19[0])[0] = i25 ^ (i25 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i26 = WakelockPlusApi + 35;
            ToggleMessage = i26 % 128;
            int i27 = i26 % 2;
            for (String str : strArr3) {
                arrayList.add(str);
            }
        }
        throw new RuntimeException(String.valueOf(i15));
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public final void onBackPressed() {
        int i = 2 % 2;
        try {
            setResult(0, new Intent().putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            super.onBackPressed();
            int i2 = WakelockPlusApi + 89;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
        } catch (Exception unused) {
            setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 67;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            super.onResume();
            try {
                CaptureManager captureManager = this.ColorUtilsCompanion;
                if (captureManager != null) {
                    int i3 = WakelockPlusApi + 125;
                    ToggleMessage = i3 % 128;
                    int i4 = i3 % 2;
                    captureManager.onResume();
                    return;
                }
                return;
            } catch (Exception unused) {
                setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
                finish();
                return;
            }
        }
        super.onResume();
        throw null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 97;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            super.onPause();
            throw null;
        }
        super.onPause();
        try {
            CaptureManager captureManager = this.ColorUtilsCompanion;
            if (captureManager != null) {
                int i3 = WakelockPlusApi + 115;
                ToggleMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    captureManager.onPause();
                } else {
                    captureManager.onPause();
                    obj.hashCode();
                    throw null;
                }
            }
        } catch (Exception unused) {
            setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroy();
        try {
            CaptureManager captureManager = this.ColorUtilsCompanion;
            if (captureManager != null) {
                int i4 = ToggleMessage + 85;
                WakelockPlusApi = i4 % 128;
                if (i4 % 2 == 0) {
                    captureManager.onDestroy();
                    throw null;
                }
                captureManager.onDestroy();
                int i5 = ToggleMessage + 21;
                WakelockPlusApi = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        } catch (Exception unused) {
            setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            finish();
        }
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onSaveInstanceState(p0);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        super.onSaveInstanceState(p0);
        try {
            CaptureManager captureManager = this.ColorUtilsCompanion;
            if (captureManager != null) {
                p0.putInt("SAVED_ORIENTATION_LOCK", captureManager.ToggleMessageCompanion);
                return;
            }
        } catch (Exception unused) {
            setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            finish();
        }
        int i3 = WakelockPlusApi + 101;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 8 / 0;
        }
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 81;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        try {
            requestWindowFeature(1);
            getWindow().setFlags(1024, 1024);
            int i4 = WakelockPlusApi + 123;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Exception unused) {
            setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            finish();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        XPScannerQrCodeReaderActivity xPScannerQrCodeReaderActivity = (XPScannerQrCodeReaderActivity) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPScannerQrCodeReaderActivity, "");
        try {
            xPScannerQrCodeReaderActivity.setResult(0, new Intent().putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            xPScannerQrCodeReaderActivity.finish();
            int i2 = ToggleMessage + 13;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            return null;
        } catch (Exception unused) {
            xPScannerQrCodeReaderActivity.setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            xPScannerQrCodeReaderActivity.finish();
            return null;
        }
    }

    private static final void ColorUtilsCompanion(XPScannerQrCodeReaderActivity xPScannerQrCodeReaderActivity, XpscannerCustomQrcodeReaderBinding xpscannerCustomQrcodeReaderBinding) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPScannerQrCodeReaderActivity, "");
        Intrinsics.checkNotNullParameter(xpscannerCustomQrcodeReaderBinding, "");
        try {
            boolean z = !xPScannerQrCodeReaderActivity.IsEnabledMessage;
            xPScannerQrCodeReaderActivity.IsEnabledMessage = z;
            if (z) {
                xpscannerCustomQrcodeReaderBinding.ColorUtilsCompanion.setImageResource(R.drawable.IsEnabledMessageCompanion);
                xPScannerQrCodeReaderActivity.IsEnabledMessage().ColorUtilsCompanion.setTorchOn();
                return;
            }
            xpscannerCustomQrcodeReaderBinding.ColorUtilsCompanion.setImageResource(R.drawable.ColorUtilsCompanion);
            xPScannerQrCodeReaderActivity.IsEnabledMessage().ColorUtilsCompanion.setTorchOff();
            int i4 = ToggleMessage + 47;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } catch (Exception unused) {
            xPScannerQrCodeReaderActivity.setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            xPScannerQrCodeReaderActivity.finish();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        XPScannerQrCodeReaderActivity xPScannerQrCodeReaderActivity = (XPScannerQrCodeReaderActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPScannerQrCodeReaderActivity, "");
        try {
            xPScannerQrCodeReaderActivity.IsEnabledMessageCompanion();
            int i4 = WakelockPlusApi + 107;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 11 / 0;
            }
            return null;
        } catch (Exception unused) {
            xPScannerQrCodeReaderActivity.setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            xPScannerQrCodeReaderActivity.finish();
            return null;
        }
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        try {
            final XpscannerCustomQrcodeReaderBinding xpscannerCustomQrcodeReaderBindingColorUtilsCompanion = ColorUtilsCompanion();
            xpscannerCustomQrcodeReaderBindingColorUtilsCompanion.ToggleMessage.setLaserVisibility(false);
            xpscannerCustomQrcodeReaderBindingColorUtilsCompanion.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.plugin.xpscanner.XPScannerQrCodeReaderActivity$$ExternalSyntheticLambda0
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 97;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    XPScannerQrCodeReaderActivity.ColorUtilsCompanion(this.ColorUtilsCompanion, view);
                    if (i4 != 0) {
                        throw null;
                    }
                }
            });
            xpscannerCustomQrcodeReaderBindingColorUtilsCompanion.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.plugin.xpscanner.XPScannerQrCodeReaderActivity$$ExternalSyntheticLambda1
                private static int ColorUtils = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 87;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    XPScannerQrCodeReaderActivity.ColorUtils(this.ColorUtilsCompanion, xpscannerCustomQrcodeReaderBindingColorUtilsCompanion, view);
                    int i5 = IsEnabledMessageCompanion + 1;
                    ColorUtils = i5 % 128;
                    if (i5 % 2 == 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
            xpscannerCustomQrcodeReaderBindingColorUtilsCompanion.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.plugin.xpscanner.XPScannerQrCodeReaderActivity$$ExternalSyntheticLambda2
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtils + 67;
                    IsEnabledMessageCompanion = i3 % 128;
                    if (i3 % 2 == 0) {
                        Object[] objArr = {this.ColorUtilsCompanion, view};
                        XPScannerQrCodeReaderActivity.FlutterError(1115438661, R.raw.IsEnabledMessage(), -1115438661, R.raw.IsEnabledMessage(), objArr, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage());
                        return;
                    }
                    Object[] objArr2 = {this.ColorUtilsCompanion, view};
                    XPScannerQrCodeReaderActivity.FlutterError(1115438661, R.raw.IsEnabledMessage(), -1115438661, R.raw.IsEnabledMessage(), objArr2, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage());
                    int i4 = 95 / 0;
                }
            });
            int i2 = WakelockPlusApi + 79;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
        } catch (Exception unused) {
            setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            finish();
        }
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        try {
            setResult(-1, new Intent().putExtra("actionFeedback", XPScannerActionFeedback.IsEnabledMessageCompanion));
            finish();
            int i2 = ToggleMessage + 71;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
        } catch (Exception unused) {
            setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            finish();
        }
    }

    private final void ColorUtilsCompanion(Bundle p0) {
        int i = 2 % 2;
        try {
            final DecoratedBarcodeView decoratedBarcodeView = IsEnabledMessage().ColorUtilsCompanion;
            CaptureManager captureManager = new CaptureManager(decoratedBarcodeView) { // from class: br.com.xpinc.plugin.xpscanner.XPScannerQrCodeReaderActivity$setupCameraView$1
                private static int ColorUtils = 0;
                private static int WakelockPlusApi = 1;

                {
                    XPScannerQrCodeReaderActivity xPScannerQrCodeReaderActivity = this.FlutterError;
                }

                @Override // com.journeyapps.barcodescanner.CaptureManager
                public final void ColorUtilsCompanion(BarcodeResult p02) {
                    String strColorUtils;
                    int i2 = 2 % 2;
                    if (p02 != null) {
                        int i3 = WakelockPlusApi + 105;
                        ColorUtils = i3 % 128;
                        int i4 = i3 % 2;
                        try {
                            strColorUtils = p02.ColorUtils();
                            int i5 = ColorUtils + 35;
                            WakelockPlusApi = i5 % 128;
                            int i6 = i5 % 2;
                        } catch (Exception unused) {
                            this.FlutterError.setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
                            this.FlutterError.finish();
                            return;
                        }
                    } else {
                        strColorUtils = null;
                    }
                    if (strColorUtils == null) {
                        int i7 = WakelockPlusApi + 95;
                        ColorUtils = i7 % 128;
                        if (i7 % 2 != 0) {
                            throw null;
                        }
                        strColorUtils = "";
                    }
                    if (strColorUtils.length() > 0) {
                        this.FlutterError.setResult(-1, new Intent().putExtra("code", strColorUtils));
                        this.FlutterError.finish();
                    } else {
                        this.FlutterError.setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
                        this.FlutterError.finish();
                    }
                }
            };
            this.ColorUtilsCompanion = captureManager;
            captureManager.IsEnabledMessageCompanion((Intent) FlutterError(1032595995, R.raw.IsEnabledMessage(), -1032595991, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.zxing_msg_default_status).substring(1, 2).codePointAt(0) - 198592695, new Object[]{this}, R.raw.IsEnabledMessage(), f.ColorUtilsCompanion()), p0);
            captureManager.WakelockPlusApiCompanion = false;
            captureManager.ToggleMessage = "";
            DecoratedBarcodeView decoratedBarcodeView2 = captureManager.ColorUtilsCompanion;
            decoratedBarcodeView2.ColorUtilsCompanion.ColorUtils(decoratedBarcodeView2.new WrappedCallback(captureManager.IsEnabledMessageCompanion));
            int i2 = ToggleMessage + 89;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
        } catch (Exception unused) {
            setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            finish();
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Intent intent;
        int i = 2 % 2;
        try {
            IntentIntegrator intentIntegrator = new IntentIntegrator((XPScannerQrCodeReaderActivity) objArr[0]);
            intentIntegrator.setDesiredBarcodeFormats(CollectionsKt.listOf(IntentIntegrator.QR_CODE));
            intentIntegrator.setBeepEnabled(false);
            intent = intentIntegrator.setOrientationLocked(false).createScanIntent();
        } catch (Exception unused) {
            intent = new Intent();
        }
        int i2 = ToggleMessage + 53;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return intent;
        }
        throw null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
            int iMyPid = (Process.myPid() >> 22) + 872;
            int i2 = 35 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
            byte[] bArr = $$a;
            byte b = bArr[23];
            byte b2 = bArr[15];
            Object[] objArr2 = new Object[1];
            a(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(edgeSlop, iMyPid, i2, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_action_bar_up_description).substring(0, 3).length() + 124, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_imagecta).substring(5, 6).length() + 126, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
            int iRgb = Color.rgb(0, 0, 0) + 16778088;
            int i3 = 35 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
            byte b3 = $$a[15];
            Object[] objArr5 = new Object[1];
            a(b3, (byte) (b3 | 8), r16[18], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionType, iRgb, i3, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i4 = WakelockPlusApi + 27;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                int iRgb2 = Color.rgb(0, 0, 0) + 16778088;
                int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 35;
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[18], bArr2[34], bArr2[11], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c, iRgb2, jumpTapTimeout, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i8 = (-1235066108) + (((~((~iIdentityHashCode) | (-585090697))) | 570499836) * (-235)) + (((~((-585090697) | iIdentityHashCode)) | 570499836) * (-470)) + (((~(iIdentityHashCode | (-14599169))) | 8308) * 235) + 2018789013;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
            int i11 = ToggleMessage + 53;
            WakelockPlusApi = i11 % 128;
            if (i11 % 2 == 0) {
                int i12 = 2 / 4;
            }
        } else {
            Object[] objArr8 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_input_label).substring(0, 3).length() + 124, new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_switch_to_calendar_mode).substring(6, 7).codePointAt(0) + 95, new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1025487849};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1189, 34 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 2018789013, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cAxisFromString = (char) (MotionEvent.axisFromString("") + 1);
                    int i13 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 871;
                    int iAxisFromString = 34 - MotionEvent.axisFromString("");
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[18], bArr3[34], bArr3[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, i13, iAxisFromString, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) KeyEvent.normalizeMetaState(0), TextUtils.getCapsMode("", 0, 0) + 1090, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 52), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                    int i14 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 872;
                    int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr4[18], bArr4[34], bArr4[11], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel, i14, scrollDefaultDelay, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 92, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 92, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        int i15 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 872;
                        int mode = View.MeasureSpec.getMode(0) + 35;
                        byte b4 = $$a[15];
                        Object[] objArr17 = new Object[1];
                        a(b4, (byte) (b4 | 8), r10[18], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, i15, mode, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
                        int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 872;
                        int gidForName = 34 - Process.getGidForName("");
                        byte[] bArr5 = $$a;
                        byte b5 = bArr5[23];
                        byte b6 = bArr5[15];
                        Object[] objArr18 = new Object[1];
                        a(b5, b6, b6, objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(maxKeyCode, touchSlop, gidForName, 573025130, false, (String) objArr18[0], null);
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
        int i16 = ((int[]) objArr[3])[0];
        int i17 = ((int[]) objArr[2])[0];
        if (i17 == i16) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i18 = ((int[]) objArr[0])[0];
            int i19 = ((int[]) objArr[2])[0];
            int i20 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i21 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1901910450;
            int i22 = i18 + 1741931652 + (((~((-553710091) | (~i21))) | (~(601880442 | i21))) * (-272)) + (((~((-563082779) | i21)) | 9372688) * (-272)) + (((~(i21 | 563082778)) | 592507754) * 272);
            int i23 = (i22 << 13) ^ i22;
            int i24 = i23 ^ (i23 >>> 17);
            ((int[]) objArr19[0])[0] = i24 ^ (i24 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i25 = ToggleMessage + 91;
            WakelockPlusApi = i25 % 128;
            int i26 = i25 % 2 == 0 ? 1 : 0;
            while (i26 < strArr3.length) {
                int i27 = ToggleMessage + 111;
                WakelockPlusApi = i27 % 128;
                int i28 = i27 % 2;
                arrayList.add(strArr3[i26]);
                i26++;
                int i29 = WakelockPlusApi + 45;
                ToggleMessage = i29 % 128;
                int i30 = i29 % 2;
            }
        }
        int[] iArr = new int[i17];
        int i31 = i17 - 1;
        iArr[i31] = 1;
        Toast.makeText((Context) null, iArr[((i17 * i31) % 2) - 1], 1).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i32 = ((int[]) objArr[0])[0];
        int i33 = ((int[]) objArr[2])[0];
        int i34 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int i35 = i32 + ((((~((-685527342) | r1)) | 886622586) * 262) - 453239122) + (((~((~Process.myUid()) | (-685527342))) | 886622586) * 262);
        int i36 = (i35 << 13) ^ i35;
        int i37 = i36 ^ (i36 >>> 17);
        ((int[]) objArr20[0])[0] = i37 ^ (i37 << 5);
        int i38 = ToggleMessage + 13;
        WakelockPlusApi = i38 % 128;
        int i39 = i38 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        XPScannerQrCodeReaderActivity xPScannerQrCodeReaderActivity = (XPScannerQrCodeReaderActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 11;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = WakelockPlusApi + 69;
        ToggleMessage = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        XPScannerQrCodeReaderActivity xPScannerQrCodeReaderActivity = (XPScannerQrCodeReaderActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(xPScannerQrCodeReaderActivity, view);
        if (i3 == 0) {
            return null;
        }
        int i4 = 77 / 0;
        return null;
    }

    static void FlutterError() {
        IsEnabledMessageCompanion = new char[]{37039, 37050, 37024, 37054, 37053, 37031, 37114, 37041, 37009, 37047, 37040, 37027, 37051, 36993, 37048, 37025, 37049, 37052, 37022, 37030, 37042, 37029, 36996, 37028};
        Messages_gKt = -1799253812;
        ToggleMessageCompanion = true;
        WakelockPlusApiCompanion = true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        FlutterError(1243798083, R.raw.IsEnabledMessage(), -1243798082, f.ColorUtilsCompanion(), new Object[]{this}, R.raw.IsEnabledMessage(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 742261064);
    }

    private static final void IsEnabledMessage(XPScannerQrCodeReaderActivity xPScannerQrCodeReaderActivity) {
        FlutterError(-1871707348, R.raw.IsEnabledMessage(), 1871707350, R.raw.IsEnabledMessage(), new Object[]{xPScannerQrCodeReaderActivity}, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage());
    }

    private static final void FlutterError(XPScannerQrCodeReaderActivity xPScannerQrCodeReaderActivity) {
        FlutterError(-837679381, R.raw.IsEnabledMessage(), 837679384, R.raw.IsEnabledMessage(), new Object[]{xPScannerQrCodeReaderActivity}, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage());
    }

    private static /* synthetic */ void IsEnabledMessage(XPScannerQrCodeReaderActivity xPScannerQrCodeReaderActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(-1871707348, R.raw.IsEnabledMessage(), 1871707350, R.raw.IsEnabledMessage(), new Object[]{xPScannerQrCodeReaderActivity}, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage());
            Callback.onClick_exit();
            int i4 = ToggleMessage + 105;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtilsCompanion(XPScannerQrCodeReaderActivity xPScannerQrCodeReaderActivity, XpscannerCustomQrcodeReaderBinding xpscannerCustomQrcodeReaderBinding, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ColorUtilsCompanion(xPScannerQrCodeReaderActivity, xpscannerCustomQrcodeReaderBinding);
                Callback.onClick_exit();
                throw null;
            }
            ColorUtilsCompanion(xPScannerQrCodeReaderActivity, xpscannerCustomQrcodeReaderBinding);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 107;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtils(XPScannerQrCodeReaderActivity xPScannerQrCodeReaderActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                FlutterError(-837679381, R.raw.IsEnabledMessage(), 837679384, R.raw.IsEnabledMessage(), new Object[]{xPScannerQrCodeReaderActivity}, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage());
                Callback.onClick_exit();
                int i4 = 19 / 0;
            } else {
                FlutterError(-837679381, R.raw.IsEnabledMessage(), 837679384, R.raw.IsEnabledMessage(), new Object[]{xPScannerQrCodeReaderActivity}, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage());
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final Intent ColorUtils() {
        return (Intent) FlutterError(1032595995, R.raw.IsEnabledMessage(), -1032595991, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.zxing_msg_default_status).substring(1, 2).codePointAt(0) - 198592695, new Object[]{this}, R.raw.IsEnabledMessage(), f.ColorUtilsCompanion());
    }

    static {
        WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
        FlutterError();
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtils(XPScannerQrCodeReaderActivity xPScannerQrCodeReaderActivity, XpscannerCustomQrcodeReaderBinding xpscannerCustomQrcodeReaderBinding, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(xPScannerQrCodeReaderActivity, xpscannerCustomQrcodeReaderBinding, view);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ToggleMessage + 63;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(XPScannerQrCodeReaderActivity xPScannerQrCodeReaderActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(xPScannerQrCodeReaderActivity, view);
        int i4 = ToggleMessage + 17;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }
}
