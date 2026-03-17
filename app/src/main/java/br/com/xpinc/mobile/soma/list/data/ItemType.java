package br.com.xpinc.mobile.soma.list.data;

import com.samsung.android.sdk.samsungpay.v2.card.Card;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/data/ItemType;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "ColorUtilsCompanion", "FlutterError", "IsEnabledMessage", "WakelockPlusApi", "IsEnabledMessageCompanion", "ColorUtils", "WakelockPlusApiCompanion", "Messages_gKt", "ToggleMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ItemType {
    private static final /* synthetic */ ItemType[] ArtificialStackFrames;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final /* synthetic */ EnumEntries ToggleMessage;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    public static final ItemType ColorUtilsCompanion = new ItemType(Card.CARD_TYPE_DEBIT, 0);
    public static final ItemType FlutterError = new ItemType(Card.CARD_TYPE_CREDIT, 1);
    public static final ItemType IsEnabledMessage = new ItemType("CANCELED", 2);
    public static final ItemType WakelockPlusApi = new ItemType("DENIED", 3);
    public static final ItemType IsEnabledMessageCompanion = new ItemType("CARDBLOCKED", 4);
    public static final ItemType ColorUtils = new ItemType("CARDUNBLOCKED", 5);
    public static final ItemType WakelockPlusApiCompanion = new ItemType("INVOICECLOSED", 6);
    public static final ItemType Messages_gKt = new ItemType(Card.CARD_TYPE_CREDIT_DEBIT, 7);
    public static final ItemType ToggleMessageCompanion = new ItemType("UNKNOWN", 8);

    private ItemType(String str, int i) {
    }

    static {
        ItemType[] itemTypeArrColorUtils = ColorUtils();
        ArtificialStackFrames = itemTypeArrColorUtils;
        ToggleMessage = EnumEntriesKt.enumEntries(itemTypeArrColorUtils);
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanioncodec2 + 55;
        WakelockPlusApiCodec = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/data/ItemType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/mobile/soma/list/data/ItemType;", "IsEnabledMessage", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/soma/list/data/ItemType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        public static ItemType IsEnabledMessage(String p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            for (ItemType itemType : ItemType.values()) {
                int i2 = ColorUtilsCompanion + 87;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                if (Intrinsics.areEqual(itemType.name(), p0)) {
                    return itemType;
                }
            }
            ItemType itemType2 = ItemType.ToggleMessageCompanion;
            int i4 = FlutterError + 75;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return itemType2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static ItemType valueOf(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return (ItemType) Enum.valueOf(ItemType.class, str);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static ItemType[] values() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        ItemType[] itemTypeArr = (ItemType[]) ArtificialStackFrames.clone();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 != 0) {
            return itemTypeArr;
        }
        throw null;
    }

    private static final /* synthetic */ ItemType[] ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 99;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        ItemType[] itemTypeArr = {ColorUtilsCompanion, FlutterError, IsEnabledMessage, WakelockPlusApi, IsEnabledMessageCompanion, ColorUtils, WakelockPlusApiCompanion, Messages_gKt, ToggleMessageCompanion};
        int i5 = i3 + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return itemTypeArr;
    }
}
