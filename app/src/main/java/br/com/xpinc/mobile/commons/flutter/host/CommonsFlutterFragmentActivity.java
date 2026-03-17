package br.com.xpinc.mobile.commons.flutter.host;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentOnAttachListener;
import br.com.rico.mobile.R;
import br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager;
import br.com.xpinc.mobile.commons.flutter.configuration.FlutterEngineConfigurationsManagerImpl;
import br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandlerImpl;
import br.com.xpinc.mobile.commons.flutter.initialization.FlutterEngineManager;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import com.fasterxml.jackson.core.JsonPointer;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.android.AndroidInjection;
import dagger.android.AndroidInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.HasAndroidInjector;
import io.flutter.embedding.android.FlutterFragmentActivity;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterEngineCache;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.plugin.common.MethodChannel;
import io.ktor.util.date.GMTDateParser;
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
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 T2\u00020\u00012\u00020\u0002:\u0001TB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u001b\u0010\u0013\u001a\u00020\u00072\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u001d\u0010\tJ\u0019\u0010\u001e\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010\fJ\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010\u0014J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\rH\u0002¢\u0006\u0004\b$\u0010\u0014J\u000f\u0010%\u001a\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010\u0004J\u0015\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0007H\u0014¢\u0006\u0004\b*\u0010\u0004R\"\u0010,\u001a\u00020+8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R(\u0010(\u001a\b\u0012\u0004\u0012\u00020'028\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b(\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010@\u001a\u00020?8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010G\u001a\u00020F8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010N\u001a\u00020M8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010S"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/host/CommonsFlutterFragmentActivity;", "Lio/flutter/embedding/android/FlutterFragmentActivity;", "Ldagger/android/HasAndroidInjector;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "isDeeplinkIntent", "()Z", "", "getCachedEngineId", "()Ljava/lang/String;", "getCachedEngineGroupId", "shouldDestroyEngineWithHost", "routeFromNewIntent", "navigateToRoute", "(Ljava/lang/String;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "hasFocus", "onWindowFocusChanged", "(Z)V", "outState", "onSaveInstanceState", "restoreStateIfNeeded", "(Landroid/os/Bundle;)Z", "isLogged", "deeplink", "saveDeeplink", "deepLinkEncoded", "requestLogin", "redirectToLogin", "Ldagger/android/AndroidInjector;", "", "androidInjector", "()Ldagger/android/AndroidInjector;", "onDestroy", "Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManager;", "channelConfigurationManager", "Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManager;", "getChannelConfigurationManager", "()Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManager;", "setChannelConfigurationManager", "(Lbr/com/xpinc/mobile/commons/flutter/channel/FlutterChannelConfigurationManager;)V", "Ldagger/android/DispatchingAndroidInjector;", "Ldagger/android/DispatchingAndroidInjector;", "getAndroidInjector", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfig;", "securityScreenCachingConfig", "Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfig;", "getSecurityScreenCachingConfig", "()Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfig;", "setSecurityScreenCachingConfig", "(Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfig;)V", "Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;", "deeplinkCache", "Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;", "getDeeplinkCache", "()Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;", "setDeeplinkCache", "(Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;)V", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "customerCache", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "getCustomerCache", "()Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "setCustomerCache", "(Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "remoteConfig", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "getRemoteConfig", "()Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "setRemoteConfig", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CommonsFlutterFragmentActivity extends FlutterFragmentActivity implements HasAndroidInjector {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static char IsEnabledMessage = 0;
    private static char[] IsEnabledMessageCompanion = null;
    public static final String ROUTE_EXTRA = "initial_route";
    private static final String SHOULD_RESTORE_SESSION_KEY = "should_restore_session_key";

    @Inject
    public DispatchingAndroidInjector<Object> androidInjector;

    @Inject
    public FlutterChannelConfigurationManager channelConfigurationManager;

    @Inject
    public CustomerCache customerCache;

    @Inject
    public IDeeplinkCache deeplinkCache;

    @Inject
    public RemoteConfig remoteConfig;

    @Inject
    public SecurityScreenCachingConfig securityScreenCachingConfig;
    private static final byte[] $$c = {116, Ascii.DC2, 116, 68};
    private static final int $$f = 161;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$g = {7, -41, 6, -73, -15, -1, 60, -60, -11, -3, 5, -8, 4, 52, -71, -1, 10, 50, -39, -22, -15, -7, Ascii.CR, ByteSourceJsonBootstrapper.UTF8_BOM_1, -4, 40, -40, 5, -12, 72, -33, -54, 9, -6, 5, -4, -16, -45, 43, -44, 10, -4, -13, 4, -2, Ascii.DC4, -27, ByteSourceJsonBootstrapper.UTF8_BOM_1, -3, Ascii.SI, -9, -1, Ascii.US, -47, -1, -6, Ascii.FF, -16, 2, -9, -2};
    private static final int $$h = 30;
    private static final byte[] $$a = {109, -106, -80, -79, 43, -45, 42, -12, 2, Ascii.VT, -6, 0, -22, Ascii.EM, Ascii.SI, 1, ByteSourceJsonBootstrapper.UTF8_BOM_1, 7, -1, 45, -2, 4, 4, -28, 32, -10, 4, 8, 45, -2, 4, 4, -28, 32, -10, 4, 8, -47, 45, -1, 4, -14, Ascii.SO, -4, 7, 0, 43, -45, 42, -12, 2, Ascii.VT, -6, 0, -22, Ascii.EM, Ascii.SI, 1, ByteSourceJsonBootstrapper.UTF8_BOM_1, 7, -1, -33, 45, -1, 4, -14, Ascii.SO, -4, 7, 0, 39, 10, 0, 1, -14, Ascii.SO, -44, 46, 1, -2, 4};
    private static final int $$b = 47;
    private static int Messages_gKt = 1;
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    private static String $$i(int i, byte b, byte b2) {
        int i2 = b2 + 119;
        int i3 = b * 2;
        int i4 = (i * 4) + 4;
        byte[] bArr = $$c;
        byte[] bArr2 = new byte[i3 + 1];
        int i5 = -1;
        if (bArr == null) {
            i4++;
            i2 = (-i2) + i3;
            i5 = -1;
        }
        while (true) {
            int i6 = i5 + 1;
            bArr2[i6] = (byte) i2;
            if (i6 == i3) {
                return new String(bArr2, 0);
            }
            i4++;
            i2 = (-bArr[i4]) + i2;
            i5 = i6;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r5, short r6, byte r7, java.lang.Object[] r8) {
        /*
            int r5 = r5 * 3
            int r5 = 73 - r5
            int r7 = r7 * 3
            int r7 = r7 + 4
            byte[] r0 = br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragmentActivity.$$a
            int r1 = 25 - r6
            byte[] r1 = new byte[r1]
            int r6 = 24 - r6
            r2 = 0
            if (r0 != 0) goto L17
            r4 = r6
            r5 = r7
            r3 = r2
            goto L29
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r5
            r1[r3] = r4
            if (r3 != r6) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L25:
            int r3 = r3 + 1
            r4 = r0[r7]
        L29:
            int r7 = r7 + 1
            int r5 = r5 + r4
            int r5 = r5 + (-1)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragmentActivity.a(byte, short, byte, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0028 -> B:23:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(short r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 9
            int r0 = r6 + 25
            byte[] r1 = br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragmentActivity.$$g
            int r8 = r8 * 26
            int r8 = 99 - r8
            int r7 = r7 * 33
            int r7 = 37 - r7
            byte[] r0 = new byte[r0]
            int r6 = r6 + 24
            r2 = 0
            if (r1 != 0) goto L18
            r3 = r6
            r4 = r2
            goto L2d
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L28:
            r3 = r1[r7]
            r5 = r3
            r3 = r8
            r8 = r5
        L2d:
            int r7 = r7 + 1
            int r8 = -r8
            int r3 = r3 + r8
            int r8 = r3 + (-3)
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragmentActivity.c(short, byte, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0014, code lost:
    
        if (r1 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0019, code lost:
    
        if (r1 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x001b, code lost:
    
        r2 = r2 + 59;
        br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragmentActivity.ColorUtils = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0022, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0023, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r1 = br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragmentActivity.ColorUtils + 75;
        br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragmentActivity.FlutterError = r1 % 128;
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0032, code lost:
    
        if ((r1 % 2) == 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0034, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0035, code lost:
    
        r0.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0038, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager getChannelConfigurationManager() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragmentActivity.ColorUtils
            int r1 = r1 + 95
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragmentActivity.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager r1 = r4.channelConfigurationManager
            r3 = 38
            int r3 = r3 / 0
            if (r1 == 0) goto L23
            goto L1b
        L17:
            br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager r1 = r4.channelConfigurationManager
            if (r1 == 0) goto L23
        L1b:
            int r2 = r2 + 59
            int r3 = r2 % 128
            br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragmentActivity.ColorUtils = r3
            int r2 = r2 % r0
            return r1
        L23:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            int r1 = br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragmentActivity.ColorUtils
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragmentActivity.FlutterError = r2
            int r1 = r1 % r0
            r0 = 0
            if (r1 == 0) goto L35
            return r0
        L35:
            r0.hashCode()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragmentActivity.getChannelConfigurationManager():br.com.xpinc.mobile.commons.flutter.channel.FlutterChannelConfigurationManager");
    }

    public final DispatchingAndroidInjector<Object> getAndroidInjector() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            int i5 = i3 + 119;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 87 / 0;
            }
            return dispatchingAndroidInjector;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i7 = FlutterError + 89;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return null;
    }

    public final SecurityScreenCachingConfig getSecurityScreenCachingConfig() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 125;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        SecurityScreenCachingConfig securityScreenCachingConfig = this.securityScreenCachingConfig;
        if (securityScreenCachingConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i2 + 21;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return securityScreenCachingConfig;
    }

    public final IDeeplinkCache getDeeplinkCache() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        IDeeplinkCache iDeeplinkCache = this.deeplinkCache;
        Object obj = null;
        if (iDeeplinkCache == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = FlutterError + 115;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return null;
        }
        int i7 = i3 + 51;
        FlutterError = i7 % 128;
        if (i7 % 2 != 0) {
            return iDeeplinkCache;
        }
        obj.hashCode();
        throw null;
    }

    public final CustomerCache getCustomerCache() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        CustomerCache customerCache = this.customerCache;
        if (customerCache != null) {
            return customerCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = FlutterError + 61;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        throw null;
    }

    public final RemoteConfig getRemoteConfig() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        RemoteConfig remoteConfig = this.remoteConfig;
        if (remoteConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ColorUtils + 63;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return null;
        }
        int i6 = i2 + 79;
        int i7 = i6 % 128;
        FlutterError = i7;
        if (i6 % 2 == 0) {
            int i8 = 35 / 0;
        }
        int i9 = i7 + 5;
        ColorUtils = i9 % 128;
        if (i9 % 2 != 0) {
            int i10 = 84 / 0;
        }
        return remoteConfig;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\r"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/host/CommonsFlutterFragmentActivity$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "route", "engineId", "Landroid/content/Intent;", "newInstance", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "ROUTE_EXTRA", "Ljava/lang/String;", "SHOULD_RESTORE_SESSION_KEY"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        public static /* synthetic */ Intent newInstance$default(Companion companion, Context context, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 17;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            Object obj2 = null;
            if ((i & 4) != 0) {
                int i6 = i3 + 29;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 61 / 0;
                }
                str2 = null;
            }
            Intent intentNewInstance = companion.newInstance(context, str, str2);
            int i8 = ColorUtils + 85;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                return intentNewInstance;
            }
            obj2.hashCode();
            throw null;
        }

        public final Intent newInstance(Context context, String route, String engineId) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(context, "");
            Intrinsics.checkNotNullParameter(route, "");
            Intent intent = new Intent(context, (Class<?>) CommonsFlutterFragmentActivity.class);
            intent.putExtra("initial_route", route);
            int i2 = ColorUtils + 63;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static void b(byte b, char[] cArr, int i, Object[] objArr) throws Throwable {
        int i2;
        Object obj;
        int i3 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0 wakelockPlusApiCompanionExternalSyntheticLambda0 = new WakelockPlusApiCompanionExternalSyntheticLambda0();
        char[] cArr2 = IsEnabledMessageCompanion;
        char c = '0';
        Object obj2 = null;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i4 = $11 + 119;
            $10 = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 0;
            while (i6 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i6])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(115803413);
                    if (objColorUtils == null) {
                        byte b2 = (byte) 0;
                        byte b3 = b2;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (64871 - AndroidCharacter.getMirror(c)), View.resolveSize(0, 0) + 1221, KeyEvent.normalizeMetaState(0) + 26, -44787503, false, $$i(b2, b3, b3), new Class[]{Integer.TYPE});
                    }
                    cArr3[i6] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i6++;
                    c = '0';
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
        Object[] objArr3 = {Integer.valueOf(IsEnabledMessage)};
        Object objColorUtils2 = ICustomTabsService.ColorUtils(115803413);
        if (objColorUtils2 == null) {
            byte b4 = (byte) 0;
            byte b5 = b4;
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (64823 - TextUtils.getTrimmedLength("")), View.MeasureSpec.makeMeasureSpec(0, 0) + 1221, 26 - (ViewConfiguration.getKeyRepeatDelay() >> 16), -44787503, false, $$i(b4, b5, b5), new Class[]{Integer.TYPE});
        }
        char cCharValue = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
        char[] cArr4 = new char[i];
        if (i % 2 != 0) {
            int i7 = $11 + 87;
            $10 = i7 % 128;
            if (i7 % 2 != 0) {
                i2 = i + 115;
                cArr4[i2] = (char) (cArr[i2] + b);
            } else {
                i2 = i - 1;
                cArr4[i2] = (char) (cArr[i2] - b);
            }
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
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0)), View.resolveSize(0, 0) + 132, 25 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), -932437834, false, "v", new Class[]{Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Object.class});
                    }
                    if (((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue() == wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion) {
                        Object[] objArr5 = {wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0, Integer.valueOf(cCharValue), wakelockPlusApiCompanionExternalSyntheticLambda0};
                        Object objColorUtils4 = ICustomTabsService.ColorUtils(-884257853);
                        if (objColorUtils4 == null) {
                            byte b6 = (byte) 0;
                            byte b7 = b6;
                            objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (19931 - Gravity.getAbsoluteGravity(0, 0)), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 399, 30 - TextUtils.getOffsetAfter("", 0), 821614087, false, $$i(b6, b7, (byte) (b7 + 1)), new Class[]{Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Integer.TYPE, Object.class});
                        }
                        obj = null;
                        int iIntValue = ((Integer) ((Method) objColorUtils4).invoke(null, objArr5)).intValue();
                        int i8 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr2[iIntValue];
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr2[i8];
                        int i9 = $10 + 49;
                        $11 = i9 % 128;
                        int i10 = i9 % 2;
                    } else {
                        obj = null;
                        if (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion == wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                            int i11 = $10 + 37;
                            $11 = i11 % 128;
                            int i12 = i11 % 2;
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
        int i17 = 0;
        while (i17 < i) {
            int i18 = $10 + 85;
            $11 = i18 % 128;
            if (i18 % 2 == 0) {
                cArr4[i17] = (char) (cArr4[i17] ^ 25957);
                i17 += 102;
            } else {
                cArr4[i17] = (char) (cArr4[i17] ^ 13722);
                i17++;
            }
        }
        objArr[0] = new String(cArr4);
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle savedInstanceState) throws Throwable {
        Object[] objArr;
        Object[] objArr2;
        Object[] objArr3;
        Object[] objArr4;
        String dataString;
        Object objFromJson;
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-679443867);
        if (objColorUtils == null) {
            char pressedStateDuration = (char) (54901 - (ViewConfiguration.getPressedStateDuration() >> 16));
            int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 604;
            int iRgb = (-16777180) - Color.rgb(0, 0, 0);
            byte b = $$a[11];
            byte b2 = b;
            Object[] objArr5 = new Object[1];
            a(b2, (byte) (b2 | 9), b, objArr5);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, bitsPerPixel, iRgb, 741547937, false, (String) objArr5[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr6 = new Object[1];
        b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(0) - 68), new char[]{')', 23, 1, '0', 2, '%', 5, 20, JsonPointer.SEPARATOR, 2, 15, '!', 19, 6, 25, '\b', 2, 22, '\t', 2, '\r', JsonPointer.SEPARATOR}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(11) - 24, objArr6);
        Class<?> cls = Class.forName((String) objArr6[0]);
        Object[] objArr7 = new Object[1];
        b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 82), new char[]{'\t', 4, '#', 16, 4, '\f', 4, 27, '\t', '\'', 1, 23, 29, 2, 13940}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 3, objArr7);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr7[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(321074083);
        if (objColorUtils2 == null) {
            char cResolveSize = (char) (54901 - View.resolveSize(0, 0));
            int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 603;
            int iIndexOf = TextUtils.indexOf("", "", 0) + 36;
            byte[] bArr = $$a;
            byte b3 = bArr[8];
            byte b4 = bArr[14];
            Object[] objArr8 = new Object[1];
            a(b3, b4, (byte) (b4 & Ascii.NAK), objArr8);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSize, maxKeyCode, iIndexOf, -393171353, false, (String) objArr8[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(1597055959);
            if (objColorUtils3 == null) {
                char c = (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 54900);
                int iIndexOf2 = 602 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                int touchSlop = 36 - (ViewConfiguration.getTouchSlop() >> 8);
                Object[] objArr9 = new Object[1];
                a(r10[8], (byte) (-$$a[10]), r10[27], objArr9);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c, iIndexOf2, touchSlop, -1534935533, false, (String) objArr9[0], null);
            }
            Object[] objArr10 = (Object[]) ((Field) objColorUtils3).get(null);
            int i4 = ((int[]) objArr10[0])[0];
            int i5 = ((int[]) objArr10[2])[0];
            String[] strArr = (String[]) objArr10[3];
            int iIdentityHashCode = System.identityHashCode(this);
            int i6 = ~iIdentityHashCode;
            int i7 = (((~(i6 | 452188022)) | (~((-563324395) | i6)) | 553656456) * (-397)) + 1428698204 + ((iIdentityHashCode | 996176540) * 397) + 603415408;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[1])[0] = i9 ^ (i9 << 5);
            objArr = new Object[]{new int[]{i4}, new int[1], new int[]{i5}, strArr};
        } else {
            Context baseContext = getBaseContext();
            if (baseContext == null) {
                Object[] objArr11 = new Object[1];
                b((byte) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 27), new char[]{')', 23, 1, '0', 2, '%', 5, 20, '#', 16, 15, 20, 19, '\n', 23, 29, 23, 28, 27, 15, '\'', 15, '.', '\b', ')', 2}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 8, objArr11);
                Class<?> cls2 = Class.forName((String) objArr11[0]);
                Object[] objArr12 = new Object[1];
                b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.zxing_button_ok).substring(0, 2).length() + 93), new char[]{'\n', 26, 13895, 13895, '\r', 25, 24, 15, 13897, 13897, '\t', '%', '\t', '(', 23, 29, '0', 23}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.confirm_device_credential_password).substring(0, 2).codePointAt(1) - 97, objArr12);
                baseContext = (Context) cls2.getMethod((String) objArr12[0], new Class[0]).invoke(null, null);
            }
            if (baseContext != null) {
                int i10 = FlutterError + 111;
                ColorUtils = i10 % 128;
                if (i10 % 2 != 0) {
                    boolean z = baseContext instanceof ContextWrapper;
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                baseContext = ((baseContext instanceof ContextWrapper) && ((ContextWrapper) baseContext).getBaseContext() == null) ? null : baseContext.getApplicationContext();
            }
            Object[] objArr13 = new Object[1];
            b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 21), new char[]{Typography.dollar, Typography.amp, 23, '#', 16, 5, ')', 23, 5, 18, '\"', 15, 1, 26, '\b', 4}, 15 - TextUtils.lastIndexOf("", '0'), objArr13);
            Class<?> cls3 = Class.forName((String) objArr13[0]);
            Object[] objArr14 = new Object[1];
            b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_headline_description).substring(7, 8).codePointAt(0) + 67), new char[]{'\"', 2, '\r', 25, 23, 29, 27, 15, '\t', Typography.dollar, 4, 19, 30, 2, 4, '\r'}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, objArr14);
            int iIntValue = ((Integer) cls3.getMethod((String) objArr14[0], Object.class).invoke(null, this)).intValue();
            Object[] objArr15 = new Object[1];
            b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 32), new char[]{20, '\r', Typography.dollar, 20, 7, '.', '\'', '\f', '\b', '\r', '0', '#', '\f', '\n', 30, '\f', Typography.amp, '#', '#', 30, 5, '\r', '#', 0, ')', 2, 13884, 13884, 14, '\b', 30, '#', '\r', '\n', '\n', '\f', 7, '\r', '#', ',', '\"', 5, '\n', '\r', '\'', ',', 7, ',', '0', '(', ',', 11, 11, '0', '0', '(', 5, ')', Typography.amp, '#', 28, JsonPointer.SEPARATOR, 19, Typography.dollar}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_bottom_sheet_collapse_description).substring(4, 5).codePointAt(0) - 33, objArr15);
            String str = (String) objArr15[0];
            Object[] objArr16 = new Object[1];
            b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 17), new char[]{Typography.amp, 5, JsonPointer.SEPARATOR, '\'', 7, JsonPointer.SEPARATOR, 5, Typography.amp, ' ', GMTDateParser.ANY, 4, 0, 7, ' ', '\b', '\f', 13749, 13749, 19, JsonPointer.SEPARATOR, 4, 0, 7, '!', JsonPointer.SEPARATOR, '+', '#', 0, 5, '0', 4, '-', '#', '!', '\r', '\f', '0', 20, '\"', '\f', Typography.dollar, 20, '-', 4, 13757, 13757, ')', Typography.amp, 19, 5, '\f', ',', 13757, 13757, GMTDateParser.ANY, '\f', '+', 19, 4, '\n', '#', '\f', '\"', 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_delete_shortcut_label).substring(0, 6).length() + 58, objArr16);
            String str2 = (String) objArr16[0];
            Object[] objArr17 = new Object[1];
            b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_switch_to_input_mode).substring(23, 25).codePointAt(0) + 15), new char[]{14, 29, '-', 4, '\r', '#', '\r', '%', 30, '\f', '\"', 29, 20, '0', JsonPointer.SEPARATOR, '#', 4, '\r', '\f', '\n', '0', 4, 0, '-', '\n', '\f', '\f', '%', '+', '0', '\"', '(', '0', 0, '(', 30, 4, '\n', '\r', '\n', '!', 7, 5, '\r', GMTDateParser.ANY, '!', 20, Typography.dollar, '%', '\f', JsonPointer.SEPARATOR, 11, 13845, 13845, '-', 5, 19, '(', '0', 7, 1, 20, 0, '\n'}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(16) - 44, objArr17);
            try {
                Object[] objArr18 = {baseContext, new String[]{str, str2, (String) objArr17[0]}, Integer.valueOf(iIntValue), 17, 603415408};
                byte[] bArr2 = $$g;
                byte b5 = (byte) (-bArr2[5]);
                byte b6 = b5;
                Object[] objArr19 = new Object[1];
                c(b5, b6, (byte) (b6 - 1), objArr19);
                Class<?> cls4 = Class.forName((String) objArr19[0]);
                byte b7 = bArr2[5];
                byte b8 = (byte) (b7 + 1);
                Object[] objArr20 = new Object[1];
                c(b8, b8, (byte) (-b7), objArr20);
                objArr = (Object[]) cls4.getMethod((String) objArr20[0], Context.class, String[].class, Integer.TYPE, Integer.TYPE, Integer.TYPE).invoke(null, objArr18);
                int i11 = ((int[]) objArr[2])[0];
                int i12 = ((int[]) objArr[0])[0];
                if (baseContext != null) {
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(1597055959);
                    if (objColorUtils4 == null) {
                        char cIndexOf = (char) (54901 - TextUtils.indexOf("", "", 0, 0));
                        int i13 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 602;
                        int size = 36 - View.MeasureSpec.getSize(0);
                        Object[] objArr21 = new Object[1];
                        a(r6[8], (byte) (-$$a[10]), r6[27], objArr21);
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, i13, size, -1534935533, false, (String) objArr21[0], null);
                    }
                    ((Field) objColorUtils4).set(null, objArr);
                    try {
                        Object[] objArr22 = new Object[1];
                        b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_shift_shortcut_label).substring(0, 6).codePointAt(4) - 86), new char[]{')', 23, 1, '0', 2, '%', 5, 20, JsonPointer.SEPARATOR, 2, 15, '!', 19, 6, 25, '\b', 2, 22, '\t', 2, '\r', JsonPointer.SEPARATOR}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.call_notification_screening_text).substring(9, 10).codePointAt(0) - 10, objArr22);
                        Class<?> cls5 = Class.forName((String) objArr22[0]);
                        Object[] objArr23 = new Object[1];
                        b((byte) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 117), new char[]{'\t', 4, '#', 16, 4, '\f', 4, 27, '\t', '\'', 1, 23, 29, 2, 13940}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 3, objArr23);
                        long jLongValue2 = ((Long) cls5.getDeclaredMethod((String) objArr23[0], new Class[0]).invoke(null, new Object[0])).longValue();
                        Long lValueOf = Long.valueOf(jLongValue2);
                        Object objColorUtils5 = ICustomTabsService.ColorUtils(321074083);
                        if (objColorUtils5 == null) {
                            char maximumDrawingCacheSize = (char) (54901 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24));
                            int touchSlop2 = 603 - (ViewConfiguration.getTouchSlop() >> 8);
                            int iIndexOf3 = 36 - TextUtils.indexOf("", "");
                            byte[] bArr3 = $$a;
                            byte b9 = bArr3[8];
                            byte b10 = bArr3[14];
                            Object[] objArr24 = new Object[1];
                            a(b9, b10, (byte) (b10 & Ascii.NAK), objArr24);
                            objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize, touchSlop2, iIndexOf3, -393171353, false, (String) objArr24[0], null);
                        }
                        ((Field) objColorUtils5).set(null, lValueOf);
                        Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                        Object objColorUtils6 = ICustomTabsService.ColorUtils(-679443867);
                        if (objColorUtils6 == null) {
                            char cIndexOf2 = (char) (54901 - TextUtils.indexOf("", "", 0, 0));
                            int size2 = 603 - View.MeasureSpec.getSize(0);
                            int offsetAfter = TextUtils.getOffsetAfter("", 0) + 36;
                            byte b11 = $$a[11];
                            byte b12 = b11;
                            Object[] objArr25 = new Object[1];
                            a(b12, (byte) (b12 | 9), b11, objArr25);
                            objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf2, size2, offsetAfter, 741547937, false, (String) objArr25[0], null);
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
        int i14 = ((int[]) objArr[2])[0];
        int i15 = ((int[]) objArr[0])[0];
        if (i15 == i14) {
            int i16 = ((int[]) objArr[1])[0];
            int i17 = ((int[]) objArr[0])[0];
            int i18 = ((int[]) objArr[2])[0];
            String[] strArr2 = (String[]) objArr[3];
            int i19 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().orientation;
            int i20 = ~i19;
            int i21 = i16 + 613098272 + (((~(i20 | 354592054)) | (~((-660920363) | i20)) | 574904328) * 464) + (((-86016035) | i19) * (-464)) + (((~(i19 | 354592054)) | 574904328) * 464);
            int i22 = (i21 << 13) ^ i21;
            int i23 = i22 ^ (i22 >>> 17);
            ((int[]) objArr2[1])[0] = i23 ^ (i23 << 5);
            objArr2 = new Object[]{new int[]{i17}, new int[1], new int[]{i18}, strArr2};
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strArr3 = (String[]) objArr[3];
            if (strArr3 != null) {
                for (String str3 : strArr3) {
                    arrayList.add(str3);
                }
            }
            Toast.makeText((Context) null, i15 / (((i15 - 1) * i15) % 2), 0).show();
            int i24 = ((int[]) objArr[1])[0];
            int i25 = ((int[]) objArr[0])[0];
            int i26 = ((int[]) objArr[2])[0];
            String[] strArr4 = (String[]) objArr[3];
            int[] iArr = {i25};
            int[] iArr2 = {i26};
            int i27 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getDisplayMetrics().widthPixels;
            int i28 = ~i27;
            int i29 = 631934336 + (((~((-17927715) | i28)) | (~(961662770 | i27))) * 520);
            int i30 = ~((-961662771) | i28);
            int i31 = ~(i27 | 53849646);
            int i32 = i24 + i29 + ((i30 | i31) * (-1040)) + ((i31 | (~(i28 | (-53849647))) | 943735056) * 520);
            int i33 = (i32 << 13) ^ i32;
            int i34 = i33 ^ (i33 >>> 17);
            ((int[]) objArr2[1])[0] = i34 ^ (i34 << 5);
            objArr2 = new Object[]{iArr, new int[1], iArr2, strArr4};
        }
        Object objColorUtils7 = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils7 == null) {
            char offsetBefore = (char) TextUtils.getOffsetBefore("", 0);
            int iKeyCodeFromString = 872 - KeyEvent.keyCodeFromString("");
            int keyRepeatTimeout = 35 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
            byte b13 = $$a[11];
            Object[] objArr26 = new Object[1];
            a(b13, b13, r7[42], objArr26);
            objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(offsetBefore, iKeyCodeFromString, keyRepeatTimeout, 573025130, false, (String) objArr26[0], null);
        }
        long j2 = ((Field) objColorUtils7).getLong(null);
        Object[] objArr27 = new Object[1];
        b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 12), new char[]{')', 23, 1, '0', 2, '%', 5, 20, JsonPointer.SEPARATOR, 2, 15, '!', 19, 6, 25, '\b', 2, 22, '\t', 2, '\r', JsonPointer.SEPARATOR}, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 22, objArr27);
        Class<?> cls6 = Class.forName((String) objArr27[0]);
        Object[] objArr28 = new Object[1];
        b((byte) (TextUtils.getOffsetBefore("", 0) + 117), new char[]{'\t', 4, '#', 16, 4, '\f', 4, 27, '\t', '\'', 1, 23, 29, 2, 13940}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 3, objArr28);
        long jLongValue3 = ((Long) cls6.getDeclaredMethod((String) objArr28[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils8 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils8 == null) {
            char c2 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
            int minimumFlingVelocity = 872 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
            int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 35;
            byte[] bArr4 = $$a;
            byte b14 = bArr4[8];
            byte b15 = bArr4[14];
            objArr3 = objArr2;
            Object[] objArr29 = new Object[1];
            a(b14, b15, (byte) (b15 & Ascii.NAK), objArr29);
            objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c2, minimumFlingVelocity, longPressTimeout, -1719256914, false, (String) objArr29[0], null);
        } else {
            objArr3 = objArr2;
        }
        if (j2 == ((jLongValue3 - ((((Field) objColorUtils8).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils9 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils9 == null) {
                char c3 = (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                int iIndexOf4 = TextUtils.indexOf("", "", 0, 0) + 872;
                int i35 = 35 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                byte[] bArr5 = $$a;
                byte b16 = bArr5[15];
                Object[] objArr30 = new Object[1];
                a(b16, (byte) (b16 | Ascii.FF), (byte) (-bArr5[12]), objArr30);
                objColorUtils9 = ICustomTabsService.IsEnabledMessageCompanion(c3, iIndexOf4, i35, 1224434860, false, (String) objArr30[0], null);
            }
            Object[] objArr31 = (Object[]) ((Field) objColorUtils9).get(null);
            objArr4 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i36 = ((int[]) objArr31[2])[0];
            int i37 = ((int[]) objArr31[3])[0];
            String[] strArr5 = (String[]) objArr31[1];
            int length = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 610679936;
            int i38 = 1791987492 + (((~(1071636478 | length)) | 83954054) * (-756)) + (((~length) | 1071636478) * 756) + 682320227;
            int i39 = (i38 << 13) ^ i38;
            int i40 = i39 ^ (i39 >>> 17);
            ((int[]) objArr4[0])[0] = i40 ^ (i40 << 5);
        } else {
            Object[] objArr32 = new Object[1];
            b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 21), new char[]{Typography.dollar, Typography.amp, 23, '#', 16, 5, ')', 23, 5, 18, '\"', 15, 1, 26, '\b', 4}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).length() + 12, objArr32);
            Class<?> cls7 = Class.forName((String) objArr32[0]);
            Object[] objArr33 = new Object[1];
            b((byte) (100 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), new char[]{'\"', 2, '\r', 25, 23, 29, 27, 15, '\t', Typography.dollar, 4, 19, 30, 2, 4, '\r'}, 17 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), objArr33);
            int iIntValue2 = ((Integer) cls7.getMethod((String) objArr33[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr34 = {-782822014};
                Object objColorUtils10 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils10 == null) {
                    objColorUtils10 = ICustomTabsService.IsEnabledMessageCompanion((char) View.MeasureSpec.getMode(0), 1188 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), ((byte) KeyEvent.getModifierMetaStateMask()) + 34, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr35 = {Integer.valueOf(iIntValue2), 0, 682320227, ((Constructor) objColorUtils10).newInstance(objArr34), false};
                Object objColorUtils11 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils11 == null) {
                    int i41 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 871;
                    int iIndexOf5 = 35 - TextUtils.indexOf("", "", 0, 0);
                    byte[] bArr6 = $$a;
                    byte b17 = bArr6[15];
                    Object[] objArr36 = new Object[1];
                    a(b17, (byte) (b17 | Ascii.FF), (byte) (-bArr6[12]), objArr36);
                    objColorUtils11 = ICustomTabsService.IsEnabledMessageCompanion((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), i41, iIndexOf5, -905420359, false, (String) objArr36[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), KeyEvent.getDeadChar(0, 0) + 1090, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 52), Boolean.TYPE});
                }
                objArr4 = (Object[]) ((Method) objColorUtils11).invoke(null, objArr35);
                Object objColorUtils12 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils12 == null) {
                    char cAxisFromString = (char) ((-1) - MotionEvent.axisFromString(""));
                    int iRgb2 = (-16776344) - Color.rgb(0, 0, 0);
                    int i42 = 36 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                    byte[] bArr7 = $$a;
                    byte b18 = bArr7[15];
                    Object[] objArr37 = new Object[1];
                    a(b18, (byte) (b18 | Ascii.FF), (byte) (-bArr7[12]), objArr37);
                    objColorUtils12 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, iRgb2, i42, 1224434860, false, (String) objArr37[0], null);
                }
                ((Field) objColorUtils12).set(null, objArr4);
                try {
                    Object[] objArr38 = new Object[1];
                    b((byte) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 31), new char[]{')', 23, 1, '0', 2, '%', 5, 20, JsonPointer.SEPARATOR, 2, 15, '!', 19, 6, 25, '\b', 2, 22, '\t', 2, '\r', JsonPointer.SEPARATOR}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 4, objArr38);
                    Class<?> cls8 = Class.forName((String) objArr38[0]);
                    Object[] objArr39 = new Object[1];
                    b((byte) (117 - Color.green(0)), new char[]{'\t', 4, '#', 16, 4, '\f', 4, 27, '\t', '\'', 1, 23, 29, 2, 13940}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_searchview_description_voice).substring(6, 7).codePointAt(0) - 100, objArr39);
                    long jLongValue4 = ((Long) cls8.getDeclaredMethod((String) objArr39[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf3 = Long.valueOf(jLongValue4);
                    Object objColorUtils13 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils13 == null) {
                        char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                        int iResolveOpacity = 872 - Drawable.resolveOpacity(0, 0);
                        int iLastIndexOf = TextUtils.lastIndexOf("", '0') + 36;
                        byte[] bArr8 = $$a;
                        byte b19 = bArr8[8];
                        byte b20 = bArr8[14];
                        Object[] objArr40 = new Object[1];
                        a(b19, b20, (byte) (b20 & Ascii.NAK), objArr40);
                        objColorUtils13 = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, iResolveOpacity, iLastIndexOf, -1719256914, false, (String) objArr40[0], null);
                    }
                    ((Field) objColorUtils13).set(null, lValueOf3);
                    Long lValueOf4 = Long.valueOf(jLongValue4 >> 11);
                    Object objColorUtils14 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils14 == null) {
                        char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        int mode = 872 - View.MeasureSpec.getMode(0);
                        int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 35;
                        byte b21 = $$a[11];
                        Object[] objArr41 = new Object[1];
                        a(b21, b21, r2[42], objArr41);
                        objColorUtils14 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, mode, jumpTapTimeout, 573025130, false, (String) objArr41[0], null);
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
        if (((int[]) objArr4[2])[0] != ((int[]) objArr4[3])[0]) {
            ArrayList arrayList2 = new ArrayList();
            String[] strArr6 = (String[]) objArr4[1];
            if (strArr6 != null) {
                for (String str4 : strArr6) {
                    int i43 = ColorUtils + 107;
                    FlutterError = i43 % 128;
                    int i44 = i43 % 2;
                    arrayList2.add(str4);
                }
            }
            throw null;
        }
        Object[] objArr42 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i45 = ((int[]) objArr4[0])[0];
        int i46 = ((int[]) objArr4[2])[0];
        int i47 = ((int[]) objArr4[3])[0];
        String[] strArr7 = (String[]) objArr4[1];
        int iIdentityHashCode2 = System.identityHashCode(this);
        int i48 = i45 + (-976181115) + (((~(iIdentityHashCode2 | 400724043)) | (-754866490)) * (-465)) + ((400724043 | (~((-754866490) | iIdentityHashCode2))) * 930) + ((iIdentityHashCode2 | (-672942385)) * 465);
        int i49 = (i48 << 13) ^ i48;
        int i50 = i49 ^ (i49 >>> 17);
        ((int[]) objArr42[0])[0] = i50 ^ (i50 << 5);
        int i51 = FlutterError + 39;
        ColorUtils = i51 % 128;
        int i52 = i51 % 2;
        AndroidInjection.ColorUtilsCompanion(this);
        int i53 = ((int[]) objArr3[1])[0];
        int i54 = ((((i53 * i53) - (~(-(2022122021 * i53)))) - 1) - (~(-(i53 * (-1009501031))))) - 1;
        int i55 = ((i54 | 1669924161) << 1) - (1669924161 ^ i54);
        int i56 = (i55 - (~((((i55 >> 29) - 15) / 8) + 1))) - 1;
        int i57 = i55 >> 18;
        int i58 = ((i57 ^ (-32767)) + ((i57 & (-32767)) << 1)) / 16384;
        int i59 = -(i56 ^ (((i58 | 1) << 1) - (i58 ^ 1)));
        int i60 = (i59 ^ 3) + ((i59 & 3) << 1);
        int i61 = ((i60 >> 28) - 31) / 16;
        int i62 = ((i61 | 1) << 1) - (i61 ^ 1);
        int i63 = 4410 / (((-((i62 & 1) + (i62 | 1))) & i60) * 147);
        FlutterEngineManager flutterEngineManager = FlutterEngineManager.INSTANCE;
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "");
        FlutterChannelConfigurationManager channelConfigurationManager = getChannelConfigurationManager();
        int i64 = ((int[]) objArr42[0])[0];
        int i65 = i64 * i64;
        int i66 = -(816995830 * i64);
        int i67 = ((i65 | i66) << 1) - (i65 ^ i66);
        int i68 = -(i64 * (-1498835810));
        int i69 = (i67 ^ i68) + ((i68 & i67) << 1);
        int i70 = ((i69 | (-1127937692)) << 1) - ((-1127937692) ^ i69);
        int i71 = i70 >> 23;
        int i72 = (((i71 | (-1023)) << 1) - (i71 ^ (-1023))) / 512;
        int i73 = (i72 & 1) + (i72 | 1);
        int i74 = (i70 ^ i73) + ((i73 & i70) << 1);
        int i75 = i70 >> 18;
        int i76 = -(i74 ^ ((((i75 & (-32767)) + (i75 | (-32767))) / 16384) + 1));
        int i77 = (i76 ^ 2) + ((i76 & 2) << 1);
        int i78 = i77 >> 20;
        flutterEngineManager.getCachedEngine(application, channelConfigurationManager, "9;4;26;28;default_navigation_engine_id".substring(15660 / (((-(((((i78 | (-8191)) << 1) - (i78 ^ (-8191))) / 4096) + 2)) & i77) * 783)));
        super.onCreate(savedInstanceState);
        if (restoreStateIfNeeded(savedInstanceState)) {
            int i79 = FlutterError + 29;
            ColorUtils = i79 % 128;
            int i80 = i79 % 2;
            RemoteConfig remoteConfig = getRemoteConfig();
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("should_go_to_splash_after_flutter_restore"));
            } else {
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    remoteConfig.IsEnabledMessageCompanion().getLong("should_go_to_splash_after_flutter_restore");
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    remoteConfig.IsEnabledMessageCompanion().getDouble("should_go_to_splash_after_flutter_restore");
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    remoteConfig.IsEnabledMessageCompanion().getString("should_go_to_splash_after_flutter_restore");
                } else {
                    try {
                        String string = remoteConfig.IsEnabledMessageCompanion().getString("should_go_to_splash_after_flutter_restore");
                        Intrinsics.checkNotNullExpressionValue(string, "");
                        objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
                    } catch (Exception unused3) {
                        objFromJson = null;
                    }
                }
                objFromJson = null;
            }
            if (Intrinsics.areEqual(objFromJson, Boolean.TRUE)) {
                int i81 = FlutterError + 101;
                ColorUtils = i81 % 128;
                int i82 = i81 % 2;
                redirectToLogin();
                return;
            }
        }
        if (!isDeeplinkIntent()) {
            getSupportFragmentManager()._BOUNDARY.add(new FragmentOnAttachListener() { // from class: br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragmentActivity$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // androidx.fragment.app.FragmentOnAttachListener
                public final void onAttachFragment(FragmentManager fragmentManager, Fragment fragment) {
                    int i83 = 2 % 2;
                    int i84 = IsEnabledMessageCompanion + 69;
                    ColorUtils = i84 % 128;
                    if (i84 % 2 != 0) {
                        CommonsFlutterFragmentActivity.$r8$lambda$2GcjPSWl5mnxlPB1QuszJTG6QgE(this.f$0, fragmentManager, fragment);
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                    CommonsFlutterFragmentActivity.$r8$lambda$2GcjPSWl5mnxlPB1QuszJTG6QgE(this.f$0, fragmentManager, fragment);
                    int i85 = IsEnabledMessageCompanion + 77;
                    ColorUtils = i85 % 128;
                    int i86 = i85 % 2;
                }
            });
            int i83 = ColorUtils + 119;
            FlutterError = i83 % 128;
            if (i83 % 2 == 0) {
                int i84 = 4 / 3;
                return;
            }
            return;
        }
        int i85 = ColorUtils + 65;
        FlutterError = i85 % 128;
        int i86 = i85 % 2;
        if (isLogged() || (dataString = getIntent().getDataString()) == null) {
            return;
        }
        requestLogin(dataString);
    }

    private static final void onCreate$lambda$0(CommonsFlutterFragmentActivity commonsFlutterFragmentActivity, FragmentManager fragmentManager, Fragment fragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(commonsFlutterFragmentActivity, "");
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Intrinsics.checkNotNullParameter(fragment, "");
        if (!Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(fragment.getClass()).getSimpleName(), "StorylyDialogFragment")) {
            navigateToRoute$default(commonsFlutterFragmentActivity, null, 1, null);
            return;
        }
        int i4 = FlutterError + 9;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private final boolean isDeeplinkIntent() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Uri data = getIntent().getData();
        if (data == null) {
            return false;
        }
        int i4 = FlutterError + 83;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        String scheme = data.getScheme();
        if (scheme == null) {
            return false;
        }
        int i6 = ColorUtils + 21;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return StringsKt.isBlank(scheme) ^ true;
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity
    public final boolean shouldDestroyEngineWithHost() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean z = !FlutterEngineCache.getInstance().contains(FlutterEngineConfigurationsManagerImpl.DEFAULT_NAVIGATION_ENGINE_ID);
        int i4 = FlutterError + 105;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    static /* synthetic */ void navigateToRoute$default(CommonsFlutterFragmentActivity commonsFlutterFragmentActivity, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError;
            int i4 = i3 + 119;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 65;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 5 / 3;
            }
            str = null;
        }
        commonsFlutterFragmentActivity.navigateToRoute(str);
    }

    private final void navigateToRoute(String routeFromNewIntent) {
        DartExecutor dartExecutor;
        String scheme;
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 76 / 0;
            if (!(!isFinishing())) {
                return;
            }
        } else if (isFinishing()) {
            return;
        }
        if (!(!isDestroyed())) {
            return;
        }
        Uri data = getIntent().getData();
        if (data != null && (scheme = data.getScheme()) != null) {
            int i4 = FlutterError + 15;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                scheme.length();
                throw null;
            }
            if (scheme.length() != 0) {
                return;
            }
        }
        if (routeFromNewIntent == null) {
            routeFromNewIntent = getIntent().getStringExtra("initial_route");
        }
        if (routeFromNewIntent == null) {
            finish();
            int i5 = ColorUtils + 29;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return;
        }
        int i7 = FlutterError + 31;
        ColorUtils = i7 % 128;
        if (i7 % 2 != 0) {
            getFlutterEngine();
            throw null;
        }
        FlutterEngine flutterEngine = getFlutterEngine();
        if (flutterEngine == null || (dartExecutor = flutterEngine.getDartExecutor()) == null) {
            return;
        }
        new MethodChannel(dartExecutor, "xpinc/router").invokeMethod("navigateToPage", routeFromNewIntent);
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(intent, "");
        if (isFinishing() || isDestroyed()) {
            return;
        }
        int i2 = FlutterError + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (intent.getDataString() == null) {
            navigateToRoute(intent.getStringExtra("initial_route"));
            return;
        }
        int i4 = ColorUtils + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if (!isLogged()) {
            String dataString = intent.getDataString();
            if (dataString != null) {
                requestLogin(dataString);
                return;
            }
            return;
        }
        super.onNewIntent(intent);
        int i6 = ColorUtils + 93;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean hasFocus) {
        int i = 2 % 2;
        super.onWindowFocusChanged(hasFocus);
        SecurityScreenCachingConfig securityScreenCachingConfig = getSecurityScreenCachingConfig();
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        if (simpleName == null) {
            int i2 = ColorUtils + 59;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            simpleName = "";
        }
        securityScreenCachingConfig.ColorUtils(simpleName, hasFocus, new Function0() { // from class: br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragmentActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 49;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                CommonsFlutterFragmentActivity commonsFlutterFragmentActivity = this.f$0;
                if (i6 != 0) {
                    return CommonsFlutterFragmentActivity.$r8$lambda$RFIVT85A0gCzrSBwR9j__EaQcTM(commonsFlutterFragmentActivity);
                }
                CommonsFlutterFragmentActivity.$r8$lambda$RFIVT85A0gCzrSBwR9j__EaQcTM(commonsFlutterFragmentActivity);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }, new Function0() { // from class: br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragmentActivity$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 57;
                ColorUtilsCompanion = i5 % 128;
                Object obj = null;
                if (i5 % 2 == 0) {
                    CommonsFlutterFragmentActivity.$r8$lambda$DDtVpprz31Gq4qnRD2nCf4G_UfA(this.f$0);
                    throw null;
                }
                Unit unit$r8$lambda$DDtVpprz31Gq4qnRD2nCf4G_UfA = CommonsFlutterFragmentActivity.$r8$lambda$DDtVpprz31Gq4qnRD2nCf4G_UfA(this.f$0);
                int i6 = ColorUtils + 119;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    return unit$r8$lambda$DDtVpprz31Gq4qnRD2nCf4G_UfA;
                }
                obj.hashCode();
                throw null;
            }
        });
        int i4 = ColorUtils + 65;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit onWindowFocusChanged$lambda$3(CommonsFlutterFragmentActivity commonsFlutterFragmentActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(commonsFlutterFragmentActivity, "");
        Window window = commonsFlutterFragmentActivity.getWindow();
        if (window != null) {
            window.setFlags(8192, 8192);
            int i4 = ColorUtils + 69;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final Unit onWindowFocusChanged$lambda$4(CommonsFlutterFragmentActivity commonsFlutterFragmentActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(commonsFlutterFragmentActivity, "");
        Window window = commonsFlutterFragmentActivity.getWindow();
        if (window != null) {
            int i2 = FlutterError + 41;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                window.clearFlags(5448);
            } else {
                window.clearFlags(8192);
            }
            int i3 = FlutterError + 33;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(outState, "");
            super.onSaveInstanceState(outState);
            z = false;
        } else {
            Intrinsics.checkNotNullParameter(outState, "");
            super.onSaveInstanceState(outState);
            z = true;
        }
        outState.putBoolean(SHOULD_RESTORE_SESSION_KEY, z);
    }

    private final boolean restoreStateIfNeeded(Bundle savedInstanceState) {
        boolean z;
        int i = 2 % 2;
        if (savedInstanceState != null) {
            int i2 = FlutterError + 51;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            z = savedInstanceState.getBoolean(SHOULD_RESTORE_SESSION_KEY);
        } else {
            z = false;
        }
        int i4 = ColorUtils + 35;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 59 / 0;
        }
        return z;
    }

    private final boolean isLogged() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        CustomerCache customerCache = getCustomerCache();
        if (i3 != 0) {
            return customerCache.WakelockPlusApiCompanion();
        }
        customerCache.WakelockPlusApiCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void saveDeeplink(String deeplink) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        getDeeplinkCache().ColorUtils(deeplink);
        if (i3 == 0) {
            throw null;
        }
    }

    private final void requestLogin(String deepLinkEncoded) {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        saveDeeplink(deepLinkEncoded);
        redirectToLogin();
        int i4 = ColorUtils + 23;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
    }

    private final void redirectToLogin() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            CommonsFlutterFragmentActivity commonsFlutterFragmentActivity = this;
            DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.FlutterError(commonsFlutterFragmentActivity, FlutterDeeplinkHandlerImpl.SPLASH_DEEP_LINK)), commonsFlutterFragmentActivity);
            finish();
            int i3 = 99 / 0;
            return;
        }
        CommonsFlutterFragmentActivity commonsFlutterFragmentActivity2 = this;
        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.FlutterError(commonsFlutterFragmentActivity2, FlutterDeeplinkHandlerImpl.SPLASH_DEEP_LINK)), commonsFlutterFragmentActivity2);
        finish();
    }

    @Override // dagger.android.HasAndroidInjector
    public final AndroidInjector<Object> androidInjector() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DispatchingAndroidInjector<Object> androidInjector = getAndroidInjector();
        int i4 = ColorUtils + 55;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return androidInjector;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        FlutterError = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                super.onDestroy();
                int i3 = 88 / 0;
            } else {
                super.onDestroy();
            }
        } catch (Exception e) {
        }
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            int tapTimeout = 872 - (ViewConfiguration.getTapTimeout() >> 16);
            int iLastIndexOf = TextUtils.lastIndexOf("", '0') + 36;
            byte b = $$a[11];
            Object[] objArr2 = new Object[1];
            a(b, b, r1[42], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (AndroidCharacter.getMirror('0') - '0'), tapTimeout, iLastIndexOf, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.minutes_text).substring(0, 5).length() + 25), new char[]{')', 23, 1, '0', 2, '%', 5, 20, JsonPointer.SEPARATOR, 2, 15, '!', 19, 6, 25, '\b', 2, 22, '\t', 2, '\r', JsonPointer.SEPARATOR}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_dialog_touch_sensor).substring(0, 2).codePointAt(1) - 89, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((byte) (117 - View.getDefaultSize(0, 0)), new char[]{'\t', 4, '#', 16, 4, '\f', 4, 27, '\t', '\'', 1, 23, 29, 2, 13940}, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 15, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cArgb = (char) Color.argb(0, 0, 0, 0);
            int tapTimeout2 = (ViewConfiguration.getTapTimeout() >> 16) + 872;
            int iIndexOf = 35 - TextUtils.indexOf("", "");
            byte[] bArr = $$a;
            byte b2 = bArr[8];
            byte b3 = bArr[14];
            Object[] objArr5 = new Object[1];
            a(b2, b3, (byte) (b3 & Ascii.NAK), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cArgb, tapTimeout2, iIndexOf, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0));
                int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 872;
                int i4 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 35;
                byte[] bArr2 = $$a;
                byte b4 = bArr2[15];
                byte b5 = (byte) (b4 | Ascii.FF);
                byte b6 = (byte) (-bArr2[12]);
                Object[] objArr6 = new Object[1];
                a(b4, b5, b6, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, scrollDefaultDelay, i4, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iNextInt = new Random().nextInt();
            int i7 = ~iNextInt;
            int i8 = (-772642228) + (((~((-647715790) | i7)) | (~((-507874744) | iNextInt))) * (-370)) + (((~(iNextInt | (-647715790))) | (~(i7 | (-507874744))) | (-1054859264)) * (-370)) + 191752199;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b((byte) (56 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), new char[]{Typography.dollar, Typography.amp, 23, '#', 16, 5, ')', 23, 5, 18, '\"', 15, 1, 26, '\b', 4}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(14) - 82, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.generic_error_user_canceled).substring(0, 3).length() + 96), new char[]{'\"', 2, '\r', 25, 23, 29, 27, 15, '\t', Typography.dollar, 4, 19, 30, 2, 4, '\r'}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) - 95, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1197482389};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1188, 33 - ((Process.getThreadPriority(0) + 20) >> 6), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -352344057, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
                    int pressedStateDuration = 872 - (ViewConfiguration.getPressedStateDuration() >> 16);
                    int scrollBarFadeDuration = 35 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                    byte[] bArr3 = $$a;
                    byte b7 = bArr3[15];
                    Object[] objArr12 = new Object[1];
                    a(b7, (byte) (b7 | Ascii.FF), (byte) (-bArr3[12]), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity, pressedStateDuration, scrollBarFadeDuration, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((Process.getThreadPriority(0) + 20) >> 6), 1091 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 52 - KeyEvent.getDeadChar(0, 0)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cResolveSize = (char) View.resolveSize(0, 0);
                    int i11 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 872;
                    int iBlue = 35 - Color.blue(0);
                    byte[] bArr4 = $$a;
                    byte b8 = bArr4[15];
                    byte b9 = (byte) (b8 | Ascii.FF);
                    byte b10 = (byte) (-bArr4[12]);
                    Object[] objArr14 = new Object[1];
                    a(b8, b9, b10, objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSize, i11, iBlue, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 5), new char[]{')', 23, 1, '0', 2, '%', 5, 20, JsonPointer.SEPARATOR, 2, 15, '!', 19, 6, 25, '\b', 2, 22, '\t', 2, '\r', JsonPointer.SEPARATOR}, 22 - TextUtils.indexOf("", ""), objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b((byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_title).substring(0, 5).codePointAt(3) + 16), new char[]{'\t', 4, '#', 16, 4, '\f', 4, 27, '\t', '\'', 1, 23, 29, 2, 13940}, (ViewConfiguration.getScrollBarSize() >> 8) + 15, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cResolveSize2 = (char) View.resolveSize(0, 0);
                        int fadingEdgeLength = 872 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                        int scrollDefaultDelay2 = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 35;
                        byte[] bArr5 = $$a;
                        byte b11 = bArr5[8];
                        byte b12 = bArr5[14];
                        Object[] objArr17 = new Object[1];
                        a(b11, b12, (byte) (b12 & Ascii.NAK), objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSize2, fadingEdgeLength, scrollDefaultDelay2, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char c = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                        int pressedStateDuration2 = (ViewConfiguration.getPressedStateDuration() >> 16) + 872;
                        int iArgb = Color.argb(0, 0, 0, 0) + 35;
                        byte b13 = $$a[11];
                        Object[] objArr18 = new Object[1];
                        a(b13, b13, r9[42], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c, pressedStateDuration2, iArgb, 573025130, false, (String) objArr18[0], null);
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
        if (i13 == i12) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i14 = ((int[]) objArr[0])[0];
            int i15 = ((int[]) objArr[2])[0];
            int i16 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i17 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1740311217;
            int i18 = ~i17;
            int i19 = i14 + (-491149875) + (((~(i18 | 206910201)) | (-1021294332) | (~((-134296202) | i17))) * 717) + (((~(i17 | 206910201)) | (~(i18 | (-134296202))) | (-1021294332)) * 717);
            int i20 = (i19 << 13) ^ i19;
            int i21 = i20 ^ (i20 >>> 17);
            ((int[]) objArr19[0])[0] = i21 ^ (i21 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i22 = ColorUtils;
            int i23 = i22 + 47;
            FlutterError = i23 % 128;
            int i24 = 2;
            int i25 = i23 % 2;
            int i26 = i22 + 97;
            FlutterError = i26 % 128;
            int i27 = i26 % 2;
            int i28 = 0;
            while (i28 < strArr3.length) {
                int i29 = FlutterError + 81;
                ColorUtils = i29 % 128;
                int i30 = i29 % i24;
                arrayList.add(strArr3[i28]);
                i28++;
                i24 = 2;
            }
        }
        int[] iArr = new int[i13];
        int i31 = i13 - 1;
        iArr[i31] = 1;
        Toast.makeText((Context) null, iArr[((i13 * i31) % 2) - 1], 1).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i32 = ((int[]) objArr[0])[0];
        int i33 = ((int[]) objArr[2])[0];
        int i34 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int length = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.default_error_message).substring(7, 8).length() + 1759126620;
        int i35 = ~((-86049290) | length);
        int i36 = ~length;
        int i37 = i32 + (-1130776796) + ((i35 | (~((-546096243) | i36))) * 920) + (((~((-523445002) | i36)) | 86049289) * 920) + (((~(length | (-546096243))) | (~((-86049290) | i36)) | (~((-437395713) | length))) * 920);
        int i38 = (i37 << 13) ^ i37;
        int i39 = i38 ^ (i38 >>> 17);
        ((int[]) objArr20[0])[0] = i39 ^ (i39 << 5);
    }

    static void IsEnabledMessage() {
        IsEnabledMessageCompanion = new char[]{25785, 20813, 20812, 20752, 20807, 20819, 20804, 20753, 20840, 20756, 25790, 20805, 20803, 20802, 20816, 20757, 25779, 20833, 20808, 20750, 20825, 20822, 20820, 20835, 20821, 20850, 25776, 20814, 20806, 20851, 20809, 25784, 25778, 20760, 25791, 20810, 20852, 20801, 25788, 25787, 20761, 20754, 20759, 20818, 20815, 25789, 20755, 20758, 20811};
        IsEnabledMessage = (char) 25789;
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = FlutterError + 25;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = ColorUtils + 31;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = FlutterError + 89;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setSecurityScreenCachingConfig(SecurityScreenCachingConfig securityScreenCachingConfig) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(securityScreenCachingConfig, "");
        this.securityScreenCachingConfig = securityScreenCachingConfig;
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 119;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 11 / 0;
        }
    }

    public final void setRemoteConfig(RemoteConfig remoteConfig) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.remoteConfig = remoteConfig;
        int i4 = ColorUtils + 77;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setDeeplinkCache(IDeeplinkCache iDeeplinkCache) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(iDeeplinkCache, "");
        this.deeplinkCache = iDeeplinkCache;
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 107;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setCustomerCache(CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.customerCache = customerCache;
        int i4 = FlutterError + 99;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setChannelConfigurationManager(FlutterChannelConfigurationManager flutterChannelConfigurationManager) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(flutterChannelConfigurationManager, "");
        this.channelConfigurationManager = flutterChannelConfigurationManager;
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 91;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setAndroidInjector(DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dispatchingAndroidInjector, "");
        this.androidInjector = dispatchingAndroidInjector;
        int i4 = ColorUtils + 41;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity
    public final String getCachedEngineId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 109;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = i2 + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return FlutterEngineConfigurationsManagerImpl.DEFAULT_NAVIGATION_ENGINE_ID;
    }

    @Override // io.flutter.embedding.android.FlutterFragmentActivity
    public final String getCachedEngineGroupId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return FlutterEngineConfigurationsManagerImpl.DEFAULT_ENGINE_ID;
        }
        throw null;
    }

    static {
        ColorUtilsCompanion = 0;
        IsEnabledMessage();
        Object obj = null;
        INSTANCE = new Companion(null);
        int i = Messages_gKt + 117;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$RFIVT85A0gCzrSBwR9j__EaQcTM(CommonsFlutterFragmentActivity commonsFlutterFragmentActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitOnWindowFocusChanged$lambda$3 = onWindowFocusChanged$lambda$3(commonsFlutterFragmentActivity);
        if (i3 != 0) {
            int i4 = 93 / 0;
        }
        int i5 = FlutterError + 113;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return unitOnWindowFocusChanged$lambda$3;
    }

    public static /* synthetic */ Unit $r8$lambda$DDtVpprz31Gq4qnRD2nCf4G_UfA(CommonsFlutterFragmentActivity commonsFlutterFragmentActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitOnWindowFocusChanged$lambda$4 = onWindowFocusChanged$lambda$4(commonsFlutterFragmentActivity);
        int i4 = ColorUtils + 93;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unitOnWindowFocusChanged$lambda$4;
    }

    public static /* synthetic */ void $r8$lambda$2GcjPSWl5mnxlPB1QuszJTG6QgE(CommonsFlutterFragmentActivity commonsFlutterFragmentActivity, FragmentManager fragmentManager, Fragment fragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        onCreate$lambda$0(commonsFlutterFragmentActivity, fragmentManager, fragment);
        if (i3 != 0) {
            int i4 = 58 / 0;
        }
        int i5 = ColorUtils + 1;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }
}
