package br.com.xpinc.acquisition.base.presentation;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentManager.PopBackStackState;
import br.com.rico.mobile.R;
import br.com.xpinc.acquisition.base.databinding.ActivityBaseAcquisitionBinding;
import br.com.xpinc.acquisition.components.toolbar.model.AcquisitionToolbarVO;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o.ArtificialStackFrames;
import o.ICustomTabsService;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0003R\u0016\u0010\u000e\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013R\u0016\u0010\u000f\u001a\u00020\u000b8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0016\u0010\u0010\u001a\u00020\u000b8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014"}, d2 = {"Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "ColorUtils", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "onBackPressed", "Lbr/com/xpinc/acquisition/base/databinding/ActivityBaseAcquisitionBinding;", "Lbr/com/xpinc/acquisition/base/databinding/ActivityBaseAcquisitionBinding;", "Z", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class AcquisitionBaseActivity extends BaseMvvmActivity {

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static char[] FlutterError;
    private static long IsEnabledMessage;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public boolean IsEnabledMessageCompanion = true;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ActivityBaseAcquisitionBinding ColorUtils;
    private static final byte[] $$c = {Ascii.FF, -121, 59, -20};
    private static final int $$d = 103;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {108, PSSSigner.TRAILER_IMPLICIT, 74, -36, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 204;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 0;
    private static int Messages_gKt = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r6, byte r7, int r8) {
        /*
            int r6 = r6 * 2
            int r6 = r6 + 4
            int r7 = r7 * 3
            int r7 = 101 - r7
            byte[] r0 = br.com.xpinc.acquisition.base.presentation.AcquisitionBaseActivity.$$c
            int r8 = r8 * 2
            int r1 = r8 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L17
            r7 = r6
            r3 = r8
            r4 = r2
            goto L2c
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r8) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            int r3 = r3 + 1
            r4 = r0[r6]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2c:
            int r6 = -r6
            int r6 = r6 + r3
            int r7 = r7 + 1
            r3 = r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.presentation.AcquisitionBaseActivity.$$e(byte, byte, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 + 4
            byte[] r0 = br.com.xpinc.acquisition.base.presentation.AcquisitionBaseActivity.$$a
            int r8 = 25 - r8
            int r7 = r7 * 3
            int r7 = 73 - r7
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r7
            r7 = r8
            r5 = r2
            goto L27
        L13:
            r3 = r2
        L14:
            int r6 = r6 + 1
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L25:
            r3 = r0[r6]
        L27:
            int r7 = r7 + r3
            r3 = r5
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.presentation.AcquisitionBaseActivity.a(byte, int, byte, java.lang.Object[]):void");
    }

    @Inject
    public AcquisitionBaseActivity() {
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 7;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        ActivityBaseAcquisitionBinding activityBaseAcquisitionBindingIsEnabledMessage = ActivityBaseAcquisitionBinding.IsEnabledMessage(getLayoutInflater());
        this.ColorUtils = activityBaseAcquisitionBindingIsEnabledMessage;
        if (activityBaseAcquisitionBindingIsEnabledMessage == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = Messages_gKt + 99;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            activityBaseAcquisitionBindingIsEnabledMessage = null;
        }
        setContentView(activityBaseAcquisitionBindingIsEnabledMessage.IsEnabledMessageCompanion());
        ColorUtils();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() == 16908332) {
            int i4 = Messages_gKt + 33;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                onBackPressed();
                int i5 = 54 / 0;
            } else {
                onBackPressed();
            }
        }
        return super.onOptionsItemSelected(item);
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            IsEnabledMessageCompanion();
            int i3 = WakelockPlusApiCompanion + 53;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 80 / 0;
                return;
            }
            return;
        }
        ColorUtilsCompanion();
        IsEnabledMessageCompanion();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(Function1 function1, AcquisitionToolbarVO acquisitionToolbarVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionToolbarVO, "");
        if (function1 != null) {
            function1.invoke(acquisitionToolbarVO);
        }
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 1;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        ActivityBaseAcquisitionBinding activityBaseAcquisitionBinding = this.ColorUtils;
        if (activityBaseAcquisitionBinding == null) {
            int i2 = Messages_gKt + 95;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 != 0) {
                int i4 = 83 / 0;
            }
            int i5 = Messages_gKt + 55;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            activityBaseAcquisitionBinding = null;
        }
        activityBaseAcquisitionBinding.IsEnabledMessage.setupToolbar(this);
    }

    private static void b(int i, int i2, char c, Object[] objArr) throws Throwable {
        int i3 = 2 % 2;
        ArtificialStackFrames artificialStackFrames = new ArtificialStackFrames();
        long[] jArr = new long[i];
        artificialStackFrames.IsEnabledMessage = 0;
        int i4 = $11 + 101;
        $10 = i4 % 128;
        int i5 = i4 % 2;
        while (artificialStackFrames.IsEnabledMessage < i) {
            int i6 = artificialStackFrames.IsEnabledMessage;
            try {
                Object[] objArr2 = {Integer.valueOf(FlutterError[i2 + i6])};
                Object objColorUtils = ICustomTabsService.ColorUtils(749395485);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = b;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (View.getDefaultSize(0, 0) + 46918), (ViewConfiguration.getTapTimeout() >> 16) + 1682, 32 - TextUtils.lastIndexOf("", '0', 0, 0), -686210087, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                }
                Object[] objArr3 = {Long.valueOf(((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue()), Long.valueOf(i6), Long.valueOf(IsEnabledMessage), Integer.valueOf(c)};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1912295340);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 + 1);
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.lastIndexOf("", '0') + 1), 2638 - (ViewConfiguration.getScrollDefaultDelay() >> 16), Color.rgb(0, 0, 0) + 16777258, -1974939032, false, $$e(b3, b4, (byte) (b4 - 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i6] = ((Long) ((Method) objColorUtils2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {artificialStackFrames, artificialStackFrames};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(1612511129);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 5124 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), 79 - View.MeasureSpec.makeMeasureSpec(0, 0), -1683002787, false, "d", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        char[] cArr = new char[i];
        artificialStackFrames.IsEnabledMessage = 0;
        int i7 = $11 + 9;
        $10 = i7 % 128;
        int i8 = i7 % 2;
        while (artificialStackFrames.IsEnabledMessage < i) {
            int i9 = $11 + 105;
            $10 = i9 % 128;
            if (i9 % 2 != 0) {
                cArr[artificialStackFrames.IsEnabledMessage] = (char) jArr[artificialStackFrames.IsEnabledMessage];
                Object[] objArr5 = {artificialStackFrames, artificialStackFrames};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(1612511129);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getOffsetBefore("", 0), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 5126, 78 - TextUtils.indexOf((CharSequence) "", '0', 0), -1683002787, false, "d", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
                throw null;
            }
            cArr[artificialStackFrames.IsEnabledMessage] = (char) jArr[artificialStackFrames.IsEnabledMessage];
            Object[] objArr6 = {artificialStackFrames, artificialStackFrames};
            Object objColorUtils5 = ICustomTabsService.ColorUtils(1612511129);
            if (objColorUtils5 == null) {
                objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getTouchSlop() >> 8), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 5125, (Process.myTid() >> 22) + 79, -1683002787, false, "d", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils5).invoke(null, objArr6);
        }
        objArr[0] = new String(cArr);
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        WakelockPlusApiCompanion = i2 % 128;
        ActivityBaseAcquisitionBinding activityBaseAcquisitionBinding = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        ActivityBaseAcquisitionBinding activityBaseAcquisitionBinding2 = this.ColorUtils;
        if (activityBaseAcquisitionBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityBaseAcquisitionBinding = activityBaseAcquisitionBinding2;
        }
        activityBaseAcquisitionBinding.IsEnabledMessage.setTextMaxLines(1);
        int i3 = Messages_gKt + 109;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.IsEnabledMessage.size();
            BackStackRecord backStackRecord = supportFragmentManager.IEngagementSignalsCallback;
            obj.hashCode();
            throw null;
        }
        FragmentManager supportFragmentManager2 = getSupportFragmentManager();
        int size = supportFragmentManager2.IsEnabledMessage.size() + (supportFragmentManager2.IEngagementSignalsCallback != null ? 1 : 0);
        if (!this.IsEnabledMessageCompanion) {
            int i3 = WakelockPlusApiCompanion + 65;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            super.onBackPressed();
            return;
        }
        if (size > 1 && !this.ColorUtilsCompanion) {
            FragmentManager supportFragmentManager3 = getSupportFragmentManager();
            supportFragmentManager3.IsEnabledMessageCompanion((FragmentManager.OpGenerator) supportFragmentManager3.new PopBackStackState(null, -1, 0), false);
            return;
        }
        finish();
        int i5 = Messages_gKt + 73;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: br.com.xpinc.acquisition.base.presentation.AcquisitionBaseActivity$Companion_, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/base/presentation/AcquisitionBaseActivity$Companion_;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            int i4 = 872 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
            int i5 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 35;
            byte[] bArr = $$a;
            byte b = bArr[11];
            byte b2 = bArr[15];
            Object[] objArr2 = new Object[1];
            a(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), i4, i5, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 4, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1, (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 17667), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.screen_lock_prompt_message).substring(22, 24).codePointAt(1) - 101, 23 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_period_toggle_description).substring(0, 5).codePointAt(0) - 83), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
            int maxKeyCode = 872 - (KeyEvent.getMaxKeyCode() >> 16);
            int mode = View.MeasureSpec.getMode(0) + 35;
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a((byte) (-bArr2[12]), (byte) (-bArr2[18]), (byte) (-bArr2[23]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c, maxKeyCode, mode, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
                int iIndexOf = 871 - TextUtils.indexOf((CharSequence) "", '0', 0);
                int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 35;
                Object[] objArr6 = new Object[1];
                a((byte) ($$a[33] + 1), r7[8], r7[24], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, iIndexOf, packedPositionGroup, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int mode2 = ((AudioManager) ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getSystemService(MimeTypes.BASE_TYPE_AUDIO)).getMode();
            int i8 = (((289909476 + (((~((-655161388) | mode2)) | 83947529) * 336)) + (((~(mode2 | 500429145)) | (-1071643004)) * (-168))) + (((~((~mode2) | 500429145)) | (-655161388)) * 168)) - 435818824;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 16, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_headline).substring(6, 7).length() + 36, (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.use_fingerprint_or_screen_lock_label).substring(0, 2).length() + 51, (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 29716), objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1307269816};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getWindowTouchSlop() >> 8), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 1188, 32 - TextUtils.indexOf((CharSequence) "", '0'), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -435818824, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                    int iBlue = 872 - Color.blue(0);
                    int deadChar = 35 - KeyEvent.getDeadChar(0, 0);
                    Object[] objArr12 = new Object[1];
                    a((byte) ($$a[33] + 1), r10[8], r10[24], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(edgeSlop, iBlue, deadChar, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.getOffsetBefore("", 0), (KeyEvent.getMaxKeyCode() >> 16) + 1090, 52 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cAlpha = (char) Color.alpha(0);
                    int tapTimeout = 872 - (ViewConfiguration.getTapTimeout() >> 16);
                    int iGreen = Color.green(0) + 35;
                    Object[] objArr14 = new Object[1];
                    a((byte) ($$a[33] + 1), r12[8], r12[24], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, tapTimeout, iGreen, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(23 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 17632), objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_bottom_sheet_expand_description).substring(16, 17).length() + 14, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char mode3 = (char) View.MeasureSpec.getMode(0);
                        int scrollBarSize = 872 - (ViewConfiguration.getScrollBarSize() >> 8);
                        int i11 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 35;
                        byte[] bArr3 = $$a;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-bArr3[12]), (byte) (-bArr3[18]), (byte) (-bArr3[23]), objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(mode3, scrollBarSize, i11, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char capsMode = (char) TextUtils.getCapsMode("", 0, 0);
                        int keyRepeatDelay = 872 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                        int absoluteGravity = 35 - Gravity.getAbsoluteGravity(0, 0);
                        byte[] bArr4 = $$a;
                        byte b3 = bArr4[11];
                        byte b4 = bArr4[15];
                        Object[] objArr18 = new Object[1];
                        a(b3, b4, b4, objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(capsMode, keyRepeatDelay, absoluteGravity, 573025130, false, (String) objArr18[0], null);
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
        int i12 = ((int[]) objArr[3])[0];
        int i13 = ((int[]) objArr[2])[0];
        if (i13 != i12) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i14 = Messages_gKt + 49;
                WakelockPlusApiCompanion = i14 % 128;
                if (i14 % 2 != 0) {
                    int i15 = 3 % 4;
                }
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            Toast.makeText((Context) null, i13 / (((i13 - 1) * i13) % 2), 0).show();
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i16 = ((int[]) objArr[0])[0];
            int i17 = ((int[]) objArr[2])[0];
            int i18 = ((int[]) objArr[3])[0];
            String[] strArr3 = (String[]) objArr[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i19 = ~((-135976453) | iIdentityHashCode);
            int i20 = i16 + 2053884500 + ((805568624 | i19) * (-476)) + (i19 * 952) + ((~((~iIdentityHashCode) | (-135976453))) * 476);
            int i21 = (i20 << 13) ^ i20;
            int i22 = i21 ^ (i21 >>> 17);
            ((int[]) objArr19[0])[0] = i22 ^ (i22 << 5);
            return;
        }
        int i23 = WakelockPlusApiCompanion + 109;
        Messages_gKt = i23 % 128;
        int i24 = i23 % 2;
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i25 = ((int[]) objArr[0])[0];
        int i26 = ((int[]) objArr[2])[0];
        int i27 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int iNextInt = new Random().nextInt();
        int i28 = ~iNextInt;
        int i29 = i25 + (-217700556) + (((~(1069471740 | i28)) | 86118792) * 220) + (((~(i28 | 356406728)) | 799183804) * (-440)) + ((iNextInt | 1069471740) * 220);
        int i30 = (i29 << 13) ^ i29;
        int i31 = i30 ^ (i30 >>> 17);
        ((int[]) objArr20[0])[0] = i31 ^ (i31 << 5);
    }

    static void FlutterError() {
        FlutterError = new char[]{30284, 46636, 63127, 14098, 30718, 46191, 62675, 13578, 30010, 46521, 62037, 12987, 29536, 46077, 61515, 12489, 28848, 45361, 61839, 15999, 32482, 48989, 13131, 62253, 45969, 29203, 13025, 61792, 45520, 28789, 12339, 61608, 46868, 30623, 13939, 63200, 46425, 13124, 62240, 45958, 29186, 12988, 61801, 45525, 28745, 12337, 61671, 46891, 30610, 13929, 63225, 46425, 30146, 18259, 34609, 51073, 1561, 18162, 34168, 50644, 1098, 17418, 33980, 49951, 919, 16973, 33526, 49484, 478};
        IsEnabledMessage = -7985365101463211199L;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onPause() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = Messages_gKt + 57;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 33;
        Messages_gKt = i2 % 128;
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
    public void onStart() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = WakelockPlusApiCompanion + 103;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    static {
        WakelockPlusApi = 1;
        FlutterError();
        INSTANCE = new Companion(null);
        int i = ToggleMessageCompanion + 11;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(Function1 function1, AcquisitionToolbarVO acquisitionToolbarVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 71;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, acquisitionToolbarVO);
        int i4 = Messages_gKt + 63;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }
}
