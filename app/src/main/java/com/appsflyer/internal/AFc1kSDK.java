package com.appsflyer.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B+\b\u0002\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012"}, d2 = {"Lcom/appsflyer/internal/AFc1kSDK;", "", "", "", "p0", "Lcom/appsflyer/internal/AFc1qSDK;", "p1", "<init>", "(Ljava/util/Map;Lcom/appsflyer/internal/AFc1qSDK;)V", "", "AFKeystoreWrapper", "(Ljava/lang/String;)Z", "", "AFInAppEventType", "(Ljava/lang/String;Ljava/lang/Object;)V", "AFInAppEventParameterName", "Ljava/util/Map;", "values", "Lcom/appsflyer/internal/AFc1qSDK;", "AFa1ySDK"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AFc1kSDK {

    /* JADX INFO: renamed from: AFa1ySDK, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: AFInAppEventParameterName, reason: from kotlin metadata */
    public final Map<String, Object> values;

    /* JADX INFO: renamed from: AFInAppEventType, reason: from kotlin metadata */
    public final AFc1qSDK AFKeystoreWrapper;

    private AFc1kSDK(Map<String, Object> map, AFc1qSDK aFc1qSDK) {
        this.values = map;
        this.AFKeystoreWrapper = aFc1qSDK;
    }

    /* synthetic */ AFc1kSDK(Map map, AFc1qSDK aFc1qSDK, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, (i & 2) != 0 ? null : aFc1qSDK);
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFc1kSDK$AFa1ySDK, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0007\u0010\n"}, d2 = {"Lcom/appsflyer/internal/AFc1kSDK$AFa1ySDK;", "", "<init>", "()V", "Lcom/appsflyer/internal/AFa1rSDK;", "p0", "Lcom/appsflyer/internal/AFc1kSDK;", "AFInAppEventParameterName", "(Lcom/appsflyer/internal/AFa1rSDK;)Lcom/appsflyer/internal/AFc1kSDK;", "Lcom/appsflyer/internal/AFc1qSDK;", "(Lcom/appsflyer/internal/AFc1qSDK;)Lcom/appsflyer/internal/AFc1kSDK;"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public static AFc1kSDK AFInAppEventParameterName(AFa1rSDK p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Map<String, Object> mapAFKeystoreWrapper = p0.AFKeystoreWrapper();
            Intrinsics.checkNotNullExpressionValue(mapAFKeystoreWrapper, "");
            return new AFc1kSDK(mapAFKeystoreWrapper, null, 2, 0 == true ? 1 : 0);
        }

        @JvmStatic
        public static AFc1kSDK AFInAppEventParameterName(AFc1qSDK p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return new AFc1kSDK(new LinkedHashMap(), p0, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void AFInAppEventType(String p0, Object p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.values.put(p0, p1);
        AFc1qSDK aFc1qSDK = this.AFKeystoreWrapper;
        if (aFc1qSDK != null) {
            aFc1qSDK.AFInAppEventType(this.values);
        }
    }

    public final boolean AFKeystoreWrapper(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return this.values.containsKey(p0);
    }

    @JvmStatic
    public static final AFc1kSDK AFInAppEventType(AFc1qSDK aFc1qSDK) {
        return Companion.AFInAppEventParameterName(aFc1qSDK);
    }

    @JvmStatic
    public static final AFc1kSDK AFInAppEventParameterName(AFa1rSDK aFa1rSDK) {
        return Companion.AFInAppEventParameterName(aFa1rSDK);
    }

    public /* synthetic */ AFc1kSDK(Map map, AFc1qSDK aFc1qSDK, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, aFc1qSDK);
    }
}
