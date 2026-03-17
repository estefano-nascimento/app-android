package org.koin.core.definition;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lorg/koin/core/definition/Properties;", "", "", "", "p0", "<init>", "(Ljava/util/Map;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/util/Map;", "ColorUtils"}, k = 1, mv = {2, 2, 0})
public final /* data */ class Properties {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final Map<String, Object> ColorUtils;

    private Properties(Map<String, Object> map) {
        this.ColorUtils = map;
    }

    public /* synthetic */ Properties(ConcurrentHashMap concurrentHashMap, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ConcurrentHashMap() : concurrentHashMap);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Properties(ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        Map<String, Object> map = this.ColorUtils;
        if (map != null) {
            return map.hashCode();
        }
        return 0;
    }

    public final boolean equals(Object p0) {
        if (this != p0) {
            return (p0 instanceof Properties) && Intrinsics.areEqual(this.ColorUtils, ((Properties) p0).ColorUtils);
        }
        return true;
    }

    public Properties() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
