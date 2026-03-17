package com.xpinc.soma.analytics;

import android.content.Context;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/xpinc/soma/analytics/SomaAnalyticsManager;", "", "<init>", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAnalyticsManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ArrayList<SomaAnalytics> FlutterError = new ArrayList<>();

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011"}, d2 = {"Lcom/xpinc/soma/analytics/SomaAnalyticsManager$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "p2", "Lcom/xpinc/soma/analytics/SomaAnalyticsAction;", "p3", "p4", "", "FlutterError", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/xpinc/soma/analytics/SomaAnalyticsAction;Ljava/lang/String;)V", "Ljava/util/ArrayList;", "Lcom/xpinc/soma/analytics/SomaAnalytics;", "Ljava/util/ArrayList;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static void FlutterError(Context p0, String p1, String p2, SomaAnalyticsAction p3, String p4) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            Intrinsics.checkNotNullParameter(p3, "");
            Intrinsics.checkNotNullParameter(p4, "");
            for (SomaAnalytics somaAnalytics : SomaAnalyticsManager.FlutterError) {
                Pair pair = TuplesKt.to("type", p2);
                String lowerCase = p3.name().toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "");
                MapsKt.mapOf(pair, TuplesKt.to("action", lowerCase), TuplesKt.to("soma_version", "4.152.3.2027031215.rico"), TuplesKt.to("message", p4));
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
