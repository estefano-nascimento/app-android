package br.com.xpinc.mobile.commons.analytics;

import java.util.Calendar;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\fR\u0016\u0010\b\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/LogAnalytics;", "", "<init>", "()V", "", "p0", "p1", "", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "IsEnabledMessageCompanion", "", "(JLjava/lang/String;)V", "", "ColorUtilsCompanion", "Z", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LogAnalytics {
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ConcurrentHashMap<Long, String> ColorUtilsCompanion = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int ColorUtils = 500;

    @Inject
    public LogAnalytics() {
    }

    public final void IsEnabledMessage(String p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        StringBuilder sb = new StringBuilder();
        sb.append(p0);
        sb.append("\n\n");
        sb.append(p1);
        IsEnabledMessage(timeInMillis, sb.toString());
        int i2 = WakelockPlusApi + 45;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void IsEnabledMessage(long p0, String p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        if (this.IsEnabledMessage) {
            this.ColorUtilsCompanion.put(Long.valueOf(p0), p1);
            int size = this.ColorUtilsCompanion.size();
            int i4 = ColorUtils;
            if (size > i4) {
                Set<Map.Entry<Long, String>> setEntrySet = this.ColorUtilsCompanion.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "");
                List<Map.Entry> listTake = CollectionsKt.take(CollectionsKt.sortedWith(setEntrySet, new Comparator() { // from class: br.com.xpinc.mobile.commons.analytics.LogAnalytics$logEvent$$inlined$sortedBy$1
                    private static int $IsEnabledMessage = 1;
                    private static int $IsEnabledMessageCompanion;

                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        int i5 = 2 % 2;
                        int i6 = $IsEnabledMessageCompanion + 45;
                        $IsEnabledMessage = i6 % 128;
                        int i7 = i6 % 2;
                        int iCompareValues = ComparisonsKt.compareValues((Long) ((Map.Entry) t).getKey(), (Long) ((Map.Entry) t2).getKey());
                        int i8 = $IsEnabledMessage + 73;
                        $IsEnabledMessageCompanion = i8 % 128;
                        if (i8 % 2 == 0) {
                            return iCompareValues;
                        }
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                }), i4);
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listTake, 10)), 16));
                for (Map.Entry entry : listTake) {
                    Pair pair = TuplesKt.to(entry.getKey(), entry.getValue());
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    int i5 = WakelockPlusApi + 75;
                    Messages_gKt = i5 % 128;
                    int i6 = i5 % 2;
                }
                this.ColorUtilsCompanion.clear();
                this.ColorUtilsCompanion.putAll(linkedHashMap);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080D¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/LogAnalytics$Companion;", "", "<init>", "()V", "", "ColorUtils", "I"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = true;
    }

    static {
        int i = IsEnabledMessage + 15;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            int i2 = 83 / 0;
        }
    }
}
