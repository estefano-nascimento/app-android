package br.com.xp.main.v2.main.presentation;

import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.view.NavController;
import androidx.view.NavDestination;
import androidx.view.NavGraph;
import br.com.xp.base.SingleLiveEvent;
import br.com.xp.components.XPValueSelectorView;
import br.com.xp.main.R;
import br.com.xp.main.databinding.ActivityMainBinding;
import br.com.xp.main.v2.main.presentation.MainFragment;
import br.com.xp.main.v2.main.presentation.NavCommand;
import br.com.xp.notificationcenter.domain.model.XPNotification;
import br.com.xp.push.router.INotificationRouter;
import br.com.xp.push.router.NotificationRouter;
import br.com.xp.shared.extensions.StringExtensionsKt;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.extensions.FragmentManagerExtensionsKt;
import br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandlerImpl;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.portfolio.firestore.PortfolioFirebaseWorker;
import br.com.xpinc.widgets.tabbar.extensions.ActivityExtKt;
import br.com.xpinc.widgets.tabbar.presentation.TabBarClickListener;
import br.com.xpinc.widgets.tabbar.presentation.TabBarFragment;
import br.com.xpinc.widgets.tabbar.presentation.TabBarNavController;
import br.com.xpinc.widgets.tabbar.presentation.TabBarSettings;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.appsflyer.AppsFlyerLib;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.ImmutableDoubleArray;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.samsung.android.sdk.samsungpay.v2.PartnerRequest;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanioncodec2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 Q2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001QB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0017\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u0015\u0010\u001fJ\u000f\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\"\u001a\u00020\bH\u0014¢\u0006\u0004\b\"\u0010\u0005J\u0013\u0010#\u001a\u00020\u0013*\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010$R\"\u0010&\u001a\u00020%8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010-\u001a\u00020,8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001b\u0010#\u001a\u00020H8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010I\u001a\u0004\bJ\u0010KR\u0014\u0010\u0015\u001a\u00020\u00138WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0016\u0010L\u001a\u00020N8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b#\u0010OR\u0016\u0010\u0017\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010P"}, d2 = {"Lbr/com/xp/main/v2/main/presentation/MainActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "Lbr/com/xpinc/widgets/tabbar/presentation/TabBarClickListener;", "Lbr/com/xpinc/widgets/tabbar/presentation/TabBarSettings;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "WakelockPlusApiCompanion", "onSaveInstanceState", "Landroid/content/Intent;", "onNewIntent", "(Landroid/content/Intent;)V", "Landroid/content/pm/PackageManager;", "", "p1", "", "p2", "FlutterError", "(Landroid/content/pm/PackageManager;Ljava/lang/String;I)V", "IsEnabledMessage", "", "(Z)V", "Landroidx/navigation/NavController;", "Landroid/view/MenuItem;", "IsEnabledMessageCompanion", "(Landroidx/navigation/NavController;Landroid/view/MenuItem;)Z", "Lbr/com/xp/main/v2/main/presentation/NavCommand$OpenBottomNavCommand;", "(Lbr/com/xp/main/v2/main/presentation/NavCommand$OpenBottomNavCommand;)V", "onBackPressed", "WakelockPlusApi", "onDestroy", "ColorUtils", "(Landroid/os/Bundle;)I", "Lbr/com/xp/push/router/NotificationRouter;", "notificationRouter", "Lbr/com/xp/push/router/NotificationRouter;", "getNotificationRouter", "()Lbr/com/xp/push/router/NotificationRouter;", "setNotificationRouter", "(Lbr/com/xp/push/router/NotificationRouter;)V", "Lcom/appsflyer/AppsFlyerLib;", "appsFlyerLib", "Lcom/appsflyer/AppsFlyerLib;", "getAppsFlyerLib", "()Lcom/appsflyer/AppsFlyerLib;", "setAppsFlyerLib", "(Lcom/appsflyer/AppsFlyerLib;)V", "Lbr/com/xpinc/mobile/commons/session/portfolio/firestore/PortfolioFirebaseWorker;", "portfolioFirebaseWorker", "Lbr/com/xpinc/mobile/commons/session/portfolio/firestore/PortfolioFirebaseWorker;", "getPortfolioFirebaseWorker", "()Lbr/com/xpinc/mobile/commons/session/portfolio/firestore/PortfolioFirebaseWorker;", "setPortfolioFirebaseWorker", "(Lbr/com/xpinc/mobile/commons/session/portfolio/firestore/PortfolioFirebaseWorker;)V", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "getReporter", "()Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "setReporter", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Landroid/content/SharedPreferences;", "preferences", "Landroid/content/SharedPreferences;", "getPreferences", "()Landroid/content/SharedPreferences;", "setPreferences", "(Landroid/content/SharedPreferences;)V", "Lbr/com/xp/main/v2/main/presentation/MainViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "Messages_gKt", "()Lbr/com/xp/main/v2/main/presentation/MainViewModel;", "ColorUtilsCompanion", "()I", "Lbr/com/xp/main/databinding/ActivityMainBinding;", "Lbr/com/xp/main/databinding/ActivityMainBinding;", "Z", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MainActivity extends BaseMvvmActivity implements TabBarClickListener, TabBarSettings {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static char[] IsEnabledMessage;
    private static boolean Messages_gKt;
    private static int ToggleMessage;
    private static boolean ToggleMessageCompanion;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ActivityMainBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtils;

    @Inject
    public AppsFlyerLib appsFlyerLib;

    @Inject
    public NotificationRouter notificationRouter;

    @Inject
    public PortfolioFirebaseWorker portfolioFirebaseWorker;

    @Inject
    public SharedPreferences preferences;

    @Inject
    public IReporter reporter;
    private static final byte[] $$c = {33, -84, -12, Ascii.SI};
    private static final int $$f = 212;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$d = {43, -54, 33, -4, 10, -4, ByteSourceJsonBootstrapper.UTF8_BOM_3, 55, 6, -2, -10, 3, -9, -57, 54, 1, 7, -15, -5, -3, 16, -16, -57, 51, Ascii.CR, -19, 16, -13, 2, Ascii.VT, -7, -13, -8, Ascii.SO, -71, 59, 7, 2, -76, 34, -48, 76, -19, Ascii.DC4, 40, -48, 39, -15, -1, 8, -9, -3, -25, Ascii.SYN, Ascii.FF, -2, -20, 4, -4, -36, 42, -4, 1, ByteSourceJsonBootstrapper.UTF8_BOM_1, Ascii.VT, -7, 4, -3};
    private static final int $$e = 219;
    private static final byte[] $$a = {46, 95, -106, 16, 43, -45, 42, -12, 2, Ascii.VT, -6, 0, -22, Ascii.EM, Ascii.SI, 1, ByteSourceJsonBootstrapper.UTF8_BOM_1, 7, -1, -33, 45, -1, 4, -14, Ascii.SO, -4, 7, 0, 45, -2, 4, 4, -28, 32, -10, 4, 8, 39, 10, 0, 1, -14, Ascii.SO, -44, 46, 1, -2, 4, 43, -45, 42, -12, 2, Ascii.VT, -6, 0, -22, Ascii.EM, Ascii.SI, 1, ByteSourceJsonBootstrapper.UTF8_BOM_1, 7, -1, 45, -2, 4, 4, -28, 32, -10, 4, 8, -47, 45, -1, 4, -14, Ascii.SO, -4, 7, 0};
    private static final int $$b = 6;
    private static int ArtificialStackFrames = 0;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0023 -> B:23:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$i(short r6, int r7, short r8) {
        /*
            byte[] r0 = br.com.xp.main.v2.main.presentation.MainActivity.$$c
            int r7 = r7 + 4
            int r8 = r8 * 4
            int r1 = r8 + 1
            int r6 = r6 * 4
            int r6 = 117 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r7
            r6 = r8
            r4 = r2
            goto L2b
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            int r7 = r7 + 1
            r1[r3] = r4
            if (r3 != r8) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            int r3 = r3 + 1
            r4 = r0[r7]
            r5 = r3
            r3 = r7
            r7 = r4
            r4 = r5
        L2b:
            int r6 = r6 + r7
            r7 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.main.v2.main.presentation.MainActivity.$$i(short, int, short):java.lang.String");
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~(i6 | i4);
        int i8 = ~(i4 | i2);
        int i9 = i7 | i8;
        int i10 = ~i6;
        int i11 = ~i4;
        int i12 = (~(i10 | i2)) | (~(i10 | i11)) | (~(i11 | i2));
        int i13 = ~i2;
        int i14 = i12 | (~(i13 | i6 | i4));
        int i15 = (~(i13 | i11)) | i6 | i8;
        int i16 = i6 + i4 + i3 + (1962400304 * i) + (1167700406 * i5);
        int i17 = i16 * i16;
        int i18 = ((i6 * (-1019457937)) - 559939584) + ((-1019457937) * i4) + (2001489518 * i9) + (i14 * (-2001489518)) + ((-2001489518) * i15) + (1274019840 * i3) + ((-1660944384) * i) + ((-325058560) * i5) + (867827712 * i17);
        int i19 = ((i6 * (-1629562239)) - 1134582380) + (i4 * (-1629562239)) + (i9 * (-910)) + (i14 * 910) + (i15 * 910) + (i3 * (-1629561329)) + (i * (-1621399344)) + (i5 * (-873382486)) + (i17 * 1407582208);
        switch (i18 + (i19 * i19 * (-1895432192))) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                return FlutterError(objArr);
            case 4:
                return ColorUtils(objArr);
            case 5:
                return ToggleMessage(objArr);
            case 6:
                Intent intent = (Intent) objArr[0];
                int i20 = 2 % 2;
                int i21 = WakelockPlusApiCompanion + 121;
                WakelockPlusApi = i21 % 128;
                int i22 = i21 % 2;
                Intrinsics.checkNotNullParameter(intent, "");
                intent.setAction("android.intent.action.VIEW");
                Unit unit = Unit.INSTANCE;
                int i23 = WakelockPlusApi + 21;
                WakelockPlusApiCompanion = i23 % 128;
                int i24 = i23 % 2;
                return unit;
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r7, short r8, byte r9, java.lang.Object[] r10) {
        /*
            byte[] r0 = br.com.xp.main.v2.main.presentation.MainActivity.$$a
            int r9 = 63 - r9
            int r8 = r8 * 3
            int r8 = 73 - r8
            int r7 = 25 - r7
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L12
            r3 = r9
            r5 = r2
            goto L2b
        L12:
            r3 = r2
        L13:
            r6 = r9
            r9 = r8
            r8 = r6
            byte r4 = (byte) r9
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L25:
            r3 = r0[r8]
            r6 = r9
            r9 = r8
            r8 = r3
            r3 = r6
        L2b:
            int r9 = r9 + 1
            int r3 = r3 + r8
            int r8 = r3 + (-1)
            r3 = r5
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.main.v2.main.presentation.MainActivity.a(int, short, byte, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0029 -> B:23:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(short r5, int r6, short r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 26
            int r7 = 99 - r7
            int r6 = r6 * 16
            int r0 = r6 + 25
            int r5 = r5 * 40
            int r5 = r5 + 4
            byte[] r1 = br.com.xp.main.v2.main.presentation.MainActivity.$$d
            byte[] r0 = new byte[r0]
            int r6 = r6 + 24
            r2 = 0
            if (r1 != 0) goto L19
            r3 = r7
            r4 = r2
            r7 = r5
            goto L2b
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L29
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L29:
            r3 = r1[r5]
        L2b:
            int r5 = r5 + 1
            int r7 = r7 + r3
            int r7 = r7 + 2
            r3 = r4
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.main.v2.main.presentation.MainActivity.c(short, int, short, java.lang.Object[]):void");
    }

    public MainActivity() {
        final MainActivity mainActivity = this;
        this.ColorUtils = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(MainViewModel.class), mainActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xp.main.v2.main.presentation.MainActivity$special$$inlined$appViewModel$1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 123;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    mainActivity.getVmFactory();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                DaggerViewModelFactory vmFactory = mainActivity.getVmFactory();
                int i3 = IsEnabledMessage + 13;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 13;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    return IsEnabledMessageCompanion();
                }
                IsEnabledMessageCompanion();
                throw null;
            }
        });
    }

    public final NotificationRouter getNotificationRouter() {
        int i = 2 % 2;
        NotificationRouter notificationRouter = this.notificationRouter;
        if (notificationRouter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 9;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 99;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return notificationRouter;
    }

    public final AppsFlyerLib getAppsFlyerLib() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 103;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        AppsFlyerLib appsFlyerLib = this.appsFlyerLib;
        if (appsFlyerLib == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i2 + 11;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return appsFlyerLib;
    }

    public final PortfolioFirebaseWorker getPortfolioFirebaseWorker() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        PortfolioFirebaseWorker portfolioFirebaseWorker = this.portfolioFirebaseWorker;
        if (portfolioFirebaseWorker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 37;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 32 / 0;
        }
        return portfolioFirebaseWorker;
    }

    public final IReporter getReporter() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IReporter iReporter = this.reporter;
        if (iReporter != null) {
            return iReporter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = WakelockPlusApiCompanion + 83;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public final SharedPreferences getPreferences() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 57;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        SharedPreferences sharedPreferences = this.preferences;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 83;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return sharedPreferences;
        }
        throw null;
    }

    static {
        WakelockPlusApiCompanioncodec2 = 1;
        ColorUtils();
        ColorUtilsCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(MainActivity.class, "vm", "getVm()Lbr/com/xp/main/v2/main/presentation/MainViewModel;", 0))};
        Object obj = null;
        INSTANCE = new Companion(null);
        int i = ArtificialStackFrames + 47;
        WakelockPlusApiCompanioncodec2 = i % 128;
        if (i % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private MainViewModel Messages_gKt() {
        ViewModelDelegate viewModelDelegate;
        MainActivity mainActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            viewModelDelegate = this.ColorUtils;
            mainActivity = this;
            kProperty = ColorUtilsCompanion[0];
        } else {
            viewModelDelegate = this.ColorUtils;
            mainActivity = this;
            kProperty = ColorUtilsCompanion[0];
        }
        return (MainViewModel) viewModelDelegate.FlutterError(mainActivity, kProperty);
    }

    @Override // br.com.xpinc.widgets.tabbar.presentation.TabBarSettings
    public final int ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IsEnabledMessageCompanion;
        if (i3 != 0) {
            return i4;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static void b(int[] iArr, int i, byte[] bArr, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2;
        int i3 = 2 % 2;
        WakelockPlusApiCompanioncodec2 wakelockPlusApiCompanioncodec2 = new WakelockPlusApiCompanioncodec2();
        char[] cArr2 = IsEnabledMessage;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i4 = $11 + 65;
            $10 = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 0;
            while (i6 < length) {
                int i7 = $11 + 111;
                $10 = i7 % 128;
                if (i7 % i2 != 0) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i6])};
                        Object objColorUtils = ICustomTabsService.ColorUtils(1327456273);
                        if (objColorUtils == null) {
                            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (37382 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), 2474 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 42 - TextUtils.indexOf("", ""), -1263731243, false, TtmlNode.TAG_P, new Class[]{Integer.TYPE});
                        }
                        cArr3[i6] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                        i6 >>>= 1;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } else {
                    try {
                        Object[] objArr3 = {Integer.valueOf(cArr2[i6])};
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(1327456273);
                        if (objColorUtils2 == null) {
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.myPid() >> 22) + 37382), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 2473, ((Process.getThreadPriority(0) + 20) >> 6) + 42, -1263731243, false, TtmlNode.TAG_P, new Class[]{Integer.TYPE});
                        }
                        cArr3[i6] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                        i6++;
                    } catch (Throwable th2) {
                        Throwable cause2 = th2.getCause();
                        if (cause2 == null) {
                            throw th2;
                        }
                        throw cause2;
                    }
                }
                i2 = 2;
            }
            cArr2 = cArr3;
        }
        Object[] objArr4 = {Integer.valueOf(ToggleMessage)};
        Object objColorUtils3 = ICustomTabsService.ColorUtils(-753343651);
        if (objColorUtils3 == null) {
            byte b = (byte) 0;
            byte b2 = (byte) (b - 1);
            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (KeyEvent.keyCodeFromString("") + 1429), View.MeasureSpec.getSize(0) + 574, MotionEvent.axisFromString("") + 30, 682327705, false, $$i(b, b2, (byte) (b2 + 1)), new Class[]{Integer.TYPE});
        }
        int iIntValue = ((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue();
        if (ToggleMessageCompanion) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = bArr.length;
            char[] cArr4 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr4[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[bArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] + i] - iIntValue);
                Object[] objArr5 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf((CharSequence) "", '0') + 46849), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 74, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 29, -349796487, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
            }
            objArr[0] = new String(cArr4);
            return;
        }
        if (!Messages_gKt) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = iArr.length;
            char[] cArr5 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr5[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[iArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion++;
            }
            objArr[0] = new String(cArr5);
            return;
        }
        wakelockPlusApiCompanioncodec2.IsEnabledMessage = cArr.length;
        char[] cArr6 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
        wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
        while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
            int i8 = $10 + 23;
            $11 = i8 % 128;
            int i9 = i8 % 2;
            cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[cArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
            Object[] objArr6 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
            Object objColorUtils5 = ICustomTabsService.ColorUtils(278207165);
            if (objColorUtils5 == null) {
                objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) (46848 - (ViewConfiguration.getJumpTapTimeout() >> 16)), KeyEvent.getDeadChar(0, 0) + 74, 30 - TextUtils.getTrimmedLength(""), -349796487, false, "y", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils5).invoke(null, objArr6);
        }
        String str = new String(cArr6);
        int i10 = $11 + 83;
        $10 = i10 % 128;
        int i11 = i10 % 2;
        objArr[0] = str;
    }

    /* JADX INFO: renamed from: br.com.xp.main.v2.main.presentation.MainActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/main/v2/main/presentation/MainActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/content/Intent;", "ColorUtilsCompanion", "(Landroid/content/Context;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static Intent ColorUtilsCompanion(Context p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = new Intent(p0, (Class<?>) MainActivity.class);
            int i2 = IsEnabledMessage + 9;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) throws Throwable {
        Object[] objArr;
        Object[] objArr2;
        char c;
        Object[] objArr3;
        ActivityMainBinding activityMainBinding;
        char c2;
        int i = 2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
            int i2 = 872 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
            int mirror = AndroidCharacter.getMirror('0') - '\r';
            byte b = $$a[11];
            byte b2 = b;
            Object[] objArr4 = new Object[1];
            a(b, b2, (byte) (b2 | 59), objArr4);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cCombineMeasuredStates, i2, mirror, 573025130, false, (String) objArr4[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr5 = new Object[1];
        b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_quiz_after_sngl_true).substring(0, 11).length() + 116, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr5);
        Class<?> cls = Class.forName((String) objArr5[0]);
        Object[] objArr6 = new Object[1];
        b(null, 128 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr6);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr6[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char keyRepeatDelay = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
            int i3 = 871 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
            int i4 = 35 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
            byte[] bArr = $$a;
            byte b3 = bArr[14];
            byte b4 = bArr[8];
            Object[] objArr7 = new Object[1];
            a(b3, b4, (byte) (b4 | 33), objArr7);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatDelay, i3, i4, -1719256914, false, (String) objArr7[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i5 = WakelockPlusApi + 47;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char windowTouchSlop = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                int absoluteGravity = 872 - Gravity.getAbsoluteGravity(0, 0);
                int iRgb = (-16777181) - Color.rgb(0, 0, 0);
                byte[] bArr2 = $$a;
                Object[] objArr8 = new Object[1];
                a((byte) (bArr2[24] - 1), bArr2[15], (byte) (bArr2[13] + 1), objArr8);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(windowTouchSlop, absoluteGravity, iRgb, 1224434860, false, (String) objArr8[0], null);
            }
            Object[] objArr9 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr9[2])[0];
            int i8 = ((int[]) objArr9[3])[0];
            String[] strArr = (String[]) objArr9[1];
            int i9 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1186107991;
            int i10 = ~i9;
            int i11 = (-1438754388) + (((~((-1092835992) | i10)) | (~((-62754542) | i9))) * 1900) + (((~(i10 | 62754541)) | (~(i9 | 1092835991))) * (-950)) + (((~(i9 | 62754541)) | (~(i10 | 1092835991))) * 950) + 1407045894;
            int i12 = (i11 << 13) ^ i11;
            int i13 = i12 ^ (i12 >>> 17);
            ((int[]) objArr2[0])[0] = i13 ^ (i13 << 5);
            c = 3;
        } else {
            Object[] objArr10 = new Object[1];
            b(null, 127 - Color.alpha(0), new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, objArr10);
            Class<?> cls2 = Class.forName((String) objArr10[0]);
            Object[] objArr11 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.biometric_prompt_message).substring(0, 4).codePointAt(3) + 95, new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, objArr11);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr11[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr12 = {1403522949};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), 1188 - (KeyEvent.getMaxKeyCode() >> 16), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 32, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr13 = {Integer.valueOf(iIntValue), 0, 1407045894, ((Constructor) objColorUtils4).newInstance(objArr12), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c3 = (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                    int i14 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 871;
                    int i15 = 36 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                    byte[] bArr3 = $$a;
                    Object[] objArr14 = new Object[1];
                    a((byte) (bArr3[24] - 1), bArr3[15], (byte) (bArr3[13] + 1), objArr14);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c3, i14, i15, -905420359, false, (String) objArr14[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (Process.myTid() >> 22), 1090 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (ViewConfiguration.getJumpTapTimeout() >> 16) + 52), Boolean.TYPE});
                }
                Object[] objArr15 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr13);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cMyTid = (char) (Process.myTid() >> 22);
                    int i16 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 871;
                    int i17 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr16 = new Object[1];
                    a((byte) (bArr4[24] - 1), bArr4[15], (byte) (bArr4[13] + 1), objArr16);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cMyTid, i16, i17, 1224434860, false, (String) objArr16[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr15);
                try {
                    Object[] objArr17 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.preference_copied).substring(0, 11).length() + 116, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr17);
                    Class<?> cls3 = Class.forName((String) objArr17[0]);
                    Object[] objArr18 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(2) + 81, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr18);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr18[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                        int i18 = 873 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                        int iIndexOf = TextUtils.indexOf("", "") + 35;
                        byte[] bArr5 = $$a;
                        byte b5 = bArr5[14];
                        byte b6 = bArr5[8];
                        objArr = objArr15;
                        Object[] objArr19 = new Object[1];
                        a(b5, b6, (byte) (b6 | 33), objArr19);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, i18, iIndexOf, -1719256914, false, (String) objArr19[0], null);
                    } else {
                        objArr = objArr15;
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cAxisFromString = (char) (MotionEvent.axisFromString("") + 1);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 872;
                        int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 35;
                        byte b7 = $$a[11];
                        byte b8 = b7;
                        Object[] objArr20 = new Object[1];
                        a(b7, b8, (byte) (b8 | 59), objArr20);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, iMakeMeasureSpec, doubleTapTimeout, 573025130, false, (String) objArr20[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr2 = objArr;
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
        int i19 = ((int[]) objArr2[c])[0];
        int i20 = ((int[]) objArr2[2])[0];
        if (i20 != i19) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr2[1];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i20));
        }
        Object[] objArr21 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i21 = ((int[]) objArr2[0])[0];
        int i22 = ((int[]) objArr2[2])[0];
        int i23 = ((int[]) objArr2[3])[0];
        String[] strArr3 = (String[]) objArr2[1];
        int layoutDirection = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().getLayoutDirection();
        int i24 = 1507703748 + (((~(144218950 | layoutDirection)) | 1011371582) * 672);
        int i25 = ~layoutDirection;
        int i26 = i21 + i24 + (((~(layoutDirection | 1011371582)) | (~((-144218951) | i25))) * (-672)) + (((~((-1011371583) | i25)) | 876627000) * 672);
        int i27 = (i26 << 13) ^ i26;
        int i28 = i27 ^ (i27 >>> 17);
        ((int[]) objArr21[0])[0] = i28 ^ (i28 << 5);
        Object objColorUtils9 = ICustomTabsService.ColorUtils(-679443867);
        if (objColorUtils9 == null) {
            char packedPositionChild = (char) (ExpandableListView.getPackedPositionChild(0L) + 54902);
            int iIndexOf2 = TextUtils.indexOf((CharSequence) "", '0') + 604;
            int absoluteGravity2 = Gravity.getAbsoluteGravity(0, 0) + 36;
            byte b9 = (byte) ($$b + 3);
            byte[] bArr6 = $$a;
            Object[] objArr22 = new Object[1];
            a(b9, bArr6[11], bArr6[14], objArr22);
            objColorUtils9 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionChild, iIndexOf2, absoluteGravity2, 741547937, false, (String) objArr22[0], null);
        }
        long j2 = ((Field) objColorUtils9).getLong(null);
        Object[] objArr23 = new Object[1];
        b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(1) + 13, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr23);
        Class<?> cls4 = Class.forName((String) objArr23[0]);
        Object[] objArr24 = new Object[1];
        b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 92, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr24);
        long jLongValue3 = ((Long) cls4.getDeclaredMethod((String) objArr24[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils10 = ICustomTabsService.ColorUtils(321074083);
        if (objColorUtils10 == null) {
            char absoluteGravity3 = (char) (54901 - Gravity.getAbsoluteGravity(0, 0));
            int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 603;
            int mode = View.MeasureSpec.getMode(0) + 36;
            byte[] bArr7 = $$a;
            byte b10 = bArr7[14];
            byte b11 = bArr7[8];
            Object[] objArr25 = new Object[1];
            a(b10, b11, (byte) (b11 | 33), objArr25);
            objColorUtils10 = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity3, edgeSlop, mode, -393171353, false, (String) objArr25[0], null);
        }
        if (j2 == ((jLongValue3 - ((((Field) objColorUtils10).getLong(null) << 53) >>> 53)) >> 11)) {
            int i29 = WakelockPlusApi + 17;
            WakelockPlusApiCompanion = i29 % 128;
            int i30 = i29 % 2;
            Object objColorUtils11 = ICustomTabsService.ColorUtils(1597055959);
            if (objColorUtils11 == null) {
                char deadChar = (char) (KeyEvent.getDeadChar(0, 0) + 54901);
                int doubleTapTimeout2 = 603 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                int i31 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 35;
                byte b12 = (byte) $$b;
                byte[] bArr8 = $$a;
                Object[] objArr26 = new Object[1];
                a(b12, bArr8[8], bArr8[11], objArr26);
                objColorUtils11 = ICustomTabsService.IsEnabledMessageCompanion(deadChar, doubleTapTimeout2, i31, -1534935533, false, (String) objArr26[0], null);
            }
            Object[] objArr27 = (Object[]) ((Field) objColorUtils11).get(null);
            int i32 = ((int[]) objArr27[0])[0];
            int i33 = ((int[]) objArr27[2])[0];
            String[] strArr4 = (String[]) objArr27[3];
            int[] iArr = {i33};
            int i34 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1450405397;
            int i35 = (~((-381850965) | i34)) | 79724548;
            int i36 = ~i34;
            int i37 = ((((-435363912) + ((i35 | (~(935787868 | i36))) * 886)) + (((~(i36 | 381850964)) | 633661452) * (-1772))) + ((~(i36 | 633661452)) * 886)) - 1667543244;
            int i38 = (i37 << 13) ^ i37;
            int i39 = i38 ^ (i38 >>> 17);
            ((int[]) objArr3[1])[0] = i39 ^ (i39 << 5);
            objArr3 = new Object[]{new int[]{i32}, new int[1], iArr, strArr4};
            c2 = 2;
            activityMainBinding = null;
        } else {
            Context baseContext = getBaseContext();
            if (baseContext == null) {
                int i40 = WakelockPlusApi + 59;
                WakelockPlusApiCompanion = i40 % 128;
                int i41 = i40 % 2;
                Object[] objArr28 = new Object[1];
                b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 109, new byte[]{-125, -127, -116, -124, -104, -102, -118, -117, -122, -107, -122, -117, -112, -103, -121, -110, -110, -127, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr28);
                Class<?> cls5 = Class.forName((String) objArr28[0]);
                Object[] objArr29 = new Object[1];
                b(null, 127 - View.MeasureSpec.getSize(0), new byte[]{-126, -123, -122, -117, -127, -112, -122, -113, -110, -110, -103, -117, -126, -116, -124, -124, -101, -112}, null, objArr29);
                baseContext = (Context) cls5.getMethod((String) objArr29[0], new Class[0]).invoke(null, null);
            }
            if (baseContext != null) {
                baseContext = ((baseContext instanceof ContextWrapper) && ((ContextWrapper) baseContext).getBaseContext() == null) ? null : baseContext.getApplicationContext();
            }
            Object[] objArr30 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_shareactionprovider_share_with).substring(7, 8).codePointAt(0) + 22, new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, objArr30);
            Class<?> cls6 = Class.forName((String) objArr30[0]);
            Object[] objArr31 = new Object[1];
            b(null, (ViewConfiguration.getLongPressTimeout() >> 16) + 127, new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, objArr31);
            int iIntValue2 = ((Integer) cls6.getMethod((String) objArr31[0], Object.class).invoke(null, this)).intValue();
            Object[] objArr32 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 109, new byte[]{-96, -98, -97, -93, -99, -127, -96, -125, -99, -90, -91, -100, -94, -91, -99, -90, -97, -94, -91, -127, -112, -94, -125, -93, -97, -127, -112, -100, -116, -94, -94, -112, -127, -92, -95, -98, -112, -112, -125, -127, -97, -92, -112, -125, -92, -127, -99, -127, -94, -93, -94, -116, -99, -97, -112, -95, -116, -96, -97, -116, -98, -99, -125, -100}, null, objArr32);
            String str2 = (String) objArr32[0];
            Object[] objArr33 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_prompt_message).substring(0, 4).codePointAt(1) + 12, new byte[]{-125, -92, -95, -96, -116, -89, -98, -90, -95, -90, -95, -95, -90, -94, -90, -112, -127, -96, -95, -95, -89, -91, -98, -99, -100, -93, -100, -99, -116, -112, -92, -96, -91, -89, -90, -125, -97, -92, -97, -91, -92, -112, -125, -89, -96, -112, -96, -96, -116, -95, -92, -116, -125, -89, -91, -92, -96, -89, -97, -112, -96, -91, -89, -96}, null, objArr33);
            String str3 = (String) objArr33[0];
            Object[] objArr34 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.hours_text).substring(0, 2).length() + 125, new byte[]{-95, -89, -98, -125, -100, -97, -93, -112, -89, -90, -93, -93, -112, -91, -94, -96, -99, -98, -92, -90, -112, -125, -112, -92, -94, -112, -116, -89, -93, -127, -125, -97, -99, -93, -90, -97, -96, -94, -116, -94, -97, -89, -125, -91, -94, -116, -116, -125, -96, -97, -99, -100, -92, -93, -94, -93, -99, -94, -99, -95, -89, -91, -92, -98}, null, objArr34);
            try {
                Object[] objArr35 = {baseContext, new String[]{str2, str3, (String) objArr34[0]}, Integer.valueOf(iIntValue2), 17, -1667543244};
                byte[] bArr9 = $$d;
                byte b13 = bArr9[15];
                byte b14 = (byte) (b13 - 1);
                byte b15 = b13;
                Object[] objArr36 = new Object[1];
                c(b14, b15, (byte) (b15 - 1), objArr36);
                Class<?> cls7 = Class.forName((String) objArr36[0]);
                byte b16 = bArr9[15];
                byte b17 = b16;
                Object[] objArr37 = new Object[1];
                c(b17, (byte) (b17 - 1), b16, objArr37);
                objArr3 = (Object[]) cls7.getMethod((String) objArr37[0], Context.class, String[].class, Integer.TYPE, Integer.TYPE, Integer.TYPE).invoke(null, objArr35);
                int i42 = ((int[]) objArr3[2])[0];
                int i43 = ((int[]) objArr3[0])[0];
                if (baseContext != null) {
                    Object objColorUtils12 = ICustomTabsService.ColorUtils(1597055959);
                    if (objColorUtils12 == null) {
                        char cMyTid2 = (char) ((Process.myTid() >> 22) + 54901);
                        int i44 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 602;
                        int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 36;
                        byte b18 = (byte) $$b;
                        byte[] bArr10 = $$a;
                        Object[] objArr38 = new Object[1];
                        a(b18, bArr10[8], bArr10[11], objArr38);
                        objColorUtils12 = ICustomTabsService.IsEnabledMessageCompanion(cMyTid2, i44, minimumFlingVelocity, -1534935533, false, (String) objArr38[0], null);
                    }
                    ((Field) objColorUtils12).set(null, objArr3);
                    try {
                        Object[] objArr39 = new Object[1];
                        b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 92, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr39);
                        Class<?> cls8 = Class.forName((String) objArr39[0]);
                        Object[] objArr40 = new Object[1];
                        b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.default_popup_window_title).substring(6, 7).codePointAt(0) + 95, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr40);
                        long jLongValue4 = ((Long) cls8.getDeclaredMethod((String) objArr40[0], new Class[0]).invoke(null, new Object[0])).longValue();
                        Long lValueOf3 = Long.valueOf(jLongValue4);
                        Object objColorUtils13 = ICustomTabsService.ColorUtils(321074083);
                        if (objColorUtils13 == null) {
                            char cNormalizeMetaState = (char) (KeyEvent.normalizeMetaState(0) + 54901);
                            int modifierMetaStateMask = 602 - ((byte) KeyEvent.getModifierMetaStateMask());
                            int iArgb = Color.argb(0, 0, 0, 0) + 36;
                            byte[] bArr11 = $$a;
                            byte b19 = bArr11[14];
                            byte b20 = bArr11[8];
                            Object[] objArr41 = new Object[1];
                            a(b19, b20, (byte) (b20 | 33), objArr41);
                            objColorUtils13 = ICustomTabsService.IsEnabledMessageCompanion(cNormalizeMetaState, modifierMetaStateMask, iArgb, -393171353, false, (String) objArr41[0], null);
                        }
                        ((Field) objColorUtils13).set(null, lValueOf3);
                        Long lValueOf4 = Long.valueOf(jLongValue4 >> 11);
                        Object objColorUtils14 = ICustomTabsService.ColorUtils(-679443867);
                        if (objColorUtils14 == null) {
                            char cNormalizeMetaState2 = (char) (54901 - KeyEvent.normalizeMetaState(0));
                            int size = 603 - View.MeasureSpec.getSize(0);
                            int i45 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 36;
                            byte b21 = (byte) ($$b + 3);
                            byte[] bArr12 = $$a;
                            Object[] objArr42 = new Object[1];
                            a(b21, bArr12[11], bArr12[14], objArr42);
                            objColorUtils14 = ICustomTabsService.IsEnabledMessageCompanion(cNormalizeMetaState2, size, i45, 741547937, false, (String) objArr42[0], null);
                        }
                        activityMainBinding = null;
                        ((Field) objColorUtils14).set(null, lValueOf4);
                    } catch (Exception unused2) {
                        throw new RuntimeException();
                    }
                } else {
                    activityMainBinding = null;
                }
                c2 = 2;
            } catch (Throwable th2) {
                Throwable cause2 = th2.getCause();
                if (cause2 == null) {
                    throw th2;
                }
                throw cause2;
            }
        }
        int i46 = ((int[]) objArr3[c2])[0];
        int i47 = ((int[]) objArr3[0])[0];
        if (i47 != i46) {
            ArrayList arrayList2 = new ArrayList();
            String[] strArr5 = (String[]) objArr3[3];
            if (strArr5 != null) {
                for (String str4 : strArr5) {
                    arrayList2.add(str4);
                }
            }
            throw new RuntimeException(String.valueOf(i47));
        }
        int i48 = ((int[]) objArr3[1])[0];
        int i49 = ((int[]) objArr3[0])[0];
        int i50 = ((int[]) objArr3[2])[0];
        String[] strArr6 = (String[]) objArr3[3];
        int iIdentityHashCode = System.identityHashCode(this);
        int i51 = i48 + ((((806355476 | r7) | (~(191839659 | iIdentityHashCode))) * (-338)) - 1314243640) + (((~(iIdentityHashCode | 998195135)) | (~((-191839660) | (~iIdentityHashCode)))) * 338);
        int i52 = (i51 << 13) ^ i51;
        int i53 = i52 ^ (i52 >>> 17);
        ((int[]) objArr[1])[0] = i53 ^ (i53 << 5);
        Object[] objArr43 = {new int[]{i49}, new int[1], new int[]{i50}, strArr6};
        super.onCreate(p0);
        ActivityMainBinding activityMainBindingIsEnabledMessageCompanion = ActivityMainBinding.IsEnabledMessageCompanion(getLayoutInflater());
        this.ColorUtilsCompanion = activityMainBindingIsEnabledMessageCompanion;
        if (activityMainBindingIsEnabledMessageCompanion == null) {
            int i54 = WakelockPlusApiCompanion + 43;
            WakelockPlusApi = i54 % 128;
            int i55 = i54 % 2;
            int i56 = ((int[]) objArr21[0])[0];
            int i57 = i56 * i56;
            int i58 = -(546431795 * i56);
            int i59 = (i57 & i58) + (i57 | i58);
            int i60 = -(i56 * (-1005310009));
            int i61 = ((i59 | i60) << 1) - (i60 ^ i59);
            int i62 = (i61 ^ 2070415113) + ((2070415113 & i61) << 1);
            int i63 = i62 >> 28;
            int i64 = ((i63 & (-31)) + (i63 | (-31))) / 16;
            int i65 = (i62 - (~(((i64 | 1) << 1) - (i64 ^ 1)))) - 1;
            int i66 = i62 >> 24;
            int i67 = ((i66 & AppToAppConstants.ERROR_AUTHENTICATION_TIMED_OUT) + (i66 | AppToAppConstants.ERROR_AUTHENTICATION_TIMED_OUT)) / 256;
            int i68 = (-(i65 ^ (((i67 | 1) << 1) - (i67 ^ 1)))) + 3;
            int i69 = i68 >> 24;
            int i70 = ((i69 & AppToAppConstants.ERROR_AUTHENTICATION_TIMED_OUT) + (i69 | AppToAppConstants.ERROR_AUTHENTICATION_TIMED_OUT)) / 256;
            int i71 = (i70 & 1) + (i70 | 1);
            Intrinsics.throwUninitializedPropertyAccessException("15\\22\\28\\15\\binding".substring(49428 / ((i68 & (-(((i71 | 1) << 1) - (i71 ^ 1)))) * 1373)));
        } else {
            activityMainBinding = activityMainBindingIsEnabledMessageCompanion;
        }
        setContentView(activityMainBinding.FlutterError());
        IsEnabledMessage();
        if (p0 == null) {
            int i72 = WakelockPlusApiCompanion + 13;
            WakelockPlusApi = i72 % 128;
            if (i72 % 2 == 0) {
                MainViewModel.FlutterError(2010080822, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), -2010080819, new Object[]{Messages_gKt()});
                int i73 = 65 / 0;
            } else {
                MainViewModel.FlutterError(2010080822, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), -2010080819, new Object[]{Messages_gKt()});
            }
        } else {
            boolean z = p0.getBoolean("wasKilledByMemoryPressure", false);
            this.IsEnabledMessage = z;
            if (z) {
                BackStackRecord backStackRecord = new BackStackRecord(getSupportFragmentManager());
                List<Fragment> listColorUtilsCompanion = getSupportFragmentManager().ToggleMessage.ColorUtilsCompanion();
                int i74 = ((int[]) objArr43[1])[0];
                int i75 = i74 * i74;
                int i76 = -(2106070669 * i74);
                int i77 = (((i75 ^ i76) + ((i75 & i76) << 1)) - (~(-(i74 * 1012612135)))) - 75762781;
                int i78 = i77 >> 26;
                int i79 = ((((i78 | (-127)) << 1) - (i78 ^ (-127))) / 64) + 1;
                int i80 = (i77 & i79) + (i79 | i77);
                int i81 = i77 >> 29;
                int i82 = ((i81 & (-15)) + (i81 | (-15))) / 8;
                int i83 = (-(i80 ^ ((i82 & 1) + (i82 | 1)))) + 3;
                int i84 = i83 >> 26;
                int i85 = ((i84 ^ (-127)) + ((i84 & (-127)) << 1)) / 64;
                int i86 = (i85 ^ 1) + ((i85 & 1) << 1);
                Intrinsics.checkNotNullExpressionValue(listColorUtilsCompanion, "13|getFragments(...)".substring(6669 / ((i83 & (-((i86 ^ 1) + ((i86 & 1) << 1)))) * 741)));
                Iterator<Fragment> it = listColorUtilsCompanion.iterator();
                while (it.hasNext()) {
                    int i87 = WakelockPlusApi + 123;
                    WakelockPlusApiCompanion = i87 % 128;
                    int i88 = i87 % 2;
                    backStackRecord.ColorUtils(it.next());
                }
                backStackRecord.FlutterError();
                Messages_gKt().WakelockPlusApiCompanionExternalSyntheticLambda0();
            }
        }
        WakelockPlusApiCompanion();
    }

    private static final Unit ColorUtils(Intent intent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 99;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(intent, "");
            intent.setAction("android.intent.action.VIEW");
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(intent, "");
        intent.setAction("android.intent.action.VIEW");
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApi + 41;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        String string = getPreferences().getString("deeplink_cache_n1", null);
        if (string != null) {
            DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.FlutterError(StringExtensionsKt.IsEnabledMessage(string), (Function1<? super Intent, Unit>) new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainActivity$$ExternalSyntheticLambda3
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 123;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unit$r8$lambda$Vzbfnjikf_rTMCAuvpzuXSh3wpk = MainActivity.$r8$lambda$Vzbfnjikf_rTMCAuvpzuXSh3wpk((Intent) obj);
                    int i7 = ColorUtils + 5;
                    IsEnabledMessageCompanion = i7 % 128;
                    if (i7 % 2 != 0) {
                        int i8 = 86 / 0;
                    }
                    return unit$r8$lambda$Vzbfnjikf_rTMCAuvpzuXSh3wpk;
                }
            }), this);
        }
        int i4 = WakelockPlusApi + 111;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 33;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onSaveInstanceState(p0);
        p0.putBoolean("wasKilledByMemoryPressure", true);
        int iColorUtils = ColorUtils(p0);
        if (iColorUtils >= 500000) {
            IReporter reporter = getReporter();
            StringBuilder sb = new StringBuilder("TooLargeException - ");
            sb.append(iColorUtils);
            reporter.FlutterError(new Exception(sb.toString()));
            int i4 = WakelockPlusApi + 109;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onNewIntent(p0);
        if (!StringsKt.contains$default((CharSequence) String.valueOf(p0.getData()), (CharSequence) "legacyflow", false, 2, (Object) null)) {
            MainViewModel.FlutterError(-1137844726, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), 1137844728, new Object[]{Messages_gKt(), p0.getData()});
        } else {
            int i4 = WakelockPlusApiCompanion + 17;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            Messages_gKt().ColorUtilsCompanion(p0.getData());
        }
    }

    private final void FlutterError(PackageManager p0, String p1, int p2) {
        int i = 2 % 2;
        p0.setComponentEnabledSetting(new ComponentName(getPackageName(), p1), p2, 1);
        int i2 = WakelockPlusApiCompanion + 75;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit ColorUtils(MainActivity mainActivity, boolean z) {
        Fragment fragmentFlutterError;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 61;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(mainActivity, "");
        if (z) {
            TabBarFragment.Companion companion = TabBarFragment.INSTANCE;
            fragmentFlutterError = TabBarFragment.Companion.IsEnabledMessageCompanion();
        } else {
            MainFragment.Companion companion2 = MainFragment.INSTANCE;
            fragmentFlutterError = MainFragment.Companion.FlutterError();
        }
        FragmentManager supportFragmentManager = mainActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
        ActivityMainBinding activityMainBinding = mainActivity.ColorUtilsCompanion;
        if (activityMainBinding == null) {
            int i4 = WakelockPlusApiCompanion + 75;
            WakelockPlusApi = i4 % 128;
            Object obj = null;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = WakelockPlusApiCompanion + 47;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            activityMainBinding = null;
        }
        FragmentManagerExtensionsKt.IsEnabledMessage(supportFragmentManager, activityMainBinding.IsEnabledMessageCompanion.getId(), fragmentFlutterError, Reflection.getOrCreateKotlinClass(fragmentFlutterError.getClass()).getSimpleName());
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        Uri data;
        Uri data2;
        MainActivity mainActivity = (MainActivity) objArr[0];
        NavCommand navCommand = (NavCommand) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(mainActivity, "");
        Intrinsics.checkNotNullParameter(navCommand, "");
        Object obj = null;
        if (navCommand instanceof NavCommand.OpenSplash) {
            int i4 = WakelockPlusApiCompanion + 105;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            mainActivity.FlutterError();
        } else if (navCommand instanceof NavCommand.OpenHandleNavCommand) {
            int i6 = WakelockPlusApiCompanion + 73;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            Intent intent = mainActivity.getIntent();
            if (intent != null) {
                int i8 = WakelockPlusApi + 37;
                WakelockPlusApiCompanion = i8 % 128;
                int i9 = i8 % 2;
                data = intent.getData();
            } else {
                data = null;
            }
            if (StringsKt.contains$default((CharSequence) String.valueOf(data), (CharSequence) "legacyflow", false, 2, (Object) null)) {
                int i10 = WakelockPlusApiCompanion + 73;
                WakelockPlusApi = i10 % 128;
                if (i10 % 2 == 0) {
                    mainActivity.Messages_gKt();
                    mainActivity.getIntent();
                    throw null;
                }
                MainViewModel mainViewModelMessages_gKt = mainActivity.Messages_gKt();
                Intent intent2 = mainActivity.getIntent();
                mainViewModelMessages_gKt.ColorUtilsCompanion(intent2 != null ? intent2.getData() : null);
            } else {
                MainViewModel mainViewModelMessages_gKt2 = mainActivity.Messages_gKt();
                Intent intent3 = mainActivity.getIntent();
                if (intent3 != null) {
                    data2 = intent3.getData();
                    int i11 = WakelockPlusApi + 81;
                    WakelockPlusApiCompanion = i11 % 128;
                    int i12 = i11 % 2;
                } else {
                    data2 = null;
                }
                MainViewModel.FlutterError(-1137844726, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), 1137844728, new Object[]{mainViewModelMessages_gKt2, data2});
            }
        } else if (!(navCommand instanceof NavCommand.OpenDataViewCommand)) {
            if (!(navCommand instanceof NavCommand.OpenBottomNavCommand)) {
                throw new NoWhenBranchMatchedException();
            }
            mainActivity.FlutterError((NavCommand.OpenBottomNavCommand) navCommand);
        }
        Unit unit = Unit.INSTANCE;
        int i13 = WakelockPlusApiCompanion + 107;
        WakelockPlusApi = i13 % 128;
        if (i13 % 2 != 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(MainActivity mainActivity, XPNotification xPNotification) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(mainActivity, "");
        NotificationRouter notificationRouter = mainActivity.getNotificationRouter();
        Intrinsics.checkNotNull(xPNotification);
        INotificationRouter.DefaultImpls.ColorUtilsCompanion$default(notificationRouter, xPNotification, mainActivity, null, 4, null);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 9;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x001c, code lost:
    
        if ((r4 instanceof br.com.xp.main.v2.main.presentation.DeeplinkCommand.ResolveDeeplink) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0027, code lost:
    
        if ((r4 instanceof br.com.xp.main.v2.main.presentation.DeeplinkCommand.ResolveDeeplink) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0029, code lost:
    
        br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.IsEnabledMessage(br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.FlutterError(br.com.xp.shared.extensions.StringExtensionsKt.IsEnabledMessage(((br.com.xp.main.v2.main.presentation.DeeplinkCommand.ResolveDeeplink) r4).ColorUtils()), (kotlin.jvm.functions.Function1<? super android.content.Intent, kotlin.Unit>) new br.com.xp.main.v2.main.presentation.MainActivity$$ExternalSyntheticLambda13()), r3);
        r3 = kotlin.Unit.INSTANCE;
        r4 = br.com.xp.main.v2.main.presentation.MainActivity.WakelockPlusApi + 67;
        br.com.xp.main.v2.main.presentation.MainActivity.WakelockPlusApiCompanion = r4 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004c, code lost:
    
        if ((r4 % 2) != 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004e, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004f, code lost:
    
        r3 = null;
        r3.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0053, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0059, code lost:
    
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit FlutterError(br.com.xp.main.v2.main.presentation.MainActivity r3, br.com.xp.main.v2.main.presentation.DeeplinkCommand r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.main.v2.main.presentation.MainActivity.WakelockPlusApiCompanion
            int r1 = r1 + 77
            int r2 = r1 % 128
            br.com.xp.main.v2.main.presentation.MainActivity.WakelockPlusApi = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            boolean r1 = r4 instanceof br.com.xp.main.v2.main.presentation.DeeplinkCommand.ResolveDeeplink
            r2 = 32
            int r2 = r2 / 0
            if (r1 == 0) goto L54
            goto L29
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            boolean r1 = r4 instanceof br.com.xp.main.v2.main.presentation.DeeplinkCommand.ResolveDeeplink
            if (r1 == 0) goto L54
        L29:
            br.com.xp.main.v2.main.presentation.DeeplinkCommand$ResolveDeeplink r4 = (br.com.xp.main.v2.main.presentation.DeeplinkCommand.ResolveDeeplink) r4
            java.lang.String r4 = r4.ColorUtils()
            android.net.Uri r4 = br.com.xp.shared.extensions.StringExtensionsKt.IsEnabledMessage(r4)
            br.com.xp.main.v2.main.presentation.MainActivity$$ExternalSyntheticLambda13 r1 = new br.com.xp.main.v2.main.presentation.MainActivity$$ExternalSyntheticLambda13
            r1.<init>()
            android.content.Intent r4 = br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.FlutterError(r4, r1)
            android.content.Context r3 = (android.content.Context) r3
            br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt.IsEnabledMessage(r4, r3)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            int r4 = br.com.xp.main.v2.main.presentation.MainActivity.WakelockPlusApi
            int r4 = r4 + 67
            int r1 = r4 % 128
            br.com.xp.main.v2.main.presentation.MainActivity.WakelockPlusApiCompanion = r1
            int r4 = r4 % r0
            if (r4 != 0) goto L4f
            return r3
        L4f:
            r3 = 0
            r3.hashCode()
            throw r3
        L54:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.main.v2.main.presentation.MainActivity.FlutterError(br.com.xp.main.v2.main.presentation.MainActivity, br.com.xp.main.v2.main.presentation.DeeplinkCommand):kotlin.Unit");
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        int i;
        MainActivity mainActivity = (MainActivity) objArr[0];
        MainState mainState = (MainState) objArr[1];
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 125;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(mainActivity, "");
        if (mainState == null) {
            int i5 = WakelockPlusApiCompanion + 13;
            WakelockPlusApi = i5 % 128;
            int i6 = i5 % 2;
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[mainState.ordinal()];
        }
        if (i != 1) {
            int i7 = WakelockPlusApi + 87;
            int i8 = i7 % 128;
            WakelockPlusApiCompanion = i8;
            int i9 = i7 % 2;
            if (i == 2) {
                int i10 = i8 + 113;
                WakelockPlusApi = i10 % 128;
                int i11 = i10 % 2;
                mainActivity.FlutterError();
            }
        } else {
            mainActivity.getAppsFlyerLib().start(mainActivity);
        }
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtils(MainActivity mainActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 81;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(mainActivity, "");
            FlutterError(PartnerRequest.Builder.IsEnabledMessageCompanion(), PartnerRequest.Builder.IsEnabledMessageCompanion(), PartnerRequest.Builder.IsEnabledMessageCompanion(), -79560509, PartnerRequest.Builder.IsEnabledMessageCompanion(), 79560510, new Object[]{mainActivity});
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(mainActivity, "");
        FlutterError(PartnerRequest.Builder.IsEnabledMessageCompanion(), PartnerRequest.Builder.IsEnabledMessageCompanion(), PartnerRequest.Builder.IsEnabledMessageCompanion(), -79560509, PartnerRequest.Builder.IsEnabledMessageCompanion(), 79560510, new Object[]{mainActivity});
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApi + 87;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 71 / 0;
        }
        return unit2;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        MainActivity mainActivity = this;
        Messages_gKt().WakelockPlusApiCodec().observe(mainActivity, new SafeObserver(new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainActivity$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 13;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$KX0SDNf9QSvxpMmQV7WhUdtLHM4 = MainActivity.$r8$lambda$KX0SDNf9QSvxpMmQV7WhUdtLHM4(this.IsEnabledMessageCompanion, ((Boolean) obj).booleanValue());
                if (i4 != 0) {
                    int i5 = 9 / 0;
                }
                return unit$r8$lambda$KX0SDNf9QSvxpMmQV7WhUdtLHM4;
            }
        }));
        Messages_gKt().IsEnabledMessage().observe(mainActivity, new SafeObserver(new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainActivity$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 115;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$yMrK2I0ry3uZeGxoZdqUV11AZUs = MainActivity.$r8$lambda$yMrK2I0ry3uZeGxoZdqUV11AZUs(this.ColorUtilsCompanion, (NavCommand) obj);
                if (i4 != 0) {
                    int i5 = 26 / 0;
                }
                return unit$r8$lambda$yMrK2I0ry3uZeGxoZdqUV11AZUs;
            }
        }));
        Messages_gKt().Messages_gKt().observe(mainActivity, new SafeObserver(new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainActivity$$ExternalSyntheticLambda8
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 55;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$zJiyPLxLNNGbH1dDjQdEksP1_r8 = MainActivity.$r8$lambda$zJiyPLxLNNGbH1dDjQdEksP1_r8(this.IsEnabledMessageCompanion, (XPNotification) obj);
                int i5 = ColorUtils + 37;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$zJiyPLxLNNGbH1dDjQdEksP1_r8;
            }
        }));
        Messages_gKt().FlutterError().observe(mainActivity, new SafeObserver(new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainActivity$$ExternalSyntheticLambda9
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 25;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM210$r8$lambda$PSjhB4FrEqzwnMZ45qGJ2piT0 = MainActivity.m210$r8$lambda$PSjhB4FrEqzwnMZ45qGJ2piT0(this.ColorUtils, (DeeplinkCommand) obj);
                int i5 = IsEnabledMessageCompanion + 35;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitM210$r8$lambda$PSjhB4FrEqzwnMZ45qGJ2piT0;
                }
                throw null;
            }
        }));
        Messages_gKt().WakelockPlusApiCompanion().observe(mainActivity, new SafeObserver(new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainActivity$$ExternalSyntheticLambda10
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 17;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    MainActivity.$r8$lambda$IBO1k1LViTVZwRTxh5GXsNT0Cvs(this.ColorUtilsCompanion, (MainState) obj);
                    throw null;
                }
                Unit unit$r8$lambda$IBO1k1LViTVZwRTxh5GXsNT0Cvs = MainActivity.$r8$lambda$IBO1k1LViTVZwRTxh5GXsNT0Cvs(this.ColorUtilsCompanion, (MainState) obj);
                int i4 = IsEnabledMessage + 93;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 66 / 0;
                }
                return unit$r8$lambda$IBO1k1LViTVZwRTxh5GXsNT0Cvs;
            }
        }));
        Messages_gKt().ColorUtilsCompanion().observe(mainActivity, new SafeObserver(new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainActivity$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 33;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    MainActivity.$r8$lambda$GkQvcL039ThQ7EewCSWzVz9t238(this.ColorUtils, (Integer) obj);
                    throw null;
                }
                Unit unit$r8$lambda$GkQvcL039ThQ7EewCSWzVz9t238 = MainActivity.$r8$lambda$GkQvcL039ThQ7EewCSWzVz9t238(this.ColorUtils, (Integer) obj);
                int i4 = ColorUtilsCompanion + 87;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 30 / 0;
                }
                return unit$r8$lambda$GkQvcL039ThQ7EewCSWzVz9t238;
            }
        }));
        ((SingleLiveEvent) MainViewModel.FlutterError(169254935, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), -169254934, new Object[]{Messages_gKt()})).observe(mainActivity, new SafeObserver(new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainActivity$$ExternalSyntheticLambda12
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 3;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$jrrq_Cx6Xku1LnjqGHD5GUAYBbA = MainActivity.$r8$lambda$jrrq_Cx6Xku1LnjqGHD5GUAYBbA(this.FlutterError, ((Boolean) obj).booleanValue());
                int i5 = IsEnabledMessageCompanion + 67;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$jrrq_Cx6Xku1LnjqGHD5GUAYBbA;
            }
        }));
        int i2 = WakelockPlusApi + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtilsCompanion(MainActivity mainActivity, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 29;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(mainActivity, "");
        mainActivity.IsEnabledMessage(z);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 93;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x002c A[PHI: r1
      0x002c: PHI (r1v6 android.content.pm.PackageManager) = (r1v5 android.content.pm.PackageManager), (r1v10 android.content.pm.PackageManager) binds: [B:24:0x0029, B:21:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage(boolean r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.main.v2.main.presentation.MainActivity.WakelockPlusApi
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xp.main.v2.main.presentation.MainActivity.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = "br.com.xpinc.shelfui.shelf.asset.listv2.presentation.ProductAssetsActivity"
            java.lang.String r3 = "br.com.xp.investment.asset.listv2.presentation.ProductAssetsActivity"
            if (r1 == 0) goto L21
            android.content.Context r1 = r6.getApplicationContext()
            android.content.pm.PackageManager r1 = r1.getPackageManager()
            r4 = 74
            int r4 = r4 / 0
            if (r7 == 0) goto L2f
            goto L2c
        L21:
            android.content.Context r1 = r6.getApplicationContext()
            android.content.pm.PackageManager r1 = r1.getPackageManager()
            if (r7 != 0) goto L2c
            goto L2f
        L2c:
            r5 = r3
            r3 = r2
            r2 = r5
        L2f:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r6.FlutterError(r1, r2, r0)
            r7 = 1
            r6.FlutterError(r1, r3, r7)
            int r7 = br.com.xp.main.v2.main.presentation.MainActivity.WakelockPlusApiCompanion
            int r7 = r7 + 25
            int r1 = r7 % 128
            br.com.xp.main.v2.main.presentation.MainActivity.WakelockPlusApi = r1
            int r7 = r7 % r0
            if (r7 == 0) goto L45
            return
        L45:
            r7 = 0
            r7.hashCode()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.main.v2.main.presentation.MainActivity.IsEnabledMessage(boolean):void");
    }

    @Override // br.com.xpinc.widgets.tabbar.presentation.TabBarClickListener
    public final boolean IsEnabledMessageCompanion(NavController p0, MenuItem p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (p1.getItemId() == R.id.WakelockPlusApiCodec) {
            int i2 = WakelockPlusApiCompanion + 67;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            FlutterError(PartnerRequest.Builder.IsEnabledMessageCompanion(), PartnerRequest.Builder.IsEnabledMessageCompanion(), PartnerRequest.Builder.IsEnabledMessageCompanion(), -79560509, PartnerRequest.Builder.IsEnabledMessageCompanion(), 79560510, new Object[]{this});
            int i4 = WakelockPlusApiCompanion + 103;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        }
        p0.IsEnabledMessageCompanion(p1.getItemId(), null, null);
        return true;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        final MainActivity mainActivity = (MainActivity) objArr[0];
        int i = 2 % 2;
        MainActivity mainActivity2 = mainActivity;
        ActivityMainBinding activityMainBinding = mainActivity.ColorUtilsCompanion;
        if (activityMainBinding == null) {
            int i2 = WakelockPlusApiCompanion + 97;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApiCompanion + 111;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            activityMainBinding = null;
        }
        ActivityExtKt.ColorUtilsCompanion(mainActivity2, activityMainBinding.IsEnabledMessageCompanion.getId(), new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainActivity$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 31;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                Unit unit$r8$lambda$jlKP46PiGF7QdoepoHiS6mK93ac = MainActivity.$r8$lambda$jlKP46PiGF7QdoepoHiS6mK93ac(this.IsEnabledMessage, (TabBarNavController) obj);
                int i9 = ColorUtils + 17;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    int i10 = 70 / 0;
                }
                return unit$r8$lambda$jlKP46PiGF7QdoepoHiS6mK93ac;
            }
        });
        int i6 = WakelockPlusApi + 25;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
        return null;
    }

    private static final Unit ColorUtils(MainActivity mainActivity, TabBarNavController tabBarNavController) {
        NavGraph navGraphToggleMessage;
        NavDestination navDestinationIsEnabledMessage;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 43;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(mainActivity, "");
            Intrinsics.checkNotNullParameter(tabBarNavController, "");
            tabBarNavController.ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(mainActivity, "");
        Intrinsics.checkNotNullParameter(tabBarNavController, "");
        NavController navControllerColorUtils = tabBarNavController.ColorUtils();
        if (navControllerColorUtils != null && (navGraphToggleMessage = navControllerColorUtils.ToggleMessage()) != null && (navDestinationIsEnabledMessage = navGraphToggleMessage.IsEnabledMessage(R.id.ColorUtilsCompanion, true)) != null) {
            int i3 = WakelockPlusApiCompanion + 59;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            NavGraph navGraph = (NavGraph) navDestinationIsEnabledMessage;
            Integer value = mainActivity.Messages_gKt().ColorUtilsCompanion().getValue();
            if (value != null) {
                int i5 = WakelockPlusApiCompanion + 19;
                WakelockPlusApi = i5 % 128;
                int i6 = i5 % 2;
                navGraph.ColorUtils(value.intValue());
            }
        }
        Unit unit = Unit.INSTANCE;
        int i7 = WakelockPlusApi + 91;
        WakelockPlusApiCompanion = i7 % 128;
        int i8 = i7 % 2;
        return unit;
    }

    private final void FlutterError(final NavCommand.OpenBottomNavCommand p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 67;
        WakelockPlusApiCompanion = i3 % 128;
        ActivityMainBinding activityMainBinding = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        MainActivity mainActivity = this;
        ActivityMainBinding activityMainBinding2 = this.ColorUtilsCompanion;
        if (activityMainBinding2 == null) {
            int i4 = i2 + 89;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 != 0) {
                throw null;
            }
        } else {
            activityMainBinding = activityMainBinding2;
        }
        ActivityExtKt.ColorUtilsCompanion(mainActivity, activityMainBinding.IsEnabledMessageCompanion.getId(), new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 65;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 == 0) {
                    MainActivity.m211$r8$lambda$bFdnU_di7_eCw7dRvhYJe3FWbc(p0, (TabBarNavController) obj);
                    throw null;
                }
                Unit unitM211$r8$lambda$bFdnU_di7_eCw7dRvhYJe3FWbc = MainActivity.m211$r8$lambda$bFdnU_di7_eCw7dRvhYJe3FWbc(p0, (TabBarNavController) obj);
                int i8 = IsEnabledMessage + 61;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    return unitM211$r8$lambda$bFdnU_di7_eCw7dRvhYJe3FWbc;
                }
                throw null;
            }
        });
    }

    private static final Unit FlutterError(NavCommand.OpenBottomNavCommand openBottomNavCommand, TabBarNavController tabBarNavController) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(openBottomNavCommand, "");
        Intrinsics.checkNotNullParameter(tabBarNavController, "");
        NavController navControllerColorUtils = tabBarNavController.ColorUtils();
        if (navControllerColorUtils != null) {
            int i4 = WakelockPlusApi + 13;
            WakelockPlusApiCompanion = i4 % 128;
            Object obj = null;
            if (i4 % 2 != 0) {
                navControllerColorUtils.IsEnabledMessageCompanion(openBottomNavCommand.ColorUtilsCompanion(), openBottomNavCommand.IsEnabledMessage(), null);
                obj.hashCode();
                throw null;
            }
            navControllerColorUtils.IsEnabledMessageCompanion(openBottomNavCommand.ColorUtilsCompanion(), openBottomNavCommand.IsEnabledMessage(), null);
        }
        Unit unit = Unit.INSTANCE;
        int i5 = WakelockPlusApi + 125;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unit;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        MainActivity mainActivity = (MainActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FragmentManager supportFragmentManager = mainActivity.getSupportFragmentManager();
            if (supportFragmentManager.IsEnabledMessage.size() + (supportFragmentManager.IEngagementSignalsCallback != null ? 1 : 0) > 0) {
                super.onBackPressed();
                return null;
            }
            mainActivity.WakelockPlusApi();
            int i3 = WakelockPlusApi + 1;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            return null;
        }
        FragmentManager supportFragmentManager2 = mainActivity.getSupportFragmentManager();
        supportFragmentManager2.IsEnabledMessage.size();
        BackStackRecord backStackRecord = supportFragmentManager2.IEngagementSignalsCallback;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        MainActivity mainActivity = (MainActivity) objArr[0];
        DialogInterface dialogInterface = (DialogInterface) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(mainActivity, "");
            dialogInterface.dismiss();
            mainActivity.Messages_gKt().IsEnabledMessageCompanion();
            int i3 = 32 / 0;
        } else {
            Intrinsics.checkNotNullParameter(mainActivity, "");
            dialogInterface.dismiss();
            mainActivity.Messages_gKt().IsEnabledMessageCompanion();
        }
        int i4 = WakelockPlusApi + 41;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final void ColorUtils(DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        dialogInterface.dismiss();
        if (i3 != 0) {
            int i4 = 23 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 109;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        new AlertDialog.Builder(this).setTitle(getString(R.string.IsEnabledMessageCompanion)).setMessage(getString(R.string.FlutterError)).setPositiveButton(R.string.ColorUtilsCompanion, new DialogInterface.OnClickListener() { // from class: br.com.xp.main.v2.main.presentation.MainActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 101;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                MainActivity.m209$r8$lambda$4yvswnnjV_0Nr4ThjlBh25ilg(this.FlutterError, dialogInterface, i2);
                int i6 = IsEnabledMessage + 73;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
        }).setNegativeButton(R.string.IsEnabledMessage, new DialogInterface.OnClickListener() { // from class: br.com.xp.main.v2.main.presentation.MainActivity$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 89;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                MainActivity.m208$r8$lambda$2AlXJB2bdTQGkAT4lT7s9MlLBg(dialogInterface, i2);
                if (i5 == 0) {
                    throw null;
                }
            }
        }).show();
        int i2 = WakelockPlusApi + 7;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.FlutterError(StringExtensionsKt.IsEnabledMessage(FlutterDeeplinkHandlerImpl.SPLASH_DEEP_LINK), (Function1<? super Intent, Unit>) new Function1() { // from class: br.com.xp.main.v2.main.presentation.MainActivity$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 97;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM212$r8$lambda$c8pZYloVtSLK2xOHIYIDUEk9wM = MainActivity.m212$r8$lambda$c8pZYloVtSLK2xOHIYIDUEk9wM((Intent) obj);
                if (i4 != 0) {
                    int i5 = 69 / 0;
                }
                int i6 = ColorUtils + 55;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return unitM212$r8$lambda$c8pZYloVtSLK2xOHIYIDUEk9wM;
            }
        }), this);
        int i2 = WakelockPlusApi + 113;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 6 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(Intent intent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 41;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(intent, "");
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        intent.addFlags(32768);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 79;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            super.onDestroy();
            getPortfolioFirebaseWorker().FlutterError();
        } else {
            super.onDestroy();
            getPortfolioFirebaseWorker().FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static int ColorUtils(Bundle bundle) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Parcel parcelObtain = Parcel.obtain();
        Intrinsics.checkNotNullExpressionValue(parcelObtain, "");
        parcelObtain.writeBundle(bundle);
        int iDataSize = parcelObtain.dataSize();
        parcelObtain.recycle();
        int i4 = WakelockPlusApiCompanion + 23;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return iDataSize;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) throws Throwable {
        Object[] objArr2;
        MainActivity mainActivity = (MainActivity) objArr[0];
        Context context = (Context) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1);
            int bitsPerPixel = 871 - ImageFormat.getBitsPerPixel(0);
            int iMyPid = (Process.myPid() >> 22) + 35;
            byte b = $$a[11];
            byte b2 = b;
            Object[] objArr3 = new Object[1];
            a(b, b2, (byte) (b2 | 59), objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, bitsPerPixel, iMyPid, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b(null, 127 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b(null, (ViewConfiguration.getEdgeSlop() >> 16) + 127, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
            int iRed = Color.red(0) + 872;
            int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 35;
            byte[] bArr = $$a;
            byte b3 = bArr[14];
            byte b4 = bArr[8];
            Object[] objArr6 = new Object[1];
            a(b3, b4, (byte) (b4 | 33), objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, iRed, pressedStateDuration, -1719256914, false, (String) objArr6[0], null);
        }
        if (j != ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object[] objArr7 = new Object[1];
            b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 92, new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, objArr7);
            Class<?> cls2 = Class.forName((String) objArr7[0]);
            Object[] objArr8 = new Object[1];
            b(null, (ViewConfiguration.getWindowTouchSlop() >> 8) + 127, new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, objArr8);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr8[0], Object.class).invoke(null, mainActivity)).intValue();
            try {
                Object[] objArr9 = {-2073318988};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (Process.myPid() >> 22), 1188 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 33 - TextUtils.indexOf("", ""), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr10 = {Integer.valueOf(iIntValue), 0, -1221262017, ((Constructor) objColorUtils3).newInstance(objArr9), false};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils4 == null) {
                    char capsMode = (char) TextUtils.getCapsMode("", 0, 0);
                    int iRgb = (-16776344) - Color.rgb(0, 0, 0);
                    int iAlpha = 35 - Color.alpha(0);
                    byte[] bArr2 = $$a;
                    Object[] objArr11 = new Object[1];
                    a((byte) (bArr2[24] - 1), bArr2[15], (byte) (bArr2[13] + 1), objArr11);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(capsMode, iRgb, iAlpha, -905420359, false, (String) objArr11[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) View.resolveSizeAndState(0, 0, 0), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1089, 52 - (ViewConfiguration.getTouchSlop() >> 8)), Boolean.TYPE});
                }
                objArr2 = (Object[]) ((Method) objColorUtils4).invoke(null, objArr10);
                Object objColorUtils5 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils5 == null) {
                    char maximumFlingVelocity = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                    int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 872;
                    int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 36;
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a((byte) (bArr3[24] - 1), bArr3[15], (byte) (bArr3[13] + 1), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(maximumFlingVelocity, scrollBarSize, iIndexOf, 1224434860, false, (String) objArr12[0], null);
                }
                ((Field) objColorUtils5).set(null, objArr2);
                try {
                    Object[] objArr13 = new Object[1];
                    b(null, 128 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr13);
                    Class<?> cls3 = Class.forName((String) objArr13[0]);
                    Object[] objArr14 = new Object[1];
                    b(null, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_minute_selection).substring(0, 5).codePointAt(2) + 19, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr14);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr14[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils6 == null) {
                        char mode = (char) View.MeasureSpec.getMode(0);
                        int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 872;
                        int iIndexOf2 = 34 - TextUtils.indexOf((CharSequence) "", '0', 0);
                        byte[] bArr4 = $$a;
                        byte b5 = bArr4[14];
                        byte b6 = bArr4[8];
                        Object[] objArr15 = new Object[1];
                        a(b5, b6, (byte) (b6 | 33), objArr15);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(mode, maximumDrawingCacheSize, iIndexOf2, -1719256914, false, (String) objArr15[0], null);
                    }
                    ((Field) objColorUtils6).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils7 == null) {
                        char c = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                        int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 872;
                        int scrollBarFadeDuration = 35 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        byte b7 = $$a[11];
                        byte b8 = b7;
                        Object[] objArr16 = new Object[1];
                        a(b7, b8, (byte) (b8 | 59), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c, keyRepeatTimeout, scrollBarFadeDuration, 573025130, false, (String) objArr16[0], null);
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
            int i4 = WakelockPlusApi + 73;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            Object objColorUtils8 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils8 == null) {
                char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
                int iBlue = 872 - Color.blue(0);
                int iAxisFromString = MotionEvent.axisFromString("") + 36;
                byte[] bArr5 = $$a;
                Object[] objArr17 = new Object[1];
                a((byte) (bArr5[24] - 1), bArr5[15], (byte) (bArr5[13] + 1), objArr17);
                objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cNormalizeMetaState, iBlue, iAxisFromString, 1224434860, false, (String) objArr17[0], null);
            }
            Object[] objArr18 = (Object[]) ((Field) objColorUtils8).get(null);
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr18[2])[0];
            int i7 = ((int[]) objArr18[3])[0];
            String[] strArr = (String[]) objArr18[1];
            int iMyPid2 = Process.myPid();
            int i8 = ((((-2023693714) + (((~((~iMyPid2) | (-204640971))) | 950949562) * (-235))) + (((~((-204640971) | iMyPid2)) | 950949562) * (-470))) + (((~(iMyPid2 | (-68190273))) | 814498864) * 235)) - 1221262017;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr2[0])[0] = i10 ^ (i10 << 5);
        }
        int i11 = ((int[]) objArr2[3])[0];
        int i12 = ((int[]) objArr2[2])[0];
        if (i12 == i11) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i13 = ((int[]) objArr2[0])[0];
            int i14 = ((int[]) objArr2[2])[0];
            int i15 = ((int[]) objArr2[3])[0];
            String[] strArr2 = (String[]) objArr2[1];
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i16 = i13 + (((128680420 + (((~((-520621695) | elapsedCpuTime)) | (-634968839)) * (-948))) + ((~((~elapsedCpuTime) | (-84412935))) * (-948))) - 1209045012);
            int i17 = (i16 << 13) ^ i16;
            int i18 = i17 ^ (i17 >>> 17);
            ((int[]) objArr19[0])[0] = i18 ^ (i18 << 5);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr2[1];
        if (strArr3 != null) {
            for (String str : strArr3) {
                int i19 = WakelockPlusApi + 125;
                WakelockPlusApiCompanion = i19 % 128;
                int i20 = i19 % 2;
                arrayList.add(str);
            }
        }
        Toast.makeText((Context) null, i12 / (((i12 - 1) * i12) % 2), 0).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i21 = ((int[]) objArr2[0])[0];
        int i22 = ((int[]) objArr2[2])[0];
        int i23 = ((int[]) objArr2[3])[0];
        String[] strArr4 = (String[]) objArr2[1];
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        int i24 = ~iFreeMemory;
        int i25 = i21 + (-1671049084) + (((~(809018082 | i24)) | 346572450) * (-328)) + ((iFreeMemory | 346572450) * 164) + (((~(iFreeMemory | (-809018083))) | 271057570 | (~(i24 | 884532962))) * 164);
        int i26 = (i25 << 13) ^ i25;
        int i27 = i26 ^ (i26 >>> 17);
        ((int[]) objArr20[0])[0] = i27 ^ (i27 << 5);
        return null;
    }

    static void ColorUtils() {
        IsEnabledMessage = new char[]{36864, 36895, 36869, 36883, 36894, 36888, 36959, 36882, 36978, 36904, 36885, 36868, 36892, 36962, 36893, 36866, 36890, 36881, 36979, 36891, 36887, 36870, 36985, 36889, 36960, 36981, 36884, 36867, 36947, 36948, 36950, 36968, 36944, 36949, 36969, 36871, 36946, 36951, 36945};
        ToggleMessage = -1799253855;
        Messages_gKt = true;
        ToggleMessageCompanion = true;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        int iIsEnabledMessageCompanion = PartnerRequest.Builder.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = PartnerRequest.Builder.IsEnabledMessageCompanion();
        FlutterError(PartnerRequest.Builder.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2, -1516861805, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fallback_menu_item_open_in_browser).substring(6, 7).codePointAt(0) + 689240301, 1516861809, new Object[]{this, context});
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 9;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        WakelockPlusApi = i2 % 128;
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
        int i2 = WakelockPlusApi + 89;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = WakelockPlusApi + 125;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setReporter(IReporter iReporter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.reporter = iReporter;
        if (i3 != 0) {
            int i4 = 91 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 55;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setPreferences(SharedPreferences sharedPreferences) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 79;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(sharedPreferences, "");
        this.preferences = sharedPreferences;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setPortfolioFirebaseWorker(PortfolioFirebaseWorker portfolioFirebaseWorker) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(portfolioFirebaseWorker, "");
        this.portfolioFirebaseWorker = portfolioFirebaseWorker;
        if (i3 == 0) {
            int i4 = 94 / 0;
        }
        int i5 = WakelockPlusApi + 13;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 57 / 0;
        }
    }

    public final void setNotificationRouter(NotificationRouter notificationRouter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 79;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(notificationRouter, "");
        this.notificationRouter = notificationRouter;
        int i4 = WakelockPlusApiCompanion + 51;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 17 / 0;
        }
    }

    public final void setAppsFlyerLib(AppsFlyerLib appsFlyerLib) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(appsFlyerLib, "");
        this.appsFlyerLib = appsFlyerLib;
        int i4 = WakelockPlusApi + 109;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        FlutterError(ImmutableDoubleArray.Builder.IsEnabledMessage(), PartnerRequest.Builder.IsEnabledMessageCompanion(), PartnerRequest.Builder.IsEnabledMessageCompanion(), 1037815264, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1691209993, -1037815264, new Object[]{this});
    }

    private static final void FlutterError(MainActivity mainActivity, DialogInterface dialogInterface) {
        FlutterError(ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 2067934263, ImmutableDoubleArray.Builder.IsEnabledMessage(), -2067934261, new Object[]{mainActivity, dialogInterface});
    }

    private static final Unit ColorUtils(MainActivity mainActivity, MainState mainState) {
        return (Unit) FlutterError(ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1824896598, ImmutableDoubleArray.Builder.IsEnabledMessage(), 1824896601, new Object[]{mainActivity, mainState});
    }

    private static final Unit IsEnabledMessageCompanion(Intent intent) {
        return (Unit) FlutterError(ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -610940326, ImmutableDoubleArray.Builder.IsEnabledMessage(), 610940332, new Object[]{intent});
    }

    private static final Unit IsEnabledMessageCompanion(MainActivity mainActivity, NavCommand navCommand) {
        return (Unit) FlutterError(ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1011256530, ImmutableDoubleArray.Builder.IsEnabledMessage(), 1011256535, new Object[]{mainActivity, navCommand});
    }

    private final void IsEnabledMessageCompanion() {
        FlutterError(PartnerRequest.Builder.IsEnabledMessageCompanion(), PartnerRequest.Builder.IsEnabledMessageCompanion(), PartnerRequest.Builder.IsEnabledMessageCompanion(), -79560509, PartnerRequest.Builder.IsEnabledMessageCompanion(), 79560510, new Object[]{this});
    }

    public static /* synthetic */ Unit $r8$lambda$zJiyPLxLNNGbH1dDjQdEksP1_r8(MainActivity mainActivity, XPNotification xPNotification) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(mainActivity, xPNotification);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(mainActivity, xPNotification);
        int i3 = WakelockPlusApiCompanion + 21;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit $r8$lambda$yMrK2I0ry3uZeGxoZdqUV11AZUs(MainActivity mainActivity, NavCommand navCommand) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            unit = (Unit) FlutterError(ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1011256530, ImmutableDoubleArray.Builder.IsEnabledMessage(), 1011256535, new Object[]{mainActivity, navCommand});
            int i3 = 59 / 0;
        } else {
            unit = (Unit) FlutterError(ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1011256530, ImmutableDoubleArray.Builder.IsEnabledMessage(), 1011256535, new Object[]{mainActivity, navCommand});
        }
        int i4 = WakelockPlusApi + 55;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit $r8$lambda$jrrq_Cx6Xku1LnjqGHD5GUAYBbA(MainActivity mainActivity, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(mainActivity, z);
        int i4 = WakelockPlusApi + 5;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$jlKP46PiGF7QdoepoHiS6mK93ac(MainActivity mainActivity, TabBarNavController tabBarNavController) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(mainActivity, tabBarNavController);
            throw null;
        }
        Unit unitColorUtils = ColorUtils(mainActivity, tabBarNavController);
        int i3 = WakelockPlusApiCompanion + 47;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return unitColorUtils;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$c8pZYloVtSLK2xOHIYIDUEk9-wM */
    public static /* synthetic */ Unit m212$r8$lambda$c8pZYloVtSLK2xOHIYIDUEk9wM(Intent intent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(intent);
        if (i3 == 0) {
            int i4 = 61 / 0;
        }
        return unitColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$bFdnU_-di7_eCw7dRvhYJe3FWbc */
    public static /* synthetic */ Unit m211$r8$lambda$bFdnU_di7_eCw7dRvhYJe3FWbc(NavCommand.OpenBottomNavCommand openBottomNavCommand, TabBarNavController tabBarNavController) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FlutterError(openBottomNavCommand, tabBarNavController);
            obj.hashCode();
            throw null;
        }
        Unit unitFlutterError = FlutterError(openBottomNavCommand, tabBarNavController);
        int i3 = WakelockPlusApi + 9;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unitFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$Vzbfnjikf_rTMCAuvpzuXSh3wpk(Intent intent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(intent);
        int i4 = WakelockPlusApi + 123;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtils;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$PSjhB4FrEqzwn-MZ45qGJ-2piT0 */
    public static /* synthetic */ Unit m210$r8$lambda$PSjhB4FrEqzwnMZ45qGJ2piT0(MainActivity mainActivity, DeeplinkCommand deeplinkCommand) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(mainActivity, deeplinkCommand);
        if (i3 == 0) {
            int i4 = 34 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ Unit $r8$lambda$KX0SDNf9QSvxpMmQV7WhUdtLHM4(MainActivity mainActivity, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 67;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(mainActivity, z);
        }
        ColorUtils(mainActivity, z);
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$IBO1k1LViTVZwRTxh5GXsNT0Cvs(MainActivity mainActivity, MainState mainState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 111;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1824896598, ImmutableDoubleArray.Builder.IsEnabledMessage(), 1824896601, new Object[]{mainActivity, mainState});
        int i4 = WakelockPlusApiCompanion + 9;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 98 / 0;
        }
        return unit;
    }

    public static /* synthetic */ Unit $r8$lambda$GkQvcL039ThQ7EewCSWzVz9t238(MainActivity mainActivity, Integer num) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(mainActivity);
        }
        ColorUtils(mainActivity);
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$4yvswnn-jV_0Nr4Thjl-Bh25ilg */
    public static /* synthetic */ void m209$r8$lambda$4yvswnnjV_0Nr4ThjlBh25ilg(MainActivity mainActivity, DialogInterface dialogInterface, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 93;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            FlutterError(ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 2067934263, ImmutableDoubleArray.Builder.IsEnabledMessage(), -2067934261, new Object[]{mainActivity, dialogInterface});
        } else {
            FlutterError(ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), 2067934263, ImmutableDoubleArray.Builder.IsEnabledMessage(), -2067934261, new Object[]{mainActivity, dialogInterface});
            int i4 = 59 / 0;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[MainState.values().length];
            try {
                iArr[MainState.ColorUtils.ordinal()] = 1;
                int i = FlutterError + 121;
                IsEnabledMessage = i % 128;
                if (i % 2 != 0) {
                    int i2 = 5 / 2;
                } else {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MainState.FlutterError.ordinal()] = 2;
                int i4 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i5 = FlutterError + 73;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$2AlXJB2bdTQGkAT4lT7s9MlL-Bg */
    public static /* synthetic */ void m208$r8$lambda$2AlXJB2bdTQGkAT4lT7s9MlLBg(DialogInterface dialogInterface, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 69;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils(dialogInterface);
        if (i4 == 0) {
            int i5 = 83 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$-tSx7EoKSPgK9s3GVksl_BFO6zQ */
    public static /* synthetic */ Unit m207$r8$lambda$tSx7EoKSPgK9s3GVksl_BFO6zQ(Intent intent) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) FlutterError(ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -610940326, ImmutableDoubleArray.Builder.IsEnabledMessage(), 610940332, new Object[]{intent});
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
