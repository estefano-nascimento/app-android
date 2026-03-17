package br.com.xpinc.financecomponenents.success.base;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptState;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import br.com.xpinc.mobile.soma.sheetaction.ActionViewData;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanioncodec2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003J#\u0010\n\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\n\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0013H&¢\u0006\u0004\b\n\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u001a\u001a\u00020\u00198\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/base/BaseCollapsedReceiptActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "finish", "IsEnabledMessageCompanion", "T", "Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;", "(Lbr/com/xpinc/mobile/soma/sheetaction/ActionViewData;)V", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;", "", "p1", "IsEnabledMessage", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;I)V", "", "(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;Z)V", "Lbr/com/xpinc/financecomponenents/success/base/BaseCollapsedReceiptViewModel;", "FlutterError", "()Lbr/com/xpinc/financecomponenents/success/base/BaseCollapsedReceiptViewModel;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "navigator", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "getNavigator", "()Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "setNavigator", "(Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseCollapsedReceiptActivity extends BaseMvvmActivity {

    @Inject
    public Navigator navigator;
    private static final byte[] $$j = {123, -7, -104, -62};
    private static final int $$k = 120;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$d = {56, -5, -109, 120, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$e = 67;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    private static char[] FlutterError = {37372, 37259, 37361, 37263, 37258, 37364, 37323, 37262, 37358, 37252, 37249, 37360, 37256, 37342, 37257, 37374, 37366, 37261, 37359, 37367, 37251, 37362, 37333, 37365};
    private static int ColorUtilsCompanion = -1799253987;
    private static boolean IsEnabledMessage = true;
    private static boolean ColorUtils = true;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$l(short r5, byte r6, int r7) {
        /*
            int r6 = r6 * 3
            int r6 = 1 - r6
            int r5 = r5 * 2
            int r5 = 117 - r5
            byte[] r0 = br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptActivity.$$j
            int r7 = r7 * 3
            int r7 = 4 - r7
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L16
            r4 = r6
            r3 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r5
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L24:
            r4 = r0[r7]
        L26:
            int r7 = r7 + 1
            int r4 = -r4
            int r5 = r5 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptActivity.$$l(short, byte, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(byte r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptActivity.$$d
            int r8 = r8 * 3
            int r8 = 36 - r8
            int r1 = 25 - r6
            int r7 = r7 * 3
            int r7 = 73 - r7
            byte[] r1 = new byte[r1]
            int r6 = 24 - r6
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r8
            r4 = r2
            goto L2e
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r6) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L24:
            int r8 = r8 + 1
            int r3 = r3 + 1
            r4 = r0[r8]
            r5 = r3
            r3 = r8
            r8 = r4
            r4 = r5
        L2e:
            int r7 = r7 + r8
            r8 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptActivity.c(byte, byte, int, java.lang.Object[]):void");
    }

    public abstract BaseCollapsedReceiptViewModel FlutterError();

    public abstract void IsEnabledMessage(ReceiptVO p0, int p1);

    public abstract void IsEnabledMessageCompanion(ReceiptVO p0, boolean p1);

    public final Navigator getNavigator() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 53;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return navigator;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 67;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.app.Activity
    public void finish() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            super.finish();
            overridePendingTransition(R.anim.FlutterError, R.anim.ColorUtilsCompanion);
            int i3 = IsEnabledMessageCompanion + 113;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        super.finish();
        overridePendingTransition(R.anim.FlutterError, R.anim.ColorUtilsCompanion);
        throw null;
    }

    private void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        FlutterError().ToggleMessageCompanion().observe(this, new BaseCollapsedReceiptActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.financecomponenents.success.base.BaseCollapsedReceiptActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 93;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = BaseCollapsedReceiptActivity.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (BaseCollapsedReceiptState) obj);
                int i5 = ColorUtilsCompanion + 31;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        }));
        int i2 = IsEnabledMessageCompanion + 119;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit FlutterError(BaseCollapsedReceiptActivity baseCollapsedReceiptActivity, BaseCollapsedReceiptState baseCollapsedReceiptState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(baseCollapsedReceiptActivity, "");
        if (baseCollapsedReceiptState instanceof BaseCollapsedReceiptState.PopulateView) {
            int i2 = ToggleMessage + 69;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            BaseCollapsedReceiptState.PopulateView populateView = (BaseCollapsedReceiptState.PopulateView) baseCollapsedReceiptState;
            baseCollapsedReceiptActivity.IsEnabledMessage(populateView.IsEnabledMessageCompanion(), populateView.FlutterError());
        } else if (baseCollapsedReceiptState instanceof BaseCollapsedReceiptState.OpenReceipt) {
            int i4 = IsEnabledMessageCompanion + 57;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            BaseCollapsedReceiptState.OpenReceipt openReceipt = (BaseCollapsedReceiptState.OpenReceipt) baseCollapsedReceiptState;
            baseCollapsedReceiptActivity.IsEnabledMessageCompanion(openReceipt.IsEnabledMessageCompanion(), openReceipt.ColorUtils());
        } else {
            if (!(baseCollapsedReceiptState instanceof BaseCollapsedReceiptState.ExecuteCallToAction)) {
                throw new NoWhenBranchMatchedException();
            }
            int i6 = ToggleMessage + 73;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            baseCollapsedReceiptActivity.IsEnabledMessageCompanion(((BaseCollapsedReceiptState.ExecuteCallToAction) baseCollapsedReceiptState).FlutterError());
        }
        return Unit.INSTANCE;
    }

    private static void d(byte[] bArr, int[] iArr, int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2;
        int i3 = 2 % 2;
        WakelockPlusApiCompanioncodec2 wakelockPlusApiCompanioncodec2 = new WakelockPlusApiCompanioncodec2();
        char[] cArr2 = FlutterError;
        if (cArr2 != null) {
            int i4 = $11 + 3;
            $10 = i4 % 128;
            int i5 = i4 % 2;
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            for (int i6 = 0; i6 < length; i6++) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i6])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(1327456273);
                    if (objColorUtils == null) {
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (37382 - Drawable.resolveOpacity(0, 0)), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 2474, TextUtils.getOffsetBefore("", 0) + 42, -1263731243, false, TtmlNode.TAG_P, new Class[]{Integer.TYPE});
                    }
                    cArr3[i6] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr3;
        }
        try {
            Object[] objArr3 = {Integer.valueOf(ColorUtilsCompanion)};
            Object objColorUtils2 = ICustomTabsService.ColorUtils(-753343651);
            if (objColorUtils2 == null) {
                byte b = (byte) 0;
                byte b2 = b;
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (1429 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), 574 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 29 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 682327705, false, $$l(b, b2, b2), new Class[]{Integer.TYPE});
            }
            int iIntValue = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
            int i7 = 46848;
            if (ColorUtils) {
                int i8 = $10 + 59;
                $11 = i8 % 128;
                int i9 = i8 % 2;
                wakelockPlusApiCompanioncodec2.IsEnabledMessage = bArr.length;
                char[] cArr4 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
                while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                    int i10 = $11 + 79;
                    $10 = i10 % 128;
                    int i11 = i10 % 2;
                    cArr4[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[bArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] + i] - iIntValue);
                    Object[] objArr4 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(278207165);
                    if (objColorUtils3 == null) {
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (46848 - Drawable.resolveOpacity(0, 0)), 74 - View.combineMeasuredStates(0, 0), View.MeasureSpec.getMode(0) + 30, -349796487, false, "y", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils3).invoke(null, objArr4);
                }
                objArr[0] = new String(cArr4);
                return;
            }
            if (!IsEnabledMessage) {
                wakelockPlusApiCompanioncodec2.IsEnabledMessage = iArr.length;
                char[] cArr5 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
                while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                    int i12 = $10 + 31;
                    $11 = i12 % 128;
                    if (i12 % 2 == 0) {
                        cArr5[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[iArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage % 1) % wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] % i] / iIntValue);
                        i2 = wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion % 0;
                    } else {
                        cArr5[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[iArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                        i2 = wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion + 1;
                    }
                    wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = i2;
                }
                objArr[0] = new String(cArr5);
                return;
            }
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = cArr.length;
            char[] cArr6 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[cArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                Object[] objArr5 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (View.MeasureSpec.makeMeasureSpec(0, 0) + i7), View.MeasureSpec.getMode(0) + 74, KeyEvent.keyCodeFromString("") + 30, -349796487, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
                i7 = 46848;
            }
            String str = new String(cArr6);
            int i13 = $10 + 73;
            $11 = i13 % 128;
            if (i13 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            objArr[0] = str;
        } catch (Throwable th2) {
            Throwable cause2 = th2.getCause();
            if (cause2 == null) {
                throw th2;
            }
            throw cause2;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 1);
            int iMyPid = 872 - (Process.myPid() >> 22);
            int maxKeyCode = 35 - (KeyEvent.getMaxKeyCode() >> 16);
            byte[] bArr = $$d;
            byte b = bArr[15];
            Object[] objArr2 = new Object[1];
            c(b, b, (byte) (-bArr[34]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel, iMyPid, maxKeyCode, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        d(new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, 127 - (ViewConfiguration.getJumpTapTimeout() >> 16), null, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        d(new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_delete_shortcut_label).substring(0, 6).codePointAt(2) + 19, null, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char packedPositionChild = (char) (ExpandableListView.getPackedPositionChild(0L) + 1);
            int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 872;
            int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 36;
            byte[] bArr2 = $$d;
            Object[] objArr5 = new Object[1];
            c((byte) (-bArr2[23]), (byte) (-bArr2[18]), bArr2[22], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionChild, packedPositionType, modifierMetaStateMask, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cRed = (char) Color.red(0);
                int trimmedLength = TextUtils.getTrimmedLength("") + 872;
                int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 35;
                byte[] bArr3 = $$d;
                Object[] objArr6 = new Object[1];
                c(bArr3[24], bArr3[8], bArr3[15], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cRed, trimmedLength, iResolveSizeAndState, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i2 = ((int[]) objArr7[2])[0];
            int i3 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int ringerMode = ((AudioManager) ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getSystemService(MimeTypes.BASE_TYPE_AUDIO)).getRingerMode();
            int i4 = (-973151728) + (((~(ringerMode | 590015575)) | (-565574958)) * (-668)) + ((590015575 | (~((-565574958) | ringerMode))) * 1336) + ((ringerMode | (-9769257)) * 668) + 594167249;
            int i5 = (i4 << 13) ^ i4;
            int i6 = i5 ^ (i5 >>> 17);
            ((int[]) objArr[0])[0] = i6 ^ (i6 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            d(new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, 127 - (ViewConfiguration.getDoubleTapTimeout() >> 16), null, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            d(new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, 126 - TextUtils.indexOf((CharSequence) "", '0', 0), null, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-814943653};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), KeyEvent.keyCodeFromString("") + 1188, ExpandableListView.getPackedPositionChild(0L) + 34, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 594167249, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cRed2 = (char) Color.red(0);
                    int bitsPerPixel2 = 871 - ImageFormat.getBitsPerPixel(0);
                    int packedPositionType2 = ExpandableListView.getPackedPositionType(0L) + 35;
                    byte[] bArr4 = $$d;
                    Object[] objArr12 = new Object[1];
                    c(bArr4[24], bArr4[8], bArr4[15], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cRed2, bitsPerPixel2, packedPositionType2, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), (-16776126) - Color.rgb(0, 0, 0), TextUtils.indexOf("", "", 0, 0) + 52), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
                    int iResolveOpacity = 872 - Drawable.resolveOpacity(0, 0);
                    int iMyTid = (Process.myTid() >> 22) + 35;
                    byte[] bArr5 = $$d;
                    Object[] objArr14 = new Object[1];
                    c(bArr5[24], bArr5[8], bArr5[15], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup, iResolveOpacity, iMyTid, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    d(new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_no_selection_description).substring(0, 1).codePointAt(0) + 49, null, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    d(new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 92, null, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
                        int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 872;
                        int iLastIndexOf = 34 - TextUtils.lastIndexOf("", '0', 0);
                        byte[] bArr6 = $$d;
                        Object[] objArr17 = new Object[1];
                        c((byte) (-bArr6[23]), (byte) (-bArr6[18]), bArr6[22], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity, maximumFlingVelocity, iLastIndexOf, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                        int packedPositionChild2 = ExpandableListView.getPackedPositionChild(0L) + 873;
                        int iRed = Color.red(0) + 35;
                        byte[] bArr7 = $$d;
                        byte b2 = bArr7[15];
                        Object[] objArr18 = new Object[1];
                        c(b2, b2, (byte) (-bArr7[34]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(doubleTapTimeout, packedPositionChild2, iRed, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
                    c = 3;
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
        int i7 = ((int[]) objArr[c])[0];
        int i8 = ((int[]) objArr[2])[0];
        if (i8 != i7) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    int i9 = IsEnabledMessageCompanion + 53;
                    ToggleMessage = i9 % 128;
                    int i10 = i9 % 2;
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i8));
        }
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i11 = ((int[]) objArr[0])[0];
        int i12 = ((int[]) objArr[2])[0];
        int i13 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int i14 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().screenWidthDp;
        int i15 = ~i14;
        int i16 = i11 + (-590304872) + ((i14 | 974835714) * 988) + (((~(1056693387 | i15)) | android.R.string.PERSOSUBSTATE_RUIM_HRPD_PUK_SUCCESS) * (-1976)) + (((~(i14 | (-98897146))) | 974835714 | (~(98897145 | i15))) * 988);
        int i17 = (i16 << 13) ^ i16;
        int i18 = i17 ^ (i17 >>> 17);
        ((int[]) objArr19[0])[0] = i18 ^ (i18 << 5);
        int i19 = ToggleMessage + 19;
        IsEnabledMessageCompanion = i19 % 128;
        int i20 = i19 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onPause() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onResume() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = IsEnabledMessageCompanion + 3;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setNavigator(Navigator navigator) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(navigator, "");
        this.navigator = navigator;
        int i4 = ToggleMessage + 43;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public <T> void IsEnabledMessageCompanion(ActionViewData<T> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 103;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(BaseCollapsedReceiptActivity baseCollapsedReceiptActivity, BaseCollapsedReceiptState baseCollapsedReceiptState) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(baseCollapsedReceiptActivity, baseCollapsedReceiptState);
        int i4 = ToggleMessage + 37;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitFlutterError;
        }
        throw null;
    }
}
