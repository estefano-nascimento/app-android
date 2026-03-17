package br.com.xpinc.stock.management.position.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.management.position.presentation.presentation.StockPositionFaqDetailViewModel;
import br.com.xpinc.stock.widget.xpviewcomponents.extensions.SomaToolbarExtensionsKt;
import com.google.common.base.Ascii;
import com.xpinc.soma.toolbar.SomaToolbar;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o._CREATION;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0003R\u001b\u0010\u0013\u001a\u00020\u00128CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/stock/management/position/presentation/StockPositionFaqDetailActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Landroid/content/Intent;", "startActivity", "(Landroid/content/Intent;)V", "finish", "Lbr/com/xpinc/stock/management/position/presentation/presentation/StockPositionFaqDetailViewModel;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/management/position/presentation/presentation/StockPositionFaqDetailViewModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionFaqDetailActivity extends BaseMvvmActivity {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion;
    private static char[] FlutterError;
    private static int IsEnabledMessageCompanion;
    private final ViewModelDelegate ColorUtils;
    private static final byte[] $$c = {78, -88, 79, -93};
    private static final int $$d = 3;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {51, 59, 75, -124, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 38;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private static int IsEnabledMessage = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r6, short r7, int r8) {
        /*
            int r6 = r6 * 4
            int r6 = 4 - r6
            int r7 = r7 + 104
            byte[] r0 = br.com.xpinc.stock.management.position.presentation.StockPositionFaqDetailActivity.$$c
            int r8 = r8 * 2
            int r8 = 1 - r8
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L24
        L14:
            r3 = r2
        L15:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r8) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L22:
            r3 = r0[r6]
        L24:
            int r3 = -r3
            int r7 = r7 + r3
            int r6 = r6 + 1
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.presentation.StockPositionFaqDetailActivity.$$e(byte, short, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r6, int r7, short r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 + 4
            int r8 = r8 * 3
            int r8 = r8 + 67
            byte[] r0 = br.com.xpinc.stock.management.position.presentation.StockPositionFaqDetailActivity.$$a
            int r1 = 25 - r7
            byte[] r1 = new byte[r1]
            int r7 = 24 - r7
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r8
            r4 = r2
            r8 = r6
            goto L2e
        L15:
            r3 = r2
        L16:
            int r6 = r6 + 1
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L25:
            int r3 = r3 + 1
            r4 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2e:
            int r6 = r6 + r3
            r3 = r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.presentation.StockPositionFaqDetailActivity.a(short, int, short, java.lang.Object[]):void");
    }

    public StockPositionFaqDetailActivity() {
        final StockPositionFaqDetailActivity stockPositionFaqDetailActivity = this;
        this.ColorUtils = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(StockPositionFaqDetailViewModel.class), stockPositionFaqDetailActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.management.position.presentation.StockPositionFaqDetailActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            private DaggerViewModelFactory FlutterError() {
                int i = 2 % 2;
                int i2 = ColorUtils + 75;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    stockPositionFaqDetailActivity.getVmFactory();
                    throw null;
                }
                DaggerViewModelFactory vmFactory = stockPositionFaqDetailActivity.getVmFactory();
                int i3 = ColorUtilsCompanion + 113;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 19;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryFlutterError = FlutterError();
                int i4 = ColorUtilsCompanion + 115;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryFlutterError;
            }
        });
    }

    static {
        IsEnabledMessageCompanion = 0;
        FlutterError();
        ColorUtilsCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(StockPositionFaqDetailActivity.class, "vm", "getVm()Lbr/com/xpinc/stock/management/position/presentation/presentation/StockPositionFaqDetailViewModel;", 0))};
        int i = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private final StockPositionFaqDetailViewModel IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockPositionFaqDetailViewModel stockPositionFaqDetailViewModel = (StockPositionFaqDetailViewModel) this.ColorUtils.FlutterError(this, ColorUtilsCompanion[0]);
        int i4 = WakelockPlusApi + 39;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockPositionFaqDetailViewModel;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        setContentView(R.layout.IsEnabledMessage);
        getLifecycle().addObserver(IsEnabledMessage());
        View viewFindViewById = findViewById(R.id.IEngagementSignalsCallback_Parcel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "");
        String string = getString(R.string.ITrustedWebActivityService_Parcel);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaToolbarExtensionsKt.FlutterError((SomaToolbar) viewFindViewById, this, string, false, 4);
        int i4 = WakelockPlusApiCompanion + 91;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(item, "");
            item.getItemId();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() == 16908332) {
            onBackPressed();
            int i3 = WakelockPlusApiCompanion + 63;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = WakelockPlusApi + 21;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return true;
        }
        obj.hashCode();
        throw null;
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.startActivity(p0);
        overridePendingTransition(br.com.xpinc.stock.shared.R.anim.ColorUtilsCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion);
        int i4 = WakelockPlusApi + 79;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.app.Activity
    public final void finish() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            super.finish();
            overridePendingTransition(br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessage);
        } else {
            super.finish();
            overridePendingTransition(br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessage);
            throw null;
        }
    }

    private static void b(boolean z, int[] iArr, byte[] bArr, Object[] objArr) throws Throwable {
        int i;
        int i2 = 2 % 2;
        _CREATION _creation = new _CREATION();
        int i3 = 0;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i6 = iArr[2];
        int i7 = iArr[3];
        char[] cArr = FlutterError;
        float f = 0.0f;
        int i8 = 65428;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i9 = 0;
            while (i9 < length) {
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i3] = Integer.valueOf(cArr[i9]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(515509154);
                    if (objColorUtils == null) {
                        byte b = (byte) ($$d - 3);
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((AudioTrack.getMinVolume() > f ? 1 : (AudioTrack.getMinVolume() == f ? 0 : -1)) + i8), 3080 - ((Process.getThreadPriority(i3) + 20) >> 6), 40 - (KeyEvent.getMaxKeyCode() >> 16), -452356506, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    cArr2[i9] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i9++;
                    i3 = 0;
                    f = 0.0f;
                    i8 = 65428;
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
        char[] cArr3 = new char[i5];
        System.arraycopy(cArr, i4, cArr3, 0, i5);
        if (bArr != null) {
            char[] cArr4 = new char[i5];
            _creation.FlutterError = 0;
            char c = 0;
            while (_creation.FlutterError < i5) {
                if (bArr[_creation.FlutterError] == 1) {
                    int i10 = $10 + 57;
                    $11 = i10 % 128;
                    int i11 = i10 % 2;
                    int i12 = _creation.FlutterError;
                    Object[] objArr3 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-1316338894);
                    if (objColorUtils2 == null) {
                        char mirror = (char) ('0' - AndroidCharacter.getMirror('0'));
                        int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 982;
                        int packedPositionChild2 = 47 - ExpandableListView.getPackedPositionChild(0L);
                        byte b3 = (byte) ($$d - 3);
                        byte b4 = (byte) (b3 + 1);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(mirror, packedPositionChild, packedPositionChild2, 1245306614, false, $$e(b3, b4, (byte) (b4 - 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i12] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                } else {
                    int i13 = _creation.FlutterError;
                    Object[] objArr4 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c)};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(1757979146);
                    if (objColorUtils3 == null) {
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 220, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 27, -1820639282, false, "f", new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i13] = ((Character) ((Method) objColorUtils3).invoke(null, objArr4)).charValue();
                }
                c = cArr4[_creation.FlutterError];
                Object[] objArr5 = {_creation, _creation};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1513402235);
                if (objColorUtils4 == null) {
                    char threadPriority = (char) (65428 - ((Process.getThreadPriority(0) + 20) >> 6));
                    int iIndexOf = 3079 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                    int packedPositionChild3 = 39 - ExpandableListView.getPackedPositionChild(0L);
                    byte b5 = (byte) ($$d - 3);
                    byte b6 = (byte) (b5 + 2);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, iIndexOf, packedPositionChild3, 1584975169, false, $$e(b5, b6, (byte) (b6 - 2)), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i7 > 0) {
            char[] cArr5 = new char[i5];
            i = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i5);
            int i14 = i5 - i7;
            System.arraycopy(cArr5, 0, cArr3, i14, i7);
            System.arraycopy(cArr5, i7, cArr3, 0, i14);
        } else {
            i = 0;
        }
        if (z) {
            char[] cArr6 = new char[i5];
            _creation.FlutterError = i;
            while (_creation.FlutterError < i5) {
                cArr6[_creation.FlutterError] = cArr3[(i5 - _creation.FlutterError) - 1];
                _creation.FlutterError++;
                int i15 = $10 + 7;
                $11 = i15 % 128;
                int i16 = i15 % 2;
            }
            cArr3 = cArr6;
        }
        if (i6 > 0) {
            int i17 = 0;
            while (true) {
                _creation.FlutterError = i17;
                if (_creation.FlutterError >= i5) {
                    break;
                }
                cArr3[_creation.FlutterError] = (char) (cArr3[_creation.FlutterError] - iArr[2]);
                i17 = _creation.FlutterError + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cIndexOf = (char) TextUtils.indexOf("", "", 0, 0);
            int i4 = 872 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
            int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 35;
            Object[] objArr2 = new Object[1];
            a(r1[11], r1[15], (byte) (-$$a[18]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, i4, packedPositionType, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(false, new int[]{0, 22, 0, 0}, new byte[]{1, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(true, new int[]{22, 15, 0, 0}, new byte[]{1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 1, 1, 1}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char keyRepeatDelay = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
            int packedPositionGroup = 872 - ExpandableListView.getPackedPositionGroup(0L);
            int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0) + 36;
            byte[] bArr = $$a;
            Object[] objArr5 = new Object[1];
            a((byte) (-bArr[12]), (byte) (-bArr[23]), bArr[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatDelay, packedPositionGroup, iIndexOf, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i5 = WakelockPlusApiCompanion + 63;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
                int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 872;
                int i7 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 35;
                byte b = (byte) ($$b & 248);
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(b, bArr2[24], bArr2[8], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, iCombineMeasuredStates, i7, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i8 = ((int[]) objArr7[2])[0];
            int i9 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i10 = ~System.identityHashCode(this);
            int i11 = (((~((-365021497) | i10)) | 83951624) * (-241)) + 1416990984 + (((~(i10 | (-281069873))) | 706617412) * 241) + 344287502;
            int i12 = (i11 << 13) ^ i11;
            int i13 = i12 ^ (i12 >>> 17);
            ((int[]) objArr[0])[0] = i13 ^ (i13 << 5);
            int i14 = WakelockPlusApi + 55;
            WakelockPlusApiCompanion = i14 % 128;
            int i15 = i14 % 2;
        } else {
            Object[] objArr8 = new Object[1];
            b(true, new int[]{37, 16, 48, 0}, new byte[]{1, 0, 1, 1, 0, 0, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(false, new int[]{53, 16, 196, 9}, new byte[]{1, 1, 1, 0, 1, 1, 0, 1, 1, 0, 1, 1, 1, 0, 1, 1}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {702657759};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1188, 33 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 344287502, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char size = (char) View.MeasureSpec.getSize(0);
                    int capsMode = 872 - TextUtils.getCapsMode("", 0, 0);
                    int iGreen = 35 - Color.green(0);
                    byte b2 = (byte) ($$b & 248);
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(b2, bArr3[24], bArr3[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(size, capsMode, iGreen, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (Process.myTid() >> 22), Process.getGidForName("") + 1091, 51 - TextUtils.lastIndexOf("", '0', 0, 0)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0') + 1);
                    int i16 = 871 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                    int iCombineMeasuredStates2 = View.combineMeasuredStates(0, 0) + 35;
                    byte b3 = (byte) ($$b & 248);
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(b3, bArr4[24], bArr4[8], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, i16, iCombineMeasuredStates2, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(false, new int[]{0, 22, 0, 0}, new byte[]{1, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0, 0}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(true, new int[]{22, 15, 0, 0}, new byte[]{1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0, 1, 1, 1, 1}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                        int iIndexOf2 = 872 - TextUtils.indexOf("", "");
                        int i17 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 34;
                        byte[] bArr5 = $$a;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-bArr5[12]), (byte) (-bArr5[23]), bArr5[15], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel, iIndexOf2, i17, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cKeyCodeFromString2 = (char) KeyEvent.keyCodeFromString("");
                        int iAxisFromString = MotionEvent.axisFromString("") + 873;
                        int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 35;
                        Object[] objArr18 = new Object[1];
                        a(r6[11], r6[15], (byte) (-$$a[18]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString2, iAxisFromString, pressedStateDuration, 573025130, false, (String) objArr18[0], null);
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
            int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_scroll_to_later_years).substring(6, 8).codePointAt(0) + 2134285416;
            int i23 = ~iCodePointAt;
            int i24 = i20 + 1144856996 + (((~(iCodePointAt | 325229054)) | (~((-291637639) | i23)) | (-863952895)) * (-68)) + ((~((-538723841) | i23)) * (-68)) + (((~((-325229055) | i23)) | (-830361479)) * 68);
            int i25 = (i24 << 13) ^ i24;
            int i26 = i25 ^ (i25 >>> 17);
            ((int[]) objArr19[0])[0] = i26 ^ (i26 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i27 = 0;
            while (i27 < strArr3.length) {
                int i28 = WakelockPlusApi + 89;
                WakelockPlusApiCompanion = i28 % 128;
                if (i28 % 2 == 0) {
                    arrayList.add(strArr3[i27]);
                    i27 += 7;
                } else {
                    arrayList.add(strArr3[i27]);
                    i27++;
                }
            }
        }
        Toast.makeText((Context) null, i19 / (((i19 - 1) * i19) % 2), 0).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i29 = ((int[]) objArr[0])[0];
        int i30 = ((int[]) objArr[2])[0];
        int i31 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int i32 = ~(System.identityHashCode(this) | 738165926);
        int i33 = i29 + ((589201440 | i32) * (-196)) + 1542687596 + ((i32 | 148964486) * 196);
        int i34 = (i33 << 13) ^ i33;
        int i35 = i34 ^ (i34 >>> 17);
        ((int[]) objArr20[0])[0] = i35 ^ (i35 << 5);
        int i36 = WakelockPlusApiCompanion + 35;
        WakelockPlusApi = i36 % 128;
        int i37 = i36 % 2;
    }

    static void FlutterError() {
        FlutterError = new char[]{7789, 7738, 7732, 7734, 7725, 7729, 7739, 7700, 7699, 7724, 7693, 7709, 7739, 7723, 7726, 7729, 7732, 7685, 7690, 7728, 7732, 7738, 7791, 7732, 7734, 7731, 7725, 7739, 7742, 7686, 7686, 7737, 7729, 7724, 7733, 7739, 7733, 7699, 7876, 7873, 7934, 7931, 7883, 7725, 7719, 7879, 7882, 7883, 7712, 7722, 7878, 7878, 7880, 7875, 8057, 8005, 8051, 8044, 8004, 8000, 8048, 8053, 8054, 8055, 8053, 8048, 8040, 8047, 8047};
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApi + 1;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 29;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApi + 35;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
