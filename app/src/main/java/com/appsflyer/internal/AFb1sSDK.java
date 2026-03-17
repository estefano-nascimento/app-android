package com.appsflyer.internal;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lcom/appsflyer/internal/AFb1sSDK;", "", "Lcom/appsflyer/internal/AFa1rSDK;", "p0", "<init>", "(Lcom/appsflyer/internal/AFa1rSDK;)V", "", "afInfoLog", "()V", "valueOf", "Lcom/appsflyer/internal/AFa1rSDK;", "AFInAppEventType"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AFb1sSDK {

    /* JADX INFO: renamed from: valueOf, reason: from kotlin metadata */
    private final AFa1rSDK AFInAppEventType;

    public AFb1sSDK(AFa1rSDK aFa1rSDK) {
        Intrinsics.checkNotNullParameter(aFa1rSDK, "");
        this.AFInAppEventType = aFa1rSDK;
    }

    public final void afInfoLog() throws Throwable {
        try {
            Object declaredConstructor = AFc1gSDK.afErrorLog.get(866272988);
            if (declaredConstructor == null) {
                declaredConstructor = ((Class) AFc1gSDK.values(Color.green(0) + 89, 37 - Color.green(0), (char) (65149 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))))).getDeclaredConstructor(null);
                AFc1gSDK.afErrorLog.put(866272988, declaredConstructor);
            }
            Object objNewInstance = ((Constructor) declaredConstructor).newInstance(null);
            try {
                Object[] objArr = {this.AFInAppEventType};
                Object method = AFc1gSDK.afErrorLog.get(-1619579641);
                if (method == null) {
                    method = ((Class) AFc1gSDK.values((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 88, TextUtils.indexOf("", "") + 37, (char) (KeyEvent.normalizeMetaState(0) + 65149))).getMethod("values", AFa1rSDK.class);
                    AFc1gSDK.afErrorLog.put(-1619579641, method);
                }
                ((Method) method).invoke(objNewInstance, objArr);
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
    }
}
