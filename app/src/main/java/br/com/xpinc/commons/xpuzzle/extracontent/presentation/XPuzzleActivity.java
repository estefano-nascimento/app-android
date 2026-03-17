package br.com.xpinc.commons.xpuzzle.extracontent.presentation;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LiveData;
import br.com.xpinc.commons.xpuzzle.dynamic.adapter.Dynamic;
import br.com.xpinc.commons.xpuzzle.dynamic.adapter.DynamicAdapter;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import com.google.common.base.Ascii;
import com.xpinc.soma.progress.R;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003R\"\u0010\f\u001a\u00020\u000b8\u0005@\u0005X\u0085.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128'@&X¦\f¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0013\u001a\u00020\u00168'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/extracontent/presentation/XPuzzleActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "ColorUtils", "FlutterError", "Lbr/com/xpinc/commons/xpuzzle/dynamic/adapter/Dynamic;", "dynamicAdapter", "Lbr/com/xpinc/commons/xpuzzle/dynamic/adapter/Dynamic;", "getDynamicAdapter", "()Lbr/com/xpinc/commons/xpuzzle/dynamic/adapter/Dynamic;", "setDynamicAdapter", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/adapter/Dynamic;)V", "Landroidx/recyclerview/widget/RecyclerView;", "IsEnabledMessage", "()Landroidx/recyclerview/widget/RecyclerView;", "ColorUtilsCompanion", "Lbr/com/xpinc/commons/xpuzzle/extracontent/presentation/XPuzzleViewModel;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/commons/xpuzzle/extracontent/presentation/XPuzzleViewModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class XPuzzleActivity extends BaseMvvmActivity {

    @Inject
    protected Dynamic dynamicAdapter;
    private static final byte[] $$c = {120, 34, 62, 126};
    private static final int $$d = 7;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {72, -116, 71, 34, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 112;
    private static int FlutterError = 0;
    private static int ColorUtils = 1;
    private static char[] IsEnabledMessageCompanion = {20801, 20825, 20812, 20840, 20810, 20808, 20850, 20750, 20819, 20804, 20818, 20809, 20820, 20814, 20851, 20815, 20835, 20816, 20822, 20805, 20811, 20806, 20803, 20813, 20807};
    private static char ColorUtilsCompanion = 25791;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r6, int r7, short r8) {
        /*
            int r7 = r7 + 119
            int r6 = r6 * 2
            int r0 = r6 + 1
            int r8 = r8 + 4
            byte[] r1 = br.com.xpinc.commons.xpuzzle.extracontent.presentation.XPuzzleActivity.$$c
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L13
            r4 = r6
            r7 = r8
            r3 = r2
            goto L28
        L13:
            r3 = r2
        L14:
            int r8 = r8 + 1
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r6) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L21:
            int r3 = r3 + 1
            r4 = r1[r8]
            r5 = r8
            r8 = r7
            r7 = r5
        L28:
            int r4 = -r4
            int r8 = r8 + r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.extracontent.presentation.XPuzzleActivity.$$e(short, int, short):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, int r7, short r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 * 3
            int r8 = 73 - r8
            byte[] r0 = br.com.xpinc.commons.xpuzzle.extracontent.presentation.XPuzzleActivity.$$a
            int r1 = 25 - r7
            int r6 = r6 * 3
            int r6 = 36 - r6
            byte[] r1 = new byte[r1]
            int r7 = 24 - r7
            r2 = 0
            if (r0 != 0) goto L17
            r8 = r6
            r4 = r7
            r3 = r2
            goto L2e
        L17:
            r3 = r2
        L18:
            int r6 = r6 + 1
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r7) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L27:
            r4 = r0[r6]
            int r3 = r3 + 1
            r5 = r8
            r8 = r6
            r6 = r5
        L2e:
            int r6 = r6 + r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.extracontent.presentation.XPuzzleActivity.a(int, int, short, java.lang.Object[]):void");
    }

    public abstract RecyclerView IsEnabledMessage();

    public abstract XPuzzleViewModel IsEnabledMessageCompanion();

    protected final Dynamic getDynamicAdapter() {
        int i = 2 % 2;
        Dynamic dynamic = this.dynamicAdapter;
        Object obj = null;
        if (dynamic != null) {
            int i2 = FlutterError + 97;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return dynamic;
            }
            throw null;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = ColorUtils + 17;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            super.onCreate(p0);
            FlutterError();
        } else {
            super.onCreate(p0);
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        RecyclerView recyclerViewIsEnabledMessage = IsEnabledMessage();
        if (recyclerViewIsEnabledMessage != null) {
            recyclerViewIsEnabledMessage.setLayoutManager(new LinearLayoutManager(this));
            getDynamicAdapter().FlutterError(new XPuzzleActivity$setupRecycler$1$1(IsEnabledMessageCompanion()));
            Dynamic dynamicAdapter = getDynamicAdapter();
            Intrinsics.checkNotNull(dynamicAdapter, "");
            recyclerViewIsEnabledMessage.setAdapter((DynamicAdapter) dynamicAdapter);
            int i3 = FlutterError + 65;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    private void FlutterError() {
        int i = 2 % 2;
        ((LiveData) XPuzzleViewModel.IsEnabledMessage(2086669194, R.ColorUtilsCompanion(), new Object[]{IsEnabledMessageCompanion()}, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), -2086669194)).observe(this, new XPuzzleActivityKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.commons.xpuzzle.extracontent.presentation.XPuzzleActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 85;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    XPuzzleActivity.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (List) obj);
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = XPuzzleActivity.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (List) obj);
                int i4 = ColorUtils + 43;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                throw null;
            }
        }));
        int i2 = FlutterError + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 1 / 0;
        }
    }

    private static final Unit ColorUtils(XPuzzleActivity xPuzzleActivity, List list) {
        Unit unit;
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPuzzleActivity, "");
            Dynamic dynamicAdapter = xPuzzleActivity.getDynamicAdapter();
            Intrinsics.checkNotNull(list);
            dynamicAdapter.FlutterError((List<XPuzzleVO>) list);
            unit = Unit.INSTANCE;
            int i3 = 5 / 0;
        } else {
            Intrinsics.checkNotNullParameter(xPuzzleActivity, "");
            Dynamic dynamicAdapter2 = xPuzzleActivity.getDynamicAdapter();
            Intrinsics.checkNotNull(list);
            dynamicAdapter2.FlutterError((List<XPuzzleVO>) list);
            unit = Unit.INSTANCE;
        }
        int i4 = FlutterError + 81;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 30 / 0;
        }
        return unit;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 872;
            int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 35;
            byte[] bArr = $$a;
            byte b = (byte) (-bArr[34]);
            byte b2 = bArr[15];
            Object[] objArr2 = new Object[1];
            a(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), edgeSlop, maxKeyCode, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.not_set).substring(0, 1).codePointAt(0) - 5), new char[]{3, '\n', 5, 14, 16, '\n', 5, '\b', 18, 5, '\t', '\f', 3, 6, 14, 17, 21, 18, 0, 17, 23, 21}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_bottom_sheet_pane_title).substring(6, 7).codePointAt(0) - 10, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.confirm_device_credential_password).substring(0, 2).length() + 86), new char[]{17, 4, 2, 15, '\t', 18, 5, 7, 15, 4, 7, 17, '\r', 21, 13911}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
            int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 873;
            int iIndexOf = TextUtils.indexOf("", "", 0) + 35;
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[22], (byte) (-bArr2[23]), (byte) (-bArr2[18]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatTimeout, packedPositionChild, iIndexOf, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)));
                int iAlpha = 872 - Color.alpha(0);
                int iResolveSize = 35 - View.resolveSize(0, 0);
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr3[15], bArr3[24], bArr3[8], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c, iAlpha, iResolveSize, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(11) + 487175637;
            int i6 = ~iCodePointAt;
            int i7 = (((67431548 + (((~(1006426107 | i6)) | 149164425) * 220)) + (((~(i6 | 687642537)) | 467947995) * (-440))) + ((iCodePointAt | 1006426107) * 220)) - 24374682;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b((byte) (115 - (Process.myPid() >> 22)), new char[]{0, 1, 15, 3, '\f', 7, 3, '\n', 22, '\t', 11, 4, 7, '\r', 18, 24}, 16 - TextUtils.getTrimmedLength(""), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((byte) (56 - View.resolveSizeAndState(0, 0, 0)), new char[]{14, 6, 18, 14, '\r', '\f', 11, 2, 4, 1, '\t', 6, 17, 16, 14, 24}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_error_user_canceled).substring(11, 12).codePointAt(0) - 16, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-791062378};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) KeyEvent.getDeadChar(0, 0), 1188 - Color.green(0), AndroidCharacter.getMirror('0') - 15, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -24374682, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
                    int iMyPid = (Process.myPid() >> 22) + 872;
                    int maximumDrawingCacheSize = 35 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[15], bArr4[24], bArr4[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSizeAndState, iMyPid, maximumDrawingCacheSize, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) KeyEvent.normalizeMetaState(0), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1090, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cMyPid = (char) (Process.myPid() >> 22);
                    int iIndexOf2 = TextUtils.indexOf((CharSequence) "", '0') + 873;
                    int packedPositionChild2 = 34 - ExpandableListView.getPackedPositionChild(0L);
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr5[15], bArr5[24], bArr5[8], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cMyPid, iIndexOf2, packedPositionChild2, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_year_picker_pane_title).substring(1, 2).length() + 72), new char[]{3, '\n', 5, 14, 16, '\n', 5, '\b', 18, 5, '\t', '\f', 3, 6, 14, 17, 21, 18, 0, 17, 23, 21}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 4, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(11) + 42), new char[]{17, 4, 2, 15, '\t', 18, 5, 7, 15, 4, 7, 17, '\r', 21, 13911}, 15 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
                        int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 872;
                        int offsetAfter = 35 - TextUtils.getOffsetAfter("", 0);
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr6[22], (byte) (-bArr6[23]), (byte) (-bArr6[18]), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cMakeMeasureSpec, scrollBarFadeDuration, offsetAfter, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
                        int iIndexOf3 = TextUtils.indexOf("", "", 0, 0) + 872;
                        int iIndexOf4 = 34 - TextUtils.indexOf((CharSequence) "", '0');
                        byte[] bArr7 = $$a;
                        byte b3 = (byte) (-bArr7[34]);
                        byte b4 = bArr7[15];
                        Object[] objArr17 = new Object[1];
                        a(b3, b4, b4, objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cNormalizeMetaState, iIndexOf3, iIndexOf4, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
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
        if (((int[]) objArr[2])[0] != ((int[]) objArr[3])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 == null) {
                throw null;
            }
            int i10 = ColorUtils + 121;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            for (String str : strArr2) {
                arrayList.add(str);
            }
            throw null;
        }
        Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i12 = ((int[]) objArr[0])[0];
        int i13 = ((int[]) objArr[2])[0];
        int i14 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iIdentityHashCode = System.identityHashCode(this);
        int i15 = i12 + 131077600 + ((~(1155036540 | iIdentityHashCode)) * (-301)) + (((~((-1153987689) | iIdentityHashCode)) | (~((~iIdentityHashCode) | 1602844))) * (-301)) + (((~(iIdentityHashCode | (-1602845))) | (-1153987689)) * 301);
        int i16 = (i15 << 13) ^ i15;
        int i17 = i16 ^ (i16 >>> 17);
        ((int[]) objArr18[0])[0] = i17 ^ (i17 << 5);
        int i18 = ColorUtils + 19;
        FlutterError = i18 % 128;
        if (i18 % 2 != 0) {
            int i19 = 58 / 0;
        }
    }

    private static void b(byte b, char[] cArr, int i, Object[] objArr) throws Throwable {
        int i2;
        Object obj;
        int i3 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0 wakelockPlusApiCompanionExternalSyntheticLambda0 = new WakelockPlusApiCompanionExternalSyntheticLambda0();
        char[] cArr2 = IsEnabledMessageCompanion;
        int i4 = 64823;
        Object obj2 = null;
        if (cArr2 != null) {
            int i5 = $10 + 33;
            $11 = i5 % 128;
            int i6 = i5 % 2;
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i7 = 0;
            while (i7 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i7])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(115803413);
                    if (objColorUtils == null) {
                        byte b2 = (byte) 0;
                        byte b3 = b2;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getPressedStateDuration() >> 16) + i4), 1221 - View.resolveSize(0, 0), Color.green(0) + 26, -44787503, false, $$e(b2, b3, (byte) (b3 - 1)), new Class[]{Integer.TYPE});
                    }
                    cArr3[i7] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i7++;
                    i4 = 64823;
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
        Object[] objArr3 = {Integer.valueOf(ColorUtilsCompanion)};
        Object objColorUtils2 = ICustomTabsService.ColorUtils(115803413);
        if (objColorUtils2 == null) {
            byte b4 = (byte) 0;
            byte b5 = b4;
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.getOffsetBefore("", 0) + 64823), (Process.myTid() >> 22) + 1221, View.MeasureSpec.getSize(0) + 26, -44787503, false, $$e(b4, b5, (byte) (b5 - 1)), new Class[]{Integer.TYPE});
        }
        char cCharValue = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
        char[] cArr4 = new char[i];
        if (i % 2 != 0) {
            int i8 = $11 + 39;
            $10 = i8 % 128;
            int i9 = i8 % 2;
            i2 = i - 1;
            cArr4[i2] = (char) (cArr[i2] - b);
        } else {
            i2 = i;
        }
        if (i2 > 1) {
            wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion < i2) {
                wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError = cArr[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion];
                wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage = cArr[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1];
                if (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError == wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage) {
                    cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = (char) (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError - b);
                    cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = (char) (wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage - b);
                    obj = obj2;
                } else {
                    Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(870301042);
                    if (objColorUtils3 == null) {
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getOffsetAfter("", 0), (Process.myTid() >> 22) + 132, 24 - (KeyEvent.getMaxKeyCode() >> 16), -932437834, false, "v", new Class[]{Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class});
                    }
                    if (((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue() == wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion) {
                        int i10 = $11 + 81;
                        $10 = i10 % 128;
                        int i11 = i10 % 2;
                        Object[] objArr5 = {wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0};
                        Object objColorUtils4 = ICustomTabsService.ColorUtils(-884257853);
                        if (objColorUtils4 == null) {
                            byte b6 = (byte) 0;
                            byte b7 = (byte) (b6 + 1);
                            objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 19930), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 400, TextUtils.getOffsetBefore("", 0) + 30, 821614087, false, $$e(b6, b7, (byte) (-b7)), new Class[]{Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Integer.TYPE, Object.class});
                        }
                        obj = null;
                        int iIntValue = ((Integer) ((Method) objColorUtils4).invoke(null, objArr5)).intValue();
                        int i12 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr2[iIntValue];
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr2[i12];
                    } else {
                        obj = null;
                        if (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion == wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                            wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion = ((wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion + cCharValue) - 1) % cCharValue;
                            wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion = ((wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion + cCharValue) - 1) % cCharValue;
                            int i13 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion;
                            int i14 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr2[i13];
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr2[i14];
                        } else {
                            int i15 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                            int i16 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion;
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr2[i15];
                            cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr2[i16];
                        }
                    }
                }
                wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion += 2;
                obj2 = obj;
            }
        }
        for (int i17 = 0; i17 < i; i17++) {
            cArr4[i17] = (char) (cArr4[i17] ^ 13722);
        }
        objArr[0] = new String(cArr4);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onPause() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = ColorUtils + 9;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onResume() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = FlutterError + 109;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = ColorUtils + 93;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    protected final void setDynamicAdapter(Dynamic dynamic) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dynamic, "");
        this.dynamicAdapter = dynamic;
        int i4 = FlutterError + 1;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(XPuzzleActivity xPuzzleActivity, List list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(xPuzzleActivity, list);
            throw null;
        }
        Unit unitColorUtils = ColorUtils(xPuzzleActivity, list);
        int i3 = ColorUtils + 117;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtils;
    }
}
