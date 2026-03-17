package br.com.xpinc.finance.activation.termsandcondition.presentation.model;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermAndConditionListElementVOIdentifier;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "TITLE", "CONTENT"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermAndConditionListElementVOIdentifier extends Enum<TermAndConditionListElementVOIdentifier> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TermAndConditionListElementVOIdentifier[] $VALUES;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private static final Map<Integer, TermAndConditionListElementVOIdentifier> map;
    public static final TermAndConditionListElementVOIdentifier TITLE = new TermAndConditionListElementVOIdentifier("TITLE", 0);
    public static final TermAndConditionListElementVOIdentifier CONTENT = new TermAndConditionListElementVOIdentifier("CONTENT", 1);

    private TermAndConditionListElementVOIdentifier(String str, int i) {
        super(str, i);
    }

    static {
        TermAndConditionListElementVOIdentifier[] termAndConditionListElementVOIdentifierArr$values = $values();
        $VALUES = termAndConditionListElementVOIdentifierArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(termAndConditionListElementVOIdentifierArr$values);
        INSTANCE = new Companion(null);
        TermAndConditionListElementVOIdentifier[] termAndConditionListElementVOIdentifierArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(termAndConditionListElementVOIdentifierArrValues.length), 16));
        int i = ColorUtilsCompanion + 121;
        FlutterError = i % 128;
        int i2 = i % 2;
        int i3 = 2 % 2;
        for (TermAndConditionListElementVOIdentifier termAndConditionListElementVOIdentifier : termAndConditionListElementVOIdentifierArrValues) {
            linkedHashMap.put(Integer.valueOf(termAndConditionListElementVOIdentifier.ordinal()), termAndConditionListElementVOIdentifier);
        }
        map = linkedHashMap;
        int i4 = ColorUtilsCompanion + 43;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermAndConditionListElementVOIdentifier$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermAndConditionListElementVOIdentifier;", "IsEnabledMessage", "(I)Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermAndConditionListElementVOIdentifier;", "", "map", "Ljava/util/Map;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static TermAndConditionListElementVOIdentifier IsEnabledMessage(int p0) throws Exception {
            int i = 2 % 2;
            TermAndConditionListElementVOIdentifier termAndConditionListElementVOIdentifier = (TermAndConditionListElementVOIdentifier) TermAndConditionListElementVOIdentifier.access$getMap$cp().get(Integer.valueOf(p0));
            if (termAndConditionListElementVOIdentifier == null) {
                StringBuilder sb = new StringBuilder("You shall not pass! Unknown ");
                sb.append(p0);
                throw new Exception(sb.toString());
            }
            int i2 = IsEnabledMessage + 99;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 71;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 72 / 0;
            }
            return termAndConditionListElementVOIdentifier;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static TermAndConditionListElementVOIdentifier valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TermAndConditionListElementVOIdentifier termAndConditionListElementVOIdentifier = (TermAndConditionListElementVOIdentifier) Enum.valueOf(TermAndConditionListElementVOIdentifier.class, str);
        int i4 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return termAndConditionListElementVOIdentifier;
    }

    public static TermAndConditionListElementVOIdentifier[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        TermAndConditionListElementVOIdentifier[] termAndConditionListElementVOIdentifierArr = (TermAndConditionListElementVOIdentifier[]) $VALUES.clone();
        int i3 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return termAndConditionListElementVOIdentifierArr;
    }

    public static EnumEntries<TermAndConditionListElementVOIdentifier> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        EnumEntries<TermAndConditionListElementVOIdentifier> enumEntries = $ENTRIES;
        int i5 = i3 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return enumEntries;
        }
        throw null;
    }

    public static final /* synthetic */ Map access$getMap$cp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Map<Integer, TermAndConditionListElementVOIdentifier> map2 = map;
        int i5 = i3 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return map2;
    }

    private static final /* synthetic */ TermAndConditionListElementVOIdentifier[] $values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return new TermAndConditionListElementVOIdentifier[]{TITLE, CONTENT};
        }
        TermAndConditionListElementVOIdentifier[] termAndConditionListElementVOIdentifierArr = new TermAndConditionListElementVOIdentifier[5];
        termAndConditionListElementVOIdentifierArr[1] = TITLE;
        termAndConditionListElementVOIdentifierArr[0] = CONTENT;
        return termAndConditionListElementVOIdentifierArr;
    }
}
