package br.com.xpinc.finance.logger.model;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001b\u001cB%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ2\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/logger/model/FinanceEventDataDog;", "Lbr/com/xpinc/finance/logger/model/IFinanceEvent;", "", "message", "", "", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Ljava/util/Map;)Lbr/com/xpinc/finance/logger/model/FinanceEventDataDog;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getMessage", "Ljava/util/Map;", "getEntries", "Companion", "Builder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FinanceEventDataDog implements IFinanceEvent {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError;
    private static int IsEnabledMessage;
    private final Map<String, Object> entries;
    private final String message;

    public FinanceEventDataDog(String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "");
        this.message = str;
        this.entries = map;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/logger/model/FinanceEventDataDog$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u0007\u001a\u00020\b2*\u0010\u0007\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00050\u0004\"\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0004\b\u0007\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00138\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014"}, d2 = {"Lbr/com/xpinc/finance/logger/model/FinanceEventDataDog$Builder;", "", "<init>", "()V", "", "Lkotlin/Pair;", "", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "([Lkotlin/Pair;)V", "Lbr/com/xpinc/finance/logger/model/FinanceEventDataDog;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lbr/com/xpinc/finance/logger/model/FinanceEventDataDog;", "message", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "", "Ljava/util/Map;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        private Map<String, Object> entries = new LinkedHashMap();
        private String message;

        public final void entries(Pair<String, ? extends Object>... entries) {
            int length;
            int i;
            int i2 = 2 % 2;
            int i3 = ColorUtils + 39;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                Intrinsics.checkNotNullParameter(entries, "");
                length = entries.length;
                i = 1;
            } else {
                Intrinsics.checkNotNullParameter(entries, "");
                length = entries.length;
                i = 0;
            }
            int i4 = ColorUtils + 105;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            while (i < length) {
                int i6 = ColorUtils + 45;
                FlutterError = i6 % 128;
                if (i6 % 2 == 0) {
                    Pair<String, ? extends Object> pair = entries[i];
                    this.entries.put(pair.component1(), pair.component2());
                    i += 58;
                } else {
                    Pair<String, ? extends Object> pair2 = entries[i];
                    this.entries.put(pair2.component1(), pair2.component2());
                    i++;
                }
            }
        }

        public final FinanceEventDataDog build() {
            int i = 2 % 2;
            FinanceEventDataDog financeEventDataDog = new FinanceEventDataDog(this.message, this.entries);
            int i2 = ColorUtils + 21;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return financeEventDataDog;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final void setMessage(String str) {
            int i = 2 % 2;
            int i2 = ColorUtils + 101;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            this.message = str;
            if (i3 == 0) {
                int i4 = 76 / 0;
            }
        }

        public final String getMessage() {
            int i = 2 % 2;
            int i2 = FlutterError + 79;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return this.message;
            }
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.message;
        Map<String, Object> map = this.entries;
        StringBuilder sb = new StringBuilder("FinanceEventDataDog(message=");
        sb.append(str);
        sb.append(", entries=");
        sb.append(map);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.message;
        if (str == null) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 89;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 83;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (iHashCode * 31) + this.entries.hashCode();
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.message;
        int i4 = i3 + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Map<String, Object> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Map<String, Object> map = this.entries;
        int i4 = i2 + 87;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return map;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 41;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinanceEventDataDog)) {
            int i5 = i2 + 115;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        FinanceEventDataDog financeEventDataDog = (FinanceEventDataDog) other;
        if (Intrinsics.areEqual(this.message, financeEventDataDog.message)) {
            return Intrinsics.areEqual(this.entries, financeEventDataDog.entries);
        }
        int i7 = ColorUtils + 41;
        IsEnabledMessage = i7 % 128;
        return i7 % 2 != 0;
    }

    public final FinanceEventDataDog copy(String message, Map<String, ? extends Object> entries) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(entries, "");
        FinanceEventDataDog financeEventDataDog = new FinanceEventDataDog(message, entries);
        int i2 = ColorUtils + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return financeEventDataDog;
    }

    public final Map<String, Object> component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Map<String, Object> map = this.entries;
        int i5 = i3 + 1;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return map;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.message;
        int i4 = i3 + 47;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 43 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FinanceEventDataDog copy$default(FinanceEventDataDog financeEventDataDog, String str, Map map, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            str = financeEventDataDog.message;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 31;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            map = financeEventDataDog.entries;
            if (i6 != 0) {
                int i7 = 72 / 0;
            }
        }
        return financeEventDataDog.copy(str, map);
    }

    static {
        int i = FlutterError + 61;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
