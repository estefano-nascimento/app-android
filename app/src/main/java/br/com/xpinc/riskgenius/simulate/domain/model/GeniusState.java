package br.com.xpinc.riskgenius.simulate.domain.model;

import com.dynatrace.android.agent.Global;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/domain/model/GeniusState;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "Companion", "OK", "POLICY_LIMIT_EXCEEDED", "MISMATCH_SHOULD_SIGN_TERM", "MISMATCH_NO_TERM_NEEDED", "NO_SUITABILITY_WITHOUT_BILLET_VALUE", "NO_SUITABILITY_WITH_BILLET_VALUE", "OFFLINE_AGRESSIVE", "OFFLINE_MODERATE", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeniusState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GeniusState[] $VALUES;
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String value;
    public static final GeniusState OK = new GeniusState("OK", 0, "Ok");
    public static final GeniusState POLICY_LIMIT_EXCEEDED = new GeniusState("POLICY_LIMIT_EXCEEDED", 1, "PolicyLimitExceeded");
    public static final GeniusState MISMATCH_SHOULD_SIGN_TERM = new GeniusState("MISMATCH_SHOULD_SIGN_TERM", 2, "ProfileMismatch_ShouldSignTerm");
    public static final GeniusState MISMATCH_NO_TERM_NEEDED = new GeniusState("MISMATCH_NO_TERM_NEEDED", 3, "ProfileMismatch_NoTermNeeded");
    public static final GeniusState NO_SUITABILITY_WITHOUT_BILLET_VALUE = new GeniusState("NO_SUITABILITY_WITHOUT_BILLET_VALUE", 4, "NoSuitability_NoBilletValue");
    public static final GeniusState NO_SUITABILITY_WITH_BILLET_VALUE = new GeniusState("NO_SUITABILITY_WITH_BILLET_VALUE", 5, "NoSuitability_WithBilletValue");
    public static final GeniusState OFFLINE_AGRESSIVE = new GeniusState("OFFLINE_AGRESSIVE", 6, "Agressive_Offline");
    public static final GeniusState OFFLINE_MODERATE = new GeniusState("OFFLINE_MODERATE", 7, "Moderate_Offline");
    public static final GeniusState UNKNOWN = new GeniusState("UNKNOWN", 8, Global.UNKNOWN);

    private GeniusState(String str, int i, String str2) {
        this.value = str2;
    }

    static {
        GeniusState[] geniusStateArr$values = $values();
        $VALUES = geniusStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(geniusStateArr$values);
        INSTANCE = new Companion(null);
        int i = IsEnabledMessage + 89;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/domain/model/GeniusState$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/riskgenius/simulate/domain/model/GeniusState;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/riskgenius/simulate/domain/model/GeniusState;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0044, code lost:
        
            if (r5 != null) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
        
            r5 = br.com.xpinc.riskgenius.simulate.domain.model.GeniusState.UNKNOWN;
            r8 = br.com.xpinc.riskgenius.simulate.domain.model.GeniusState.Companion.IsEnabledMessageCompanion + 39;
            br.com.xpinc.riskgenius.simulate.domain.model.GeniusState.Companion.ColorUtilsCompanion = r8 % 128;
            r8 = r8 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
        
            return r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:?, code lost:
        
            return r5;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static br.com.xpinc.riskgenius.simulate.domain.model.GeniusState ColorUtilsCompanion(java.lang.String r8) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.riskgenius.simulate.domain.model.GeniusState.Companion.IsEnabledMessageCompanion
                int r1 = r1 + 3
                int r2 = r1 % 128
                br.com.xpinc.riskgenius.simulate.domain.model.GeniusState.Companion.ColorUtilsCompanion = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                r3 = 1
                if (r1 != 0) goto L1b
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r2)
                br.com.xpinc.riskgenius.simulate.domain.model.GeniusState[] r1 = br.com.xpinc.riskgenius.simulate.domain.model.GeniusState.values()
                int r2 = r1.length
                r4 = r3
                goto L24
            L1b:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r2)
                br.com.xpinc.riskgenius.simulate.domain.model.GeniusState[] r1 = br.com.xpinc.riskgenius.simulate.domain.model.GeniusState.values()
                int r2 = r1.length
                r4 = 0
            L24:
                r5 = 0
                if (r4 >= r2) goto L44
                r6 = r1[r4]
                java.lang.String r7 = r6.getValue()
                boolean r7 = kotlin.text.StringsKt.equals(r7, r8, r3)
                if (r7 == 0) goto L41
                int r8 = br.com.xpinc.riskgenius.simulate.domain.model.GeniusState.Companion.IsEnabledMessageCompanion
                int r8 = r8 + 29
                int r1 = r8 % 128
                br.com.xpinc.riskgenius.simulate.domain.model.GeniusState.Companion.ColorUtilsCompanion = r1
                int r8 = r8 % r0
                if (r8 == 0) goto L40
                r5 = r6
                goto L44
            L40:
                throw r5
            L41:
                int r4 = r4 + 1
                goto L24
            L44:
                if (r5 != 0) goto L51
                br.com.xpinc.riskgenius.simulate.domain.model.GeniusState r5 = br.com.xpinc.riskgenius.simulate.domain.model.GeniusState.UNKNOWN
                int r8 = br.com.xpinc.riskgenius.simulate.domain.model.GeniusState.Companion.IsEnabledMessageCompanion
                int r8 = r8 + 39
                int r1 = r8 % 128
                br.com.xpinc.riskgenius.simulate.domain.model.GeniusState.Companion.ColorUtilsCompanion = r1
                int r8 = r8 % r0
            L51:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.riskgenius.simulate.domain.model.GeniusState.Companion.ColorUtilsCompanion(java.lang.String):br.com.xpinc.riskgenius.simulate.domain.model.GeniusState");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static GeniusState valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        GeniusState geniusState = (GeniusState) Enum.valueOf(GeniusState.class, str);
        int i3 = FlutterError + 83;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return geniusState;
    }

    public static GeniusState[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return (GeniusState[]) $VALUES.clone();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getValue() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.value;
            int i4 = 27 / 0;
        } else {
            str = this.value;
        }
        int i5 = i3 + 95;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 41 / 0;
        }
        return str;
    }

    public static EnumEntries<GeniusState> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return $ENTRIES;
        }
        throw null;
    }

    private static final /* synthetic */ GeniusState[] $values() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 55;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        GeniusState[] geniusStateArr = {OK, POLICY_LIMIT_EXCEEDED, MISMATCH_SHOULD_SIGN_TERM, MISMATCH_NO_TERM_NEEDED, NO_SUITABILITY_WITHOUT_BILLET_VALUE, NO_SUITABILITY_WITH_BILLET_VALUE, OFFLINE_AGRESSIVE, OFFLINE_MODERATE, UNKNOWN};
        int i5 = i2 + 63;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return geniusStateArr;
    }
}
