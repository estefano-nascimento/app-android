package br.com.xp.main.v2.main.domain.data;

import br.com.xp.main.R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\nj\u0002\b\rj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\fj\u0002\b\tj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016"}, d2 = {"Lbr/com/xp/main/v2/main/domain/data/NavigationSection;", "", "", "p0", "p1", "<init>", "(Ljava/lang/String;III)V", "ArtificialStackFrames", "I", "ColorUtils", "()I", "WakelockPlusApiCodec", "FlutterError", "IsEnabledMessageCompanion", "Companion", "IsEnabledMessage", "ColorUtilsCompanion", "WakelockPlusApi", "Messages_gKt", "WakelockPlusApiCompanion", "WakelockPlusApiCompanioncodec2", "ToggleMessageCompanion", "ToggleMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavigationSection {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int CoroutineDebuggingKt = 0;
    private static int ICustomTabsCallback = 0;
    private static final /* synthetic */ NavigationSection[] WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static final /* synthetic */ EnumEntries WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static int _BOUNDARY = 1;
    private static int _CREATION = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;
    public static final NavigationSection IsEnabledMessageCompanion = new NavigationSection("HOME", 0, 0, R.id.IsEnabledMessageCompanion);
    public static final NavigationSection IsEnabledMessage = new NavigationSection("INVESTMENT", 1, 1, R.id.ColorUtilsCompanion);
    public static final NavigationSection ColorUtilsCompanion = new NavigationSection("ACCOUNT", 2, 2, R.id.IsEnabledMessage);
    public static final NavigationSection FlutterError = new NavigationSection("CARD", 3, 3, R.id.WakelockPlusApiCompanionExternalSyntheticLambda0);
    public static final NavigationSection ColorUtils = new NavigationSection("EXCHANGE", 4, 4, R.id.ToggleMessageCompanion);
    public static final NavigationSection WakelockPlusApi = new NavigationSection("PRODUCTS", 5, 7, R.id.ArtificialStackFrames);
    public static final NavigationSection Messages_gKt = new NavigationSection("MENU", 6, 8, R.id.WakelockPlusApi);
    public static final NavigationSection WakelockPlusApiCompanion = new NavigationSection("STOCKS_HOME", 7, 9, R.id.ToggleMessageCompanion);
    public static final NavigationSection WakelockPlusApiCompanioncodec2 = new NavigationSection("STOCKS_WATCHLIST", 8, 10, R.id.WakelockPlusApiCompanioncodec2);
    public static final NavigationSection ToggleMessageCompanion = new NavigationSection("STOCKS_POSITION", 9, 11, R.id.WakelockPlusApiCompanionExternalSyntheticLambda1);
    public static final NavigationSection ToggleMessage = new NavigationSection("STOCKS_ORDER_HISTORY", 10, 12, R.id.Messages_gKt);

    private NavigationSection(String str, int i, int i2, int i3) {
        this.ColorUtils = i2;
        this.IsEnabledMessageCompanion = i3;
    }

    static {
        NavigationSection[] navigationSectionArrIsEnabledMessage = IsEnabledMessage();
        WakelockPlusApiCompanionExternalSyntheticLambda0 = navigationSectionArrIsEnabledMessage;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = EnumEntriesKt.enumEntries(navigationSectionArrIsEnabledMessage);
        INSTANCE = new Companion(null);
        int i = CoroutineDebuggingKt + 109;
        _BOUNDARY = i % 128;
        if (i % 2 == 0) {
            int i2 = 78 / 0;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/main/v2/main/domain/data/NavigationSection$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xp/main/v2/main/domain/data/NavigationSection;", "ColorUtilsCompanion", "(Ljava/lang/Integer;)Lbr/com/xp/main/v2/main/domain/data/NavigationSection;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x0072, code lost:
        
            if (r5.intValue() == r1) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0079, code lost:
        
            if (r5.intValue() == r1) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x0125, code lost:
        
            if (r5.intValue() == r1) goto L77;
         */
        /* JADX WARN: Code restructure failed: missing block: B:76:0x012c, code lost:
        
            if (r5.intValue() == r1) goto L77;
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:?, code lost:
        
            return br.com.xp.main.v2.main.domain.data.NavigationSection.ColorUtils;
         */
        /* JADX WARN: Code restructure failed: missing block: B:89:?, code lost:
        
            return br.com.xp.main.v2.main.domain.data.NavigationSection.ToggleMessage;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static br.com.xp.main.v2.main.domain.data.NavigationSection ColorUtilsCompanion(java.lang.Integer r5) {
            /*
                Method dump skipped, instruction units count: 308
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.main.v2.main.domain.data.NavigationSection.Companion.ColorUtilsCompanion(java.lang.Integer):br.com.xp.main.v2.main.domain.data.NavigationSection");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static NavigationSection valueOf(String str) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 69;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        NavigationSection navigationSection = (NavigationSection) Enum.valueOf(NavigationSection.class, str);
        int i4 = ICustomTabsCallback + 21;
        _CREATION = i4 % 128;
        if (i4 % 2 != 0) {
            return navigationSection;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static NavigationSection[] values() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 73;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        NavigationSection[] navigationSectionArr = (NavigationSection[]) WakelockPlusApiCompanionExternalSyntheticLambda0.clone();
        int i4 = ICustomTabsCallback + 91;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return navigationSectionArr;
    }

    public final int FlutterError() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 123;
        _CREATION = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion;
        }
        throw null;
    }

    public final int ColorUtils() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 3;
        int i3 = i2 % 128;
        _CREATION = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.ColorUtils;
        int i5 = i3 + 71;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    private static final /* synthetic */ NavigationSection[] IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 61;
        int i3 = i2 % 128;
        _CREATION = i3;
        int i4 = i2 % 2;
        NavigationSection[] navigationSectionArr = {IsEnabledMessageCompanion, IsEnabledMessage, ColorUtilsCompanion, FlutterError, ColorUtils, WakelockPlusApi, Messages_gKt, WakelockPlusApiCompanion, WakelockPlusApiCompanioncodec2, ToggleMessageCompanion, ToggleMessage};
        int i5 = i3 + 97;
        ICustomTabsCallback = i5 % 128;
        int i6 = i5 % 2;
        return navigationSectionArr;
    }
}
