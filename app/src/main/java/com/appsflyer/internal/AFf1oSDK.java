package com.appsflyer.internal;

import android.graphics.PointF;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import com.google.common.base.Ascii;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class AFf1oSDK extends AFf1rSDK<Map<String, String>> {
    private static final byte[] $$a = {93, 63, -73, Ascii.CR, -8, 7};
    private static final int $$b = 10;
    private final UUID afDebugLog;
    private final boolean afInfoLog;
    public AFa1tSDK e;
    private final AFe1wSDK force;
    private String i;
    private String v;
    private String w;

    public interface AFa1tSDK {
        void AFInAppEventParameterName(Map<String, String> map);

        void AFKeystoreWrapper(String str);
    }

    private static void a(short s, byte b, short s2, Object[] objArr) {
        int i = s2 * 2;
        byte[] bArr = $$a;
        int i2 = (b * 4) + 97;
        int i3 = 4 - (s * 3);
        byte[] bArr2 = new byte[i + 3];
        int i4 = i + 2;
        int i5 = -1;
        if (bArr == null) {
            i5 = -1;
            i2 = i4 + (-i3) + 7;
            i3++;
        }
        while (true) {
            int i6 = i5 + 1;
            bArr2[i6] = (byte) i2;
            if (i6 == i4) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            int i7 = i2;
            int i8 = i3 + 1;
            i5 = i6;
            i2 = i7 + (-bArr[i3]) + 7;
            i3 = i8;
        }
    }

    @Override // com.appsflyer.internal.AFf1rSDK, com.appsflyer.internal.AFe1dSDK
    public final long AFInAppEventParameterName() {
        return C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
    }

    @Override // com.appsflyer.internal.AFf1rSDK, com.appsflyer.internal.AFe1dSDK
    public final boolean AFKeystoreWrapper() {
        return false;
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    protected final boolean afInfoLog() {
        return false;
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    protected final AppsFlyerRequestListener registerClient() {
        return null;
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    protected final boolean unregisterClient() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFf1oSDK(AFd1mSDK aFd1mSDK, UUID uuid, Uri uri) throws Throwable {
        super(AFe1eSDK.ONELINK, new AFe1eSDK[]{AFe1eSDK.RC_CDN}, aFd1mSDK, uuid.toString());
        boolean zBooleanValue = false;
        this.force = aFd1mSDK.AFKeystoreWrapper();
        this.afDebugLog = uuid;
        try {
            if (!AFc1vSDK.AFKeystoreWrapper(uri.getHost()) && !AFc1vSDK.AFKeystoreWrapper(uri.getPath())) {
                try {
                    Object[] objArr = {uri, aFd1mSDK.afVerboseLog()};
                    Object declaredConstructor = AFc1gSDK.afErrorLog.get(-1664926929);
                    if (declaredConstructor == null) {
                        declaredConstructor = ((Class) AFc1gSDK.values((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1, (ViewConfiguration.getTapTimeout() >> 16) + 37, (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))))).getDeclaredConstructor(Uri.class, AFc1pSDK.class);
                        AFc1gSDK.afErrorLog.put(-1664926929, declaredConstructor);
                    }
                    Object objNewInstance = ((Constructor) declaredConstructor).newInstance(objArr);
                    try {
                        Object method = AFc1gSDK.afErrorLog.get(1006844384);
                        if (method == null) {
                            method = ((Class) AFc1gSDK.values(View.combineMeasuredStates(0, 0), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 37, (char) TextUtils.getTrimmedLength(""))).getMethod("AFInAppEventType", null);
                            AFc1gSDK.afErrorLog.put(1006844384, method);
                        }
                        Object objInvoke = ((Method) method).invoke(objNewInstance, null);
                        try {
                            Object method2 = AFc1gSDK.afErrorLog.get(-1473153535);
                            if (method2 == null) {
                                method2 = ((Class) AFc1gSDK.values(View.combineMeasuredStates(0, 0) + 37, (ViewConfiguration.getPressedStateDuration() >> 16) + 52, (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)))).getMethod("AFInAppEventType", null);
                                AFc1gSDK.afErrorLog.put(-1473153535, method2);
                            }
                            boolean zBooleanValue2 = ((Boolean) ((Method) method2).invoke(objInvoke, null)).booleanValue();
                            try {
                                Object method3 = AFc1gSDK.afErrorLog.get(1439112177);
                                if (method3 == null) {
                                    method3 = ((Class) AFc1gSDK.values(38 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (Process.myTid() >> 22) + 52, (char) (ViewConfiguration.getJumpTapTimeout() >> 16))).getMethod("AFInAppEventParameterName", null);
                                    AFc1gSDK.afErrorLog.put(1439112177, method3);
                                }
                                zBooleanValue = ((Boolean) ((Method) method3).invoke(objInvoke, null)).booleanValue();
                                String[] strArrSplit = uri.getPath().split("/");
                                if (zBooleanValue2 && strArrSplit.length == 3) {
                                    this.w = strArrSplit[1];
                                    this.v = strArrSplit[2];
                                    this.i = uri.toString();
                                }
                            } catch (Throwable th) {
                                Throwable cause = th.getCause();
                                if (cause == null) {
                                    throw th;
                                }
                                throw cause;
                            }
                        } catch (Throwable th2) {
                            Throwable cause2 = th2.getCause();
                            if (cause2 == null) {
                                throw th2;
                            }
                            throw cause2;
                        }
                    } catch (Throwable th3) {
                        Throwable cause3 = th3.getCause();
                        if (cause3 == null) {
                            throw th3;
                        }
                        throw cause3;
                    }
                } catch (Throwable th4) {
                    Throwable cause4 = th4.getCause();
                    if (cause4 == null) {
                        throw th4;
                    }
                    throw cause4;
                }
            }
        } catch (Exception e) {
            AFLogger.afErrorLogForExcManagerOnly("OneLinkValidator: reflection init failed", e);
        }
        this.afInfoLog = zBooleanValue;
    }

    public final boolean v() {
        if (!TextUtils.isEmpty(this.w) && !TextUtils.isEmpty(this.v)) {
            String str = this.w;
            byte b = (byte) 0;
            byte b2 = b;
            Object[] objArr = new Object[1];
            a(b, b2, b2, objArr);
            if (!str.equals((String) objArr[0])) {
                return true;
            }
        }
        return false;
    }

    @Override // com.appsflyer.internal.AFf1rSDK, com.appsflyer.internal.AFe1dSDK
    public final void AFInAppEventType() {
        super.AFInAppEventType();
        AFa1tSDK aFa1tSDK = this.e;
        if (aFa1tSDK != null) {
            if (this.AFKeystoreWrapper == AFe1bSDK.SUCCESS && ((AFf1rSDK) this).d != null) {
                aFa1tSDK.AFInAppEventParameterName((Map) ((AFf1rSDK) this).d.getBody());
                return;
            }
            Throwable thAFLogger = AFLogger();
            if (thAFLogger instanceof ParsingException) {
                if (((ParsingException) thAFLogger).getRawResponse().isSuccessful()) {
                    aFa1tSDK.AFKeystoreWrapper("Can't parse one link data");
                    return;
                } else {
                    String str = this.i;
                    aFa1tSDK.AFKeystoreWrapper(str != null ? str : "Can't get OneLink data");
                    return;
                }
            }
            String str2 = this.i;
            aFa1tSDK.AFKeystoreWrapper(str2 != null ? str2 : "Can't get OneLink data");
        }
    }

    @Override // com.appsflyer.internal.AFf1rSDK
    protected final AFe1xSDK<Map<String, String>> values(String str) {
        return this.force.values(this.w, this.v, this.afDebugLog, str);
    }

    public final boolean i() {
        return this.afInfoLog;
    }
}
