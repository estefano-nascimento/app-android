package br.com.xpinc.mobile.commons.base;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.widget.ExpandableListView;
import android.widget.Toast;
import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.android.support.DaggerAppCompatActivity;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u0004H\u0086\b¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\rR\"\u0010\u0018\u001a\u00020\u00178\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010&\u001a\u00020%8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+"}, d2 = {"Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "VM", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "appViewModel", "()Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "Landroid/content/Intent;", "intent", "", "onNewIntent", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "hasFocus", "onWindowFocusChanged", "(Z)V", "handleIntent", "Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;", "vmFactory", "Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;", "getVmFactory", "()Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;", "setVmFactory", "(Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;)V", "Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfig;", "securityScreenCachingConfig", "Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfig;", "getSecurityScreenCachingConfig", "()Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfig;", "setSecurityScreenCachingConfig", "(Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfig;)V", "Lbr/com/xpinc/mobile/commons/adobe/IAdobe;", MessagingConstants.ContentCard.UIKeys.ADOBE, "Lbr/com/xpinc/mobile/commons/adobe/IAdobe;", "getAdobe", "()Lbr/com/xpinc/mobile/commons/adobe/IAdobe;", "setAdobe", "(Lbr/com/xpinc/mobile/commons/adobe/IAdobe;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BaseMvvmActivity extends DaggerAppCompatActivity {

    @Inject
    public IAdobe adobe;

    @Inject
    public SecurityScreenCachingConfig securityScreenCachingConfig;

    @Inject
    public DaggerViewModelFactory vmFactory;
    private static final byte[] $$m = {46, 47, 92, Ascii.DC2};
    private static final int $$n = 176;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$g = {5, 34, Ascii.RS, -46, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$h = 255;
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;
    private static char ColorUtilsCompanion = 63165;
    private static char ColorUtils = 24532;
    private static char IsEnabledMessageCompanion = 52955;
    private static char FlutterError = 7031;

    /* JADX WARN: Removed duplicated region for block: B:44:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0025 -> B:47:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$o(short r6, byte r7, byte r8) {
        /*
            int r8 = r8 * 2
            int r8 = r8 + 107
            int r7 = r7 * 4
            int r7 = r7 + 1
            int r6 = r6 * 2
            int r6 = r6 + 4
            byte[] r0 = br.com.xpinc.mobile.commons.base.BaseMvvmActivity.$$m
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r8
            r5 = r2
            r8 = r6
            goto L27
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r8
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r3 = r0[r6]
        L27:
            int r3 = -r3
            int r6 = r6 + 1
            int r8 = r8 + r3
            r3 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.base.BaseMvvmActivity.$$o(short, byte, byte):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0024 -> B:47:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void e(byte r6, int r7, short r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 3
            int r6 = r6 + 4
            int r7 = r7 * 3
            int r7 = r7 + 67
            byte[] r0 = br.com.xpinc.mobile.commons.base.BaseMvvmActivity.$$g
            int r1 = r8 + 10
            byte[] r1 = new byte[r1]
            int r8 = r8 + 9
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r8
            r4 = r2
            goto L2c
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L24:
            int r3 = r3 + 1
            r4 = r0[r6]
            r5 = r3
            r3 = r7
            r7 = r4
            r4 = r5
        L2c:
            int r7 = -r7
            int r7 = r7 + r3
            int r6 = r6 + 1
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.base.BaseMvvmActivity.e(byte, int, short, java.lang.Object[]):void");
    }

    public final DaggerViewModelFactory getVmFactory() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        DaggerViewModelFactory daggerViewModelFactory = this.vmFactory;
        if (daggerViewModelFactory != null) {
            return daggerViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = IsEnabledMessage + 65;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    public final SecurityScreenCachingConfig getSecurityScreenCachingConfig() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SecurityScreenCachingConfig securityScreenCachingConfig = this.securityScreenCachingConfig;
        if (securityScreenCachingConfig != null) {
            return securityScreenCachingConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = IsEnabledMessage + 99;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final IAdobe getAdobe() {
        int i = 2 % 2;
        IAdobe iAdobe = this.adobe;
        if (iAdobe == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = IsEnabledMessage;
        int i3 = i2 + 45;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 53;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 85 / 0;
        }
        return iAdobe;
    }

    /* JADX INFO: renamed from: br.com.xpinc.mobile.commons.base.BaseMvvmActivity$appViewModel$1 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class AnonymousClass1 implements Function0<DaggerViewModelFactory> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private DaggerViewModelFactory IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 19;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            DaggerViewModelFactory vmFactory = BaseMvvmActivity.this.getVmFactory();
            int i4 = IsEnabledMessageCompanion + 103;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 78 / 0;
            }
            return vmFactory;
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ DaggerViewModelFactory invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 11;
            IsEnabledMessageCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                IsEnabledMessageCompanion();
                obj.hashCode();
                throw null;
            }
            DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = IsEnabledMessageCompanion + 107;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                return daggerViewModelFactoryIsEnabledMessageCompanion;
            }
            obj.hashCode();
            throw null;
        }

        public AnonymousClass1() {
        }
    }

    public final /* synthetic */ <VM extends BaseViewModel> ViewModelDelegate<VM> appViewModel() {
        int i = 2 % 2;
        Intrinsics.reifiedOperationMarker(4, "VM");
        ViewModelDelegate<VM> viewModelDelegate = new ViewModelDelegate<>(Reflection.getOrCreateKotlinClass(BaseViewModel.class), this, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.mobile.commons.base.BaseMvvmActivity.appViewModel.1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i2 = 2 % 2;
                int i22 = ColorUtils + 19;
                IsEnabledMessageCompanion = i22 % 128;
                int i3 = i22 % 2;
                DaggerViewModelFactory vmFactory = BaseMvvmActivity.this.getVmFactory();
                int i4 = IsEnabledMessageCompanion + 103;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 78 / 0;
                }
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i2 = 2 % 2;
                int i22 = ColorUtils + 11;
                IsEnabledMessageCompanion = i22 % 128;
                Object obj = null;
                if (i22 % 2 != 0) {
                    IsEnabledMessageCompanion();
                    obj.hashCode();
                    throw null;
                }
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i3 = IsEnabledMessageCompanion + 107;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    return daggerViewModelFactoryIsEnabledMessageCompanion;
                }
                obj.hashCode();
                throw null;
            }

            public AnonymousClass1() {
            }
        });
        int i2 = IsEnabledMessage + 67;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return viewModelDelegate;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(intent, "");
            super.onNewIntent(intent);
            handleIntent(intent);
        } else {
            Intrinsics.checkNotNullParameter(intent, "");
            super.onNewIntent(intent);
            handleIntent(intent);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static void f(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2;
        int i3 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1 wakelockPlusApiCompanionExternalSyntheticLambda1 = new WakelockPlusApiCompanionExternalSyntheticLambda1();
        char[] cArr2 = new char[cArr.length];
        wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion = 0;
        char[] cArr3 = new char[2];
        while (wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion < cArr.length) {
            int i4 = $10 + 121;
            $11 = i4 % 128;
            int i5 = i4 % i2;
            cArr3[0] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
            cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1];
            int i6 = 58224;
            int i7 = 0;
            while (i7 < 16) {
                int i8 = $10 + 67;
                $11 = i8 % 128;
                int i9 = i8 % i2;
                char c = cArr3[1];
                char c2 = cArr3[0];
                int i10 = (c2 + i6) ^ ((c2 << 4) + ((char) (((long) IsEnabledMessageCompanion) ^ 4302155562274205189L)));
                int i11 = c2 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(FlutterError);
                    objArr2[i2] = Integer.valueOf(i11);
                    objArr2[1] = Integer.valueOf(i10);
                    objArr2[0] = Integer.valueOf(c);
                    Object objColorUtils = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils == null) {
                        byte b = (byte) 0;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.lastIndexOf("", '0', 0)), TextUtils.lastIndexOf("", '0') + 908, (ViewConfiguration.getTouchSlop() >> 8) + 37, 418503545, false, $$o(b, b2, b2), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    char cCharValue = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    cArr3[1] = cCharValue;
                    Object[] objArr3 = {Integer.valueOf(cArr3[0]), Integer.valueOf((cCharValue + i6) ^ ((cCharValue << 4) + ((char) (((long) ColorUtilsCompanion) ^ 4302155562274205189L)))), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(ColorUtils)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getLongPressTimeout() >> 16), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 906, (ViewConfiguration.getTouchSlop() >> 8) + 37, 418503545, false, $$o(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr3[0] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                    i6 -= 40503;
                    i7++;
                    i2 = 2;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion] = cArr3[0];
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1] = cArr3[1];
            Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda1, wakelockPlusApiCompanionExternalSyntheticLambda1};
            Object objColorUtils3 = ICustomTabsService.ColorUtils(2009783849);
            if (objColorUtils3 == null) {
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) View.combineMeasuredStates(0, 0), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 46, 27 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), -1938209811, false, "l", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils3).invoke(null, objArr4);
            i2 = 2;
        }
        String str = new String(cArr2, 0, i);
        int i12 = $10 + 103;
        $11 = i12 % 128;
        if (i12 % 2 == 0) {
            throw null;
        }
        objArr[0] = str;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char jumpTapTimeout = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
            int i4 = 872 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
            int iKeyCodeFromString = 35 - KeyEvent.keyCodeFromString("");
            byte[] bArr = $$g;
            Object[] objArr2 = new Object[1];
            e(bArr[15], bArr[18], bArr[23], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(jumpTapTimeout, i4, iKeyCodeFromString, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        f(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_suggestions_available).substring(0, 3).codePointAt(0) - 61, new char[]{3994, 59825, 36726, 2352, 9580, 61426, 64046, 28805, 24851, 19592, 45641, 37966, 15811, 46667, 3853, 36509, 32080, 26868, 24850, 28876, 33591, 21447}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        f(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) - 96, new char[]{60918, 40779, 29787, 46662, 1443, 31571, 27081, 19044, 40417, 20040, 38532, 3826, 63101, 43870, 31849, 4681}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
            int i5 = 872 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
            int offsetAfter = TextUtils.getOffsetAfter("", 0) + 35;
            byte b = (byte) ($$h & 8);
            byte b2 = $$g[15];
            Object[] objArr5 = new Object[1];
            e(b, b2, b2, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c, i5, offsetAfter, -1719256914, false, (String) objArr5[0], null);
        }
        if (j != ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object[] objArr6 = new Object[1];
            f(TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 17, new char[]{32758, 48936, 7156, 56334, 15409, 37198, 3994, 59825, 35775, 23701, 54513, 28634, 45734, 21388, 11942, 8257}, objArr6);
            Class<?> cls2 = Class.forName((String) objArr6[0]);
            Object[] objArr7 = new Object[1];
            f(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, new char[]{12963, 65507, 12868, 14683, 45626, 25719, 32730, 34771, 726, 46867, 22930, 49255, 46083, 45585, 34763, 41123}, objArr7);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr7[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr8 = {-827601959};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getTrimmedLength(""), 1188 - (Process.myPid() >> 22), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr9 = {Integer.valueOf(iIntValue), 0, 317580684, ((Constructor) objColorUtils3).newInstance(objArr8), false};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils4 == null) {
                    char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                    int deadChar = KeyEvent.getDeadChar(0, 0) + 872;
                    int i6 = 36 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                    byte[] bArr2 = $$g;
                    Object[] objArr10 = new Object[1];
                    e(bArr2[34], bArr2[11], bArr2[18], objArr10);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, deadChar, i6, -905420359, false, (String) objArr10[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((-1) - TextUtils.lastIndexOf("", '0')), KeyEvent.getDeadChar(0, 0) + 1090, 52 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils4).invoke(null, objArr9);
                Object objColorUtils5 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils5 == null) {
                    char cBlue = (char) Color.blue(0);
                    int i7 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 871;
                    int iIndexOf = 35 - TextUtils.indexOf("", "");
                    byte[] bArr3 = $$g;
                    Object[] objArr11 = new Object[1];
                    e(bArr3[34], bArr3[11], bArr3[18], objArr11);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cBlue, i7, iIndexOf, 1224434860, false, (String) objArr11[0], null);
                }
                ((Field) objColorUtils5).set(null, objArr);
                try {
                    Object[] objArr12 = new Object[1];
                    f(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_error_hw_not_present).substring(4, 6).codePointAt(1) - 78, new char[]{3994, 59825, 36726, 2352, 9580, 61426, 64046, 28805, 24851, 19592, 45641, 37966, 15811, 46667, 3853, 36509, 32080, 26868, 24850, 28876, 33591, 21447}, objArr12);
                    Class<?> cls3 = Class.forName((String) objArr12[0]);
                    Object[] objArr13 = new Object[1];
                    f(15 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), new char[]{60918, 40779, 29787, 46662, 1443, 31571, 27081, 19044, 40417, 20040, 38532, 3826, 63101, 43870, 31849, 4681}, objArr13);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr13[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils6 == null) {
                        char cGreen = (char) Color.green(0);
                        int minimumFlingVelocity = 872 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        int longPressTimeout = 35 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        byte b3 = (byte) ($$h & 8);
                        byte b4 = $$g[15];
                        Object[] objArr14 = new Object[1];
                        e(b3, b4, b4, objArr14);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cGreen, minimumFlingVelocity, longPressTimeout, -1719256914, false, (String) objArr14[0], null);
                    }
                    ((Field) objColorUtils6).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils7 == null) {
                        char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0'));
                        int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 872;
                        int iIndexOf2 = TextUtils.indexOf("", "") + 35;
                        byte[] bArr4 = $$g;
                        Object[] objArr15 = new Object[1];
                        e(bArr4[15], bArr4[18], bArr4[23], objArr15);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, packedPositionGroup, iIndexOf2, 573025130, false, (String) objArr15[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf2);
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
        } else {
            int i8 = ToggleMessage + 97;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            Object objColorUtils8 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils8 == null) {
                int iRed = Color.red(0) + 872;
                int iIndexOf3 = 35 - TextUtils.indexOf("", "", 0, 0);
                byte[] bArr5 = $$g;
                Object[] objArr16 = new Object[1];
                e(bArr5[34], bArr5[11], bArr5[18], objArr16);
                objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), iRed, iIndexOf3, 1224434860, false, (String) objArr16[0], null);
            }
            Object[] objArr17 = (Object[]) ((Field) objColorUtils8).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i10 = ((int[]) objArr17[2])[0];
            int i11 = ((int[]) objArr17[3])[0];
            String[] strArr = (String[]) objArr17[1];
            int i12 = ~System.identityHashCode(this);
            int i13 = ((206844020 + (((~(1054790907 | i12)) | 100799625) * (-828))) + ((i12 | 1054790907) * (-828))) - 1170930052;
            int i14 = (i13 << 13) ^ i13;
            int i15 = i14 ^ (i14 >>> 17);
            ((int[]) objArr[0])[0] = i15 ^ (i15 << 5);
        }
        int i16 = ((int[]) objArr[3])[0];
        int i17 = ((int[]) objArr[2])[0];
        if (i17 == i16) {
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i18 = ((int[]) objArr[0])[0];
            int i19 = ((int[]) objArr[2])[0];
            int i20 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i21 = ~((~((int) SystemClock.elapsedRealtime())) | 416032216);
            int i22 = i18 + ((281551952 | i21) * (-374)) + 325826996 + ((i21 | 134480264) * 374);
            int i23 = (i22 << 13) ^ i22;
            int i24 = i23 ^ (i23 >>> 17);
            ((int[]) objArr18[0])[0] = i24 ^ (i24 << 5);
            super.onCreate(savedInstanceState);
            Intent intent = getIntent();
            int i25 = ((int[]) objArr18[0])[0];
            int i26 = i25 * i25;
            int i27 = -(2028559922 * i25);
            int i28 = (i26 & i27) + (i26 | i27);
            int i29 = -(i25 * (-1887431728));
            int i30 = (i28 & i29) + (i29 | i28);
            int i31 = ((i30 | (-1239780863)) << 1) - ((-1239780863) ^ i30);
            int i32 = i31 >> 27;
            int i33 = (((i32 & (-63)) + (i32 | (-63))) / 32) + 1;
            int i34 = ((i31 | i33) << 1) - (i33 ^ i31);
            int i35 = ((i31 >> 28) - 31) / 16;
            int i36 = -(i34 ^ ((i35 & 1) + (i35 | 1)));
            int i37 = ((i36 | 3) << 1) - (i36 ^ 3);
            int i38 = i37 >> 15;
            int i39 = ((((-262143) | i38) << 1) - (i38 ^ (-262143))) / 131072;
            int i40 = ((i39 | 1) << 1) - (i39 ^ 1);
            Intrinsics.checkNotNullExpressionValue(intent, "10\\26\\18\\28\\getIntent(...)".substring(33120 / (((-((i40 ^ 1) + ((i40 & 1) << 1))) & i37) * 920)));
            handleIntent(intent);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            for (String str : strArr3) {
                arrayList.add(str);
            }
        }
        throw new RuntimeException(String.valueOf(i17));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            super.onWindowFocusChanged(hasFocus);
            getSecurityScreenCachingConfig();
            Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        super.onWindowFocusChanged(hasFocus);
        SecurityScreenCachingConfig securityScreenCachingConfig = getSecurityScreenCachingConfig();
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        if (simpleName == null) {
            int i3 = IsEnabledMessage + 41;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            simpleName = "";
        }
        securityScreenCachingConfig.ColorUtils(simpleName, hasFocus, new Function0() { // from class: br.com.xpinc.mobile.commons.base.BaseMvvmActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 37;
                ColorUtils = i6 % 128;
                Object obj2 = null;
                if (i6 % 2 == 0) {
                    BaseMvvmActivity.$r8$lambda$995KE3FZukbHXoA0lbFcYBwajSc(this.FlutterError);
                    obj2.hashCode();
                    throw null;
                }
                Unit unit$r8$lambda$995KE3FZukbHXoA0lbFcYBwajSc = BaseMvvmActivity.$r8$lambda$995KE3FZukbHXoA0lbFcYBwajSc(this.FlutterError);
                int i7 = ColorUtils + 71;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    return unit$r8$lambda$995KE3FZukbHXoA0lbFcYBwajSc;
                }
                obj2.hashCode();
                throw null;
            }
        }, new Function0() { // from class: br.com.xpinc.mobile.commons.base.BaseMvvmActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 75;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                BaseMvvmActivity baseMvvmActivity = this.FlutterError;
                if (i7 == 0) {
                    return BaseMvvmActivity.$r8$lambda$SHNwyYqIQK04zHfvBVnvkhhY3jc(baseMvvmActivity);
                }
                BaseMvvmActivity.$r8$lambda$SHNwyYqIQK04zHfvBVnvkhhY3jc(baseMvvmActivity);
                throw null;
            }
        });
    }

    private static final Unit onWindowFocusChanged$lambda$0(BaseMvvmActivity baseMvvmActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(baseMvvmActivity, "");
        Window window = baseMvvmActivity.getWindow();
        if (window != null) {
            window.setFlags(8192, 8192);
        }
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 11;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit onWindowFocusChanged$lambda$1(BaseMvvmActivity baseMvvmActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(baseMvvmActivity, "");
        Window window = baseMvvmActivity.getWindow();
        if (window != null) {
            window.clearFlags(8192);
            int i2 = ToggleMessage + 121;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
        }
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 53;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void handleIntent(Intent intent) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            String action = intent.getAction();
            Uri data = intent.getData();
            if (Intrinsics.areEqual(action, "android.intent.action.VIEW")) {
                int i3 = ToggleMessage + 9;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                if (data != null) {
                    IAdobe adobe = getAdobe();
                    String string = data.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    adobe.ColorUtilsCompanion(string);
                    int i5 = ToggleMessage + 45;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return;
                }
                return;
            }
            return;
        }
        String action2 = intent.getAction();
        intent.getData();
        Intrinsics.areEqual(action2, "android.intent.action.VIEW");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cIndexOf = (char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1);
            int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 872;
            int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 35;
            byte[] bArr = $$g;
            Object[] objArr2 = new Object[1];
            e(bArr[15], bArr[18], bArr[23], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iResolveOpacity, threadPriority, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        f((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 22, new char[]{3994, 59825, 36726, 2352, 9580, 61426, 64046, 28805, 24851, 19592, 45641, 37966, 15811, 46667, 3853, 36509, 32080, 26868, 24850, 28876, 33591, 21447}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        f(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_bottom_sheet_pane_title).substring(6, 7).codePointAt(0) - 17, new char[]{60918, 40779, 29787, 46662, 1443, 31571, 27081, 19044, 40417, 20040, 38532, 3826, 63101, 43870, 31849, 4681}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
            int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 872;
            int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 35;
            byte b = (byte) ($$h & 8);
            byte b2 = $$g[15];
            Object[] objArr5 = new Object[1];
            e(b, b2, b2, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup, scrollBarSize, maximumDrawingCacheSize, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i2 = IsEnabledMessage + 11;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cIndexOf2 = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0'));
                int iIndexOf = 872 - TextUtils.indexOf("", "", 0);
                int fadingEdgeLength = 35 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                byte[] bArr2 = $$g;
                Object[] objArr6 = new Object[1];
                e(bArr2[34], bArr2[11], bArr2[18], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf2, iIndexOf, fadingEdgeLength, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iMyTid = Process.myTid();
            int i6 = (-1717340310) + (((~((~iMyTid) | 881724142)) | (-887021311)) * 529) + (((~(iMyTid | 881724142)) | (-273866391)) * 529) + 1348251550;
            int i7 = (i6 << 13) ^ i6;
            int i8 = i7 ^ (i7 >>> 17);
            ((int[]) objArr[0])[0] = i8 ^ (i8 << 5);
            int i9 = ToggleMessage + 39;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
        } else {
            Object[] objArr8 = new Object[1];
            f(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(3) - 16, new char[]{32758, 48936, 7156, 56334, 15409, 37198, 3994, 59825, 35775, 23701, 54513, 28634, 45734, 21388, 11942, 8257}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            f(16 - Gravity.getAbsoluteGravity(0, 0), new char[]{12963, 65507, 12868, 14683, 45626, 25719, 32730, 34771, 726, 46867, 22930, 49255, 46083, 45585, 34763, 41123}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1008342168};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.blue(0), TextUtils.getTrimmedLength("") + 1188, ExpandableListView.getPackedPositionChild(0L) + 34, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1348251550, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c = (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)));
                    int iCombineMeasuredStates = 872 - View.combineMeasuredStates(0, 0);
                    int i11 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 36;
                    byte[] bArr3 = $$g;
                    Object[] objArr12 = new Object[1];
                    e(bArr3[34], bArr3[11], bArr3[18], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c, iCombineMeasuredStates, i11, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getDoubleTapTimeout() >> 16), 1089 - TextUtils.indexOf((CharSequence) "", '0'), (ViewConfiguration.getEdgeSlop() >> 16) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                    int iIndexOf2 = TextUtils.indexOf((CharSequence) "", '0', 0) + 873;
                    int deadChar = KeyEvent.getDeadChar(0, 0) + 35;
                    byte[] bArr4 = $$g;
                    Object[] objArr13 = new Object[1];
                    e(bArr4[34], bArr4[11], bArr4[18], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cResolveOpacity, iIndexOf2, deadChar, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    f(View.resolveSizeAndState(0, 0, 0) + 22, new char[]{3994, 59825, 36726, 2352, 9580, 61426, 64046, 28805, 24851, 19592, 45641, 37966, 15811, 46667, 3853, 36509, 32080, 26868, 24850, 28876, 33591, 21447}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    f(View.getDefaultSize(0, 0) + 15, new char[]{60918, 40779, 29787, 46662, 1443, 31571, 27081, 19044, 40417, 20040, 38532, 3826, 63101, 43870, 31849, 4681}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char keyRepeatDelay = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
                        int offsetBefore = TextUtils.getOffsetBefore("", 0) + 872;
                        int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 35;
                        byte b3 = (byte) ($$h & 8);
                        byte b4 = $$g[15];
                        Object[] objArr16 = new Object[1];
                        e(b3, b4, b4, objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatDelay, offsetBefore, windowTouchSlop, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
                        int deadChar2 = KeyEvent.getDeadChar(0, 0) + 872;
                        int offsetBefore2 = 35 - TextUtils.getOffsetBefore("", 0);
                        byte[] bArr5 = $$g;
                        Object[] objArr17 = new Object[1];
                        e(bArr5[15], bArr5[18], bArr5[23], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity, deadChar2, offsetBefore2, 573025130, false, (String) objArr17[0], null);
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
        int i12 = ((int[]) objArr[3])[0];
        int i13 = ((int[]) objArr[2])[0];
        if (i13 == i12) {
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i14 = ((int[]) objArr[0])[0];
            int i15 = ((int[]) objArr[2])[0];
            int i16 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i17 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().screenLayout;
            int i18 = ~i17;
            int i19 = i14 + 1824273476 + (((~(i18 | 708105360)) | (~((-447485173) | i18)) | 277348452) * 464) + (((-170136721) | i17) * (-464)) + (((~(i17 | 708105360)) | 277348452) * 464);
            int i20 = (i19 << 13) ^ i19;
            int i21 = i20 ^ (i20 >>> 17);
            ((int[]) objArr18[0])[0] = i21 ^ (i21 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i22 = 0;
            while (i22 < strArr3.length) {
                int i23 = ToggleMessage + 97;
                IsEnabledMessage = i23 % 128;
                if (i23 % 2 != 0) {
                    arrayList.add(strArr3[i22]);
                } else {
                    arrayList.add(strArr3[i22]);
                    i22++;
                }
            }
        }
        Toast.makeText((Context) null, i13 / (((i13 - 1) * i13) % 2), 0).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i24 = ((int[]) objArr[0])[0];
        int i25 = ((int[]) objArr[2])[0];
        int i26 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        int i27 = i24 + (((29868964 + (((~((-928319639) | iFreeMemory)) | (-227270895)) * (-948))) + ((~((~iFreeMemory) | (-83951751))) * (-948))) - 1596841716);
        int i28 = (i27 << 13) ^ i27;
        int i29 = i28 ^ (i28 >>> 17);
        ((int[]) objArr19[0])[0] = i29 ^ (i29 << 5);
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onPause() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = IsEnabledMessage + 55;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onResume() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 == 0) {
            throw null;
        }
        int i4 = ToggleMessage + 95;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = ToggleMessage + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setVmFactory(DaggerViewModelFactory daggerViewModelFactory) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(daggerViewModelFactory, "");
        this.vmFactory = daggerViewModelFactory;
        int i4 = ToggleMessage + 107;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setSecurityScreenCachingConfig(SecurityScreenCachingConfig securityScreenCachingConfig) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(securityScreenCachingConfig, "");
        this.securityScreenCachingConfig = securityScreenCachingConfig;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setAdobe(IAdobe iAdobe) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iAdobe, "");
        this.adobe = iAdobe;
        if (i3 != 0) {
            int i4 = 60 / 0;
        }
        int i5 = ToggleMessage + 17;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ Unit $r8$lambda$SHNwyYqIQK04zHfvBVnvkhhY3jc(BaseMvvmActivity baseMvvmActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return onWindowFocusChanged$lambda$1(baseMvvmActivity);
        }
        onWindowFocusChanged$lambda$1(baseMvvmActivity);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$995KE3FZukbHXoA0lbFcYBwajSc(BaseMvvmActivity baseMvvmActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitOnWindowFocusChanged$lambda$0 = onWindowFocusChanged$lambda$0(baseMvvmActivity);
        int i4 = IsEnabledMessage + 123;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unitOnWindowFocusChanged$lambda$0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
