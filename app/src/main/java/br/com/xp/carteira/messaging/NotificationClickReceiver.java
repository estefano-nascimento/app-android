package br.com.xp.carteira.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.core.app.NotificationManagerCompat;
import br.com.xp.notificationcenter.NotificationCenter;
import br.com.xp.notificationcenter.domain.model.XPNotification;
import br.com.xp.notificationdata.data.NotificationCache;
import br.com.xp.push.approvals.presentation.NotificationIntentActivity;
import br.com.xp.push.router.INotificationRouter;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.android.AndroidInjection;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsCallback;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJC\u0010\u000f\u001a\u00020\b2\"\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f`\r2\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106"}, d2 = {"Lbr/com/xp/carteira/messaging/NotificationClickReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/content/Intent;", "p1", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Ljava/util/HashMap;", "", "Lkotlin/collections/IsEnabledMessage;", "p2", "FlutterError", "(Ljava/util/HashMap;Ljava/lang/String;Landroid/content/Context;)V", "Lbr/com/xp/notificationcenter/domain/model/XPNotification;", "ColorUtilsCompanion", "(Landroid/content/Context;Lbr/com/xp/notificationcenter/domain/model/XPNotification;)V", "Lbr/com/xp/push/router/INotificationRouter;", "notificationRouter", "Lbr/com/xp/push/router/INotificationRouter;", "getNotificationRouter", "()Lbr/com/xp/push/router/INotificationRouter;", "setNotificationRouter", "(Lbr/com/xp/push/router/INotificationRouter;)V", "Lbr/com/xp/notificationdata/data/NotificationCache;", "notificationCache", "Lbr/com/xp/notificationdata/data/NotificationCache;", "getNotificationCache", "()Lbr/com/xp/notificationdata/data/NotificationCache;", "setNotificationCache", "(Lbr/com/xp/notificationdata/data/NotificationCache;)V", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "getReporter", "()Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "setReporter", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "customerCache", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "getCustomerCache", "()Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "setCustomerCache", "(Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "firebaseRemoteConfig", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "getFirebaseRemoteConfig", "()Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "setFirebaseRemoteConfig", "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NotificationClickReceiver extends BroadcastReceiver {

    @Inject
    public CustomerCache customerCache;

    @Inject
    public FirebaseRemoteConfig firebaseRemoteConfig;

    @Inject
    public NotificationCache notificationCache;

    @Inject
    public INotificationRouter notificationRouter;

    @Inject
    public IReporter reporter;
    private static final byte[] $$c = {56, -5, -109, 120};
    private static final int $$d = 91;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {81, -48, -90, 59, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 43;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int[] IsEnabledMessageCompanion = {1104072006, 1521265207, -1886761653, -894997789, 1205871750, 1992456771, 555500104, -144798529, 1466408962, 1739197979, 601529680, 771078978, -654957878, -794504366, 222226731, 1469016235, 362767246, -698262455};

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r7, short r8, byte r9) {
        /*
            int r9 = r9 * 3
            int r9 = r9 + 1
            int r7 = r7 * 8
            int r7 = 111 - r7
            int r8 = r8 * 3
            int r8 = 4 - r8
            byte[] r0 = br.com.xp.carteira.messaging.NotificationClickReceiver.$$c
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L17
            r7 = r8
            r3 = r9
            r5 = r2
            goto L2a
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r9) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L25:
            r3 = r0[r8]
            r6 = r8
            r8 = r7
            r7 = r6
        L2a:
            int r8 = r8 + r3
            int r7 = r7 + 1
            r3 = r5
            r6 = r8
            r8 = r7
            r7 = r6
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.messaging.NotificationClickReceiver.$$e(short, short, byte):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r6, int r7, short r8, java.lang.Object[] r9) {
        /*
            int r0 = r7 + 10
            int r8 = r8 * 3
            int r8 = r8 + 67
            byte[] r1 = br.com.xp.carteira.messaging.NotificationClickReceiver.$$a
            int r6 = r6 + 4
            byte[] r0 = new byte[r0]
            int r7 = r7 + 9
            r2 = 0
            if (r1 != 0) goto L15
            r4 = r8
            r3 = r2
            r8 = r6
            goto L2c
        L15:
            r3 = r2
        L16:
            int r6 = r6 + 1
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L25:
            int r3 = r3 + 1
            r4 = r1[r6]
            r5 = r8
            r8 = r6
            r6 = r5
        L2c:
            int r4 = -r4
            int r6 = r6 + r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.messaging.NotificationClickReceiver.a(short, int, short, java.lang.Object[]):void");
    }

    private static void b(int i, int[] iArr, Object[] objArr) throws Throwable {
        int[] iArr2;
        int i2 = 2 % 2;
        ICustomTabsCallback iCustomTabsCallback = new ICustomTabsCallback();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr3 = IsEnabledMessageCompanion;
        int i3 = 503835884;
        int i4 = 1;
        int i5 = 0;
        if (iArr3 != null) {
            int length = iArr3.length;
            int[] iArr4 = new int[length];
            int i6 = 0;
            while (i6 < length) {
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i5] = Integer.valueOf(iArr3[i6]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(i3);
                    if (objColorUtils == null) {
                        char defaultSize = (char) View.getDefaultSize(i5, i5);
                        int i7 = 2885 - (TypedValue.complexToFloat(i5) > 0.0f ? 1 : (TypedValue.complexToFloat(i5) == 0.0f ? 0 : -1));
                        int iKeyCodeFromString = KeyEvent.keyCodeFromString("") + 41;
                        byte b = (byte) ($$d & 5);
                        byte b2 = (byte) (b - 1);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(defaultSize, i7, iKeyCodeFromString, -441159384, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    iArr4[i6] = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                    i6++;
                    i3 = 503835884;
                    i5 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            iArr3 = iArr4;
        }
        int length2 = iArr3.length;
        int[] iArr5 = new int[length2];
        int[] iArr6 = IsEnabledMessageCompanion;
        char c = '0';
        if (iArr6 != null) {
            int length3 = iArr6.length;
            int[] iArr7 = new int[length3];
            int i8 = 0;
            while (i8 < length3) {
                Object[] objArr3 = new Object[i4];
                objArr3[0] = Integer.valueOf(iArr6[i8]);
                Object objColorUtils2 = ICustomTabsService.ColorUtils(503835884);
                if (objColorUtils2 == null) {
                    char cLastIndexOf = (char) (TextUtils.lastIndexOf("", c, 0) + 1);
                    int maxKeyCode = 2885 - (KeyEvent.getMaxKeyCode() >> 16);
                    int offsetAfter = 41 - TextUtils.getOffsetAfter("", 0);
                    byte b3 = (byte) ($$d & 5);
                    byte b4 = (byte) (b3 - 1);
                    iArr2 = iArr6;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, maxKeyCode, offsetAfter, -441159384, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE});
                } else {
                    iArr2 = iArr6;
                }
                iArr7[i8] = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                i8++;
                iArr6 = iArr2;
                c = '0';
                i4 = 1;
            }
            iArr6 = iArr7;
        }
        System.arraycopy(iArr6, 0, iArr5, 0, length2);
        iCustomTabsCallback.ColorUtilsCompanion = 0;
        while (iCustomTabsCallback.ColorUtilsCompanion < iArr.length) {
            int i9 = $11 + 3;
            $10 = i9 % 128;
            int i10 = i9 % 2;
            cArr[0] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion] >> 16);
            cArr[1] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion];
            cArr[2] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion + 1] >> 16);
            cArr[3] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion + 1];
            iCustomTabsCallback.FlutterError = (cArr[0] << 16) + cArr[1];
            iCustomTabsCallback.IsEnabledMessageCompanion = (cArr[2] << 16) + cArr[3];
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr5);
            int i11 = 0;
            for (int i12 = 16; i11 < i12; i12 = 16) {
                int i13 = $11 + 89;
                $10 = i13 % 128;
                int i14 = i13 % 2;
                iCustomTabsCallback.FlutterError ^= iArr5[i11];
                Object[] objArr4 = {iCustomTabsCallback, Integer.valueOf(ICustomTabsCallback.IsEnabledMessageCompanion(iCustomTabsCallback.FlutterError)), iCustomTabsCallback, iCustomTabsCallback};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(1963206936);
                if (objColorUtils3 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = b5;
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.lastIndexOf("", '0') + 1), 3546 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), 22 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), -1900563236, false, $$e(b5, b6, b6), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue();
                iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
                iCustomTabsCallback.IsEnabledMessageCompanion = iIntValue;
                i11++;
            }
            int i15 = iCustomTabsCallback.FlutterError;
            iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
            iCustomTabsCallback.IsEnabledMessageCompanion = i15;
            iCustomTabsCallback.IsEnabledMessageCompanion ^= iArr5[16];
            iCustomTabsCallback.FlutterError ^= iArr5[17];
            int i16 = iCustomTabsCallback.FlutterError;
            int i17 = iCustomTabsCallback.IsEnabledMessageCompanion;
            cArr[0] = (char) (iCustomTabsCallback.FlutterError >>> 16);
            cArr[1] = (char) iCustomTabsCallback.FlutterError;
            cArr[2] = (char) (iCustomTabsCallback.IsEnabledMessageCompanion >>> 16);
            cArr[3] = (char) iCustomTabsCallback.IsEnabledMessageCompanion;
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr5);
            cArr2[iCustomTabsCallback.ColorUtilsCompanion * 2] = cArr[0];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 1] = cArr[1];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 2] = cArr[2];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 3] = cArr[3];
            Object[] objArr5 = {iCustomTabsCallback, iCustomTabsCallback};
            Object objColorUtils4 = ICustomTabsService.ColorUtils(-1478229478);
            if (objColorUtils4 == null) {
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getTrimmedLength(""), (ViewConfiguration.getWindowTouchSlop() >> 8) + 132, ExpandableListView.getPackedPositionType(0L) + 24, 1549246430, false, "n", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils4).invoke(null, objArr5);
            int i18 = $10 + 11;
            $11 = i18 % 128;
            if (i18 % 2 == 0) {
                int i19 = 5 / 4;
            }
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    public final INotificationRouter getNotificationRouter() {
        int i = 2 % 2;
        INotificationRouter iNotificationRouter = this.notificationRouter;
        if (iNotificationRouter != null) {
            int i2 = FlutterError + 51;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 72 / 0;
            }
            return iNotificationRouter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = IsEnabledMessage + 115;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r1 = br.com.xp.carteira.messaging.NotificationClickReceiver.IsEnabledMessage + 47;
        br.com.xp.carteira.messaging.NotificationClickReceiver.FlutterError = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xp.notificationdata.data.NotificationCache getNotificationCache() {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.carteira.messaging.NotificationClickReceiver.FlutterError
            int r1 = r1 + 55
            int r2 = r1 % 128
            br.com.xp.carteira.messaging.NotificationClickReceiver.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            br.com.xp.notificationdata.data.NotificationCache r1 = r3.notificationCache
            r2 = 62
            int r2 = r2 / 0
            if (r1 == 0) goto L1c
            goto L1b
        L17:
            br.com.xp.notificationdata.data.NotificationCache r1 = r3.notificationCache
            if (r1 == 0) goto L1c
        L1b:
            return r1
        L1c:
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            int r1 = br.com.xp.carteira.messaging.NotificationClickReceiver.IsEnabledMessage
            int r1 = r1 + 47
            int r2 = r1 % 128
            br.com.xp.carteira.messaging.NotificationClickReceiver.FlutterError = r2
            int r1 = r1 % r0
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.messaging.NotificationClickReceiver.getNotificationCache():br.com.xp.notificationdata.data.NotificationCache");
    }

    public final IReporter getReporter() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        IReporter iReporter = this.reporter;
        if (iReporter != null) {
            int i4 = i2 + 125;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iReporter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i6 = IsEnabledMessage + 11;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return null;
    }

    public final CustomerCache getCustomerCache() {
        int i = 2 % 2;
        CustomerCache customerCache = this.customerCache;
        Object obj = null;
        if (customerCache == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = IsEnabledMessage + 17;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return null;
            }
            throw null;
        }
        int i3 = FlutterError;
        int i4 = i3 + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 53;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return customerCache;
    }

    public final FirebaseRemoteConfig getFirebaseRemoteConfig() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        FirebaseRemoteConfig firebaseRemoteConfig = this.firebaseRemoteConfig;
        if (firebaseRemoteConfig != null) {
            int i5 = i3 + 125;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 13 / 0;
            }
            return firebaseRemoteConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i7 = IsEnabledMessage + 7;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return null;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context p0, Intent p1) throws Throwable {
        HashMap<String, String> map;
        Object[] objArr;
        char c;
        Customer customerColorUtils;
        Bundle extras;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        AndroidInjection.ColorUtilsCompanion(this, p0);
        NotificationManagerCompat.FlutterError(p0).IsEnabledMessageCompanion();
        Serializable serializable = (p1 == null || (extras = p1.getExtras()) == null) ? null : extras.getSerializable("bundle_notification_extra");
        if (serializable instanceof HashMap) {
            int i2 = IsEnabledMessage + 123;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            map = (HashMap) serializable;
        } else {
            map = null;
        }
        if (map != null && (customerColorUtils = getCustomerCache().ColorUtils()) != null) {
            FlutterError(map, customerColorUtils.getAccount(), p0);
        }
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char jumpTapTimeout = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
            int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 872;
            int iResolveSize = 35 - View.resolveSize(0, 0);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[8], bArr[23], bArr[18], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(jumpTapTimeout, keyRepeatDelay, iResolveSize, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(Process.getGidForName("") + 23, new int[]{-889907357, 846147899, 1535630516, -1413882229, 689928678, -1859501859, -717126178, 1924369224, -214947300, -464348423, 1352191394, 1836959671}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(15 - Color.green(0), new int[]{-1935718536, -760153350, 1371628858, 2132283247, -590799423, 22880894, 194060761, -1675806851}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char packedPositionChild = (char) ((-1) - ExpandableListView.getPackedPositionChild(0L));
            int maxKeyCode = 872 - (KeyEvent.getMaxKeyCode() >> 16);
            int i4 = 36 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
            byte[] bArr2 = $$a;
            byte b = bArr2[12];
            byte b2 = bArr2[15];
            Object[] objArr5 = new Object[1];
            a(b, b2, b2, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionChild, maxKeyCode, i4, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                int size = View.MeasureSpec.getSize(0) + 872;
                int edgeSlop = 35 - (ViewConfiguration.getEdgeSlop() >> 16);
                byte b3 = (byte) ($$b & PsExtractor.VIDEO_STREAM_MASK);
                byte[] bArr3 = $$a;
                byte b4 = bArr3[18];
                byte b5 = bArr3[11];
                Object[] objArr6 = new Object[1];
                a(b3, b4, b5, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), size, edgeSlop, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i7 = ~iIdentityHashCode;
            int i8 = (-485751244) + (((~((-302055814) | i7)) | (~(848782285 | iIdentityHashCode))) * 520);
            int i9 = ~((-848782286) | i7);
            int i10 = ~(iIdentityHashCode | 306808247);
            int i11 = ((i8 + ((i9 | i10) * (-1040))) + ((i10 | ((~(i7 | (-306808248))) | 546726472)) * 520)) - 1066180634;
            int i12 = (i11 << 13) ^ i11;
            int i13 = i12 ^ (i12 >>> 17);
            ((int[]) objArr[0])[0] = i13 ^ (i13 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b(TextUtils.indexOf("", "", 0) + 16, new int[]{726695919, 1728745269, 774537304, -1961162701, -726109517, 1392743586, -876067308, 956248670}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(TextUtils.indexOf((CharSequence) "", '0', 0) + 17, new int[]{-2039123874, -1288876889, -1274522717, 468541849, -1026157865, 615643210, 675349308, -1941249160}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-109041820};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) View.MeasureSpec.makeMeasureSpec(0, 0), View.resolveSize(0, 0) + 1188, 33 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1066180634, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
                    int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0) + 873;
                    int gidForName = Process.getGidForName("") + 36;
                    byte b6 = (byte) ($$b & PsExtractor.VIDEO_STREAM_MASK);
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(b6, bArr4[18], bArr4[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionType, iLastIndexOf, gidForName, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getDoubleTapTimeout() >> 16), 1090 - View.getDefaultSize(0, 0), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                    int fadingEdgeLength = 872 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                    int gidForName2 = 34 - Process.getGidForName("");
                    byte b7 = (byte) ($$b & PsExtractor.VIDEO_STREAM_MASK);
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(b7, bArr5[18], bArr5[11], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, fadingEdgeLength, gidForName2, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(TextUtils.lastIndexOf("", '0') + 23, new int[]{-889907357, 846147899, 1535630516, -1413882229, 689928678, -1859501859, -717126178, 1924369224, -214947300, -464348423, 1352191394, 1836959671}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 14, new int[]{-1935718536, -760153350, 1371628858, 2132283247, -590799423, 22880894, 194060761, -1675806851}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                        int i14 = 873 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                        int i15 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 34;
                        byte[] bArr6 = $$a;
                        byte b8 = bArr6[12];
                        byte b9 = bArr6[15];
                        Object[] objArr16 = new Object[1];
                        a(b8, b9, b9, objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, i14, i15, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0));
                        int scrollDefaultDelay = 872 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        int edgeSlop2 = (ViewConfiguration.getEdgeSlop() >> 16) + 35;
                        byte[] bArr7 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr7[8], bArr7[23], bArr7[18], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, scrollDefaultDelay, edgeSlop2, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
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
        if (((int[]) objArr[2])[0] == ((int[]) objArr[c])[0]) {
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i16 = ((int[]) objArr[0])[0];
            int i17 = ((int[]) objArr[2])[0];
            int i18 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i19 = i16 + (-1717340310) + (((~((~iIdentityHashCode2) | 966924456)) | (-1002363133)) * 529) + (((~(iIdentityHashCode2 | 966924456)) | (-188666077)) * 529);
            int i20 = (i19 << 13) ^ i19;
            int i21 = i20 ^ (i20 >>> 17);
            ((int[]) objArr18[0])[0] = i21 ^ (i21 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i22 = IsEnabledMessage + 35;
            FlutterError = i22 % 128;
            int i23 = i22 % 2;
            for (String str : strArr3) {
                arrayList.add(str);
            }
            throw null;
        }
        throw null;
    }

    private final void FlutterError(HashMap<String, String> p0, String p1, Context p2) {
        int i = 2 % 2;
        NotificationCenter notificationCenter = NotificationCenter.ColorUtils;
        Pair<Boolean, XPNotification> pairColorUtils = NotificationCenter.ColorUtils(p1, p0);
        if (pairColorUtils != null) {
            if (pairColorUtils.getFirst().booleanValue()) {
                int i2 = IsEnabledMessage + 35;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    getNotificationRouter().ColorUtilsCompanion(pairColorUtils.getSecond(), p2, 268435456);
                    int i3 = 84 / 0;
                    return;
                } else {
                    getNotificationRouter().ColorUtilsCompanion(pairColorUtils.getSecond(), p2, 268435456);
                    return;
                }
            }
            ColorUtilsCompanion(p2, pairColorUtils.getSecond());
            int i4 = IsEnabledMessage + 99;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private final void ColorUtilsCompanion(Context p0, XPNotification p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            getNotificationCache().IsEnabledMessage(p1);
            throw null;
        }
        getNotificationCache().IsEnabledMessage(p1);
        if (p0 != null) {
            NotificationIntentActivity.Companion companion = NotificationIntentActivity.INSTANCE;
            p0.startActivity(NotificationIntentActivity.Companion.FlutterError(p0, p1.getCustomerId()).setFlags(268435456));
            int i3 = IsEnabledMessage + 93;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = FlutterError + 27;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setReporter(IReporter iReporter) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.reporter = iReporter;
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setNotificationRouter(INotificationRouter iNotificationRouter) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iNotificationRouter, "");
        this.notificationRouter = iNotificationRouter;
        int i4 = IsEnabledMessage + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
    }

    public final void setNotificationCache(NotificationCache notificationCache) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(notificationCache, "");
        this.notificationCache = notificationCache;
        int i4 = FlutterError + 11;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setFirebaseRemoteConfig(FirebaseRemoteConfig firebaseRemoteConfig) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        this.firebaseRemoteConfig = firebaseRemoteConfig;
        int i4 = FlutterError + 109;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setCustomerCache(CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.customerCache = customerCache;
        int i4 = FlutterError + 23;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
