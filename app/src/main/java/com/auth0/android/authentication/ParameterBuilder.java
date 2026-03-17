package com.auth0.android.authentication;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0003\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u001d\b\u0002\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\"\u0010\b\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0086\u0002¢\u0006\u0004\b\b\u0010\tR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000b"}, d2 = {"Lcom/auth0/android/authentication/ParameterBuilder;", "", "", "", "p0", "<init>", "(Ljava/util/Map;)V", "p1", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;)Lcom/auth0/android/authentication/ParameterBuilder;", "", "Ljava/util/Map;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ParameterBuilder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final Map<String, String> ColorUtilsCompanion;

    private ParameterBuilder(Map<String, String> map) {
        this.ColorUtilsCompanion = MapsKt.toMutableMap(map);
    }

    public final ParameterBuilder FlutterError(String p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 == null) {
            this.ColorUtilsCompanion.remove(p0);
        } else {
            this.ColorUtilsCompanion.put(p0, p1);
        }
        return this;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/auth0/android/authentication/ParameterBuilder$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ ParameterBuilder IsEnabledMessage() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Intrinsics.checkNotNullParameter(linkedHashMap, "");
            return new ParameterBuilder(linkedHashMap, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ ParameterBuilder(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }
}
