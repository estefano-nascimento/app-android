package br.com.xpinc.credit.rotativeloan.presentation.home.info;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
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
import br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanHomeInfoBinding;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeInfoVO;
import br.com.xpinc.credit.rotativeloan.presentation.home.info.adapter.RotativeLoanHomeInfoAdapter;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.xpinc.soma.progress.R;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import io.ktor.http.ParametersKt;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;
import o._CREATION;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\u00108CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/info/RotativeLoanHomeInfoActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "WakelockPlusApi", "ToggleMessageCompanion", "IsEnabledMessage", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanHomeInfoBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanHomeInfoBinding;", "FlutterError", "Lbr/com/xpinc/credit/rotativeloan/presentation/home/info/adapter/RotativeLoanHomeInfoAdapter;", "IsEnabledMessageCompanion", "Lkotlin/Lazy;", "()Lbr/com/xpinc/credit/rotativeloan/presentation/home/info/adapter/RotativeLoanHomeInfoAdapter;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanHomeInfoActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static char[] FlutterError;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ActivityRotativeLoanHomeInfoBinding FlutterError;
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.credit.rotativeloan.presentation.home.info.RotativeLoanHomeInfoActivity$$ExternalSyntheticLambda2
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 37;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                RotativeLoanHomeInfoActivity.ColorUtilsCompanion();
                throw null;
            }
            RotativeLoanHomeInfoAdapter rotativeLoanHomeInfoAdapterColorUtilsCompanion = RotativeLoanHomeInfoActivity.ColorUtilsCompanion();
            int i3 = IsEnabledMessage + 115;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 58 / 0;
            }
            return rotativeLoanHomeInfoAdapterColorUtilsCompanion;
        }
    });
    private static final byte[] $$c = {Ascii.FF, -32, 38, -108};
    private static final int $$d = 90;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {53, ByteSourceJsonBootstrapper.UTF8_BOM_3, -124, 74, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 205;
    private static int ToggleMessage = 1;
    private static int IsEnabledMessage = 0;
    private static int ColorUtils = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r5, int r6, byte r7) {
        /*
            byte[] r0 = br.com.xpinc.credit.rotativeloan.presentation.home.info.RotativeLoanHomeInfoActivity.$$c
            int r5 = r5 * 4
            int r1 = 1 - r5
            int r7 = 106 - r7
            int r6 = r6 * 3
            int r6 = r6 + 4
            byte[] r1 = new byte[r1]
            r2 = 0
            int r5 = 0 - r5
            if (r0 != 0) goto L17
            r4 = r5
            r7 = r6
            r3 = r2
            goto L27
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r5) goto L23
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L23:
            int r3 = r3 + 1
            r4 = r0[r6]
        L27:
            int r4 = -r4
            int r6 = r6 + 1
            int r7 = r7 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.home.info.RotativeLoanHomeInfoActivity.$$e(byte, int, byte):java.lang.String");
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i3;
        int i8 = (~(i7 | i5)) | i2;
        int i9 = (~(i7 | (~i5))) | (~((~i2) | i7)) | (~(i2 | i3 | i5));
        int i10 = ~(i5 | i2);
        int i11 = i2 + i3 + i + ((-813770285) * i4) + (135932771 * i6);
        int i12 = i11 * i11;
        int i13 = (526900465 * i2) + 74317824 + ((-1745228167) * i3) + ((-249289968) * i8) + (2022838664 * i9) + ((-2022838664) * i10) + (277610496 * i) + (1331953664 * i4) + ((-366739456) * i6) + ((-1308753920) * i12);
        int i14 = (i2 * 1149714451) + 247108311 + (i3 * 1149714091) + (i8 * (-720)) + (i9 * SpaySdk.ERROR_SPAY_APP_INTEGRITY_CHECK_FAIL) + (i10 * SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS) + (i * 1149713731) + (i4 * 1918847289) + (i6 * (-2006650391)) + (i12 * 460980224);
        int i15 = i13 + (i14 * i14 * (-1418592256));
        return i15 != 1 ? i15 != 2 ? ColorUtils(objArr) : FlutterError(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r7, byte r8, int r9, java.lang.Object[] r10) {
        /*
            int r8 = r8 * 3
            int r8 = 37 - r8
            byte[] r0 = br.com.xpinc.credit.rotativeloan.presentation.home.info.RotativeLoanHomeInfoActivity.$$a
            int r9 = r9 * 3
            int r9 = 73 - r9
            int r7 = r7 + 10
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r9
            r4 = r2
            r9 = r8
            goto L2d
        L15:
            r3 = r2
        L16:
            r6 = r9
            r9 = r8
            r8 = r6
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L28
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L28:
            r3 = r0[r9]
            r6 = r9
            r9 = r8
            r8 = r6
        L2d:
            int r8 = r8 + 1
            int r9 = r9 + r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.home.info.RotativeLoanHomeInfoActivity.a(int, byte, int, java.lang.Object[]):void");
    }

    /* JADX INFO: renamed from: br.com.xpinc.credit.rotativeloan.presentation.home.info.RotativeLoanHomeInfoActivity$Companion_, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/home/info/RotativeLoanHomeInfoActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeInfoVO;", "p1", "Landroid/content/Intent;", "ColorUtilsCompanion", "(Landroid/content/Context;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeInfoVO;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static Intent ColorUtilsCompanion(Context p0, RotativeLoanHomeInfoVO p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intent = new Intent(p0, (Class<?>) RotativeLoanHomeInfoActivity.class);
            intent.putExtra("resumeInfo", p1);
            int i2 = IsEnabledMessageCompanion + 9;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 81 / 0;
            }
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final RotativeLoanHomeInfoAdapter ColorUtils() {
        int i = 2 % 2;
        RotativeLoanHomeInfoAdapter rotativeLoanHomeInfoAdapter = new RotativeLoanHomeInfoAdapter();
        int i2 = IsEnabledMessage + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanHomeInfoAdapter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final RotativeLoanHomeInfoAdapter IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanHomeInfoAdapter rotativeLoanHomeInfoAdapter = (RotativeLoanHomeInfoAdapter) this.IsEnabledMessageCompanion.getValue();
        int i4 = ColorUtils + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanHomeInfoAdapter;
    }

    private static void b(boolean z, int[] iArr, byte[] bArr, Object[] objArr) throws Throwable {
        int i = 2 % 2;
        _CREATION _creation = new _CREATION();
        int i2 = 0;
        int i3 = iArr[0];
        int i4 = iArr[1];
        int i5 = iArr[2];
        int i6 = iArr[3];
        char[] cArr = FlutterError;
        long j = 0;
        int i7 = 65428;
        if (cArr != null) {
            int i8 = $11 + 13;
            $10 = i8 % 128;
            int i9 = i8 % 2;
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i10 = 0;
            while (i10 < length) {
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i2] = Integer.valueOf(cArr[i10]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(515509154);
                    if (objColorUtils == null) {
                        char cResolveSize = (char) (View.resolveSize(i2, i2) + i7);
                        int iResolveSizeAndState = View.resolveSizeAndState(i2, i2, i2) + 3080;
                        int packedPositionType = 40 - ExpandableListView.getPackedPositionType(j);
                        byte b = (byte) i2;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cResolveSize, iResolveSizeAndState, packedPositionType, -452356506, false, $$e(b, b2, (byte) (b2 + 2)), new Class[]{Integer.TYPE});
                    }
                    cArr2[i10] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i10++;
                    i2 = 0;
                    j = 0;
                    i7 = 65428;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        }
        char[] cArr3 = new char[i4];
        System.arraycopy(cArr, i3, cArr3, 0, i4);
        if (bArr != null) {
            char[] cArr4 = new char[i4];
            _creation.FlutterError = 0;
            char c = 0;
            while (_creation.FlutterError < i4) {
                if (bArr[_creation.FlutterError] == 1) {
                    int i11 = $10 + 105;
                    $11 = i11 % 128;
                    if (i11 % 2 == 0) {
                        int i12 = _creation.FlutterError;
                        Object[] objArr3 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c)};
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(-1316338894);
                        if (objColorUtils2 == null) {
                            byte b3 = (byte) 0;
                            byte b4 = b3;
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (Process.getGidForName("") + 1), 981 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 47 - TextUtils.lastIndexOf("", '0'), 1245306614, false, $$e(b3, b4, (byte) (b4 + 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                        }
                        cArr4[i12] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                        int i13 = 77 / 0;
                    } else {
                        int i14 = _creation.FlutterError;
                        Object[] objArr4 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c)};
                        Object objColorUtils3 = ICustomTabsService.ColorUtils(-1316338894);
                        if (objColorUtils3 == null) {
                            byte b5 = (byte) 0;
                            byte b6 = b5;
                            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), ImageFormat.getBitsPerPixel(0) + 982, (KeyEvent.getMaxKeyCode() >> 16) + 48, 1245306614, false, $$e(b5, b6, (byte) (b6 + 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                        }
                        cArr4[i14] = ((Character) ((Method) objColorUtils3).invoke(null, objArr4)).charValue();
                    }
                } else {
                    int i15 = _creation.FlutterError;
                    Object[] objArr5 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c)};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(1757979146);
                    if (objColorUtils4 == null) {
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getPressedStateDuration() >> 16), 220 - Drawable.resolveOpacity(0, 0), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 28, -1820639282, false, "f", new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i15] = ((Character) ((Method) objColorUtils4).invoke(null, objArr5)).charValue();
                }
                c = cArr4[_creation.FlutterError];
                Object[] objArr6 = {_creation, _creation};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(-1513402235);
                if (objColorUtils5 == null) {
                    byte b7 = (byte) 0;
                    byte b8 = b7;
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) (65428 - TextUtils.indexOf("", "")), TextUtils.indexOf("", "", 0) + 3080, 40 - (ViewConfiguration.getEdgeSlop() >> 16), 1584975169, false, $$e(b7, b8, b8), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils5).invoke(null, objArr6);
            }
            cArr3 = cArr4;
        }
        if (i6 > 0) {
            char[] cArr5 = new char[i4];
            System.arraycopy(cArr3, 0, cArr5, 0, i4);
            int i16 = i4 - i6;
            System.arraycopy(cArr5, 0, cArr3, i16, i6);
            System.arraycopy(cArr5, i6, cArr3, 0, i16);
        }
        if (z) {
            int i17 = $10 + 35;
            $11 = i17 % 128;
            int i18 = i17 % 2;
            char[] cArr6 = new char[i4];
            int i19 = 0;
            while (true) {
                _creation.FlutterError = i19;
                if (_creation.FlutterError >= i4) {
                    break;
                }
                int i20 = $10 + 63;
                $11 = i20 % 128;
                int i21 = i20 % 2;
                cArr6[_creation.FlutterError] = cArr3[(i4 - _creation.FlutterError) - 1];
                i19 = _creation.FlutterError + 1;
            }
            cArr3 = cArr6;
        }
        if (i5 > 0) {
            int i22 = 0;
            while (true) {
                _creation.FlutterError = i22;
                if (_creation.FlutterError >= i4) {
                    break;
                }
                int i23 = $10 + 109;
                $11 = i23 % 128;
                int i24 = i23 % 2;
                cArr3[_creation.FlutterError] = (char) (cArr3[_creation.FlutterError] - iArr[2]);
                i22 = _creation.FlutterError + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        super.onCreate(p0);
        ActivityRotativeLoanHomeInfoBinding activityRotativeLoanHomeInfoBindingColorUtilsCompanion = ActivityRotativeLoanHomeInfoBinding.ColorUtilsCompanion(getLayoutInflater());
        this.FlutterError = activityRotativeLoanHomeInfoBindingColorUtilsCompanion;
        if (activityRotativeLoanHomeInfoBindingColorUtilsCompanion == null) {
            int i2 = ColorUtils + 101;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanHomeInfoBindingColorUtilsCompanion = null;
        }
        setContentView(activityRotativeLoanHomeInfoBindingColorUtilsCompanion.ColorUtilsCompanion());
        WakelockPlusApi();
        ToggleMessageCompanion();
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        int i4 = 0;
        if (objColorUtils == null) {
            char windowTouchSlop = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
            int iCombineMeasuredStates = 872 - View.combineMeasuredStates(0, 0);
            int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 35;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[23]), (byte) (-bArr[34]), bArr[15], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(windowTouchSlop, iCombineMeasuredStates, fadingEdgeLength, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(false, new int[]{0, 22, 0, 6}, new byte[]{1, 0, 1, 1, 0, 0, 0, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 1, 0, 0, 1, 1}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(false, new int[]{22, 15, 63, 0}, new byte[]{0, 1, 1, 1, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 0}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cIndexOf = (char) TextUtils.indexOf("", "");
            int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 872;
            int iArgb = 35 - Color.argb(0, 0, 0, 0);
            Object[] objArr5 = new Object[1];
            a(r15[15], r15[22], (byte) (-$$a[18]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, jumpTapTimeout, iArgb, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char fadingEdgeLength2 = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
                int iLastIndexOf = 871 - TextUtils.lastIndexOf("", '0', 0, 0);
                int i5 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 34;
                Object[] objArr6 = new Object[1];
                a((byte) (-$$a[18]), r3[15], r3[8], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(fadingEdgeLength2, iLastIndexOf, i5, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            int i8 = ~iUptimeMillis;
            int i9 = 1657320324 + (((~((-523467203) | i8)) | (-632123331)) * (-865)) + ((~(iUptimeMillis | 523467202)) * 865) + (((~((-632123331) | i8)) | (~(i8 | 523467202))) * 865) + 1670118148;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
            c = 2;
        } else {
            Object[] objArr8 = new Object[1];
            b(false, new int[]{37, 16, 171, 0}, new byte[]{1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 0, 1, 1, 0}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(false, new int[]{53, 16, 35, 0}, new byte[]{0, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1, 0, 1, 1}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {842331121};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), View.combineMeasuredStates(0, 0) + 1188, 34 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1670118148, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char mode = (char) View.MeasureSpec.getMode(0);
                    int iIndexOf = 871 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                    int iResolveSizeAndState = 35 - View.resolveSizeAndState(0, 0, 0);
                    Object[] objArr12 = new Object[1];
                    a((byte) (-$$a[18]), r15[15], r15[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(mode, iIndexOf, iResolveSizeAndState, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 1090 - ((Process.getThreadPriority(0) + 20) >> 6), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 51), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
                    int maxKeyCode = 872 - (KeyEvent.getMaxKeyCode() >> 16);
                    int i12 = 36 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    Object[] objArr13 = new Object[1];
                    a((byte) (-$$a[18]), r5[15], r5[8], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cNormalizeMetaState, maxKeyCode, i12, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(false, new int[]{0, 22, 0, 6}, new byte[]{1, 0, 1, 1, 0, 0, 0, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 1, 0, 0, 1, 1}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(false, new int[]{22, 15, 63, 0}, new byte[]{0, 1, 1, 1, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 0}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char capsMode = (char) TextUtils.getCapsMode("", 0, 0);
                        int iIndexOf2 = TextUtils.indexOf((CharSequence) "", '0') + 873;
                        int keyRepeatTimeout = 35 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                        Object[] objArr16 = new Object[1];
                        a(r7[15], r7[22], (byte) (-$$a[18]), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(capsMode, iIndexOf2, keyRepeatTimeout, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
                        int iResolveSize = View.resolveSize(0, 0) + 872;
                        int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 35;
                        byte[] bArr2 = $$a;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-bArr2[23]), (byte) (-bArr2[34]), bArr2[15], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSizeAndState, iResolveSize, keyRepeatDelay, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i13 = IsEnabledMessage + 1;
                    ColorUtils = i13 % 128;
                    c = 2;
                    int i14 = i13 % 2;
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
        if (((int[]) objArr[c])[0] == ((int[]) objArr[3])[0]) {
            Object[] objArr18 = new Object[4];
            objArr18[0] = new int[1];
            objArr18[c] = new int[]{i};
            objArr18[3] = new int[]{i};
            int i15 = ((int[]) objArr[0])[0];
            int i16 = ((int[]) objArr[c])[0];
            int i17 = ((int[]) objArr[3])[0];
            objArr18[1] = (String[]) objArr[1];
            int i18 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().navigationHidden;
            int i19 = i15 + ((((-1753217846) + (((~((-83945866) | i18)) | (~(1071644667 | i18))) * 69)) + (((~(i18 | 629996539)) | ((~((-525593994) | i18)) | 441648128)) * (-69))) - 977209158);
            int i20 = (i19 << 13) ^ i19;
            int i21 = i20 ^ (i20 >>> 17);
            ((int[]) objArr18[0])[0] = i21 ^ (i21 << 5);
            IsEnabledMessage();
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr2 = (String[]) objArr[1];
        if (strArr2 != null) {
            while (i4 < strArr2.length) {
                int i22 = IsEnabledMessage + 21;
                ColorUtils = i22 % 128;
                if (i22 % 2 == 0) {
                    arrayList.add(strArr2[i4]);
                    i4 += 113;
                } else {
                    arrayList.add(strArr2[i4]);
                    i4++;
                }
            }
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void WakelockPlusApi() {
        /*
            r9 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.home.info.RotativeLoanHomeInfoActivity.IsEnabledMessage
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.home.info.RotativeLoanHomeInfoActivity.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L19
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanHomeInfoBinding r1 = r9.FlutterError
            r3 = 85
            int r3 = r3 / 0
            if (r1 != 0) goto L2a
            goto L1d
        L19:
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanHomeInfoBinding r1 = r9.FlutterError
            if (r1 != 0) goto L2a
        L1d:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.home.info.RotativeLoanHomeInfoActivity.ColorUtils
            int r1 = r1 + 117
            int r3 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.home.info.RotativeLoanHomeInfoActivity.IsEnabledMessage = r3
            int r1 = r1 % r0
            r1 = 0
        L2a:
            com.xpinc.soma.toolbar.SomaToolbar r0 = r1.IsEnabledMessage
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r0.setTitle(r2)
            r1 = r0
            androidx.appcompat.widget.Toolbar r1 = (androidx.appcompat.widget.Toolbar) r1
            r9.setSupportActionBar(r1)
            r4 = r9
            androidx.appcompat.app.AppCompatActivity r4 = (androidx.appcompat.app.AppCompatActivity) r4
            r5 = 1
            r6 = 0
            r7 = 4
            r8 = 0
            r3 = r0
            com.xpinc.soma.toolbar.SomaToolbar.setBackEnabled$default(r3, r4, r5, r6, r7, r8)
            br.com.xpinc.credit.rotativeloan.presentation.home.info.RotativeLoanHomeInfoActivity$$ExternalSyntheticLambda0 r1 = new br.com.xpinc.credit.rotativeloan.presentation.home.info.RotativeLoanHomeInfoActivity$$ExternalSyntheticLambda0
            r1.<init>()
            r0.setNavigationOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.home.info.RotativeLoanHomeInfoActivity.WakelockPlusApi():void");
    }

    private static final void FlutterError(RotativeLoanHomeInfoActivity rotativeLoanHomeInfoActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanHomeInfoActivity, "");
            rotativeLoanHomeInfoActivity.onBackPressed();
            throw null;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanHomeInfoActivity, "");
        rotativeLoanHomeInfoActivity.onBackPressed();
        int i3 = ColorUtils + 25;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Parcelable parcelableExtra = getIntent().getParcelableExtra("resumeInfo");
        Object obj = null;
        RotativeLoanHomeInfoVO rotativeLoanHomeInfoVO = parcelableExtra instanceof RotativeLoanHomeInfoVO ? (RotativeLoanHomeInfoVO) parcelableExtra : null;
        if (rotativeLoanHomeInfoVO != null) {
            ActivityRotativeLoanHomeInfoBinding activityRotativeLoanHomeInfoBinding = this.FlutterError;
            if (activityRotativeLoanHomeInfoBinding == null) {
                int i4 = IsEnabledMessage + 9;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    obj.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = IsEnabledMessage + 13;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                activityRotativeLoanHomeInfoBinding = null;
            } else {
                int i7 = IsEnabledMessage + 83;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
            }
            activityRotativeLoanHomeInfoBinding.IsEnabledMessage.setTitle(rotativeLoanHomeInfoVO.getNavigationTitle());
            SomaTextView somaTextView = activityRotativeLoanHomeInfoBinding.ColorUtils;
            somaTextView.setText(rotativeLoanHomeInfoVO.getTitle());
            Intrinsics.checkNotNull(somaTextView);
            AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaTextView, true, false, null, 6);
            activityRotativeLoanHomeInfoBinding.FlutterError.setAdapter(IsEnabledMessageCompanion());
            IsEnabledMessageCompanion().ColorUtils.IsEnabledMessage((List<T>) rotativeLoanHomeInfoVO.getDescription());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.home.info.RotativeLoanHomeInfoActivity.ColorUtils
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.home.info.RotativeLoanHomeInfoActivity.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanHomeInfoBinding r1 = r4.FlutterError
            r3 = 23
            int r3 = r3 / 0
            if (r1 != 0) goto L31
            goto L1b
        L17:
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanHomeInfoBinding r1 = r4.FlutterError
            if (r1 != 0) goto L31
        L1b:
            int r2 = r2 + 49
            int r1 = r2 % 128
            br.com.xpinc.credit.rotativeloan.presentation.home.info.RotativeLoanHomeInfoActivity.ColorUtils = r1
            int r2 = r2 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            int r1 = br.com.xpinc.credit.rotativeloan.presentation.home.info.RotativeLoanHomeInfoActivity.IsEnabledMessage
            int r1 = r1 + 3
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.presentation.home.info.RotativeLoanHomeInfoActivity.ColorUtils = r2
            int r1 = r1 % r0
            r1 = 0
        L31:
            com.xpinc.soma.buttons.SomaButton r0 = r1.IsEnabledMessageCompanion
            br.com.xpinc.credit.rotativeloan.presentation.home.info.RotativeLoanHomeInfoActivity$$ExternalSyntheticLambda1 r1 = new br.com.xpinc.credit.rotativeloan.presentation.home.info.RotativeLoanHomeInfoActivity$$ExternalSyntheticLambda1
            r1.<init>()
            r0.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.home.info.RotativeLoanHomeInfoActivity.IsEnabledMessage():void");
    }

    private static final void ColorUtilsCompanion(RotativeLoanHomeInfoActivity rotativeLoanHomeInfoActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanHomeInfoActivity, "");
        rotativeLoanHomeInfoActivity.onBackPressed();
        int i4 = ColorUtils + 17;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) throws Throwable {
        Object[] objArr2;
        RotativeLoanHomeInfoActivity rotativeLoanHomeInfoActivity = (RotativeLoanHomeInfoActivity) objArr[0];
        Context context = (Context) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
            int i4 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 872;
            int iMyPid = 35 - (Process.myPid() >> 22);
            byte[] bArr = $$a;
            Object[] objArr3 = new Object[1];
            a((byte) (-bArr[23]), (byte) (-bArr[34]), bArr[15], objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(packedPositionType, i4, iMyPid, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b(false, new int[]{0, 22, 0, 6}, new byte[]{1, 0, 1, 1, 0, 0, 0, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 1, 0, 0, 1, 1}, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b(false, new int[]{22, 15, 63, 0}, new byte[]{0, 1, 1, 1, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 0}, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
            int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 872;
            int mode = View.MeasureSpec.getMode(0) + 35;
            Object[] objArr6 = new Object[1];
            a(r16[15], r16[22], (byte) (-$$a[18]), objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(doubleTapTimeout, iNormalizeMetaState, mode, -1719256914, false, (String) objArr6[0], null);
        }
        if (j != ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object[] objArr7 = new Object[1];
            b(false, new int[]{37, 16, 171, 0}, new byte[]{1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 0, 1, 1, 0}, objArr7);
            Class<?> cls2 = Class.forName((String) objArr7[0]);
            Object[] objArr8 = new Object[1];
            b(false, new int[]{53, 16, 35, 0}, new byte[]{0, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1, 0, 1, 1}, objArr8);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr8[0], Object.class).invoke(null, rotativeLoanHomeInfoActivity)).intValue();
            try {
                Object[] objArr9 = {1661234223};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 1189 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), Color.alpha(0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr10 = {Integer.valueOf(iIntValue), 0, 220901592, ((Constructor) objColorUtils3).newInstance(objArr9), false};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils4 == null) {
                    char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
                    int packedPositionChild = 871 - ExpandableListView.getPackedPositionChild(0L);
                    int iKeyCodeFromString = 35 - KeyEvent.keyCodeFromString("");
                    Object[] objArr11 = new Object[1];
                    a((byte) (-$$a[18]), r13[15], r13[8], objArr11);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(tapTimeout, packedPositionChild, iKeyCodeFromString, -905420359, false, (String) objArr11[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 1090 - (ViewConfiguration.getScrollBarSize() >> 8), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 51), Boolean.TYPE});
                }
                objArr2 = (Object[]) ((Method) objColorUtils4).invoke(null, objArr10);
                Object objColorUtils5 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils5 == null) {
                    char mode2 = (char) View.MeasureSpec.getMode(0);
                    int scrollDefaultDelay = 872 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                    int i5 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 35;
                    Object[] objArr12 = new Object[1];
                    a((byte) (-$$a[18]), r7[15], r7[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(mode2, scrollDefaultDelay, i5, 1224434860, false, (String) objArr12[0], null);
                }
                ((Field) objColorUtils5).set(null, objArr2);
                try {
                    Object[] objArr13 = new Object[1];
                    b(false, new int[]{0, 22, 0, 6}, new byte[]{1, 0, 1, 1, 0, 0, 0, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 1, 0, 0, 1, 1}, objArr13);
                    Class<?> cls3 = Class.forName((String) objArr13[0]);
                    Object[] objArr14 = new Object[1];
                    b(false, new int[]{22, 15, 63, 0}, new byte[]{0, 1, 1, 1, 1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 0}, objArr14);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr14[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils6 == null) {
                        char c = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                        int iRed = Color.red(0) + 872;
                        int maximumDrawingCacheSize = 35 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        Object[] objArr15 = new Object[1];
                        a(r13[15], r13[22], (byte) (-$$a[18]), objArr15);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c, iRed, maximumDrawingCacheSize, -1719256914, false, (String) objArr15[0], null);
                    }
                    ((Field) objColorUtils6).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils7 == null) {
                        char longPressTimeout = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                        int iNormalizeMetaState2 = KeyEvent.normalizeMetaState(0) + 872;
                        int iAxisFromString = 34 - MotionEvent.axisFromString("");
                        byte[] bArr2 = $$a;
                        Object[] objArr16 = new Object[1];
                        a((byte) (-bArr2[23]), (byte) (-bArr2[34]), bArr2[15], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(longPressTimeout, iNormalizeMetaState2, iAxisFromString, 573025130, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf2);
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
        } else {
            int i6 = ColorUtils + 113;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            Object objColorUtils8 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils8 == null) {
                char offsetAfter = (char) TextUtils.getOffsetAfter("", 0);
                int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0, 0) + 873;
                int iGreen = Color.green(0) + 35;
                Object[] objArr17 = new Object[1];
                a((byte) (-$$a[18]), r6[15], r6[8], objArr17);
                objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(offsetAfter, iLastIndexOf, iGreen, 1224434860, false, (String) objArr17[0], null);
            }
            Object[] objArr18 = (Object[]) ((Field) objColorUtils8).get(null);
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i8 = ((int[]) objArr18[2])[0];
            int i9 = ((int[]) objArr18[3])[0];
            String[] strArr = (String[]) objArr18[1];
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            int i10 = ~iFreeMemory;
            int i11 = ~(769154807 | i10);
            int i12 = (-757456204) + ((302022664 | i11) * (-712)) + (((~(iFreeMemory | 1071177471)) | (~(i10 | (-302022665)))) * (-712)) + (((-386435726) | i11) * 712) + 220901592;
            int i13 = (i12 << 13) ^ i12;
            int i14 = i13 ^ (i13 >>> 17);
            ((int[]) objArr2[0])[0] = i14 ^ (i14 << 5);
        }
        int i15 = ((int[]) objArr2[3])[0];
        int i16 = ((int[]) objArr2[2])[0];
        if (i16 == i15) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i17 = ((int[]) objArr2[0])[0];
            int i18 = ((int[]) objArr2[2])[0];
            int i19 = ((int[]) objArr2[3])[0];
            String[] strArr2 = (String[]) objArr2[1];
            int i20 = ~new Random().nextInt();
            int i21 = i17 + 304358052 + (((-9961563) | i20) * 184) + (((~(i20 | 1009022629)) | (-882377851)) * 184);
            int i22 = (i21 << 13) ^ i21;
            int i23 = i22 ^ (i22 >>> 17);
            ((int[]) objArr19[0])[0] = i23 ^ (i23 << 5);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr2[1];
        if (strArr3 != null) {
            int i24 = 0;
            while (i24 < strArr3.length) {
                arrayList.add(strArr3[i24]);
                i24++;
                int i25 = ColorUtils + 21;
                IsEnabledMessage = i25 % 128;
                int i26 = i25 % 2;
            }
        }
        int[] iArr = new int[i16];
        int i27 = i16 - 1;
        iArr[i27] = 1;
        Toast.makeText((Context) null, iArr[((i16 * i27) % 2) - 1], 1).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i28 = ((int[]) objArr2[0])[0];
        int i29 = ((int[]) objArr2[2])[0];
        int i30 = ((int[]) objArr2[3])[0];
        String[] strArr4 = (String[]) objArr2[1];
        int iNextInt = new Random().nextInt();
        int i31 = ~iNextInt;
        int i32 = i28 + 2079600100 + (((~(i31 | 51176449)) | (~((-1104414084) | i31)) | 1087373698) * 464) + (((-17040386) | iNextInt) * (-464)) + (((~(iNextInt | 51176449)) | 1087373698) * 464);
        int i33 = (i32 << 13) ^ i32;
        int i34 = i33 ^ (i33 >>> 17);
        ((int[]) objArr20[0])[0] = i34 ^ (i34 << 5);
        return null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        RotativeLoanHomeInfoActivity rotativeLoanHomeInfoActivity = (RotativeLoanHomeInfoActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                FlutterError(rotativeLoanHomeInfoActivity);
                return null;
            }
            FlutterError(rotativeLoanHomeInfoActivity);
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        RotativeLoanHomeInfoActivity rotativeLoanHomeInfoActivity = (RotativeLoanHomeInfoActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(rotativeLoanHomeInfoActivity, view);
        int i4 = ColorUtils + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    static void FlutterError() {
        FlutterError = new char[]{7787, 7685, 7690, 7728, 7732, 7738, 7739, 7738, 7732, 7734, 7725, 7729, 7739, 7700, 7699, 7724, 7693, 7709, 7739, 7723, 7726, 7729, 7695, 7930, 7928, 7930, 7917, 7926, 7934, 7879, 7879, 7935, 7928, 7922, 7920, 7927, 7925, 7895, 8013, 8011, 8011, 7855, 7845, 8012, 8015, 8008, 7848, 7862, 8012, 8060, 8003, 8010, 8009, 7707, 7892, 7898, 7889, 7881, 7884, 7884, 7876, 7902, 7722, 7888, 7885, 7717, 7713, 7889, 7898};
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        FlutterError(ParametersKt.IsEnabledMessage(), -820831111, 820831111, R.color.ColorUtilsCompanion(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.face_prompt_message).substring(0, 4).codePointAt(3) + 199195099, new Object[]{this, context}, ParametersKt.IsEnabledMessage());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = ColorUtils + 25;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = ColorUtils + 33;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 23 / 0;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            int i4 = 46 / 0;
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(RotativeLoanHomeInfoActivity rotativeLoanHomeInfoActivity, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(rotativeLoanHomeInfoActivity);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 61;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 69 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        ToggleMessageCompanion = 0;
        FlutterError();
        INSTANCE = new Companion(null);
        int i = ToggleMessage + 93;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void IsEnabledMessage(RotativeLoanHomeInfoActivity rotativeLoanHomeInfoActivity, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = rotativeLoanHomeInfoActivity;
            objArr[1] = view;
            FlutterError(ParametersKt.IsEnabledMessage(), 1936640701, -1936640699, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), objArr, ParametersKt.IsEnabledMessage());
            throw null;
        }
        objArr[0] = rotativeLoanHomeInfoActivity;
        objArr[1] = view;
        FlutterError(ParametersKt.IsEnabledMessage(), 1936640701, -1936640699, ParametersKt.IsEnabledMessage(), ParametersKt.IsEnabledMessage(), objArr, ParametersKt.IsEnabledMessage());
        int i3 = IsEnabledMessage + 79;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ RotativeLoanHomeInfoAdapter ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        RotativeLoanHomeInfoAdapter rotativeLoanHomeInfoAdapterColorUtils = ColorUtils();
        int i3 = IsEnabledMessage + 59;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 66 / 0;
        }
        return rotativeLoanHomeInfoAdapterColorUtils;
    }
}
