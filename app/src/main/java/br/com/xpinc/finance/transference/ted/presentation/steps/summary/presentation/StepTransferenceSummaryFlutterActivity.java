package br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation;

import android.content.Context;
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
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.widget.ExpandableListView;
import android.widget.Toast;
import br.com.rico.mobile.R;
import br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig;
import com.google.android.play.core.integrity.f;
import com.google.common.base.Ascii;
import dagger.android.AndroidInjection;
import dagger.android.AndroidInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.HasAndroidInjector;
import io.flutter.embedding.android.FlutterActivity;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u0001\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00128\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryFlutterActivity;", "Lio/flutter/embedding/android/FlutterActivity;", "Ldagger/android/HasAndroidInjector;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "ColorUtilsCompanion", "", "onWindowFocusChanged", "(Z)V", "Ldagger/android/AndroidInjector;", "", "androidInjector", "()Ldagger/android/AndroidInjector;", "Ldagger/android/DispatchingAndroidInjector;", "Ldagger/android/DispatchingAndroidInjector;", "getAndroidInjector", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfig;", "securityScreenCachingConfig", "Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfig;", "getSecurityScreenCachingConfig", "()Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfig;", "setSecurityScreenCachingConfig", "(Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfig;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepTransferenceSummaryFlutterActivity extends FlutterActivity implements HasAndroidInjector {
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage;

    @Inject
    public DispatchingAndroidInjector<Object> androidInjector;

    @Inject
    public SecurityScreenCachingConfig securityScreenCachingConfig;
    private static final byte[] $$c = {Ascii.GS, -114, -8, -79};
    private static final int $$f = 79;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {Ascii.CR, 46, 70, -7, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 159;
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 0;
    private static int FlutterError = 1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0027 -> B:23:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$g(byte r6, byte r7, short r8) {
        /*
            int r6 = r6 * 4
            int r6 = 3 - r6
            int r8 = r8 * 4
            int r8 = r8 + 1
            int r7 = r7 * 2
            int r7 = 70 - r7
            byte[] r0 = br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.$$c
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r7
            r4 = r2
            r7 = r6
            goto L2e
        L17:
            r3 = r2
        L18:
            int r6 = r6 + 1
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L27:
            r4 = r0[r6]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2e:
            int r6 = -r6
            int r6 = r6 + r3
            r3 = r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.$$g(byte, byte, short):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i6;
        int i8 = ~i3;
        int i9 = (~(i7 | i5)) | (~(i7 | i8));
        int i10 = ~i5;
        int i11 = (~(i3 | i10 | i6)) | i9;
        int i12 = ~(i8 | i10);
        int i13 = i5 + i6 + i2 + ((-1228711472) * i4) + ((-141981132) * i);
        int i14 = i13 * i13;
        int i15 = (((-639131287) * i5) - 2072313856) + (1118068377 * i6) + (i11 * (-1268883816)) + ((-1757199664) * i9) + ((-1268883816) * i12) + ((-1908015104) * i2) + ((-287309824) * i4) + ((-1573388288) * i) + ((-2138374144) * i14);
        int i16 = ((i5 * (-646461497)) - 273503129) + (i6 * (-646460521)) + (i11 * 488) + (i9 * (-976)) + (i12 * 488) + (i2 * (-646461009)) + (i4 * 1623110960) + (i * (-2035004020)) + (i14 * 33882112);
        return i15 + ((i16 * i16) * (-1051394048)) != 1 ? FlutterError(objArr) : IsEnabledMessageCompanion(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0027 -> B:23:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r5, short r6, byte r7, java.lang.Object[] r8) {
        /*
            int r0 = 25 - r6
            int r7 = r7 * 3
            int r7 = 36 - r7
            byte[] r1 = br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.$$a
            int r5 = r5 * 3
            int r5 = 73 - r5
            byte[] r0 = new byte[r0]
            int r6 = 24 - r6
            r2 = 0
            if (r1 != 0) goto L17
            r4 = r5
            r5 = r6
            r3 = r2
            goto L2b
        L17:
            r3 = r2
        L18:
            int r7 = r7 + 1
            byte r4 = (byte) r5
            r0[r3] = r4
            if (r3 != r6) goto L27
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L27:
            int r3 = r3 + 1
            r4 = r1[r7]
        L2b:
            int r5 = r5 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.a(int, short, byte, java.lang.Object[]):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0014, code lost:
    
        if (r2 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0019, code lost:
    
        if (r2 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x001b, code lost:
    
        r1 = r1 + 87;
        br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.IsEnabledMessageCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0022, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0023, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0029, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final dagger.android.DispatchingAndroidInjector<java.lang.Object> getAndroidInjector() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.FlutterError
            int r2 = r1 + 69
            int r3 = r2 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L17
            dagger.android.DispatchingAndroidInjector<java.lang.Object> r2 = r4.androidInjector
            r3 = 94
            int r3 = r3 / 0
            if (r2 == 0) goto L23
            goto L1b
        L17:
            dagger.android.DispatchingAndroidInjector<java.lang.Object> r2 = r4.androidInjector
            if (r2 == 0) goto L23
        L1b:
            int r1 = r1 + 87
            int r3 = r1 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.IsEnabledMessageCompanion = r3
            int r1 = r1 % r0
            return r2
        L23:
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.getAndroidInjector():dagger.android.DispatchingAndroidInjector");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0014, code lost:
    
        if (r1 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0019, code lost:
    
        if (r1 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x001b, code lost:
    
        r2 = r2 + 5;
        br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.FlutterError = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0022, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0023, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r1 = br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.IsEnabledMessageCompanion + 59;
        br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.FlutterError = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0032, code lost:
    
        if ((r1 % 2) != 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0034, code lost:
    
        r1 = 29 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0038, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig getSecurityScreenCachingConfig() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.FlutterError
            int r1 = r1 + 65
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig r1 = r4.securityScreenCachingConfig
            r3 = 21
            int r3 = r3 / 0
            if (r1 == 0) goto L23
            goto L1b
        L17:
            br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig r1 = r4.securityScreenCachingConfig
            if (r1 == 0) goto L23
        L1b:
            int r2 = r2 + 5
            int r3 = r2 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.FlutterError = r3
            int r2 = r2 % r0
            return r1
        L23:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            int r1 = br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.IsEnabledMessageCompanion
            int r1 = r1 + 59
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.FlutterError = r2
            int r1 = r1 % r0
            r0 = 0
            if (r1 != 0) goto L38
            r1 = 29
            int r1 = r1 / 0
        L38:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.getSecurityScreenCachingConfig():br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig");
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryFlutterActivity$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(int r22, boolean r23, int r24, int r25, char[] r26, java.lang.Object[] r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.b(int, boolean, int, int, char[], java.lang.Object[]):void");
    }

    @Override // io.flutter.embedding.android.FlutterActivity, android.app.Activity
    public final void onCreate(Bundle p0) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        AndroidInjection.ColorUtilsCompanion(this);
        super.onCreate(p0);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char fadingEdgeLength = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
            int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 872;
            int windowTouchSlop = 35 - (ViewConfiguration.getWindowTouchSlop() >> 8);
            byte[] bArr = $$a;
            byte b = bArr[15];
            Object[] objArr2 = new Object[1];
            a(b, b, (byte) (-bArr[34]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(fadingEdgeLength, iNormalizeMetaState, windowTouchSlop, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.exo_download_paused_for_network).substring(0, 10).codePointAt(4) - 86, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_headline_description).substring(7, 8).length() + 21, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(1) + 83, new char[]{65534, 11, 1, 15, '\f', 6, 1, 65483, '\f', 16, 65483, 65520, 22, 16, 17, 2, '\n', 65504, '\t', '\f', 0, '\b'}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.zxing_msg_camera_framework_bug).substring(18, 19).length() + 14, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 8, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 184, new char[]{65534, 65533, 65515, 65534, 65530, 5, '\r', 2, 6, 65534, 65534, 5, 65530, '\t', '\f'}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            int i2 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 872;
            int i3 = 36 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a((byte) (-bArr2[18]), (byte) (-bArr2[23]), bArr2[22], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (AndroidCharacter.getMirror('0') - '0'), i2, i3, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i4 = IsEnabledMessageCompanion + 101;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 872;
                int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 35;
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr3[8], bArr3[0], bArr3[15], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, edgeSlop, keyRepeatTimeout, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i8 = ~((-140569737) | iIdentityHashCode);
            int i9 = ~iIdentityHashCode;
            int i10 = (((-798571448) + ((i8 | (~((-269619205) | i9))) * 497)) + (((~(iIdentityHashCode | (-269619205))) | ((~((-745401593) | i9)) | 604831856)) * 497)) - 223069657;
            int i11 = (i10 << 13) ^ i10;
            int i12 = i11 ^ (i11 >>> 17);
            ((int[]) objArr[0])[0] = i12 ^ (i12 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 2, false, 9 - (KeyEvent.getMaxKeyCode() >> 16), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 196, new char[]{'\f', 5, 65484, 65521, 23, 17, 18, 3, 11, '\b', 65535, 20, 65535, 65484, '\n', 65535}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.template_percent).substring(0, 4).length() + 12, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.use_biometric_or_screen_lock_label).substring(0, 2).codePointAt(0) - 83, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 166, new char[]{65534, 65535, 3, 65534, 65535, '\b', 14, 3, 14, 19, 65506, 65531, '\r', 2, 65501, '\t'}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1078479296};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), (ViewConfiguration.getEdgeSlop() >> 16) + 1188, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 32, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -223069657, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cBlue = (char) Color.blue(0);
                    int iResolveSize = 872 - View.resolveSize(0, 0);
                    int iLastIndexOf = 34 - TextUtils.lastIndexOf("", '0');
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[8], bArr4[0], bArr4[15], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cBlue, iResolveSize, iLastIndexOf, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), 1091 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 51), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char jumpTapTimeout = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
                    int iRgb = Color.rgb(0, 0, 0) + 16778088;
                    int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 35;
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr5[8], bArr5[0], bArr5[15], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(jumpTapTimeout, iRgb, minimumFlingVelocity, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 4, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_share_sheet_link_via).substring(7, 8).length() + 197, new char[]{65534, 11, 1, 15, '\f', 6, 1, 65483, '\f', 16, 65483, 65520, 22, 16, 17, 2, '\n', 65504, '\t', '\f', 0, '\b'}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_switch_to_year_selection).substring(6, 7).length() + 14, false, 10 - (ViewConfiguration.getDoubleTapTimeout() >> 16), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.call_notification_screening_text).substring(9, 10).codePointAt(0) + 170, new char[]{65534, 65533, 65515, 65534, 65530, 5, '\r', 2, 6, 65534, 65534, 5, 65530, '\t', '\f'}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                        int iNormalizeMetaState2 = KeyEvent.normalizeMetaState(0) + 872;
                        int iRgb2 = (-16777181) - Color.rgb(0, 0, 0);
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        a((byte) (-bArr6[18]), (byte) (-bArr6[23]), bArr6[22], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cCombineMeasuredStates, iNormalizeMetaState2, iRgb2, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cResolveSize = (char) View.resolveSize(0, 0);
                        int i13 = 873 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                        int iResolveSize2 = 35 - View.resolveSize(0, 0);
                        byte[] bArr7 = $$a;
                        byte b2 = bArr7[15];
                        Object[] objArr17 = new Object[1];
                        a(b2, b2, (byte) (-bArr7[34]), objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSize, i13, iResolveSize2, 573025130, false, (String) objArr17[0], null);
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
        int i14 = ((int[]) objArr[3])[0];
        int i15 = ((int[]) objArr[2])[0];
        if (i15 == i14) {
            int i16 = IsEnabledMessageCompanion + 41;
            FlutterError = i16 % 128;
            int i17 = i16 % 2;
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i18 = ((int[]) objArr[0])[0];
            int i19 = ((int[]) objArr[2])[0];
            int i20 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(7) + 587848403;
            int i21 = i18 + (-1717340310) + (((~((~iCodePointAt) | 73235718)) | (-1155497343)) * 529) + (((~(iCodePointAt | 73235718)) | (-1082354815)) * 529);
            int i22 = (i21 << 13) ^ i21;
            int i23 = i22 ^ (i22 >>> 17);
            ((int[]) objArr18[0])[0] = i23 ^ (i23 << 5);
            int i24 = IsEnabledMessageCompanion + 31;
            FlutterError = i24 % 128;
            int i25 = i24 % 2;
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strArr3 = (String[]) objArr[1];
            if (strArr3 != null) {
                int i26 = IsEnabledMessageCompanion + 117;
                FlutterError = i26 % 128;
                int i27 = i26 % 2;
                for (String str : strArr3) {
                    arrayList.add(str);
                }
            }
            Toast.makeText((Context) null, i15 / (((i15 - 1) * i15) % 2), 0).show();
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i28 = ((int[]) objArr[0])[0];
            int i29 = ((int[]) objArr[2])[0];
            int i30 = ((int[]) objArr[3])[0];
            String[] strArr4 = (String[]) objArr[1];
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i31 = ~elapsedCpuTime;
            int i32 = (-1572084988) + (((~((-86256139) | i31)) | (~(120897114 | elapsedCpuTime))) * 520);
            int i33 = ~((-120897115) | i31);
            int i34 = ~(elapsedCpuTime | 1034693418);
            int i35 = i28 + i32 + ((i33 | i34) * (-1040)) + ((i34 | (~(i31 | (-1034693419))) | 34640976) * 520);
            int i36 = (i35 << 13) ^ i35;
            int i37 = i36 ^ (i36 >>> 17);
            ((int[]) objArr19[0])[0] = i37 ^ (i37 << 5);
        }
        ColorUtilsCompanion();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x001f A[PHI: r1
      0x001f: PHI (r1v5 io.flutter.embedding.engine.FlutterEngine) = (r1v4 io.flutter.embedding.engine.FlutterEngine), (r1v12 io.flutter.embedding.engine.FlutterEngine) binds: [B:25:0x001d, B:22:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.IsEnabledMessageCompanion
            int r1 = r1 + 79
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L19
            io.flutter.embedding.engine.FlutterEngine r1 = r4.getFlutterEngine()
            r2 = 24
            int r2 = r2 / 0
            if (r1 == 0) goto L3e
            goto L1f
        L19:
            io.flutter.embedding.engine.FlutterEngine r1 = r4.getFlutterEngine()
            if (r1 == 0) goto L3e
        L1f:
            int r2 = br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.IsEnabledMessageCompanion
            int r2 = r2 + 85
            int r3 = r2 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.FlutterError = r3
            int r2 = r2 % r0
            io.flutter.embedding.engine.dart.DartExecutor r1 = r1.getDartExecutor()
            if (r1 == 0) goto L3e
            io.flutter.plugin.common.MethodChannel r2 = new io.flutter.plugin.common.MethodChannel
            io.flutter.plugin.common.BinaryMessenger r1 = (io.flutter.plugin.common.BinaryMessenger) r1
            java.lang.String r3 = "xpinc/router"
            r2.<init>(r1, r3)
            java.lang.String r1 = "navigateToPage"
            java.lang.String r3 = "/finance/ted/transference"
            r2.invokeMethod(r1, r3)
        L3e:
            int r1 = br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.IsEnabledMessageCompanion
            int r1 = r1 + 47
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.FlutterError = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L4a
            return
        L4a:
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.ColorUtilsCompanion():void");
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        final StepTransferenceSummaryFlutterActivity stepTransferenceSummaryFlutterActivity = (StepTransferenceSummaryFlutterActivity) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onWindowFocusChanged(zBooleanValue);
        SecurityScreenCachingConfig securityScreenCachingConfig = stepTransferenceSummaryFlutterActivity.getSecurityScreenCachingConfig();
        String simpleName = Reflection.getOrCreateKotlinClass(stepTransferenceSummaryFlutterActivity.getClass()).getSimpleName();
        if (simpleName == null) {
            int i4 = IsEnabledMessageCompanion + 107;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            simpleName = "";
        }
        securityScreenCachingConfig.ColorUtils(simpleName, zBooleanValue, new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = 2 % 2;
                int i7 = FlutterError + 89;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                StepTransferenceSummaryFlutterActivity stepTransferenceSummaryFlutterActivity2 = this.ColorUtils;
                if (i8 == 0) {
                    return StepTransferenceSummaryFlutterActivity.IsEnabledMessage(stepTransferenceSummaryFlutterActivity2);
                }
                StepTransferenceSummaryFlutterActivity.IsEnabledMessage(stepTransferenceSummaryFlutterActivity2);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }, new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = 2 % 2;
                int i7 = FlutterError + 125;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                Unit unitColorUtilsCompanion = StepTransferenceSummaryFlutterActivity.ColorUtilsCompanion(this.ColorUtilsCompanion);
                int i9 = FlutterError + 5;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                return unitColorUtilsCompanion;
            }
        });
        return null;
    }

    private static final Unit FlutterError(StepTransferenceSummaryFlutterActivity stepTransferenceSummaryFlutterActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepTransferenceSummaryFlutterActivity, "");
        Window window = stepTransferenceSummaryFlutterActivity.getWindow();
        if (window != null) {
            int i2 = IsEnabledMessageCompanion + 7;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                window.setFlags(15690, 7533);
            } else {
                window.setFlags(8192, 8192);
            }
            int i3 = IsEnabledMessageCompanion + 21;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0027 A[PHI: r3
      0x0027: PHI (r3v2 android.view.Window) = (r3v1 android.view.Window), (r3v7 android.view.Window) binds: [B:20:0x0025, B:17:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.FlutterError
            int r1 = r1 + 101
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            android.view.Window r3 = r3.getWindow()
            r1 = 86
            int r1 = r1 / 0
            if (r3 == 0) goto L35
            goto L27
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            android.view.Window r3 = r3.getWindow()
            if (r3 == 0) goto L35
        L27:
            r1 = 8192(0x2000, float:1.148E-41)
            r3.clearFlags(r1)
            int r3 = br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.IsEnabledMessageCompanion
            int r3 = r3 + 55
            int r1 = r3 % 128
            br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.FlutterError = r1
            int r3 = r3 % r0
        L35:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity.ColorUtils(br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation.StepTransferenceSummaryFlutterActivity):kotlin.Unit");
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StepTransferenceSummaryFlutterActivity stepTransferenceSummaryFlutterActivity = (StepTransferenceSummaryFlutterActivity) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DispatchingAndroidInjector<Object> androidInjector = stepTransferenceSummaryFlutterActivity.getAndroidInjector();
        int i4 = IsEnabledMessageCompanion + 115;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return androidInjector;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // io.flutter.embedding.android.FlutterActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            int i4 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 872;
            int bitsPerPixel = 34 - ImageFormat.getBitsPerPixel(0);
            byte[] bArr = $$a;
            byte b = bArr[15];
            Object[] objArr2 = new Object[1];
            a(b, b, (byte) (-bArr[34]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), i4, bitsPerPixel, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, 198 - Color.red(0), new char[]{65534, 11, 1, 15, '\f', 6, 1, 65483, '\f', 16, 65483, 65520, 22, 16, 17, 2, '\n', 65504, '\t', '\f', 0, '\b'}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.template_percent).substring(0, 4).length() + 11, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_bottom_sheet_expand_description).substring(16, 17).length() + 9, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 184, new char[]{65534, 65533, 65515, 65534, 65530, 5, '\r', 2, 6, 65534, 65534, 5, 65530, '\t', '\f'}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cResolveSize = (char) View.resolveSize(0, 0);
            int i5 = 873 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
            int iIndexOf = TextUtils.indexOf((CharSequence) "", '0') + 36;
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a((byte) (-bArr2[18]), (byte) (-bArr2[23]), bArr2[22], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSize, i5, iIndexOf, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cIndexOf = (char) TextUtils.indexOf("", "", 0);
                int i6 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 872;
                int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 35;
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr3[8], bArr3[0], bArr3[15], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, i6, scrollBarFadeDuration, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr7[2])[0];
            int i8 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iMyUid = Process.myUid();
            int i9 = ~iMyUid;
            int i10 = 1471605662 + (((~((-206837932) | i9)) | (~((-948752602) | iMyUid))) * 210) + (((~(iMyUid | (-72353827))) | (~(i9 | (-814268497)))) * 210) + 843242228;
            int i11 = (i10 << 13) ^ i10;
            int i12 = i11 ^ (i11 >>> 17);
            ((int[]) objArr[0])[0] = i12 ^ (i12 << 5);
            int i13 = IsEnabledMessageCompanion + 11;
            FlutterError = i13 % 128;
            int i14 = i13 % 2;
        } else {
            Object[] objArr8 = new Object[1];
            b(16 - (ViewConfiguration.getLongPressTimeout() >> 16), false, KeyEvent.normalizeMetaState(0) + 9, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_title).substring(0, 5).length() + 192, new char[]{'\f', 5, 65484, 65521, 23, 17, 18, 3, 11, '\b', 65535, 20, 65535, 65484, '\n', 65535}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.call_notification_screening_text).substring(9, 10).length() + 15, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_alt_shortcut_label).substring(0, 4).length() - 2, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 166, new char[]{65534, 65535, 3, 65534, 65535, '\b', 14, 3, 14, 19, 65506, 65531, '\r', 2, 65501, '\t'}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {2106374708};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.indexOf("", "", 0, 0), 1189 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 33 - (Process.myPid() >> 22), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 843242228, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c = (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)));
                    int i15 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 871;
                    int packedPositionType = 35 - ExpandableListView.getPackedPositionType(0L);
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[8], bArr4[0], bArr4[15], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c, i15, packedPositionType, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getKeyRepeatDelay() >> 16), AndroidCharacter.getMirror('0') + 1042, 52 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c2 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                    int iCombineMeasuredStates = 872 - View.combineMeasuredStates(0, 0);
                    int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 35;
                    byte[] bArr5 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr5[8], bArr5[0], bArr5[15], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c2, iCombineMeasuredStates, jumpTapTimeout, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 4, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_headline).substring(6, 7).codePointAt(0) - 79, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 198, new char[]{65534, 11, 1, 15, '\f', 6, 1, 65483, '\f', 16, 65483, 65520, 22, 16, 17, 2, '\n', 65504, '\t', '\f', 0, '\b'}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.preference_copied).substring(0, 11).length() + 4, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_shift_shortcut_label).substring(0, 6).length() + 4, 202 - TextUtils.indexOf("", "", 0), new char[]{65534, 65533, 65515, 65534, 65530, 5, '\r', 2, 6, 65534, 65534, 5, 65530, '\t', '\f'}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char keyRepeatDelay = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
                        int iResolveSizeAndState = 872 - View.resolveSizeAndState(0, 0, 0);
                        int packedPositionType2 = ExpandableListView.getPackedPositionType(0L) + 35;
                        byte[] bArr6 = $$a;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-bArr6[18]), (byte) (-bArr6[23]), bArr6[22], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatDelay, iResolveSizeAndState, packedPositionType2, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char c3 = (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
                        int iIndexOf2 = TextUtils.indexOf("", "") + 872;
                        int i16 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 35;
                        byte[] bArr7 = $$a;
                        byte b2 = bArr7[15];
                        Object[] objArr18 = new Object[1];
                        a(b2, b2, (byte) (-bArr7[34]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c3, iIndexOf2, i16, 573025130, false, (String) objArr18[0], null);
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
        int i17 = ((int[]) objArr[3])[0];
        int i18 = ((int[]) objArr[2])[0];
        if (i18 == i17) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i19 = ((int[]) objArr[0])[0];
            int i20 = ((int[]) objArr[2])[0];
            int i21 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i22 = ~System.identityHashCode(this);
            int i23 = i19 + (((~((-852666568) | i22)) | 302121093) * (-241)) + 758837761 + (((~(i22 | (-550545475))) | 802872) * 241);
            int i24 = (i23 << 13) ^ i23;
            int i25 = i24 ^ (i24 >>> 17);
            ((int[]) objArr19[0])[0] = i25 ^ (i25 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            for (String str : strArr3) {
                arrayList.add(str);
            }
        }
        throw new RuntimeException(String.valueOf(i18));
    }

    static void IsEnabledMessage() {
        ColorUtilsCompanion = -1358414545;
    }

    @Override // io.flutter.embedding.android.FlutterActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = IsEnabledMessageCompanion + 19;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // io.flutter.embedding.android.FlutterActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            int i4 = 34 / 0;
        }
    }

    @Override // io.flutter.embedding.android.FlutterActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setSecurityScreenCachingConfig(SecurityScreenCachingConfig securityScreenCachingConfig) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(securityScreenCachingConfig, "");
        this.securityScreenCachingConfig = securityScreenCachingConfig;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setAndroidInjector(DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dispatchingAndroidInjector, "");
        this.androidInjector = dispatchingAndroidInjector;
        int i4 = FlutterError + 121;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // io.flutter.embedding.android.FlutterActivity, android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean p0) {
        IsEnabledMessage(f.FlutterError(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(11) - 1156804891, SmartList.AnonymousClass1.ColorUtils(), SmartList.AnonymousClass1.ColorUtils(), 1691179872, -1691179871, new Object[]{this, Boolean.valueOf(p0)});
    }

    @Override // dagger.android.HasAndroidInjector
    public final AndroidInjector<Object> androidInjector() {
        Object[] objArr = {this};
        return (AndroidInjector) IsEnabledMessage(f.FlutterError(), f.FlutterError(), f.FlutterError(), f.FlutterError(), -855676479, 855676479, objArr);
    }

    static {
        IsEnabledMessage = 1;
        IsEnabledMessage();
        Object obj = null;
        INSTANCE = new Companion(null);
        int i = ColorUtils + 1;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StepTransferenceSummaryFlutterActivity stepTransferenceSummaryFlutterActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(stepTransferenceSummaryFlutterActivity);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitFlutterError = FlutterError(stepTransferenceSummaryFlutterActivity);
        int i3 = FlutterError + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StepTransferenceSummaryFlutterActivity stepTransferenceSummaryFlutterActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(stepTransferenceSummaryFlutterActivity);
        }
        ColorUtils(stepTransferenceSummaryFlutterActivity);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
