package br.com.xpinc.plugin.xpscanner;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import br.com.xpinc.plugin.xpscanner.XPScannerBarcodeReaderActivity$capture$2;
import br.com.xpinc.plugin.xpscanner.databinding.ActivityXpscannerBarcodeReaderBinding;
import br.com.xpinc.plugin.xpscanner.databinding.XpscannerCustomBarcodeReaderBinding;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.tagmanager.ModuleDescriptor;
import com.google.android.gms.internal.location.zzct;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.zxing.integration.android.IntentIntegrator;
import com.journeyapps.barcodescanner.BarcodeResult;
import com.journeyapps.barcodescanner.CaptureManager;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;
import com.journeyapps.barcodescanner.DecoratedBarcodeView.WrappedCallback;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import io.reactivex.internal.operators.completable.CompletableHide;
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
import o._BOUNDARY;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 !2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\u0006*\u00020\u00040\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0011\u0010\rJ\u0019\u0010\u0012\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0003R\u001b\u0010\u0012\u001a\u00020\u00158CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u0016\u001a\u00020\u001a8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b\u0016\u0010\u001bR\u001b\u0010\u001e\u001a\u00020\u001c8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0012\u0010\u001dR\u0016\u0010\u0005\u001a\u00020\u001f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010 "}, d2 = {"Lbr/com/xpinc/plugin/xpscanner/XPScannerBarcodeReaderActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/content/Intent;", "IsEnabledMessageCompanion", "()Landroid/content/Intent;", "", "Messages_gKt", "onBackPressed", "Landroid/os/Bundle;", "p0", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "onPause", "onResume", "onSaveInstanceState", "FlutterError", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "Lbr/com/xpinc/plugin/xpscanner/databinding/ActivityXpscannerBarcodeReaderBinding;", "ColorUtilsCompanion", "Lkotlin/Lazy;", "ColorUtils", "()Lbr/com/xpinc/plugin/xpscanner/databinding/ActivityXpscannerBarcodeReaderBinding;", "Lcom/journeyapps/barcodescanner/CaptureManager;", "()Lcom/journeyapps/barcodescanner/CaptureManager;", "Lbr/com/xpinc/plugin/xpscanner/databinding/XpscannerCustomBarcodeReaderBinding;", "()Lbr/com/xpinc/plugin/xpscanner/databinding/XpscannerCustomBarcodeReaderBinding;", "IsEnabledMessage", "", "Z", "Companion_"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class XPScannerBarcodeReaderActivity extends AppCompatActivity {
    private static int ColorUtils;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private boolean IsEnabledMessageCompanion;
    private static final byte[] $$c = {53, ByteSourceJsonBootstrapper.UTF8_BOM_3, -124, 74};
    private static final int $$d = 244;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {104, 10, -30, -64, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = ModuleDescriptor.MODULE_VERSION;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0<ActivityXpscannerBarcodeReaderBinding>() { // from class: br.com.xpinc.plugin.xpscanner.XPScannerBarcodeReaderActivity$binding$2
        private static int $ColorUtils = 0;
        private static int $FlutterError = 1;

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ ActivityXpscannerBarcodeReaderBinding invoke() {
            int i = 2 % 2;
            int i2 = $FlutterError + 71;
            $ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                FlutterError();
                throw null;
            }
            ActivityXpscannerBarcodeReaderBinding activityXpscannerBarcodeReaderBindingFlutterError = FlutterError();
            int i3 = $FlutterError + 5;
            $ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return activityXpscannerBarcodeReaderBindingFlutterError;
        }

        public final ActivityXpscannerBarcodeReaderBinding FlutterError() {
            int i = 2 % 2;
            int i2 = $ColorUtils + 63;
            $FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return ActivityXpscannerBarcodeReaderBinding.ColorUtilsCompanion(this.ColorUtilsCompanion.getLayoutInflater());
            }
            ActivityXpscannerBarcodeReaderBinding.ColorUtilsCompanion(this.ColorUtilsCompanion.getLayoutInflater());
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        {
            super(0);
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0<XpscannerCustomBarcodeReaderBinding>() { // from class: br.com.xpinc.plugin.xpscanner.XPScannerBarcodeReaderActivity$customBarcodeReaderBinding$2
        private static int $ColorUtilsCompanion = 0;
        private static int $IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ XpscannerCustomBarcodeReaderBinding invoke() {
            int i = 2 % 2;
            int i2 = $ColorUtilsCompanion + 99;
            $IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            XpscannerCustomBarcodeReaderBinding xpscannerCustomBarcodeReaderBindingColorUtilsCompanion = ColorUtilsCompanion();
            if (i3 == 0) {
                int i4 = 11 / 0;
            }
            return xpscannerCustomBarcodeReaderBindingColorUtilsCompanion;
        }

        public final XpscannerCustomBarcodeReaderBinding ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = $ColorUtilsCompanion + 11;
            $IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            XpscannerCustomBarcodeReaderBinding xpscannerCustomBarcodeReaderBindingColorUtils = XpscannerCustomBarcodeReaderBinding.ColorUtils(XPScannerBarcodeReaderActivity.IsEnabledMessageCompanion(this.ColorUtils).ColorUtils);
            int i4 = $ColorUtilsCompanion + 93;
            $IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return xpscannerCustomBarcodeReaderBindingColorUtils;
        }

        {
            super(0);
        }
    });

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0<XPScannerBarcodeReaderActivity$capture$2.AnonymousClass1>() { // from class: br.com.xpinc.plugin.xpscanner.XPScannerBarcodeReaderActivity$capture$2
        private static int $ColorUtils = 0;
        private static int $IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ AnonymousClass1 invoke() {
            int i = 2 % 2;
            int i2 = $IsEnabledMessageCompanion + 19;
            $ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            AnonymousClass1 anonymousClass1IsEnabledMessage = IsEnabledMessage();
            int i4 = $ColorUtils + 77;
            $IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return anonymousClass1IsEnabledMessage;
            }
            throw null;
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [br.com.xpinc.plugin.xpscanner.XPScannerBarcodeReaderActivity$capture$2$1] */
        public final AnonymousClass1 IsEnabledMessage() {
            int i = 2 % 2;
            ?? r2 = new CaptureManager(XPScannerBarcodeReaderActivity.IsEnabledMessageCompanion(this.ColorUtilsCompanion).ColorUtils) { // from class: br.com.xpinc.plugin.xpscanner.XPScannerBarcodeReaderActivity$capture$2.1
                private static int FlutterError = 0;
                private static int Messages_gKt = 1;

                {
                    super(this.ColorUtils, decoratedBarcodeView);
                }

                @Override // com.journeyapps.barcodescanner.CaptureManager
                public final void ColorUtilsCompanion(BarcodeResult p0) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError;
                    int i4 = i3 + 119;
                    Messages_gKt = i4 % 128;
                    int i5 = i4 % 2;
                    String strColorUtils = null;
                    try {
                        if (p0 != null) {
                            int i6 = i3 + 81;
                            Messages_gKt = i6 % 128;
                            if (i6 % 2 == 0) {
                                p0.ColorUtils();
                                strColorUtils.hashCode();
                                throw null;
                            }
                            strColorUtils = p0.ColorUtils();
                            int i7 = FlutterError + 89;
                            Messages_gKt = i7 % 128;
                            int i8 = i7 % 2;
                        }
                        if (strColorUtils == null) {
                            int i9 = Messages_gKt + 125;
                            FlutterError = i9 % 128;
                            int i10 = i9 % 2;
                            strColorUtils = "";
                        }
                        if (strColorUtils.length() >= 44) {
                            this.ColorUtils.setResult(-1, new Intent().putExtra("code", strColorUtils));
                            this.ColorUtils.finish();
                        } else {
                            this.ColorUtils.setResult(0, new Intent().putExtra("invalidBarcodeSize", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
                            this.ColorUtils.finish();
                        }
                    } catch (Exception unused) {
                        this.ColorUtils.setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
                        this.ColorUtils.finish();
                    }
                }
            };
            int i2 = $ColorUtils + 1;
            $IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 94 / 0;
            }
            return r2;
        }

        {
            super(0);
        }
    });

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r7, byte r8, int r9) {
        /*
            int r7 = r7 * 4
            int r7 = 70 - r7
            byte[] r0 = br.com.xpinc.plugin.xpscanner.XPScannerBarcodeReaderActivity.$$c
            int r8 = r8 * 2
            int r8 = r8 + 1
            int r9 = r9 * 2
            int r9 = r9 + 4
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r8
            r7 = r9
            r5 = r2
            goto L2a
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L25:
            r3 = r0[r9]
            r6 = r9
            r9 = r7
            r7 = r6
        L2a:
            int r9 = r9 + r3
            int r7 = r7 + 1
            r3 = r5
            r6 = r9
            r9 = r7
            r7 = r6
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.xpscanner.XPScannerBarcodeReaderActivity.$$e(short, byte, int):java.lang.String");
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i6;
        int i8 = ~(i7 | i2 | i5);
        int i9 = (~((~i5) | i2)) | (~(i2 | i6));
        int i10 = i2 + i6 + i3 + (32217706 * i) + (238734613 * i4);
        int i11 = i10 * i10;
        int i12 = (((-3446596) * i2) - 528416768) + (677943110 * i6) + (i8 * 1806788795) + ((-1806788795) * i7) + (1806788795 * i9) + ((-1810235392) * i3) + ((-154927104) * i) + ((-131989504) * i4) + ((-1876361216) * i11);
        int i13 = ((i2 * 1127137324) - 440746823) + (i6 * 1127135646) + (i8 * 839) + (i7 * (-839)) + (i9 * 839) + (i3 * 1127136485) + (i * 976419026) + (i4 * 1106960329) + (i11 * 279773184);
        int i14 = i12 + (i13 * i13 * (-1943076864));
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr) : FlutterError(objArr) : IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r5, int r6, short r7, java.lang.Object[] r8) {
        /*
            int r0 = r5 + 10
            int r7 = r7 * 3
            int r7 = r7 + 67
            byte[] r1 = br.com.xpinc.plugin.xpscanner.XPScannerBarcodeReaderActivity.$$a
            int r6 = r6 * 3
            int r6 = r6 + 4
            byte[] r0 = new byte[r0]
            int r5 = r5 + 9
            r2 = 0
            if (r1 != 0) goto L16
            r4 = r5
            r3 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r5) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L24:
            r4 = r1[r6]
            int r3 = r3 + 1
        L28:
            int r7 = r7 + r4
            int r6 = r6 + 1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.xpscanner.XPScannerBarcodeReaderActivity.a(int, int, short, java.lang.Object[]):void");
    }

    /* JADX INFO: renamed from: br.com.xpinc.plugin.xpscanner.XPScannerBarcodeReaderActivity$Companion_, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/plugin/xpscanner/XPScannerBarcodeReaderActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "Landroid/content/Intent;", "ColorUtils", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static Intent ColorUtils(Context p0, String p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intentPutExtra = new Intent(p0, (Class<?>) XPScannerBarcodeReaderActivity.class).putExtra("ACTION_DEEPLINK_EXTRA", p1);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = FlutterError + 17;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return intentPutExtra;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final /* synthetic */ ActivityXpscannerBarcodeReaderBinding IsEnabledMessageCompanion(XPScannerBarcodeReaderActivity xPScannerBarcodeReaderActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int i4 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1543673235;
        ActivityXpscannerBarcodeReaderBinding activityXpscannerBarcodeReaderBinding = (ActivityXpscannerBarcodeReaderBinding) FlutterError(CompletableHide.ColorUtils(), -450725157, CompletableHide.ColorUtils(), zzct.ColorUtils(), i4, 450725161, new Object[]{xPScannerBarcodeReaderActivity});
        int i5 = ToggleMessageCompanion + 25;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return activityXpscannerBarcodeReaderBinding;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ActivityXpscannerBarcodeReaderBinding activityXpscannerBarcodeReaderBinding;
        XPScannerBarcodeReaderActivity xPScannerBarcodeReaderActivity = (XPScannerBarcodeReaderActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            activityXpscannerBarcodeReaderBinding = (ActivityXpscannerBarcodeReaderBinding) xPScannerBarcodeReaderActivity.FlutterError.getValue();
            int i3 = 14 / 0;
        } else {
            activityXpscannerBarcodeReaderBinding = (ActivityXpscannerBarcodeReaderBinding) xPScannerBarcodeReaderActivity.FlutterError.getValue();
        }
        int i4 = WakelockPlusApi + 97;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return activityXpscannerBarcodeReaderBinding;
    }

    private final XpscannerCustomBarcodeReaderBinding FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return (XpscannerCustomBarcodeReaderBinding) this.IsEnabledMessage.getValue();
        }
        throw null;
    }

    private final CaptureManager ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CaptureManager captureManager = (CaptureManager) this.ColorUtilsCompanion.getValue();
        int i4 = ToggleMessageCompanion + 73;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return captureManager;
        }
        throw null;
    }

    private static void b(int i, boolean z, int i2, int i3, char[] cArr, Object[] objArr) throws Throwable {
        int i4;
        long j;
        int i5 = 2 % 2;
        _BOUNDARY _boundary = new _BOUNDARY();
        char[] cArr2 = new char[i];
        _boundary.FlutterError = 0;
        while (true) {
            i4 = 1215721483;
            j = 0;
            if (_boundary.FlutterError >= i) {
                break;
            }
            _boundary.IsEnabledMessageCompanion = cArr[_boundary.FlutterError];
            cArr2[_boundary.FlutterError] = (char) (i3 + _boundary.IsEnabledMessageCompanion);
            int i6 = _boundary.FlutterError;
            try {
                Object[] objArr2 = {Integer.valueOf(cArr2[i6]), Integer.valueOf(ColorUtils)};
                Object objColorUtils = ICustomTabsService.ColorUtils(-328836394);
                if (objColorUtils == null) {
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 2515, 40 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 399886098, false, "z", new Class[]{Integer.TYPE, Integer.TYPE});
                }
                cArr2[i6] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                try {
                    Object[] objArr3 = {_boundary, _boundary};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(1215721483);
                    if (objColorUtils2 == null) {
                        byte b = (byte) 0;
                        byte b2 = b;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) View.combineMeasuredStates(0, 0), 2348 - (ViewConfiguration.getLongPressTimeout() >> 16), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 41, -1278874161, false, $$e(b, b2, b2), new Class[]{Object.class, Object.class});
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
        }
        if (i2 > 0) {
            int i7 = $11 + 113;
            $10 = i7 % 128;
            int i8 = i7 % 2;
            _boundary.ColorUtils = i2;
            char[] cArr3 = new char[i];
            System.arraycopy(cArr2, 0, cArr3, 0, i);
            System.arraycopy(cArr3, 0, cArr2, i - _boundary.ColorUtils, _boundary.ColorUtils);
            System.arraycopy(cArr3, _boundary.ColorUtils, cArr2, 0, i - _boundary.ColorUtils);
        }
        if (z) {
            char[] cArr4 = new char[i];
            _boundary.FlutterError = 0;
            while (_boundary.FlutterError < i) {
                cArr4[_boundary.FlutterError] = cArr2[(i - _boundary.FlutterError) - 1];
                try {
                    Object[] objArr4 = {_boundary, _boundary};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(i4);
                    if (objColorUtils3 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - MotionEvent.axisFromString("")), (ViewConfiguration.getZoomControlsTimeout() > j ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j ? 0 : -1)) + 2347, (ViewConfiguration.getZoomControlsTimeout() > j ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j ? 0 : -1)) + 41, -1278874161, false, $$e(b3, b4, b4), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils3).invoke(null, objArr4);
                    i4 = 1215721483;
                    j = 0;
                } catch (Throwable th3) {
                    Throwable cause3 = th3.getCause();
                    if (cause3 == null) {
                        throw th3;
                    }
                    throw cause3;
                }
            }
            int i9 = $11 + 115;
            $10 = i9 % 128;
            int i10 = i9 % 2;
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        try {
            ToggleMessageCompanion();
            super.onCreate(p0);
            setRequestedOrientation(0);
            setContentView(((ActivityXpscannerBarcodeReaderBinding) FlutterError(CompletableHide.ColorUtils(), -450725157, CompletableHide.ColorUtils(), zzct.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1543673235, 450725161, new Object[]{this})).FlutterError());
            WakelockPlusApiCompanion();
            FlutterError(p0);
            int i2 = ToggleMessageCompanion + 35;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
        } catch (Exception unused) {
            setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            finish();
        }
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cGreen = (char) Color.green(0);
            int iGreen = Color.green(0) + 872;
            int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 35;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[23]), bArr[15], (byte) (-bArr[18]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cGreen, iGreen, maximumFlingVelocity, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(21 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), true, 17 - (Process.myTid() >> 22), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 235, new char[]{'\n', 2, 17, 16, 22, 65520, 65483, 16, '\f', 65483, 1, 6, '\f', 15, 1, 11, 65534, '\b', 0, '\f', '\t', 65504}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 3, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_minute).substring(0, 5).codePointAt(3) + PaymentManager.ERROR_INTERNAL_ADDRESS_UPDATED, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 222, new char[]{2, 6, 65534, 65534, 5, 65530, '\t', '\f', 65534, 65533, 65515, 65534, 65530, 5, '\r'}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            int fadingEdgeLength = 872 - (ViewConfiguration.getFadingEdgeLength() >> 16);
            int bitsPerPixel = 34 - ImageFormat.getBitsPerPixel(0);
            byte b = $$a[15];
            byte b2 = b;
            Object[] objArr5 = new Object[1];
            a(b2, (byte) (b2 | 8), b, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), fadingEdgeLength, bitsPerPixel, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cIndexOf = (char) TextUtils.indexOf("", "");
                int iRgb = (-16776344) - Color.rgb(0, 0, 0);
                int defaultSize = 35 - View.getDefaultSize(0, 0);
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a((byte) (-bArr2[18]), (byte) (-bArr2[34]), bArr2[8], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iRgb, defaultSize, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iMyUid = Process.myUid();
            int i6 = ((128784268 + (((-83980425) | (~iMyUid)) * (-490))) + (((~(iMyUid | (-232616073))) | 148635648) * 490)) - 1341755613;
            int i7 = (i6 << 13) ^ i6;
            int i8 = i7 ^ (i7 >>> 17);
            ((int[]) objArr[0])[0] = i8 ^ (i8 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(10) + SpaySdk.ERROR_REGISTRATION_FAIL, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.indeterminate).substring(0, 3).codePointAt(0) + TsExtractor.TS_STREAM_TYPE_AC4, new char[]{65484, 65521, 23, 17, 18, 3, 11, '\b', 65535, 20, 65535, 65484, '\n', 65535, '\f', 5}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_headline_description).substring(7, 8).codePointAt(0) - 16, false, 3 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(2) + 210, new char[]{'\t', 65534, 65535, 3, 65534, 65535, '\b', 14, 3, 14, 19, 65506, 65531, '\r', 2, 65501}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {2144588184};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) KeyEvent.getDeadChar(0, 0), 1188 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 33 - View.MeasureSpec.makeMeasureSpec(0, 0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -55835803, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cAxisFromString = (char) ((-1) - MotionEvent.axisFromString(""));
                    int size = View.MeasureSpec.getSize(0) + 872;
                    int windowTouchSlop = 35 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a((byte) (-bArr3[18]), (byte) (-bArr3[34]), bArr3[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, size, windowTouchSlop, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), View.combineMeasuredStates(0, 0) + 1090, 52 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1))), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                    int packedPositionType = 872 - ExpandableListView.getPackedPositionType(0L);
                    int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0, 0) + 36;
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a((byte) (-bArr4[18]), (byte) (-bArr4[34]), bArr4[8], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(edgeSlop, packedPositionType, iLastIndexOf, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, true, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(2) - 29, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 235, new char[]{'\n', 2, 17, 16, 22, 65520, 65483, 16, '\f', 65483, 1, 6, '\f', 15, 1, 11, 65534, '\b', 0, '\f', '\t', 65504}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(3) - 96, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + TsExtractor.TS_STREAM_TYPE_AIT, new char[]{2, 6, 65534, 65534, 5, 65530, '\t', '\f', 65534, 65533, 65515, 65534, 65530, 5, '\r'}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0') + 1);
                        int trimmedLength = 872 - TextUtils.getTrimmedLength("");
                        int defaultSize2 = 35 - View.getDefaultSize(0, 0);
                        byte b3 = $$a[15];
                        byte b4 = b3;
                        Object[] objArr16 = new Object[1];
                        a(b4, (byte) (b4 | 8), b3, objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, trimmedLength, defaultSize2, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cLastIndexOf2 = (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1);
                        int gidForName = Process.getGidForName("") + 873;
                        int iResolveSize = 35 - View.resolveSize(0, 0);
                        byte[] bArr5 = $$a;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-bArr5[23]), bArr5[15], (byte) (-bArr5[18]), objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf2, gidForName, iResolveSize, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    c = 3;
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
        int i9 = ((int[]) objArr[c])[0];
        int i10 = ((int[]) objArr[2])[0];
        if (i10 == i9) {
            int i11 = WakelockPlusApi + 87;
            ToggleMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i13 = ((int[]) objArr[0])[0];
            int i14 = ((int[]) objArr[2])[0];
            int i15 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int length = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_share_sheet_link_via).substring(7, 8).length() - 263882223;
            int i16 = ~length;
            int i17 = i13 + (-772642228) + (((~((-722679568) | i16)) | (~((-432910966) | length))) * (-370)) + (((~(length | (-722679568))) | (~(i16 | (-432910966))) | (-1004517248)) * (-370)) + 1990772992;
            int i18 = (i17 << 13) ^ i17;
            int i19 = i18 ^ (i18 >>> 17);
            ((int[]) objArr18[0])[0] = i19 ^ (i19 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i20 = WakelockPlusApi + 99;
            ToggleMessageCompanion = i20 % 128;
            int i21 = 2;
            int i22 = i20 % 2;
            int i23 = 0;
            while (i23 < strArr3.length) {
                int i24 = ToggleMessageCompanion + 121;
                WakelockPlusApi = i24 % 128;
                if (i24 % i21 == 0) {
                    arrayList.add(strArr3[i23]);
                    i23 += 113;
                } else {
                    arrayList.add(strArr3[i23]);
                    i23++;
                }
                i21 = 2;
            }
        }
        int[] iArr = new int[i10];
        int i25 = i10 - 1;
        iArr[i25] = 1;
        Toast.makeText((Context) null, iArr[((i10 * i25) % 2) - 1], 1).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i26 = ((int[]) objArr[0])[0];
        int i27 = ((int[]) objArr[2])[0];
        int i28 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int i29 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().uiMode;
        int i30 = ~i29;
        int i31 = i26 + 1761066584 + ((~((-658647317) | i30)) * 979) + ((i29 | 496943216) * (-979)) + (((~(i29 | (-658647317))) | (~(i30 | 496943216))) * 979);
        int i32 = (i31 << 13) ^ i31;
        int i33 = i32 ^ (i32 >>> 17);
        ((int[]) objArr19[0])[0] = i33 ^ (i33 << 5);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        try {
            ColorUtilsCompanion().onResume();
            int i4 = ToggleMessageCompanion + 121;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Exception unused) {
            setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        WakelockPlusApi = i2 % 128;
        int i3 = 0;
        try {
            if (i2 % 2 == 0) {
                super.onPause();
                ColorUtilsCompanion().onPause();
                int i4 = 33 / 0;
            } else {
                super.onPause();
                ColorUtilsCompanion().onPause();
            }
            int i5 = ToggleMessageCompanion + 49;
            i3 = i5 % 128;
            WakelockPlusApi = i3;
            int i6 = i5 % 2;
        } catch (Exception unused) {
            setResult(i3, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroy();
        try {
            ColorUtilsCompanion().onDestroy();
            int i4 = WakelockPlusApi + 73;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Exception unused) {
            setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            finish();
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public final void onBackPressed() {
        int i = 2 % 2;
        try {
            setResult(0, new Intent().putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            super.onBackPressed();
            int i2 = ToggleMessageCompanion + 105;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 45 / 0;
            }
        } catch (Exception unused) {
            setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            finish();
        }
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        WakelockPlusApi = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                super.onSaveInstanceState(p0);
                p0.putInt("SAVED_ORIENTATION_LOCK", ColorUtilsCompanion().ToggleMessageCompanion);
                int i3 = 48 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                super.onSaveInstanceState(p0);
                p0.putInt("SAVED_ORIENTATION_LOCK", ColorUtilsCompanion().ToggleMessageCompanion);
            }
            int i4 = WakelockPlusApi + 87;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 0 / 0;
            }
        } catch (Exception unused) {
            setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            finish();
        }
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        ToggleMessageCompanion = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                requestWindowFeature(0);
                getWindow().setFlags(17245, 6177);
            } else {
                requestWindowFeature(1);
                getWindow().setFlags(1024, 1024);
            }
        } catch (Exception unused) {
            setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            finish();
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        XPScannerBarcodeReaderActivity xPScannerBarcodeReaderActivity = (XPScannerBarcodeReaderActivity) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPScannerBarcodeReaderActivity, "");
        try {
            xPScannerBarcodeReaderActivity.setResult(-1, new Intent().putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            xPScannerBarcodeReaderActivity.finish();
            int i2 = ToggleMessageCompanion + 21;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            return null;
        } catch (Exception unused) {
            xPScannerBarcodeReaderActivity.setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            xPScannerBarcodeReaderActivity.finish();
            return null;
        }
    }

    private static final void IsEnabledMessage(XPScannerBarcodeReaderActivity xPScannerBarcodeReaderActivity, XpscannerCustomBarcodeReaderBinding xpscannerCustomBarcodeReaderBinding) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPScannerBarcodeReaderActivity, "");
        Intrinsics.checkNotNullParameter(xpscannerCustomBarcodeReaderBinding, "");
        try {
            boolean z = !xPScannerBarcodeReaderActivity.IsEnabledMessageCompanion;
            xPScannerBarcodeReaderActivity.IsEnabledMessageCompanion = z;
            if (!z) {
                xpscannerCustomBarcodeReaderBinding.ColorUtilsCompanion.setImageResource(R.drawable.ColorUtilsCompanion);
                ((ActivityXpscannerBarcodeReaderBinding) FlutterError(CompletableHide.ColorUtils(), -450725157, CompletableHide.ColorUtils(), zzct.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1543673235, 450725161, new Object[]{xPScannerBarcodeReaderActivity})).ColorUtils.setTorchOff();
                return;
            }
            int i4 = WakelockPlusApi + 25;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            xpscannerCustomBarcodeReaderBinding.ColorUtilsCompanion.setImageResource(R.drawable.IsEnabledMessageCompanion);
            ((ActivityXpscannerBarcodeReaderBinding) FlutterError(CompletableHide.ColorUtils(), -450725157, CompletableHide.ColorUtils(), zzct.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1543673235, 450725161, new Object[]{xPScannerBarcodeReaderActivity})).ColorUtils.setTorchOn();
        } catch (Exception unused) {
            xPScannerBarcodeReaderActivity.setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            xPScannerBarcodeReaderActivity.finish();
        }
    }

    private static final void FlutterError(XPScannerBarcodeReaderActivity xPScannerBarcodeReaderActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        ToggleMessageCompanion = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(xPScannerBarcodeReaderActivity, "");
                xPScannerBarcodeReaderActivity.Messages_gKt();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(xPScannerBarcodeReaderActivity, "");
            xPScannerBarcodeReaderActivity.Messages_gKt();
            int i3 = ToggleMessageCompanion + 25;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
        } catch (Exception unused) {
            xPScannerBarcodeReaderActivity.setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            xPScannerBarcodeReaderActivity.finish();
        }
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        try {
            final XpscannerCustomBarcodeReaderBinding xpscannerCustomBarcodeReaderBindingFlutterError = FlutterError();
            xpscannerCustomBarcodeReaderBindingFlutterError.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.plugin.xpscanner.XPScannerBarcodeReaderActivity$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 103;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    XPScannerBarcodeReaderActivity.ColorUtilsCompanion(this.ColorUtils, view);
                    if (i4 != 0) {
                        throw null;
                    }
                }
            });
            xpscannerCustomBarcodeReaderBindingFlutterError.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.plugin.xpscanner.XPScannerBarcodeReaderActivity$$ExternalSyntheticLambda1
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 61;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    XPScannerBarcodeReaderActivity.ColorUtilsCompanion(this.IsEnabledMessage, xpscannerCustomBarcodeReaderBindingFlutterError, view);
                    int i5 = FlutterError + 51;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                }
            });
            xpscannerCustomBarcodeReaderBindingFlutterError.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.plugin.xpscanner.XPScannerBarcodeReaderActivity$$ExternalSyntheticLambda2
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessage;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 77;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    Object[] objArr = {this.IsEnabledMessageCompanion, view};
                    XPScannerBarcodeReaderActivity.FlutterError(zzct.ColorUtils(), -1085036082, zzct.ColorUtils(), zzct.ColorUtils(), zzct.ColorUtils(), 1085036084, objArr);
                    int i5 = ColorUtilsCompanion + 115;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                }
            });
            int i2 = ToggleMessageCompanion + 67;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        } catch (Exception unused) {
            setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            finish();
        }
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        try {
            setResult(-1, new Intent().putExtra("actionFeedback", XPScannerActionFeedback.IsEnabledMessageCompanion));
            finish();
            int i2 = ToggleMessageCompanion + 105;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        } catch (Exception unused) {
            setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            finish();
        }
    }

    private final void FlutterError(Bundle p0) {
        int i = 2 % 2;
        try {
            CaptureManager captureManagerColorUtilsCompanion = ColorUtilsCompanion();
            captureManagerColorUtilsCompanion.IsEnabledMessageCompanion(IsEnabledMessageCompanion(), p0);
            captureManagerColorUtilsCompanion.WakelockPlusApiCompanion = false;
            captureManagerColorUtilsCompanion.ToggleMessage = "";
            DecoratedBarcodeView decoratedBarcodeView = captureManagerColorUtilsCompanion.ColorUtilsCompanion;
            decoratedBarcodeView.ColorUtilsCompanion.ColorUtils(decoratedBarcodeView.new WrappedCallback(captureManagerColorUtilsCompanion.IsEnabledMessageCompanion));
            int i2 = ToggleMessageCompanion + 51;
            WakelockPlusApi = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        } catch (Exception unused) {
            setResult(0, new Intent().putExtra("runtimeError", true).putExtra("actionFeedback", XPScannerActionFeedback.ColorUtils));
            finish();
        }
    }

    private final Intent IsEnabledMessageCompanion() {
        int i = 2 % 2;
        try {
            IntentIntegrator intentIntegrator = new IntentIntegrator(this);
            intentIntegrator.setDesiredBarcodeFormats(CollectionsKt.listOf((Object[]) new String[]{IntentIntegrator.CODE_39, IntentIntegrator.ITF}));
            intentIntegrator.setBeepEnabled(false);
            Intent intentCreateScanIntent = intentIntegrator.setOrientationLocked(true).createScanIntent();
            int i2 = WakelockPlusApi + 29;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return intentCreateScanIntent;
        } catch (Exception unused) {
            return new Intent();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) throws Throwable {
        Object[] objArr2;
        int i;
        XPScannerBarcodeReaderActivity xPScannerBarcodeReaderActivity = (XPScannerBarcodeReaderActivity) objArr[0];
        Context context = (Context) objArr[1];
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 53;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
            int iBlue = 872 - Color.blue(0);
            int packedPositionType2 = 35 - ExpandableListView.getPackedPositionType(0L);
            byte[] bArr = $$a;
            Object[] objArr3 = new Object[1];
            a((byte) (-bArr[23]), bArr[15], (byte) (-bArr[18]), objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(packedPositionType, iBlue, packedPositionType2, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 4, true, 16 - ((byte) KeyEvent.getModifierMetaStateMask()), TextUtils.getOffsetAfter("", 0) + 253, new char[]{'\n', 2, 17, 16, 22, 65520, 65483, 16, '\f', 65483, 1, 6, '\f', 15, 1, 11, 65534, '\b', 0, '\f', '\t', 65504}, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b(15 - TextUtils.getOffsetBefore("", 0), false, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 2, 257 - Color.green(0), new char[]{2, 6, 65534, 65534, 5, 65530, '\t', '\f', 65534, 65533, 65515, 65534, 65530, 5, '\r'}, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cIndexOf = (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1);
            int scrollBarSize = 872 - (ViewConfiguration.getScrollBarSize() >> 8);
            int i5 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 34;
            byte b = $$a[15];
            byte b2 = b;
            Object[] objArr6 = new Object[1];
            a(b2, (byte) (b2 | 8), b, objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, scrollBarSize, i5, -1719256914, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i6 = ToggleMessageCompanion + 83;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c = (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                int i8 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 872;
                int mode = 35 - View.MeasureSpec.getMode(0);
                byte[] bArr2 = $$a;
                Object[] objArr7 = new Object[1];
                a((byte) (-bArr2[18]), (byte) (-bArr2[34]), bArr2[8], objArr7);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c, i8, mode, 1224434860, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i9 = ((int[]) objArr8[2])[0];
            int i10 = ((int[]) objArr8[3])[0];
            String[] strArr = (String[]) objArr8[1];
            int i11 = (int) Runtime.getRuntime().totalMemory();
            int i12 = ((((-668488630) + ((~((-806129777) | i11)) * 623)) + (((~i11) | 168953098) * (-623))) + (((~(i11 | 259206927)) | ((~((-896383606) | i11)) | 806129776)) * 623)) - 40182171;
            int i13 = (i12 << 13) ^ i12;
            int i14 = i13 ^ (i13 >>> 17);
            ((int[]) objArr2[0])[0] = i14 ^ (i14 << 5);
            i = 2;
        } else {
            Object[] objArr9 = new Object[1];
            b(((byte) KeyEvent.getModifierMetaStateMask()) + 17, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.nav_app_bar_navigate_up_description).substring(0, 3).length() + 4, TextUtils.lastIndexOf("", '0', 0) + 253, new char[]{65484, 65521, 23, 17, 18, 3, 11, '\b', 65535, 20, 65535, 65484, '\n', 65535, '\f', 5}, objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b(15 - ((byte) KeyEvent.getModifierMetaStateMask()), false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_shift_shortcut_label).substring(0, 6).codePointAt(2) - 102, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 238, new char[]{'\t', 65534, 65535, 3, 65534, 65535, '\b', 14, 3, 14, 19, 65506, 65531, '\r', 2, 65501}, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, xPScannerBarcodeReaderActivity)).intValue();
            try {
                Object[] objArr11 = {-1889110773};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getFadingEdgeLength() >> 16), (ViewConfiguration.getJumpTapTimeout() >> 16) + 1188, 33 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, -40182171, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cIndexOf2 = (char) TextUtils.indexOf("", "", 0, 0);
                    int capsMode = 872 - TextUtils.getCapsMode("", 0, 0);
                    int i15 = 36 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                    byte[] bArr3 = $$a;
                    Object[] objArr13 = new Object[1];
                    a((byte) (-bArr3[18]), (byte) (-bArr3[34]), bArr3[8], objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf2, capsMode, i15, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1090, ImageFormat.getBitsPerPixel(0) + 53), Boolean.TYPE});
                }
                objArr2 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
                    int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 872;
                    int i16 = 36 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a((byte) (-bArr4[18]), (byte) (-bArr4[34]), bArr4[8], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cMakeMeasureSpec, tapTimeout, i16, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr2);
                try {
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, true, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 1, 253 - TextUtils.indexOf("", "", 0), new char[]{'\n', 2, 17, 16, 22, 65520, 65483, 16, '\f', 65483, 1, 6, '\f', 15, 1, 11, 65534, '\b', 0, '\f', '\t', 65504}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, false, 3 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 256, new char[]{2, 6, 65534, 65534, 5, 65530, '\t', '\f', 65534, 65533, 65515, 65534, 65530, 5, '\r'}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                        int iCombineMeasuredStates = 872 - View.combineMeasuredStates(0, 0);
                        int iMakeMeasureSpec = 35 - View.MeasureSpec.makeMeasureSpec(0, 0);
                        byte b3 = $$a[15];
                        byte b4 = b3;
                        Object[] objArr17 = new Object[1];
                        a(b4, (byte) (b4 | 8), b3, objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(modifierMetaStateMask, iCombineMeasuredStates, iMakeMeasureSpec, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cIndexOf3 = (char) TextUtils.indexOf("", "", 0);
                        int iBlue2 = Color.blue(0) + 872;
                        int iIndexOf = 34 - TextUtils.indexOf((CharSequence) "", '0');
                        byte[] bArr5 = $$a;
                        Object[] objArr18 = new Object[1];
                        a((byte) (-bArr5[23]), bArr5[15], (byte) (-bArr5[18]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf3, iBlue2, iIndexOf, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i17 = ToggleMessageCompanion + 13;
                    WakelockPlusApi = i17 % 128;
                    i = 2;
                    int i18 = i17 % 2;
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
        int i19 = ((int[]) objArr2[3])[0];
        int i20 = ((int[]) objArr2[i])[0];
        if (i20 == i19) {
            int i21 = WakelockPlusApi + 63;
            ToggleMessageCompanion = i21 % 128;
            int i22 = i21 % i;
            Object[] objArr19 = new Object[4];
            objArr19[0] = new int[1];
            objArr19[i] = new int[]{i};
            objArr19[3] = new int[]{i};
            int i23 = ((int[]) objArr2[0])[0];
            int i24 = ((int[]) objArr2[i])[0];
            int i25 = ((int[]) objArr2[3])[0];
            objArr19[1] = (String[]) objArr2[1];
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i26 = i23 + (((~((-490428263) | iMaxMemory)) | 983483768) * 398) + 97051408 + (((~((~iMaxMemory) | (-490428263))) | 983483768) * 398);
            int i27 = (i26 << 13) ^ i26;
            int i28 = i27 ^ (i27 >>> 17);
            ((int[]) objArr19[0])[0] = i28 ^ (i28 << 5);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr2 = (String[]) objArr2[1];
        if (strArr2 != null) {
            int i29 = ToggleMessageCompanion + 123;
            WakelockPlusApi = i29 % 128;
            for (int i30 = i29 % 2 == 0 ? 1 : 0; i30 < strArr2.length; i30++) {
                arrayList.add(strArr2[i30]);
            }
        }
        int[] iArr = new int[i20];
        int i31 = i20 - 1;
        iArr[i31] = 1;
        Toast.makeText((Context) null, iArr[((i20 * i31) % 2) - 1], 1).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i32 = ((int[]) objArr2[0])[0];
        int i33 = ((int[]) objArr2[2])[0];
        int i34 = ((int[]) objArr2[3])[0];
        String[] strArr3 = (String[]) objArr2[1];
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        int i35 = ~iUptimeMillis;
        int i36 = (-804033180) + (((~((-81882113) | i35)) | (~(770010496 | iUptimeMillis))) * 520);
        int i37 = ~((-770010497) | i35);
        int i38 = ~(iUptimeMillis | 385580036);
        int i39 = i32 + i36 + ((i37 | i38) * (-1040)) + ((i38 | (~(i35 | (-385580037))) | 688128384) * 520);
        int i40 = (i39 << 13) ^ i39;
        int i41 = i40 ^ (i40 >>> 17);
        ((int[]) objArr20[0])[0] = i41 ^ (i41 << 5);
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        XPScannerBarcodeReaderActivity xPScannerBarcodeReaderActivity = (XPScannerBarcodeReaderActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(xPScannerBarcodeReaderActivity, view);
        int i4 = ToggleMessageCompanion + 31;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        XPScannerBarcodeReaderActivity xPScannerBarcodeReaderActivity = (XPScannerBarcodeReaderActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = WakelockPlusApi + 99;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    static void IsEnabledMessage() {
        ColorUtils = -1358414378;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        int iColorUtils = CompletableHide.ColorUtils();
        FlutterError(zzct.ColorUtils(), 771843095, CompletableHide.ColorUtils(), zzct.ColorUtils(), iColorUtils, -771843092, new Object[]{this, context});
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int iColorUtils = CompletableHide.ColorUtils();
        FlutterError((-99771505) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_bottom_sheet_collapse_description).substring(4, 5).length(), 516659418, zzct.ColorUtils(), CompletableHide.ColorUtils(), iColorUtils, -516659417, new Object[]{this});
    }

    private static final void IsEnabledMessage(XPScannerBarcodeReaderActivity xPScannerBarcodeReaderActivity) {
        int iColorUtils = zzct.ColorUtils();
        FlutterError(zzct.ColorUtils(), -1090557244, zzct.ColorUtils(), zzct.ColorUtils(), iColorUtils, 1090557244, new Object[]{xPScannerBarcodeReaderActivity});
    }

    private static /* synthetic */ void FlutterError(XPScannerBarcodeReaderActivity xPScannerBarcodeReaderActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                FlutterError(xPScannerBarcodeReaderActivity);
                Callback.onClick_exit();
            } else {
                FlutterError(xPScannerBarcodeReaderActivity);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void IsEnabledMessage(XPScannerBarcodeReaderActivity xPScannerBarcodeReaderActivity, XpscannerCustomBarcodeReaderBinding xpscannerCustomBarcodeReaderBinding, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessage(xPScannerBarcodeReaderActivity, xpscannerCustomBarcodeReaderBinding);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            IsEnabledMessage(xPScannerBarcodeReaderActivity, xpscannerCustomBarcodeReaderBinding);
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 23;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtils(XPScannerBarcodeReaderActivity xPScannerBarcodeReaderActivity, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            int iColorUtils = zzct.ColorUtils();
            FlutterError(zzct.ColorUtils(), -1090557244, zzct.ColorUtils(), zzct.ColorUtils(), iColorUtils, 1090557244, new Object[]{xPScannerBarcodeReaderActivity});
            Callback.onClick_exit();
            int i4 = ToggleMessageCompanion + 29;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final ActivityXpscannerBarcodeReaderBinding ColorUtils() {
        Object[] objArr = {this};
        return (ActivityXpscannerBarcodeReaderBinding) FlutterError(CompletableHide.ColorUtils(), -450725157, CompletableHide.ColorUtils(), zzct.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1543673235, 450725161, objArr);
    }

    static {
        WakelockPlusApiCompanion = 1;
        IsEnabledMessage();
        INSTANCE = new Companion(null);
        int i = ToggleMessage + 99;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 41 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(XPScannerBarcodeReaderActivity xPScannerBarcodeReaderActivity, View view) {
        int iColorUtils = zzct.ColorUtils();
        FlutterError(zzct.ColorUtils(), -1085036082, zzct.ColorUtils(), zzct.ColorUtils(), iColorUtils, 1085036084, new Object[]{xPScannerBarcodeReaderActivity, view});
    }

    public static /* synthetic */ void ColorUtilsCompanion(XPScannerBarcodeReaderActivity xPScannerBarcodeReaderActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(xPScannerBarcodeReaderActivity, view);
        int i4 = WakelockPlusApi + 117;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 85 / 0;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(XPScannerBarcodeReaderActivity xPScannerBarcodeReaderActivity, XpscannerCustomBarcodeReaderBinding xpscannerCustomBarcodeReaderBinding, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(xPScannerBarcodeReaderActivity, xpscannerCustomBarcodeReaderBinding, view);
        int i4 = ToggleMessageCompanion + 109;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
