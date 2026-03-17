package br.com.xpinc.global.customeradditionalquestions.features.domain.model;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/HierarchyState;", "", "<init>", "(Ljava/lang/String;I)V", "Normal", "Full", CoreConstants.Wrapper.Name.NONE}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HierarchyState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HierarchyState[] $VALUES;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    public static final HierarchyState Normal = new HierarchyState("Normal", 0);
    public static final HierarchyState Full = new HierarchyState("Full", 1);
    public static final HierarchyState None = new HierarchyState(CoreConstants.Wrapper.Name.NONE, 2);

    private HierarchyState(String str, int i) {
    }

    static {
        HierarchyState[] hierarchyStateArr$values = $values();
        $VALUES = hierarchyStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(hierarchyStateArr$values);
        int i = IsEnabledMessage + 87;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    public static HierarchyState valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        HierarchyState hierarchyState = (HierarchyState) Enum.valueOf(HierarchyState.class, str);
        int i3 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return hierarchyState;
        }
        obj.hashCode();
        throw null;
    }

    public static HierarchyState[] values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        HierarchyState[] hierarchyStateArr = (HierarchyState[]) $VALUES.clone();
        int i3 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return hierarchyStateArr;
        }
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<HierarchyState> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 73;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        EnumEntries<HierarchyState> enumEntries = $ENTRIES;
        int i5 = i2 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return enumEntries;
    }

    private static final /* synthetic */ HierarchyState[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 87;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        HierarchyState[] hierarchyStateArr = {Normal, Full, None};
        int i5 = i2 + 121;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return hierarchyStateArr;
    }
}
