package br.com.xpinc.mobile.commons.deeplink.presentation;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.deeplink.R;
import br.com.xpinc.mobile.commons.deeplink.presentation.BaseDeeplinkViewState;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.stock.analysis.watchlist.list.data.StockMarketManagerImp$$ExternalSyntheticLambda5;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.jakewharton.rxbinding2.widget.RxToolbar$$ExternalSyntheticLambda1;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o._BOUNDARY;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u000e\u001a\u00020\r8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/mobile/commons/deeplink/presentation/BaseDeeplinkActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "ColorUtils", "Lbr/com/xpinc/mobile/commons/deeplink/presentation/BaseDeeplinkViewState;", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/commons/deeplink/presentation/BaseDeeplinkViewState;)V", "Lbr/com/xpinc/mobile/commons/deeplink/presentation/BaseDeeplinkViewModel;", "FlutterError", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/mobile/commons/deeplink/presentation/BaseDeeplinkViewModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BaseDeeplinkActivity extends BaseMvvmActivity {
    private static int ColorUtilsCompanion;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion;
    private static int WakelockPlusApiCompanion;
    private final ViewModelDelegate FlutterError;
    private static final byte[] $$c = {93, -70, -47, -67};
    private static final int $$d = 5;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {Ascii.US, Ascii.DC4, -29, 90, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 35;
    private static int WakelockPlusApi = 0;
    private static int IsEnabledMessage = 0;
    private static int ColorUtils = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r6, byte r7, int r8) {
        /*
            int r6 = r6 * 4
            int r0 = r6 + 1
            byte[] r1 = br.com.xpinc.mobile.commons.deeplink.presentation.BaseDeeplinkActivity.$$c
            int r8 = r8 * 4
            int r8 = 70 - r8
            int r7 = r7 * 2
            int r7 = 3 - r7
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L17
            r3 = r8
            r4 = r2
            r8 = r7
            goto L2c
        L17:
            r3 = r2
        L18:
            int r7 = r7 + 1
            byte r4 = (byte) r8
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L27:
            r3 = r1[r7]
            r5 = r8
            r8 = r7
            r7 = r5
        L2c:
            int r3 = -r3
            int r7 = r7 + r3
            r3 = r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.deeplink.presentation.BaseDeeplinkActivity.$$e(byte, byte, int):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i;
        int i8 = ~((~i2) | i7);
        int i9 = ~(i5 | i7);
        int i10 = i8 | i9;
        int i11 = i9 | i2;
        int i12 = ~(i7 | i2);
        int i13 = i + i2 + i3 + (1577873432 * i6) + (977123338 * i4);
        int i14 = i13 * i13;
        int i15 = (((-1026819430) * i) - 865599488) + ((-647756440) * i2) + (i10 * 189531495) + ((-189531495) * i11) + (189531495 * i12) + ((-837287936) * i3) + ((-767557632) * i6) + (1290797056 * i4) + ((-539361280) * i14);
        int i16 = (i * (-1177406726)) + 1326046462 + (i2 * (-1177405720)) + (i10 * 503) + (i11 * AppToAppConstants.ERROR_INVALID_CARDINPUT) + (i12 * 503) + (i3 * (-1177406223)) + (i6 * 1546282648) + (i4 * (-1884272278)) + (i14 * 70909952);
        if (i15 + (i16 * i16 * 451280896) != 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        BaseDeeplinkActivity baseDeeplinkActivity = (BaseDeeplinkActivity) objArr[0];
        Bundle bundle = (Bundle) objArr[1];
        int i17 = 2 % 2;
        int i18 = ColorUtils + 15;
        IsEnabledMessage = i18 % 128;
        int i19 = i18 % 2;
        super.onCreate(bundle);
        baseDeeplinkActivity.setContentView(R.layout.ColorUtilsCompanion);
        baseDeeplinkActivity.ColorUtils();
        int i20 = ColorUtils + 15;
        IsEnabledMessage = i20 % 128;
        int i21 = i20 % 2;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r5, int r6, short r7, java.lang.Object[] r8) {
        /*
            byte[] r0 = br.com.xpinc.mobile.commons.deeplink.presentation.BaseDeeplinkActivity.$$a
            int r5 = r5 + 4
            int r1 = r6 + 10
            int r7 = r7 * 3
            int r7 = r7 + 67
            byte[] r1 = new byte[r1]
            int r6 = r6 + 9
            r2 = 0
            if (r0 != 0) goto L14
            r4 = r6
            r3 = r2
            goto L28
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r7
            int r5 = r5 + 1
            r1[r3] = r4
            if (r3 != r6) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L24:
            r4 = r0[r5]
            int r3 = r3 + 1
        L28:
            int r4 = -r4
            int r7 = r7 + r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.deeplink.presentation.BaseDeeplinkActivity.a(byte, int, short, java.lang.Object[]):void");
    }

    public BaseDeeplinkActivity() {
        final BaseDeeplinkActivity baseDeeplinkActivity = this;
        this.FlutterError = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(BaseDeeplinkViewModel.class), baseDeeplinkActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.mobile.commons.deeplink.presentation.BaseDeeplinkActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 57;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = baseDeeplinkActivity.getVmFactory();
                int i4 = ColorUtilsCompanion + 23;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return vmFactory;
                }
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 113;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    ColorUtils();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                DaggerViewModelFactory daggerViewModelFactoryColorUtils = ColorUtils();
                int i3 = ColorUtils + 109;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return daggerViewModelFactoryColorUtils;
            }
        });
    }

    static {
        WakelockPlusApiCompanion = 1;
        FlutterError();
        IsEnabledMessageCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(BaseDeeplinkActivity.class, "viewModel", "getViewModel()Lbr/com/xpinc/mobile/commons/deeplink/presentation/BaseDeeplinkViewModel;", 0))};
        int i = WakelockPlusApi + 73;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    private final BaseDeeplinkViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BaseDeeplinkViewModel baseDeeplinkViewModel = (BaseDeeplinkViewModel) this.FlutterError.FlutterError(this, IsEnabledMessageCompanion[0]);
        int i4 = ColorUtils + 93;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return baseDeeplinkViewModel;
        }
        throw null;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        IsEnabledMessageCompanion().FlutterError().observe(this, new BaseDeeplinkActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.mobile.commons.deeplink.presentation.BaseDeeplinkActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 21;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = BaseDeeplinkActivity.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (BaseDeeplinkViewState) obj);
                int i5 = ColorUtils + 79;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        }));
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage(BaseDeeplinkActivity baseDeeplinkActivity, BaseDeeplinkViewState baseDeeplinkViewState) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(baseDeeplinkActivity, "");
        Intrinsics.checkNotNull(baseDeeplinkViewState);
        baseDeeplinkActivity.ColorUtilsCompanion(baseDeeplinkViewState);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(BaseDeeplinkViewState p0) {
        int i = 2 % 2;
        if (!(p0 instanceof BaseDeeplinkViewState.OpenDeeplink)) {
            throw new NoWhenBranchMatchedException();
        }
        int i2 = ColorUtils + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BaseDeeplinkActivity baseDeeplinkActivity = this;
        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.FlutterError(baseDeeplinkActivity, ((BaseDeeplinkViewState.OpenDeeplink) p0).ColorUtilsCompanion())), baseDeeplinkActivity);
        int i4 = IsEnabledMessage + 103;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static void b(int i, boolean z, int i2, int i3, char[] cArr, Object[] objArr) throws Throwable {
        char[] cArr2;
        int i4 = 2 % 2;
        _BOUNDARY _boundary = new _BOUNDARY();
        char[] cArr3 = new char[i];
        _boundary.FlutterError = 0;
        while (_boundary.FlutterError < i) {
            int i5 = $10 + 119;
            $11 = i5 % 128;
            int i6 = i5 % 2;
            _boundary.IsEnabledMessageCompanion = cArr[_boundary.FlutterError];
            cArr3[_boundary.FlutterError] = (char) (i3 + _boundary.IsEnabledMessageCompanion);
            int i7 = _boundary.FlutterError;
            try {
                Object[] objArr2 = {Integer.valueOf(cArr3[i7]), Integer.valueOf(ColorUtilsCompanion)};
                Object objColorUtils = ICustomTabsService.ColorUtils(-328836394);
                if (objColorUtils == null) {
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getDoubleTapTimeout() >> 16), View.resolveSize(0, 0) + 2516, ImageFormat.getBitsPerPixel(0) + 41, 399886098, false, "z", new Class[]{Integer.TYPE, Integer.TYPE});
                }
                cArr3[i7] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {_boundary, _boundary};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1215721483);
                if (objColorUtils2 == null) {
                    byte b = (byte) ($$d - 5);
                    byte b2 = b;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (Process.myPid() >> 22), KeyEvent.normalizeMetaState(0) + 2348, TextUtils.lastIndexOf("", '0') + 43, -1278874161, false, $$e(b, b2, b2), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils2).invoke(null, objArr3);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        if (i2 > 0) {
            int i8 = $10 + 101;
            $11 = i8 % 128;
            int i9 = i8 % 2;
            _boundary.ColorUtils = i2;
            char[] cArr4 = new char[i];
            System.arraycopy(cArr3, 0, cArr4, 0, i);
            System.arraycopy(cArr4, 0, cArr3, i - _boundary.ColorUtils, _boundary.ColorUtils);
            System.arraycopy(cArr4, _boundary.ColorUtils, cArr3, 0, i - _boundary.ColorUtils);
        }
        if (z) {
            int i10 = $11 + 75;
            $10 = i10 % 128;
            if (i10 % 2 != 0) {
                cArr2 = new char[i];
                _boundary.FlutterError = 1;
            } else {
                cArr2 = new char[i];
                _boundary.FlutterError = 0;
            }
            while (_boundary.FlutterError < i) {
                cArr2[_boundary.FlutterError] = cArr3[(i - _boundary.FlutterError) - 1];
                Object[] objArr4 = {_boundary, _boundary};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(1215721483);
                if (objColorUtils3 == null) {
                    byte b3 = (byte) ($$d - 5);
                    byte b4 = b3;
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 2348, 43 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), -1278874161, false, $$e(b3, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
            }
            cArr3 = cArr2;
        }
        objArr[0] = new String(cArr3);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cAlpha = (char) Color.alpha(0);
            int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 873;
            int i2 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 35;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[8], bArr[23], bArr[18], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, iIndexOf, i2, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(21 - TextUtils.indexOf((CharSequence) "", '0', 0), false, (ViewConfiguration.getEdgeSlop() >> 16) + 3, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_image_quiz_alt_text).substring(0, 10).length() + PsExtractor.VIDEO_STREAM_MASK, new char[]{'\f', 0, '\b', 65534, 11, 1, 15, '\f', 6, 1, 65483, '\f', 16, 65483, 65520, 22, 16, 17, 2, '\n', 65504, '\t'}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.call_notification_screening_text).substring(9, 10).codePointAt(0) - 17, true, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 10, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(9) + 155, new char[]{65530, 65534, 65515, 65533, 65534, '\f', '\t', 65530, 5, 65534, 65534, 6, 2, '\r', 5}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char offsetBefore = (char) TextUtils.getOffsetBefore("", 0);
            int bitsPerPixel = 871 - ImageFormat.getBitsPerPixel(0);
            int gidForName = Process.getGidForName("") + 36;
            byte[] bArr2 = $$a;
            byte b = bArr2[12];
            byte b2 = bArr2[15];
            Object[] objArr5 = new Object[1];
            a(b, b2, b2, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(offsetBefore, bitsPerPixel, gidForName, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char modifierMetaStateMask = (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask()));
                int longPressTimeout = 872 - (ViewConfiguration.getLongPressTimeout() >> 16);
                int defaultSize = 35 - View.getDefaultSize(0, 0);
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a((byte) ($$b - 3), bArr3[18], bArr3[11], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(modifierMetaStateMask, longPressTimeout, defaultSize, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i3 = ((int[]) objArr7[2])[0];
            int i4 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i5 = ~iIdentityHashCode;
            int i6 = (-1164089552) + (((~(1104736650 | i5)) | 34014832) * (-1188));
            int i7 = (~(iIdentityHashCode | (-1104736651))) | 34014832;
            int i8 = ~(50853882 | i5);
            int i9 = ((i6 + ((i7 | i8) * 594)) + ((((~((-1104736651) | i5)) | 1087897600) | i8) * 594)) - 1649070343;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_bottom_sheet_expand_description).substring(16, 17).length() + 15, true, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.close_drawer).substring(15, 16).length() + 14, 249 - ExpandableListView.getPackedPositionGroup(0L), new char[]{3, 18, 17, 23, 65521, 65484, 5, '\f', 65535, '\n', 65484, 65535, 20, 65535, '\b', 11}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, true, 4 - MotionEvent.axisFromString(""), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.screen_lock_prompt_message).substring(22, 24).length() + 251, new char[]{14, '\b', 65535, 65534, 3, 65535, 65534, '\t', 65501, 2, '\r', 65531, 65506, 19, 14, 3}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-255182888};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) View.resolveSizeAndState(0, 0, 0), (Process.myTid() >> 22) + 1188, Gravity.getAbsoluteGravity(0, 0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1649070343, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    int offsetAfter = TextUtils.getOffsetAfter("", 0) + 872;
                    int iMyTid = (Process.myTid() >> 22) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a((byte) ($$b - 3), bArr4[18], bArr4[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize, offsetAfter, iMyTid, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) View.resolveSizeAndState(0, 0, 0), TextUtils.getOffsetAfter("", 0) + 1090, 52 - (ViewConfiguration.getTouchSlop() >> 8)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                    int defaultSize2 = View.getDefaultSize(0, 0) + 872;
                    int i12 = 36 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                    byte[] bArr5 = $$a;
                    Object[] objArr14 = new Object[1];
                    a((byte) ($$b - 3), bArr5[18], bArr5[11], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c, defaultSize2, i12, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_meta_shortcut_label).substring(0, 5).length() + 17, false, 3 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 250 - KeyEvent.normalizeMetaState(0), new char[]{'\f', 0, '\b', 65534, 11, 1, 15, '\f', 6, 1, 65483, '\f', 16, 65483, 65520, 22, 16, 17, 2, '\n', 65504, '\t'}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, true, 10 - (ViewConfiguration.getTouchSlop() >> 8), 254 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), new char[]{65530, 65534, 65515, 65533, 65534, '\f', '\t', 65530, 5, 65534, 65534, 6, 2, '\r', 5}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                        int modifierMetaStateMask2 = 871 - ((byte) KeyEvent.getModifierMetaStateMask());
                        int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 35;
                        byte[] bArr6 = $$a;
                        byte b3 = bArr6[12];
                        byte b4 = bArr6[15];
                        Object[] objArr17 = new Object[1];
                        a(b3, b4, b4, objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(doubleTapTimeout, modifierMetaStateMask2, absoluteGravity, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        int iIndexOf2 = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 873;
                        int iArgb = 35 - Color.argb(0, 0, 0, 0);
                        byte[] bArr7 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr7[8], bArr7[23], bArr7[18], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), iIndexOf2, iArgb, 573025130, false, (String) objArr18[0], null);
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
        int i13 = ((int[]) objArr[3])[0];
        int i14 = ((int[]) objArr[2])[0];
        if (i14 != i13) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i15 = ColorUtils + 61;
                IsEnabledMessage = i15 % 128;
                int i16 = i15 % 2;
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i14));
        }
        int i17 = ColorUtils + 111;
        IsEnabledMessage = i17 % 128;
        int i18 = i17 % 2;
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i19 = ((int[]) objArr[0])[0];
        int i20 = ((int[]) objArr[2])[0];
        int i21 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        int i22 = ~iUptimeMillis;
        int i23 = (~((-335815779) | i22)) | 67117120 | (~(819774754 | i22));
        int i24 = i19 + (-912363772) + (((~(iUptimeMillis | (-551076097))) | i23) * 590) + (i23 * (-1180)) + (((~((-819774755) | i22)) | (~(i22 | 335815778))) * 590);
        int i25 = (i24 << 13) ^ i24;
        int i26 = i25 ^ (i25 >>> 17);
        ((int[]) objArr19[0])[0] = i26 ^ (i26 << 5);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        BaseDeeplinkActivity baseDeeplinkActivity = (BaseDeeplinkActivity) objArr[0];
        BaseDeeplinkViewState baseDeeplinkViewState = (BaseDeeplinkViewState) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage(baseDeeplinkActivity, baseDeeplinkViewState);
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(baseDeeplinkActivity, baseDeeplinkViewState);
        int i3 = ColorUtils + 17;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    static void FlutterError() {
        ColorUtilsCompanion = -1358414373;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = IsEnabledMessage + 63;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = ColorUtils + 69;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 23 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onStart();
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 103;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int iIsEnabledMessage = StockMarketManagerImp$$ExternalSyntheticLambda5.IsEnabledMessage();
        ColorUtilsCompanion(-1245511625, 1245511626, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), iIsEnabledMessage, new Object[]{this, p0}, StockMarketManagerImp$$ExternalSyntheticLambda5.IsEnabledMessage());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(BaseDeeplinkActivity baseDeeplinkActivity, BaseDeeplinkViewState baseDeeplinkViewState) {
        Object[] objArr = {baseDeeplinkActivity, baseDeeplinkViewState};
        return (Unit) ColorUtilsCompanion(-646770545, 646770545, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), objArr, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion());
    }
}
