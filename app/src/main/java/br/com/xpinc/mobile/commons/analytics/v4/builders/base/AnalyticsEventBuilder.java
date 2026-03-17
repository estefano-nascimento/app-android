package br.com.xpinc.mobile.commons.analytics.v4.builders.base;

import android.os.Bundle;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.extensions.BundleExtensionsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0010¢\u0006\u0004\b\u000e\u0010\u0011J1\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u001a\u0010\n\u001a\u0016\u0012\u0006\b\u0001\u0012\u00020\u00000\u0012j\n\u0012\u0006\b\u0001\u0012\u00020\u0000`\u0013¢\u0006\u0004\b\u000b\u0010\u0014J#\u0010\u000e\u001a\u00020\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015¢\u0006\u0004\b\u000e\u0010\u0017J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0010¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\"\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00160 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\""}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/builders/base/AnalyticsEventBuilder;", "Landroid/os/Parcelable;", "<init>", "()V", "", "p0", "WakelockPlusApi", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/base/AnalyticsEventBuilder;", "WakelockPlusApiCompanion", "ToggleMessage", "p1", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/base/AnalyticsEventBuilder;", "", "ColorUtilsCompanion", "(Ljava/lang/String;J)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/base/AnalyticsEventBuilder;", "", "(Ljava/lang/String;D)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/base/AnalyticsEventBuilder;", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "(Ljava/lang/String;Ljava/util/ArrayList;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/base/AnalyticsEventBuilder;", "", "", "(Ljava/util/Map;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/base/AnalyticsEventBuilder;", "Landroid/os/Bundle;", "FlutterError", "()Landroid/os/Bundle;", "taggingVersion", "Ljava/lang/String;", "product", "flow", "businessUnit", "", "customParams", "Ljava/util/Map;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AnalyticsEventBuilder implements Parcelable {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private String businessUnit;
    private final Map<String, Object> customParams = new HashMap();
    private String flow;
    private String product;
    private String taggingVersion;

    public final AnalyticsEventBuilder IsEnabledMessageCompanion(String p0, String p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            this.customParams.put(p0, p1);
            return this;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.customParams.put(p0, p1);
        throw null;
    }

    public final AnalyticsEventBuilder ColorUtilsCompanion(String p0, long p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.customParams.put(p0, Long.valueOf(p1));
            return this;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.customParams.put(p0, Long.valueOf(p1));
        throw null;
    }

    public final AnalyticsEventBuilder ColorUtilsCompanion(String p0, double p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.customParams.put(p0, Double.valueOf(p1));
            return this;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.customParams.put(p0, Double.valueOf(p1));
        throw null;
    }

    public final AnalyticsEventBuilder IsEnabledMessageCompanion(String p0, ArrayList<? extends AnalyticsEventBuilder> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Map<String, Object> map = this.customParams;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = p1.iterator();
        int i2 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 2 / 4;
        }
        while (it.hasNext()) {
            Bundle bundleFlutterError = ((AnalyticsEventBuilder) it.next()).FlutterError();
            if (bundleFlutterError != null) {
                int i4 = IsEnabledMessage + 35;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    arrayList.add(bundleFlutterError);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                arrayList.add(bundleFlutterError);
            }
        }
        map.put(p0, arrayList);
        return this;
    }

    public final AnalyticsEventBuilder ColorUtilsCompanion(Map<String, ? extends Object> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.customParams.putAll(p0);
            int i3 = 94 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.customParams.putAll(p0);
        }
        return this;
    }

    public Bundle FlutterError() {
        int i = 2 % 2;
        String str = this.taggingVersion;
        if (str == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("tagging_version", str);
        Map<String, Object> map = this.customParams;
        Map<String, Object> map2 = map.isEmpty() ^ true ? map : null;
        if (map2 != null) {
            int i2 = IsEnabledMessageCompanion + 27;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            BundleExtensionsKt.IsEnabledMessage(bundle, map2);
            int i4 = IsEnabledMessage + 11;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        String str2 = this.product;
        if (str2 != null) {
            int i6 = IsEnabledMessage + 113;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            bundle.putString("produto", str2);
            int i8 = IsEnabledMessageCompanion + 93;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
        }
        String str3 = this.flow;
        if (str3 != null) {
            bundle.putString("fluxo", str3);
        }
        String str4 = this.businessUnit;
        if (str4 != null) {
            int i10 = IsEnabledMessageCompanion + 29;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            bundle.putString("business_unit", str4);
        }
        return bundle;
    }

    public final AnalyticsEventBuilder WakelockPlusApi(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.taggingVersion = p0;
        if (i3 != 0) {
            int i4 = 53 / 0;
        }
        int i5 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return this;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AnalyticsEventBuilder WakelockPlusApiCompanion(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.product = p0;
        if (i3 == 0) {
            return this;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AnalyticsEventBuilder ToggleMessage(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.flow = p0;
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }
}
