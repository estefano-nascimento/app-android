package br.com.xpinc.mobile.commons.flutter.host;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.widget.ExpandableListView;
import android.widget.Toast;
import br.com.rico.mobile.R;
import br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager;
import br.com.xpinc.mobile.commons.flutter.configuration.FlutterEngineConfigurationsManagerImpl;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import dagger.android.AndroidInjection;
import dagger.android.AndroidInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.HasAndroidInjector;
import io.flutter.embedding.android.FlutterActivity;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.plugin.common.MethodChannel;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import o.ICustomTabsService;
import o.ToggleMessage;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 @2\u00020\u00012\u00020\u0002:\u0001@B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\u00020\u00072\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0016¢\u0006\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R(\u0010!\u001a\b\u0012\u0004\u0012\u00020 0*8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b!\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0018\u0010>\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b>\u0010?"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/host/CommonsFlutterActivity;", "Lio/flutter/embedding/android/FlutterActivity;", "Ldagger/android/HasAndroidInjector;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "Lio/flutter/embedding/engine/FlutterEngine;", "provideFlutterEngine", "(Landroid/content/Context;)Lio/flutter/embedding/engine/FlutterEngine;", "", "shouldDestroyEngineWithHost", "()Z", "", "getCachedEngineId", "()Ljava/lang/String;", "routeFromNewIntent", "navigateToRoute", "(Ljava/lang/String;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "hasFocus", "onWindowFocusChanged", "(Z)V", "Ldagger/android/AndroidInjector;", "", "androidInjector", "()Ldagger/android/AndroidInjector;", "Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManager;", "channelConfigurationManager", "Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManager;", "getChannelConfigurationManager", "()Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManager;", "setChannelConfigurationManager", "(Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManager;)V", "Ldagger/android/DispatchingAndroidInjector;", "Ldagger/android/DispatchingAndroidInjector;", "getAndroidInjector", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfig;", "securityScreenCachingConfig", "Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfig;", "getSecurityScreenCachingConfig", "()Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfig;", "setSecurityScreenCachingConfig", "(Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfig;)V", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "getReporter", "()Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "setReporter", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "engineId", "Ljava/lang/String;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CommonsFlutterActivity extends FlutterActivity implements HasAndroidInjector {
    private static long ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final String ENGINE_ID_EXTRA = "cached_engine_id";
    private static int FlutterError = 0;
    public static final String ROUTE_EXTRA = "initial_route";

    @Inject
    public DispatchingAndroidInjector<Object> androidInjector;

    @Inject
    public FlutterChannelConfigurationManager channelConfigurationManager;
    private String engineId;

    @Inject
    public IReporter reporter;

    @Inject
    public SecurityScreenCachingConfig securityScreenCachingConfig;
    private static final byte[] $$c = {81, -48, -90, 59};
    private static final int $$f = 253;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$g = {38, 54, 127, 4, -13, 1, 62, -57, 4, -3, -3, -16, Ascii.SO, 1, 52, -70, Ascii.SO, -8, 60, -66, 3, 70, -62, -45, 2, -4, -4, Ascii.FS, -32, 10, -4, -8};
    private static final int $$h = PsExtractor.VIDEO_STREAM_MASK;
    private static final byte[] $$a = {19, -119, -37, -89, 43, -45, 42, -12, 2, Ascii.VT, -6, 0, -22, Ascii.EM, Ascii.SI, 1, ByteSourceJsonBootstrapper.UTF8_BOM_1, 7, -1, 45, -2, 4, 4, -28, 32, -10, 4, 8, 45, -2, 4, 4, -28, 32, -10, 4, 8, -47, 45, -1, 4, -14, Ascii.SO, -4, 7, 0, 43, -45, 42, -12, 2, Ascii.VT, -6, 0, -22, Ascii.EM, Ascii.SI, 1, ByteSourceJsonBootstrapper.UTF8_BOM_1, 7, -1, -33, 45, -1, 4, -14, Ascii.SO, -4, 7, 0, 39, 10, 0, 1, -14, Ascii.SO, -44, 46, 1, -2, 4};
    private static final int $$b = 1;
    private static int IsEnabledMessageCompanion = 1;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$i(int r6, byte r7, short r8) {
        /*
            int r6 = r6 * 2
            int r6 = r6 + 4
            int r7 = r7 * 4
            int r7 = r7 + 109
            int r8 = r8 * 2
            int r8 = 1 - r8
            byte[] r0 = br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.$$c
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r7
            r4 = r2
            r7 = r6
            goto L2c
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r4 = r0[r6]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2c:
            int r6 = r6 + r3
            int r7 = r7 + 1
            r3 = r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.$$i(int, byte, short):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0024 -> B:23:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r5, byte r6, byte r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 3
            int r7 = 70 - r7
            byte[] r0 = br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.$$a
            int r6 = 25 - r6
            int r5 = r5 * 3
            int r5 = r5 + 67
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L14
            r4 = r7
            r3 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r5
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L24:
            r4 = r0[r7]
        L26:
            int r7 = r7 + 1
            int r5 = r5 + r4
            int r5 = r5 + (-1)
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.a(int, byte, byte, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x002d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x002d -> B:23:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(int r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.$$g
            int r6 = r6 * 19
            int r6 = 23 - r6
            int r7 = r7 * 10
            int r1 = r7 + 10
            int r8 = r8 * 32
            int r8 = r8 + 67
            byte[] r1 = new byte[r1]
            int r7 = r7 + 9
            r2 = -1
            if (r0 != 0) goto L19
            r8 = r6
            r4 = r7
            r3 = r2
            goto L2f
        L19:
            r3 = r2
            r5 = r8
            r8 = r6
            r6 = r5
        L1d:
            int r3 = r3 + 1
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r7) goto L2d
            java.lang.String r6 = new java.lang.String
            r7 = 0
            r6.<init>(r1, r7)
            r9[r7] = r6
            return
        L2d:
            r4 = r0[r8]
        L2f:
            int r4 = -r4
            int r6 = r6 + r4
            int r8 = r8 + 1
            int r6 = r6 + r2
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.c(int, short, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0014, code lost:
    
        if (r1 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0019, code lost:
    
        if (r1 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x001b, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x001c, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r1 = br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.ColorUtilsCompanion + 103;
        br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.IsEnabledMessage = r1 % 128;
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x002b, code lost:
    
        if ((r1 % 2) == 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x002d, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x002e, code lost:
    
        r0.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0031, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager getChannelConfigurationManager() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.ColorUtilsCompanion
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager r1 = r3.channelConfigurationManager
            r2 = 36
            int r2 = r2 / 0
            if (r1 == 0) goto L1c
            goto L1b
        L17:
            br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager r1 = r3.channelConfigurationManager
            if (r1 == 0) goto L1c
        L1b:
            return r1
        L1c:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            int r1 = br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.ColorUtilsCompanion
            int r1 = r1 + 103
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.IsEnabledMessage = r2
            int r1 = r1 % r0
            r0 = 0
            if (r1 == 0) goto L2e
            return r0
        L2e:
            r0.hashCode()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.getChannelConfigurationManager():br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0015, code lost:
    
        if (r2 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x001a, code lost:
    
        if (r2 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x001c, code lost:
    
        r1 = r1 + 63;
        br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.IsEnabledMessage = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0023, code lost:
    
        if ((r1 % 2) == 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0025, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0026, code lost:
    
        r3.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0029, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x002a, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x002f, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final dagger.android.DispatchingAndroidInjector<java.lang.Object> getAndroidInjector() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.ColorUtilsCompanion
            int r2 = r1 + 115
            int r3 = r2 % 128
            br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.IsEnabledMessage = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 != 0) goto L18
            dagger.android.DispatchingAndroidInjector<java.lang.Object> r2 = r5.androidInjector
            r4 = 85
            int r4 = r4 / 0
            if (r2 == 0) goto L2a
            goto L1c
        L18:
            dagger.android.DispatchingAndroidInjector<java.lang.Object> r2 = r5.androidInjector
            if (r2 == 0) goto L2a
        L1c:
            int r1 = r1 + 63
            int r4 = r1 % 128
            br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.IsEnabledMessage = r4
            int r1 = r1 % r0
            if (r1 == 0) goto L26
            return r2
        L26:
            r3.hashCode()
            throw r3
        L2a:
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.getAndroidInjector():dagger.android.DispatchingAndroidInjector");
    }

    public final SecurityScreenCachingConfig getSecurityScreenCachingConfig() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 85;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        SecurityScreenCachingConfig securityScreenCachingConfig = this.securityScreenCachingConfig;
        if (securityScreenCachingConfig != null) {
            int i4 = i2 + 9;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return securityScreenCachingConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i6 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return null;
    }

    public final IReporter getReporter() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        IReporter iReporter = this.reporter;
        if (iReporter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i3 + 39;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return iReporter;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000e\u0010\r"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/host/CommonsFlutterActivity$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "route", "engineId", "Landroid/content/Intent;", "newInstance", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "ROUTE_EXTRA", "Ljava/lang/String;", "ENGINE_ID_EXTRA"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static /* synthetic */ Intent newInstance$default(Companion companion, Context context, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 11;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0 ? (i & 4) != 0 : (i & 4) != 0) {
                int i5 = i3 + 5;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                str2 = null;
            }
            return companion.newInstance(context, str, str2);
        }

        public final Intent newInstance(Context context, String route, String engineId) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(context, "");
            Intrinsics.checkNotNullParameter(route, "");
            Intent intent = new Intent(context, (Class<?>) CommonsFlutterActivity.class);
            intent.putExtra("initial_route", route);
            if (engineId != null) {
                int i2 = IsEnabledMessage + 9;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                intent.putExtra(CommonsFlutterActivity.ENGINE_ID_EXTRA, engineId);
                int i4 = ColorUtils + 67;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        ToggleMessage toggleMessage = new ToggleMessage();
        toggleMessage.IsEnabledMessage = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            int i3 = $10 + 29;
            $11 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = toggleMessage.IsEnabledMessageCompanion;
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[toggleMessage.IsEnabledMessageCompanion]), toggleMessage, toggleMessage};
                    Object objColorUtils = ICustomTabsService.ColorUtils(1141310207);
                    if (objColorUtils == null) {
                        byte b = (byte) 0;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 56295), 1480 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 35, -1078681797, false, $$i(b, b2, b2), new Class[]{Integer.TYPE, Object.class, Object.class});
                    }
                    jArr[i4] = ((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue() / (ColorUtils | (-6171705376137800136L));
                    Object[] objArr3 = {toggleMessage, toggleMessage};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-77753429);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = (byte) (b3 + 1);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) View.combineMeasuredStates(0, 0), 703 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), Color.rgb(0, 0, 0) + 16777251, 15601263, false, $$i(b3, b4, (byte) (b4 - 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils2).invoke(null, objArr3);
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            } else {
                int i5 = toggleMessage.IsEnabledMessageCompanion;
                Object[] objArr4 = {Integer.valueOf(cArr[toggleMessage.IsEnabledMessageCompanion]), toggleMessage, toggleMessage};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(1141310207);
                if (objColorUtils3 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = b5;
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (Process.getGidForName("") + 56296), TextUtils.indexOf("", "") + 1480, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 36, -1078681797, false, $$i(b5, b6, b6), new Class[]{Integer.TYPE, Object.class, Object.class});
                }
                jArr[i5] = ((Long) ((Method) objColorUtils3).invoke(null, objArr4)).longValue() ^ (ColorUtils ^ (-6171705376137800136L));
                Object[] objArr5 = {toggleMessage, toggleMessage};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-77753429);
                if (objColorUtils4 == null) {
                    byte b7 = (byte) 0;
                    byte b8 = (byte) (b7 + 1);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.lastIndexOf("", '0', 0) + 1), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 702, 34 - ImageFormat.getBitsPerPixel(0), 15601263, false, $$i(b7, b8, (byte) (b8 - 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
            }
        }
        char[] cArr2 = new char[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        int i6 = $10 + 101;
        $11 = i6 % 128;
        int i7 = i6 % 2;
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            int i8 = $11 + 19;
            $10 = i8 % 128;
            if (i8 % 2 != 0) {
                cArr2[toggleMessage.IsEnabledMessageCompanion] = (char) jArr[toggleMessage.IsEnabledMessageCompanion];
                try {
                    Object[] objArr6 = {toggleMessage, toggleMessage};
                    Object objColorUtils5 = ICustomTabsService.ColorUtils(-77753429);
                    if (objColorUtils5 == null) {
                        byte b9 = (byte) 0;
                        byte b10 = (byte) (b9 + 1);
                        objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 702, ExpandableListView.getPackedPositionType(0L) + 35, 15601263, false, $$i(b9, b10, (byte) (b10 - 1)), new Class[]{Object.class, Object.class});
                    }
                    Object obj = null;
                    ((Method) objColorUtils5).invoke(null, objArr6);
                    obj.hashCode();
                    throw null;
                } catch (Throwable th2) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 == null) {
                        throw th2;
                    }
                    throw cause2;
                }
            }
            cArr2[toggleMessage.IsEnabledMessageCompanion] = (char) jArr[toggleMessage.IsEnabledMessageCompanion];
            Object[] objArr7 = {toggleMessage, toggleMessage};
            Object objColorUtils6 = ICustomTabsService.ColorUtils(-77753429);
            if (objColorUtils6 == null) {
                byte b11 = (byte) 0;
                byte b12 = (byte) (b11 + 1);
                objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), 703 - TextUtils.getCapsMode("", 0, 0), Color.red(0) + 35, 15601263, false, $$i(b11, b12, (byte) (b12 - 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils6).invoke(null, objArr7);
        }
        objArr[0] = new String(cArr2);
    }

    @Override // io.flutter.embedding.android.FlutterActivity, android.app.Activity
    public final void onCreate(Bundle savedInstanceState) throws Throwable {
        Object[] objArr;
        Object[] objArr2;
        Object[] objArr3;
        Object[] objArr4;
        int i = 2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-679443867);
        if (objColorUtils == null) {
            char c = (char) (54902 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
            int iKeyCodeFromString = KeyEvent.keyCodeFromString("") + 603;
            int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 36;
            Object[] objArr5 = new Object[1];
            a(r2[8], (byte) ($$b | 8), (byte) (-$$a[12]), objArr5);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c, iKeyCodeFromString, packedPositionGroup, 741547937, false, (String) objArr5[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr6 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 51678, new char[]{29030, 47976, 58721, 12150, 22892, 33643, 52581, 63278, 8544, 27517, 38179, 57183, 2418, 13177, 32125, 42861, 53626, 6997, 17785, 36731, 47472, 58233}, objArr6);
        Class<?> cls = Class.forName((String) objArr6[0]);
        Object[] objArr7 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 2232, new char[]{29026, 31152, 24784, 27622, 21016, 23845, 17473, 19624, 14266, 16085, 10725, 4122, 6954, 629, 2712}, objArr7);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr7[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(321074083);
        if (objColorUtils2 == null) {
            char deadChar = (char) (KeyEvent.getDeadChar(0, 0) + 54901);
            int iKeyCodeFromString2 = 603 - KeyEvent.keyCodeFromString("");
            int tapTimeout = 36 - (ViewConfiguration.getTapTimeout() >> 16);
            Object[] objArr8 = new Object[1];
            a(r20[11], r20[14], (byte) (-$$a[16]), objArr8);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(deadChar, iKeyCodeFromString2, tapTimeout, -393171353, false, (String) objArr8[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(1597055959);
            if (objColorUtils3 == null) {
                char longPressTimeout = (char) (54901 - (ViewConfiguration.getLongPressTimeout() >> 16));
                int i2 = 603 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                int iIndexOf = TextUtils.indexOf("", "") + 36;
                Object[] objArr9 = new Object[1];
                a(r11[11], (byte) (-$$a[10]), r11[42], objArr9);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(longPressTimeout, i2, iIndexOf, -1534935533, false, (String) objArr9[0], null);
            }
            Object[] objArr10 = (Object[]) ((Field) objColorUtils3).get(null);
            int i3 = ((int[]) objArr10[0])[0];
            int i4 = ((int[]) objArr10[2])[0];
            String[] strArr = (String[]) objArr10[3];
            int[] iArr = {i4};
            int iNextInt = new Random().nextInt(321010400);
            int i5 = ((((-1536437344) + (((~(986159488 | iNextInt)) | 20472416) * (-140))) + ((~(1006631904 | iNextInt)) * 70)) + (((~(iNextInt | 29352928)) | 997751392) * 70)) - 1938760223;
            int i6 = (i5 << 13) ^ i5;
            int i7 = i6 ^ (i6 >>> 17);
            ((int[]) objArr[1])[0] = i7 ^ (i7 << 5);
            objArr = new Object[]{new int[]{i3}, new int[1], iArr, strArr};
        } else {
            Context baseContext = getBaseContext();
            if (baseContext == null) {
                Object[] objArr11 = new Object[1];
                b(42743 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), new char[]{29030, 55198, 15501, 34192, 60084, 13245, 39081, 57832, 18142, 45016, 62673, 23988, 41682, 3055, 20721, 47383, 7681, 26377, 52269, 5419, 31263, 49964, 10319, 29011, 54862, 16252}, objArr11);
                Class<?> cls2 = Class.forName((String) objArr11[0]);
                Object[] objArr12 = new Object[1];
                b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(3) + 52852, new char[]{29028, 49061, 60635, 7664, 19006, 31578, 43129, 54951, 1999, 13560, 25869, 37459, 50032, 61837, 16049, 28663, 39960, 52526}, objArr12);
                baseContext = (Context) cls2.getMethod((String) objArr12[0], new Class[0]).invoke(null, null);
            }
            if (baseContext != null) {
                baseContext = ((baseContext instanceof ContextWrapper) && ((ContextWrapper) baseContext).getBaseContext() == null) ? null : baseContext.getApplicationContext();
            }
            Object[] objArr13 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.nav_app_bar_navigate_up_description).substring(0, 3).length() + 27730, new char[]{29037, 7475, 43483, 13721, 49277, 27842, 63640, 34618, 5064, 49108, 18950, 55001, 25224, 61730, 40388, 10641}, objArr13);
            Class<?> cls3 = Class.forName((String) objArr13[0]);
            Object[] objArr14 = new Object[1];
            b(32749 - (Process.myPid() >> 22), new char[]{29038, 3726, 36536, 3758, 36551, 3791, 36605, 3589, 36391, 3635, 36406, 3648, 36440, 3681, 36757, 3969}, objArr14);
            int iIntValue = ((Integer) cls3.getMethod((String) objArr14[0], Object.class).invoke(null, this)).intValue();
            Object[] objArr15 = new Object[1];
            b(57108 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), new char[]{29029, 44656, 53011, 60427, 3374, 10863, 19276, 26855, 35246, 42703, 51086, 58596, 1414, 8900, 16949, 25390, 32854, 41334, 56880, 65288, 7199, 15851, 23235, 31621, 39086, 47544, 54922, 63077, 5926, 13329, 21851, 29227, 37636, 45120, 53685, 3835, 12233, 19675, 28084, 35541, 43975, 52072, 59437, 2389, 9762, 18275, 25689, 34125, 41633, 50070, 57474, 506, 16057, 24539, 32563, 39968, 48459, 55813, 64296, 6228, 14667, 22199, 30632, 38035}, objArr15);
            String str = (String) objArr15[0];
            Object[] objArr16 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_bottom_sheet_expand_description).substring(16, 17).length() + 59386, new char[]{28990, 38604, 48834, 50895, 61064, 63191, 7893, 9955, 20153, 22247, 32505, 34474, 44710, 46814, 56972, 59095, 3726, 5781, 16066, 18079, 28331, 30452, 40694, 42732, 52924, 54963, 65055, 1609, 11799, 13918, 24157, 26193, 36446, 38458, 48690, 50739, 61049, 63010, 7805, 9816, 19981, 22017, 32282, 34334, 44562, 46633, 56868, 58995, 3700, 5690, 15925, 17968, 28618, 30657, 40899, 42971, 53209, 55249, 65513, 1979, 12266, 14329, 24491, 26534}, objArr16);
            String str2 = (String) objArr16[0];
            Object[] objArr17 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_shareactionprovider_share_with).substring(7, 8).length() + 14340, new char[]{28978, 18788, 318, 55608, 37154, 26924, 8493, 63766, 45335, 35102, 16653, 6486, 53593, 43380, 24950, 14709, 61747, 51511, 33080, 22892, 4432, 59658, 41305, 31043, 12619, 2335, 49585, 39353, 20924, 10656, 57769, 47534, 29072, 18886, 460, 55696, 37251, 27099, 8666, 63984, 45481, 35241, 16817, 6579, 53741, 43392, 25044, 14814, 61902, 51654, 33230, 22939, 4155, 59446, 41023, 30756, 12412, 2082, 49170, 38978, 20559, 10243, 57345, 47117}, objArr17);
            String[] strArr2 = {str, str2, (String) objArr17[0]};
            int i8 = IsEnabledMessage + 91;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            try {
                Object[] objArr18 = {baseContext, strArr2, Integer.valueOf(iIntValue), 17, -1938760223};
                byte[] bArr = $$g;
                byte b = bArr[5];
                byte b2 = b;
                Object[] objArr19 = new Object[1];
                c(b, b2, b2, objArr19);
                Class<?> cls4 = Class.forName((String) objArr19[0]);
                byte b3 = (byte) (bArr[5] - 1);
                byte b4 = b3;
                Object[] objArr20 = new Object[1];
                c(b3, b4, b4, objArr20);
                objArr = (Object[]) cls4.getMethod((String) objArr20[0], Context.class, String[].class, Integer.TYPE, Integer.TYPE, Integer.TYPE).invoke(null, objArr18);
                int i10 = ((int[]) objArr[2])[0];
                int i11 = ((int[]) objArr[0])[0];
                if (baseContext != null) {
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(1597055959);
                    if (objColorUtils4 == null) {
                        char threadPriority = (char) (((Process.getThreadPriority(0) + 20) >> 6) + 54901);
                        int iIndexOf2 = TextUtils.indexOf("", "") + 603;
                        int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 36;
                        Object[] objArr21 = new Object[1];
                        a(r11[11], (byte) (-$$a[10]), r11[42], objArr21);
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, iIndexOf2, iResolveSizeAndState, -1534935533, false, (String) objArr21[0], null);
                    }
                    ((Field) objColorUtils4).set(null, objArr);
                    try {
                        Object[] objArr22 = new Object[1];
                        b(TextUtils.getOffsetAfter("", 0) + 51713, new char[]{29030, 47976, 58721, 12150, 22892, 33643, 52581, 63278, 8544, 27517, 38179, 57183, 2418, 13177, 32125, 42861, 53626, 6997, 17785, 36731, 47472, 58233}, objArr22);
                        Class<?> cls5 = Class.forName((String) objArr22[0]);
                        Object[] objArr23 = new Object[1];
                        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 2232, new char[]{29026, 31152, 24784, 27622, 21016, 23845, 17473, 19624, 14266, 16085, 10725, 4122, 6954, 629, 2712}, objArr23);
                        long jLongValue2 = ((Long) cls5.getDeclaredMethod((String) objArr23[0], new Class[0]).invoke(null, new Object[0])).longValue();
                        Long lValueOf = Long.valueOf(jLongValue2);
                        Object objColorUtils5 = ICustomTabsService.ColorUtils(321074083);
                        if (objColorUtils5 == null) {
                            char minimumFlingVelocity = (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 54901);
                            int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 603;
                            int iIndexOf3 = 36 - TextUtils.indexOf("", "", 0, 0);
                            Object[] objArr24 = new Object[1];
                            a(r15[11], r15[14], (byte) (-$$a[16]), objArr24);
                            objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(minimumFlingVelocity, windowTouchSlop, iIndexOf3, -393171353, false, (String) objArr24[0], null);
                        }
                        ((Field) objColorUtils5).set(null, lValueOf);
                        Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                        Object objColorUtils6 = ICustomTabsService.ColorUtils(-679443867);
                        if (objColorUtils6 == null) {
                            char cGreen = (char) (Color.green(0) + 54901);
                            int iBlue = 603 - Color.blue(0);
                            int mode = 36 - View.MeasureSpec.getMode(0);
                            Object[] objArr25 = new Object[1];
                            a(r5[8], (byte) ($$b | 8), (byte) (-$$a[12]), objArr25);
                            objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cGreen, iBlue, mode, 741547937, false, (String) objArr25[0], null);
                        }
                        ((Field) objColorUtils6).set(null, lValueOf2);
                    } catch (Exception unused) {
                        throw new RuntimeException();
                    }
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        int i12 = ((int[]) objArr[2])[0];
        int i13 = ((int[]) objArr[0])[0];
        if (i13 == i12) {
            int i14 = ((int[]) objArr[1])[0];
            int i15 = ((int[]) objArr[0])[0];
            int i16 = ((int[]) objArr[2])[0];
            String[] strArr3 = (String[]) objArr[3];
            int i17 = ~System.identityHashCode(this);
            int i18 = i14 + 46202848 + (((~((-66852) | i17)) | 1015579268) * (-828)) + ((i17 | (-66852)) * (-828)) + 55352628;
            int i19 = (i18 << 13) ^ i18;
            int i20 = i19 ^ (i19 >>> 17);
            ((int[]) objArr2[1])[0] = i20 ^ (i20 << 5);
            objArr2 = new Object[]{new int[]{i15}, new int[1], new int[]{i16}, strArr3};
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strArr4 = (String[]) objArr[3];
            if (strArr4 != null) {
                int i21 = ColorUtilsCompanion + 55;
                IsEnabledMessage = i21 % 128;
                int i22 = i21 % 2;
                for (String str3 : strArr4) {
                    arrayList.add(str3);
                }
            }
            int[] iArr2 = new int[i13];
            int i23 = i13 - 1;
            iArr2[i23] = 1;
            Toast.makeText((Context) null, iArr2[((i13 * i23) % 2) - 1], 1).show();
            int i24 = ((int[]) objArr[1])[0];
            int i25 = ((int[]) objArr[0])[0];
            int i26 = ((int[]) objArr[2])[0];
            String[] strArr5 = (String[]) objArr[3];
            int i27 = ~(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1300607125);
            int i28 = i24 + 1677182784 + (((~(i27 | 1025946974)) | 10027681) * (-160)) + (((~(i27 | 10434557)) | 1025946974) * 160);
            int i29 = (i28 << 13) ^ i28;
            int i30 = i29 ^ (i29 >>> 17);
            ((int[]) objArr2[1])[0] = i30 ^ (i30 << 5);
            objArr2 = new Object[]{new int[]{i25}, new int[1], new int[]{i26}, strArr5};
        }
        Object objColorUtils7 = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils7 == null) {
            char c2 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
            int iResolveSizeAndState2 = 872 - View.resolveSizeAndState(0, 0, 0);
            int iRed = Color.red(0) + 35;
            byte[] bArr2 = $$a;
            Object[] objArr26 = new Object[1];
            a(bArr2[8], bArr2[11], bArr2[27], objArr26);
            objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c2, iResolveSizeAndState2, iRed, 573025130, false, (String) objArr26[0], null);
        }
        long j2 = ((Field) objColorUtils7).getLong(null);
        Object[] objArr27 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_not_recognized).substring(3, 8).codePointAt(4) + 51602, new char[]{29030, 47976, 58721, 12150, 22892, 33643, 52581, 63278, 8544, 27517, 38179, 57183, 2418, 13177, 32125, 42861, 53626, 6997, 17785, 36731, 47472, 58233}, objArr27);
        Class<?> cls6 = Class.forName((String) objArr27[0]);
        Object[] objArr28 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.face_prompt_message).substring(0, 4).length() + 2263, new char[]{29026, 31152, 24784, 27622, 21016, 23845, 17473, 19624, 14266, 16085, 10725, 4122, 6954, 629, 2712}, objArr28);
        long jLongValue3 = ((Long) cls6.getDeclaredMethod((String) objArr28[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils8 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils8 == null) {
            char cAlpha = (char) Color.alpha(0);
            int i31 = 873 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
            int size = View.MeasureSpec.getSize(0) + 35;
            objArr3 = objArr2;
            Object[] objArr29 = new Object[1];
            a(r12[11], r12[14], (byte) (-$$a[16]), objArr29);
            objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, i31, size, -1719256914, false, (String) objArr29[0], null);
        } else {
            objArr3 = objArr2;
        }
        if (j2 == ((jLongValue3 - ((((Field) objColorUtils8).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils9 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils9 == null) {
                char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
                int gidForName = Process.getGidForName("") + 873;
                int iBlue2 = Color.blue(0) + 35;
                byte b5 = (byte) $$b;
                Object[] objArr30 = new Object[1];
                a(b5, (byte) (b5 | Ascii.FF), $$a[11], objArr30);
                objColorUtils9 = ICustomTabsService.IsEnabledMessageCompanion(cNormalizeMetaState, gidForName, iBlue2, 1224434860, false, (String) objArr30[0], null);
            }
            Object[] objArr31 = (Object[]) ((Field) objColorUtils9).get(null);
            objArr4 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i32 = ((int[]) objArr31[2])[0];
            int i33 = ((int[]) objArr31[3])[0];
            String[] strArr6 = (String[]) objArr31[1];
            int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_ctrl_shortcut_label).substring(0, 5).codePointAt(0) - 10561083;
            int i34 = (~((-922874452) | iCodePointAt)) | 83948049;
            int i35 = ~((~iCodePointAt) | 1071642483);
            int i36 = 1956467898 + ((i34 | i35) * (-470)) + (((~(iCodePointAt | (-838926403))) | i35) * 470) + 1471006179;
            int i37 = (i36 << 13) ^ i36;
            int i38 = i37 ^ (i37 >>> 17);
            ((int[]) objArr4[0])[0] = i38 ^ (i38 << 5);
        } else {
            Object[] objArr32 = new Object[1];
            b(TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 27734, new char[]{29037, 7475, 43483, 13721, 49277, 27842, 63640, 34618, 5064, 49108, 18950, 55001, 25224, 61730, 40388, 10641}, objArr32);
            Class<?> cls7 = Class.forName((String) objArr32[0]);
            Object[] objArr33 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 32714, new char[]{29038, 3726, 36536, 3758, 36551, 3791, 36605, 3589, 36391, 3635, 36406, 3648, 36440, 3681, 36757, 3969}, objArr33);
            int iIntValue2 = ((Integer) cls7.getMethod((String) objArr33[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr34 = {-1818293150};
                Object objColorUtils10 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils10 == null) {
                    objColorUtils10 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.alpha(0), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1188, TextUtils.lastIndexOf("", '0', 0, 0) + 34, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr35 = {Integer.valueOf(iIntValue2), 0, 1471006179, ((Constructor) objColorUtils10).newInstance(objArr34), false};
                Object objColorUtils11 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils11 == null) {
                    char modifierMetaStateMask = (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask()));
                    int iResolveSize = 872 - View.resolveSize(0, 0);
                    int packedPositionGroup2 = 35 - ExpandableListView.getPackedPositionGroup(0L);
                    byte b6 = (byte) $$b;
                    Object[] objArr36 = new Object[1];
                    a(b6, (byte) (b6 | Ascii.FF), $$a[11], objArr36);
                    objColorUtils11 = ICustomTabsService.IsEnabledMessageCompanion(modifierMetaStateMask, iResolveSize, packedPositionGroup2, -905420359, false, (String) objArr36[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.getOffsetBefore("", 0), 1089 - ExpandableListView.getPackedPositionChild(0L), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 52), Boolean.TYPE});
                }
                objArr4 = (Object[]) ((Method) objColorUtils11).invoke(null, objArr35);
                Object objColorUtils12 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils12 == null) {
                    char c3 = (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)));
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 872;
                    int trimmedLength = TextUtils.getTrimmedLength("") + 35;
                    byte b7 = (byte) $$b;
                    Object[] objArr37 = new Object[1];
                    a(b7, (byte) (b7 | Ascii.FF), $$a[11], objArr37);
                    objColorUtils12 = ICustomTabsService.IsEnabledMessageCompanion(c3, iMakeMeasureSpec, trimmedLength, 1224434860, false, (String) objArr37[0], null);
                }
                ((Field) objColorUtils12).set(null, objArr4);
                try {
                    Object[] objArr38 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 51695, new char[]{29030, 47976, 58721, 12150, 22892, 33643, 52581, 63278, 8544, 27517, 38179, 57183, 2418, 13177, 32125, 42861, 53626, 6997, 17785, 36731, 47472, 58233}, objArr38);
                    Class<?> cls8 = Class.forName((String) objArr38[0]);
                    Object[] objArr39 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_quiz_after_sngl_true).substring(0, 11).codePointAt(5) + 2235, new char[]{29026, 31152, 24784, 27622, 21016, 23845, 17473, 19624, 14266, 16085, 10725, 4122, 6954, 629, 2712}, objArr39);
                    long jLongValue4 = ((Long) cls8.getDeclaredMethod((String) objArr39[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf3 = Long.valueOf(jLongValue4);
                    Object objColorUtils13 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils13 == null) {
                        char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0'));
                        int iLastIndexOf = TextUtils.lastIndexOf("", '0') + 873;
                        int packedPositionChild = 34 - ExpandableListView.getPackedPositionChild(0L);
                        Object[] objArr40 = new Object[1];
                        a(r11[11], r11[14], (byte) (-$$a[16]), objArr40);
                        objColorUtils13 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iLastIndexOf, packedPositionChild, -1719256914, false, (String) objArr40[0], null);
                    }
                    ((Field) objColorUtils13).set(null, lValueOf3);
                    Long lValueOf4 = Long.valueOf(jLongValue4 >> 11);
                    Object objColorUtils14 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils14 == null) {
                        char c4 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                        int iIndexOf4 = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 873;
                        int iKeyCodeFromString3 = KeyEvent.keyCodeFromString("") + 35;
                        byte[] bArr3 = $$a;
                        Object[] objArr41 = new Object[1];
                        a(bArr3[8], bArr3[11], bArr3[27], objArr41);
                        objColorUtils14 = ICustomTabsService.IsEnabledMessageCompanion(c4, iIndexOf4, iKeyCodeFromString3, 573025130, false, (String) objArr41[0], null);
                    }
                    ((Field) objColorUtils14).set(null, lValueOf4);
                } catch (Exception unused2) {
                    throw new RuntimeException();
                }
            } catch (Throwable th2) {
                Throwable cause2 = th2.getCause();
                if (cause2 == null) {
                    throw th2;
                }
                throw cause2;
            }
        }
        int i39 = ((int[]) objArr4[3])[0];
        int i40 = ((int[]) objArr4[2])[0];
        if (i40 != i39) {
            ArrayList arrayList2 = new ArrayList();
            String[] strArr7 = (String[]) objArr4[1];
            if (strArr7 != null) {
                for (String str4 : strArr7) {
                    int i41 = IsEnabledMessage + 87;
                    ColorUtilsCompanion = i41 % 128;
                    int i42 = i41 % 2;
                    arrayList2.add(str4);
                }
            }
            throw new RuntimeException(String.valueOf(i40));
        }
        int i43 = IsEnabledMessage + 55;
        ColorUtilsCompanion = i43 % 128;
        int i44 = i43 % 2;
        Object[] objArr42 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i45 = ((int[]) objArr4[0])[0];
        int i46 = ((int[]) objArr4[2])[0];
        int i47 = ((int[]) objArr4[3])[0];
        String[] strArr8 = (String[]) objArr4[1];
        int i48 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().orientation;
        int i49 = i45 + 474516572 + (((~((-761064709) | i48)) | (-1071644037)) * AppToAppConstants.ERROR_INVALID_CARD) + ((~((~i48) | (-677118213))) * AppToAppConstants.ERROR_INVALID_CARD) + (((~(i48 | (-394525825))) | (-761064709)) * 502);
        int i50 = (i49 << 13) ^ i49;
        int i51 = i50 ^ (i50 >>> 17);
        ((int[]) objArr42[0])[0] = i51 ^ (i51 << 5);
        AndroidInjection.ColorUtilsCompanion(this);
        super.onCreate(savedInstanceState);
        int i52 = ((int[]) objArr3[1])[0];
        int i53 = i52 * i52;
        int i54 = -(784524049 * i52);
        int i55 = (i53 ^ i54) + ((i53 & i54) << 1);
        int i56 = -(i52 * 1910037783);
        int i57 = (((i55 | i56) << 1) - (i56 ^ i55)) - (-271253904);
        int i58 = ((i57 >> 29) - 15) / 8;
        int i59 = (i57 - (~(((i58 | 1) << 1) - (i58 ^ 1)))) - 1;
        int i60 = ((i57 >> 27) - 63) / 32;
        int i61 = -(i59 ^ ((i60 ^ 1) + ((i60 & 1) << 1)));
        int i62 = (i61 ^ 2) + ((i61 & 2) << 1);
        int i63 = ((int[]) objArr42[0])[0];
        int i64 = i63 * i63;
        int i65 = -(282786719 * i63);
        int i66 = ((i64 | i65) << 1) - (i64 ^ i65);
        int i67 = -(i63 * (-322817591));
        int i68 = ((i66 | i67) << 1) - (i67 ^ i66);
        int i69 = (i68 ^ 308768400) + ((308768400 & i68) << 1);
        int i70 = i69 >> 23;
        int i71 = (((i70 | (-1023)) << 1) - (i70 ^ (-1023))) / 512;
        int i72 = (i69 - (~((i71 ^ 1) + ((i71 & 1) << 1)))) - 1;
        int i73 = i69 >> 17;
        int i74 = -(i72 ^ (((((-65535) & i73) + (i73 | (-65535))) / 32768) + 1));
        int i75 = ((i74 | 8) << 1) - (i74 ^ 8);
        int i76 = i75 >> 15;
        int i77 = (((-262143) ^ i76) + ((i76 & (-262143)) << 1)) / 131072;
        int i78 = (i77 ^ 1) + ((i77 & 1) << 1);
        navigateToRoute$default(this, null, (236220 / (((-((((i62 >> 22) - 2047) / 1024) + 2)) & i62) * 635)) + ((-2187440) / (((-((i78 ^ 1) + ((i78 & 1) << 1))) & i75) * 1478)), null);
        int i79 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i79 % 128;
        int i80 = i79 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002d  */
    @Override // io.flutter.embedding.android.FlutterActivity, io.flutter.embedding.android.FlutterActivityAndFragmentDelegate.Host, io.flutter.embedding.android.FlutterEngineProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.flutter.embedding.engine.FlutterEngine provideFlutterEngine(android.content.Context r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.IsEnabledMessage
            int r1 = r1 + 41
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = "cached_engine_id"
            java.lang.String r3 = ""
            if (r1 != 0) goto L53
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            android.content.Intent r1 = r4.getIntent()
            java.lang.String r1 = r1.getStringExtra(r2)
            if (r1 == 0) goto L2d
            r4.engineId = r1
            br.com.xpinc.mobile.commons.flutter.initialization.FlutterEngineManager r2 = br.com.xpinc.mobile.commons.flutter.initialization.FlutterEngineManager.INSTANCE
            br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager r3 = r4.getChannelConfigurationManager()
            io.flutter.embedding.engine.FlutterEngine r1 = r2.getCachedEngine(r5, r3, r1)
            if (r1 != 0) goto L49
        L2d:
            r1 = r4
            br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity r1 = (br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity) r1
            br.com.xpinc.mobile.commons.flutter.initialization.FlutterEngineManager r1 = br.com.xpinc.mobile.commons.flutter.initialization.FlutterEngineManager.INSTANCE
            br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager r2 = r4.getChannelConfigurationManager()
            kotlin.Pair r5 = r1.newEngine(r5, r2)
            java.lang.Object r1 = r5.component1()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r5 = r5.component2()
            io.flutter.embedding.engine.FlutterEngine r5 = (io.flutter.embedding.engine.FlutterEngine) r5
            r4.engineId = r1
            r1 = r5
        L49:
            int r5 = br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.ColorUtilsCompanion
            int r5 = r5 + 71
            int r2 = r5 % 128
            br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.IsEnabledMessage = r2
            int r5 = r5 % r0
            return r1
        L53:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            android.content.Intent r5 = r4.getIntent()
            r5.getStringExtra(r2)
            r5 = 0
            r5.hashCode()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.provideFlutterEngine(android.content.Context):io.flutter.embedding.engine.FlutterEngine");
    }

    @Override // io.flutter.embedding.android.FlutterActivity, io.flutter.embedding.android.FlutterActivityAndFragmentDelegate.Host
    public final boolean shouldDestroyEngineWithHost() {
        String str;
        int i = 2 % 2;
        boolean z = false;
        if (!Intrinsics.areEqual(this.engineId, FlutterEngineConfigurationsManagerImpl.DEFAULT_ENGINE_ID) && (str = this.engineId) != null && (!StringsKt.isBlank(str))) {
            int i2 = IsEnabledMessage + 29;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            z = true;
        }
        int i4 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        throw null;
    }

    @Override // io.flutter.embedding.android.FlutterActivity, io.flutter.embedding.android.FlutterActivityAndFragmentDelegate.Host
    public final String getCachedEngineId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (!Intrinsics.areEqual(this.engineId, FlutterEngineConfigurationsManagerImpl.DEFAULT_ENGINE_ID)) {
            return this.engineId;
        }
        int i4 = IsEnabledMessage + 101;
        int i5 = i4 % 128;
        ColorUtilsCompanion = i5;
        Object obj = null;
        if (i4 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        int i6 = i5 + 63;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 86 / 0;
        }
        return null;
    }

    static /* synthetic */ void navigateToRoute$default(CommonsFlutterActivity commonsFlutterActivity, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 121;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            str = null;
        }
        commonsFlutterActivity.navigateToRoute(str);
        int i5 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 93 / 0;
        }
    }

    private final void navigateToRoute(String routeFromNewIntent) {
        DartExecutor dartExecutor;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (routeFromNewIntent == null) {
            routeFromNewIntent = getIntent().getStringExtra("initial_route");
            int i4 = IsEnabledMessage + 45;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        if (routeFromNewIntent != null) {
            FlutterEngine flutterEngine = getFlutterEngine();
            if (flutterEngine == null || (dartExecutor = flutterEngine.getDartExecutor()) == null) {
                return;
            }
            new MethodChannel(dartExecutor, "xpinc/router").invokeMethod("navigateToPage", routeFromNewIntent);
            return;
        }
        finish();
    }

    @Override // io.flutter.embedding.android.FlutterActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(intent, "");
        super.onNewIntent(intent);
        navigateToRoute(intent.getStringExtra("initial_route"));
        int i4 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // io.flutter.embedding.android.FlutterActivity, android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean hasFocus) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            super.onWindowFocusChanged(hasFocus);
            getSecurityScreenCachingConfig();
            Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
            throw null;
        }
        super.onWindowFocusChanged(hasFocus);
        SecurityScreenCachingConfig securityScreenCachingConfig = getSecurityScreenCachingConfig();
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        securityScreenCachingConfig.ColorUtils(simpleName, hasFocus, new Function0() { // from class: br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 15;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                CommonsFlutterActivity commonsFlutterActivity = this.f$0;
                if (i5 == 0) {
                    return CommonsFlutterActivity.$r8$lambda$rca4AZH9DqqJczzi5YzwqpSWu30(commonsFlutterActivity);
                }
                CommonsFlutterActivity.$r8$lambda$rca4AZH9DqqJczzi5YzwqpSWu30(commonsFlutterActivity);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }, new Function0() { // from class: br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 77;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                Unit unitM470$r8$lambda$gQqX4cbRl_4e8sfQ74htUeHI0 = CommonsFlutterActivity.m470$r8$lambda$gQqX4cbRl_4e8sfQ74htUeHI0(this.f$0);
                int i6 = ColorUtilsCompanion + 33;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return unitM470$r8$lambda$gQqX4cbRl_4e8sfQ74htUeHI0;
            }
        });
        int i3 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit onWindowFocusChanged$lambda$3(CommonsFlutterActivity commonsFlutterActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(commonsFlutterActivity, "");
            commonsFlutterActivity.getWindow();
            throw null;
        }
        Intrinsics.checkNotNullParameter(commonsFlutterActivity, "");
        Window window = commonsFlutterActivity.getWindow();
        if (window != null) {
            int i3 = IsEnabledMessage + 89;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                window.setFlags(27655, 23697);
            } else {
                window.setFlags(8192, 8192);
            }
        }
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0027 A[PHI: r3
      0x0027: PHI (r3v2 android.view.Window) = (r3v1 android.view.Window), (r3v4 android.view.Window) binds: [B:23:0x0025, B:20:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit onWindowFocusChanged$lambda$4(br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.IsEnabledMessage
            int r1 = r1 + 59
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            android.view.Window r3 = r3.getWindow()
            r1 = 58
            int r1 = r1 / 0
            if (r3 == 0) goto L3d
            goto L27
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            android.view.Window r3 = r3.getWindow()
            if (r3 == 0) goto L3d
        L27:
            int r1 = br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.ColorUtilsCompanion
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L38
            r0 = 24337(0x5f11, float:3.4103E-41)
            r3.clearFlags(r0)
            goto L3d
        L38:
            r0 = 8192(0x2000, float:1.148E-41)
            r3.clearFlags(r0)
        L3d:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity.onWindowFocusChanged$lambda$4(br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity):kotlin.Unit");
    }

    @Override // dagger.android.HasAndroidInjector
    public final AndroidInjector<Object> androidInjector() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DispatchingAndroidInjector<Object> androidInjector = getAndroidInjector();
        int i4 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return androidInjector;
    }

    @Override // io.flutter.embedding.android.FlutterActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0));
            int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 872;
            int maxKeyCode = 35 - (KeyEvent.getMaxKeyCode() >> 16);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[8], bArr[11], bArr[27], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, longPressTimeout, maxKeyCode, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_bottom_sheet_collapse_description).substring(4, 5).codePointAt(0) + 51616, new char[]{29030, 47976, 58721, 12150, 22892, 33643, 52581, 63278, 8544, 27517, 38179, 57183, 2418, 13177, 32125, 42861, 53626, 6997, 17785, 36731, 47472, 58233}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fallback_menu_item_share_link).substring(7, 8).length() + 2266, new char[]{29026, 31152, 24784, 27622, 21016, 23845, 17473, 19624, 14266, 16085, 10725, 4122, 6954, 629, 2712}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char fadingEdgeLength = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
            int iAxisFromString = 871 - MotionEvent.axisFromString("");
            int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 35;
            Object[] objArr5 = new Object[1];
            a(r19[11], r19[14], (byte) (-$$a[16]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(fadingEdgeLength, iAxisFromString, minimumFlingVelocity, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i2 = IsEnabledMessage + 125;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cArgb = (char) Color.argb(0, 0, 0, 0);
                int iRed = Color.red(0) + 872;
                int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 35;
                byte b = (byte) $$b;
                Object[] objArr6 = new Object[1];
                a(b, (byte) (b | Ascii.FF), $$a[11], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cArgb, iRed, keyRepeatDelay, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i6 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().touchscreen;
            int i7 = ((637389272 + (((~((-495102326) | i6)) | (-660488208)) * (-964))) + (((~((~i6) | (-495102326))) | 411085168) * (-964))) - 1937865782;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
            int i10 = ColorUtilsCompanion + 85;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b(27733 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), new char[]{29037, 7475, 43483, 13721, 49277, 27842, 63640, 34618, 5064, 49108, 18950, 55001, 25224, 61730, 40388, 10641}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 32731, new char[]{29038, 3726, 36536, 3758, 36551, 3791, 36605, 3589, 36391, 3635, 36406, 3648, 36440, 3681, 36757, 3969}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1622822709};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.lastIndexOf("", '0')), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1188, 33 - (Process.myTid() >> 22), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1937865782, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cResolveSize = (char) View.resolveSize(0, 0);
                    int iRgb = (-16776344) - Color.rgb(0, 0, 0);
                    int i12 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 35;
                    byte b2 = (byte) $$b;
                    Object[] objArr12 = new Object[1];
                    a(b2, (byte) (b2 | Ascii.FF), $$a[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSize, iRgb, i12, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ExpandableListView.getPackedPositionChild(0L) + 1), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1091, 52 - KeyEvent.getDeadChar(0, 0)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char size = (char) View.MeasureSpec.getSize(0);
                    int iLastIndexOf = TextUtils.lastIndexOf("", '0') + 873;
                    int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 35;
                    byte b3 = (byte) $$b;
                    Object[] objArr14 = new Object[1];
                    a(b3, (byte) (b3 | Ascii.FF), $$a[11], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(size, iLastIndexOf, windowTouchSlop, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_image_quiz_alt_text).substring(0, 10).codePointAt(6) + 51676, new char[]{29030, 47976, 58721, 12150, 22892, 33643, 52581, 63278, 8544, 27517, 38179, 57183, 2418, 13177, 32125, 42861, 53626, 6997, 17785, 36731, 47472, 58233}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 2232, new char[]{29026, 31152, 24784, 27622, 21016, 23845, 17473, 19624, 14266, 16085, 10725, 4122, 6954, 629, 2712}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0));
                        int trimmedLength = 872 - TextUtils.getTrimmedLength("");
                        int mirror = AndroidCharacter.getMirror('0') - '\r';
                        Object[] objArr17 = new Object[1];
                        a(r11[11], r11[14], (byte) (-$$a[16]), objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, trimmedLength, mirror, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 872;
                        int iIndexOf = TextUtils.indexOf("", "", 0) + 35;
                        byte[] bArr2 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr2[8], bArr2[11], bArr2[27], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, tapTimeout, iIndexOf, 573025130, false, (String) objArr18[0], null);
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
        int i13 = ((int[]) objArr[c])[0];
        int i14 = ((int[]) objArr[2])[0];
        if (i14 == i13) {
            int i15 = ColorUtilsCompanion + 121;
            IsEnabledMessage = i15 % 128;
            int i16 = i15 % 2;
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i17 = ((int[]) objArr[0])[0];
            int i18 = ((int[]) objArr[2])[0];
            int i19 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i20 = i17 + (-1438323828) + (((~(iIdentityHashCode | 512555764)) | (-643034769)) * (-465)) + ((512555764 | (~((-643034769) | iIdentityHashCode))) * 930) + ((iIdentityHashCode | (-542311425)) * 465);
            int i21 = (i20 << 13) ^ i20;
            int i22 = i21 ^ (i21 >>> 17);
            ((int[]) objArr19[0])[0] = i22 ^ (i22 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i23 = 0;
            while (i23 < strArr3.length) {
                int i24 = IsEnabledMessage + 75;
                ColorUtilsCompanion = i24 % 128;
                int i25 = i24 % 2;
                arrayList.add(strArr3[i23]);
                i23++;
                int i26 = ColorUtilsCompanion + 19;
                IsEnabledMessage = i26 % 128;
                int i27 = i26 % 2;
            }
        }
        int[] iArr = new int[i14];
        int i28 = i14 - 1;
        iArr[i28] = 1;
        Toast.makeText((Context) null, iArr[((i14 * i28) % 2) - 1], 1).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i29 = ((int[]) objArr[0])[0];
        int i30 = ((int[]) objArr[2])[0];
        int i31 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int i32 = ~(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_shift_shortcut_label).substring(0, 6).length() + 1987944937);
        int i33 = i29 + 181412516 + (((-169116699) | i32) * 184) + (((~(i32 | 896217829)) | (-975078523)) * 184);
        int i34 = (i33 << 13) ^ i33;
        int i35 = i34 ^ (i34 >>> 17);
        ((int[]) objArr20[0])[0] = i35 ^ (i35 << 5);
    }

    static void FlutterError() {
        ColorUtils = 6320790828540651327L;
    }

    @Override // io.flutter.embedding.android.FlutterActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // io.flutter.embedding.android.FlutterActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // io.flutter.embedding.android.FlutterActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setSecurityScreenCachingConfig(SecurityScreenCachingConfig securityScreenCachingConfig) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(securityScreenCachingConfig, "");
        this.securityScreenCachingConfig = securityScreenCachingConfig;
        int i4 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 89 / 0;
        }
    }

    public final void setReporter(IReporter iReporter) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.reporter = iReporter;
        if (i3 == 0) {
            int i4 = 66 / 0;
        }
    }

    public final void setChannelConfigurationManager(FlutterChannelConfigurationManager flutterChannelConfigurationManager) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(flutterChannelConfigurationManager, "");
        this.channelConfigurationManager = flutterChannelConfigurationManager;
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 33;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 14 / 0;
        }
    }

    public final void setAndroidInjector(DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dispatchingAndroidInjector, "");
        this.androidInjector = dispatchingAndroidInjector;
        int i4 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 62 / 0;
        }
    }

    static {
        FlutterError = 0;
        FlutterError();
        INSTANCE = new Companion(null);
        int i = IsEnabledMessageCompanion + 45;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 4 / 0;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$rca4AZH9DqqJczzi5YzwqpSWu30(CommonsFlutterActivity commonsFlutterActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            onWindowFocusChanged$lambda$3(commonsFlutterActivity);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitOnWindowFocusChanged$lambda$3 = onWindowFocusChanged$lambda$3(commonsFlutterActivity);
        int i3 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitOnWindowFocusChanged$lambda$3;
    }

    /* JADX INFO: renamed from: $r8$lambda$gQqX4-cbRl_4e8sfQ74h-tUeHI0 */
    public static /* synthetic */ Unit m470$r8$lambda$gQqX4cbRl_4e8sfQ74htUeHI0(CommonsFlutterActivity commonsFlutterActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitOnWindowFocusChanged$lambda$4 = onWindowFocusChanged$lambda$4(commonsFlutterActivity);
        int i4 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitOnWindowFocusChanged$lambda$4;
    }
}
