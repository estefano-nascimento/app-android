package br.com.xpinc.acquisition.components.model.vo;

import br.com.xp.push.summary.domain.model.PendingItemContent;
import com.dynatrace.android.agent.Global;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDocumentViewType;", "", "", "type", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "Companion", "PDF", "HTML", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionDocumentViewType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AcquisitionDocumentViewType[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String type;
    public static final AcquisitionDocumentViewType PDF = new AcquisitionDocumentViewType("PDF", 0, PendingItemContent.TYPE_PDF);
    public static final AcquisitionDocumentViewType HTML = new AcquisitionDocumentViewType("HTML", 1, PendingItemContent.TYPE_HTML);
    public static final AcquisitionDocumentViewType UNKNOWN = new AcquisitionDocumentViewType("UNKNOWN", 2, Global.UNKNOWN);

    private AcquisitionDocumentViewType(String str, int i, String str2) {
        this.type = str2;
    }

    static {
        AcquisitionDocumentViewType[] acquisitionDocumentViewTypeArr$values = $values();
        $VALUES = acquisitionDocumentViewTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(acquisitionDocumentViewTypeArr$values);
        INSTANCE = new Companion(null);
        int i = IsEnabledMessage + 3;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDocumentViewType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDocumentViewType;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDocumentViewType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
        
            if (r4 != null) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
        
            return br.com.xpinc.acquisition.components.model.vo.AcquisitionDocumentViewType.UNKNOWN;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:?, code lost:
        
            return r4;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static br.com.xpinc.acquisition.components.model.vo.AcquisitionDocumentViewType ColorUtilsCompanion(java.lang.String r7) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.acquisition.components.model.vo.AcquisitionDocumentViewType.Companion.IsEnabledMessageCompanion
                int r1 = r1 + 45
                int r2 = r1 % 128
                br.com.xpinc.acquisition.components.model.vo.AcquisitionDocumentViewType.Companion.IsEnabledMessage = r2
                int r1 = r1 % r0
                java.lang.String r1 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
                br.com.xpinc.acquisition.components.model.vo.AcquisitionDocumentViewType[] r1 = br.com.xpinc.acquisition.components.model.vo.AcquisitionDocumentViewType.values()
                int r2 = r1.length
                int r3 = br.com.xpinc.acquisition.components.model.vo.AcquisitionDocumentViewType.Companion.IsEnabledMessageCompanion
                int r3 = r3 + 81
                int r4 = r3 % 128
                br.com.xpinc.acquisition.components.model.vo.AcquisitionDocumentViewType.Companion.IsEnabledMessage = r4
                int r3 = r3 % r0
                r3 = 0
            L20:
                r4 = 0
                if (r3 >= r2) goto L40
                r5 = r1[r3]
                java.lang.String r6 = r5.getType()
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
                if (r6 == 0) goto L3d
                int r7 = br.com.xpinc.acquisition.components.model.vo.AcquisitionDocumentViewType.Companion.IsEnabledMessage
                int r7 = r7 + 43
                int r1 = r7 % 128
                br.com.xpinc.acquisition.components.model.vo.AcquisitionDocumentViewType.Companion.IsEnabledMessageCompanion = r1
                int r7 = r7 % r0
                if (r7 == 0) goto L3c
                r4 = r5
                goto L40
            L3c:
                throw r4
            L3d:
                int r3 = r3 + 1
                goto L20
            L40:
                if (r4 != 0) goto L44
                br.com.xpinc.acquisition.components.model.vo.AcquisitionDocumentViewType r4 = br.com.xpinc.acquisition.components.model.vo.AcquisitionDocumentViewType.UNKNOWN
            L44:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.model.vo.AcquisitionDocumentViewType.Companion.ColorUtilsCompanion(java.lang.String):br.com.xpinc.acquisition.components.model.vo.AcquisitionDocumentViewType");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static AcquisitionDocumentViewType valueOf(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionDocumentViewType acquisitionDocumentViewType = (AcquisitionDocumentViewType) Enum.valueOf(AcquisitionDocumentViewType.class, str);
        int i4 = IsEnabledMessageCompanion + 35;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionDocumentViewType;
    }

    public static AcquisitionDocumentViewType[] values() {
        AcquisitionDocumentViewType[] acquisitionDocumentViewTypeArr;
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            acquisitionDocumentViewTypeArr = (AcquisitionDocumentViewType[]) $VALUES.clone();
            int i3 = 73 / 0;
        } else {
            acquisitionDocumentViewTypeArr = (AcquisitionDocumentViewType[]) $VALUES.clone();
        }
        int i4 = ColorUtils + 23;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionDocumentViewTypeArr;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static EnumEntries<AcquisitionDocumentViewType> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 113;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<AcquisitionDocumentViewType> enumEntries = $ENTRIES;
        int i5 = i2 + 111;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ AcquisitionDocumentViewType[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionDocumentViewType[] acquisitionDocumentViewTypeArr = {PDF, HTML, UNKNOWN};
        int i5 = i3 + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionDocumentViewTypeArr;
        }
        throw null;
    }
}
