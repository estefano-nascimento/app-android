package br.com.xpinc.stock.dynamic.domain;

import br.com.xpinc.stock.dynamic.data.model.CardVO;
import br.com.xpinc.stock.dynamic.data.model.OptionFilterVO;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0086\u0001\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001cB?\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b\u0015j\u0002\b\u000ej\u0002\b\u0017j\u0002\b\u0010j\u0002\b\u0013"}, d2 = {"Lbr/com/xpinc/stock/dynamic/domain/DynamicComponent;", "", "", "p0", "", "p1", "p2", "p3", "Lkotlin/reflect/KClass;", "p4", "<init>", "(Ljava/lang/String;ILjava/lang/String;IILjava/lang/Integer;Lkotlin/reflect/KClass;)V", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Ljava/lang/String;", "ColorUtilsCompanion", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "ICustomTabsCallbackDefault", "I", "IsEnabledMessage", "()I", "FlutterError", "ICustomTabsCallback", "ColorUtils", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Ljava/lang/Integer;", "CoroutineDebuggingKt", "Lkotlin/reflect/KClass;", "Companion", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "ToggleMessage", "WakelockPlusApi", "ArtificialStackFrames", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DynamicComponent extends Enum<DynamicComponent> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int ICustomTabsCallbackStub = 1;
    private static int ICustomTabsService = 0;
    private static final /* synthetic */ DynamicComponent[] WakelockPlusApiCodec;
    private static final /* synthetic */ EnumEntries WakelockPlusApiCompanioncodec2;
    private static int _BOUNDARY = 0;
    private static int _CREATION = 1;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final KClass<?> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final Integer IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;
    public static final DynamicComponent WakelockPlusApiCompanion = new DynamicComponent("UNDERLINEBUTTON", 0, "UnderlineButton", 44, 0, null, Reflection.getOrCreateKotlinClass(String.class), 12, null);
    public static final DynamicComponent ToggleMessageCompanion = new DynamicComponent("OPTIONFILTER", 1, "OptionFilter", 57, 0, null, Reflection.getOrCreateKotlinClass(OptionFilterVO.class), 12, null);
    public static final DynamicComponent ToggleMessage = new DynamicComponent("SELECTABLETEXTVIEW", 2, "SelectableTextView", 60, 0, null, Reflection.getOrCreateKotlinClass(OptionFilterVO.class), 12, null);
    public static final DynamicComponent WakelockPlusApi = new DynamicComponent("OPTIONPREVIEWWITHBUTTON", 3, "OptionPreviewWithButton", 79, 0, null, null, 28, null);
    public static final DynamicComponent ArtificialStackFrames = new DynamicComponent("WATCHLISTEMPTYSTATE", 4, "WatchListEmptyState", 80, 0, null, null, 28, null);
    public static final DynamicComponent Messages_gKt = new DynamicComponent("SIMPLELINEARHORIZONTAL", 5, "SimpleLinearHorizontal", 81, 0, null, null, 28, null);
    public static final DynamicComponent FlutterError = new DynamicComponent("INSIGHTHEADER", 6, "InsightHeader", 82, 0, null, null, 28, null);
    public static final DynamicComponent ColorUtilsCompanion = new DynamicComponent("INSIGHTITEM", 7, "InsightItem", 83, 0, null, null, 28, null);
    public static final DynamicComponent ColorUtils = new DynamicComponent("INSIGHTICONITEM", 8, "InsightIconItem", 84, 0, null, null, 28, null);
    public static final DynamicComponent IsEnabledMessageCompanion = new DynamicComponent("ASSETCARD", 9, "AssetCard", 92, 0, null, Reflection.getOrCreateKotlinClass(CardVO.class), 12, null);
    public static final DynamicComponent IsEnabledMessage = new DynamicComponent("BOOKTRADINGITEM", 10, "BookTradingItem", 109, 0, null, null, 28, null);

    private DynamicComponent(String str, int i, String str2, int i2, int i3, Integer num, KClass kClass) {
        super(str, i);
        this.IsEnabledMessageCompanion = str2;
        this.FlutterError = i2;
        this.ColorUtils = i3;
        this.IsEnabledMessage = num;
        this.ColorUtilsCompanion = kClass;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* synthetic */ DynamicComponent(String str, int i, String str2, int i2, int i3, Integer num, KClass kClass, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        int i5;
        Integer num2;
        KClass kClass2;
        KClass orCreateKotlinClass;
        if ((i4 & 4) != 0) {
            int i6 = _CREATION + 107;
            _BOUNDARY = i6 % 128;
            int i7 = 2 % 2;
            i5 = i6 % 2 != 0 ? 1 : 0;
        } else {
            i5 = i3;
        }
        if ((i4 & 8) != 0) {
            int i8 = _CREATION + 111;
            _BOUNDARY = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 5 % 2;
            } else {
                int i10 = 2 % 2;
            }
            num2 = null;
        } else {
            num2 = num;
        }
        if ((i4 & 16) != 0) {
            int i11 = _BOUNDARY + 117;
            _CREATION = i11 % 128;
            if (i11 % 2 == 0) {
                orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                int i12 = 53 / 0;
            } else {
                orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
            }
            kClass2 = orCreateKotlinClass;
        } else {
            kClass2 = kClass;
        }
        this(str, i, str2, i2, i5, num2, kClass2);
    }

    static {
        DynamicComponent[] dynamicComponentArrIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        WakelockPlusApiCodec = dynamicComponentArrIsEnabledMessageCompanion;
        WakelockPlusApiCompanioncodec2 = EnumEntriesKt.enumEntries(dynamicComponentArrIsEnabledMessageCompanion);
        INSTANCE = new Companion(null);
        int i = ICustomTabsCallbackStub + 59;
        ICustomTabsService = i % 128;
        int i2 = i % 2;
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/dynamic/domain/DynamicComponent$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/stock/dynamic/domain/DynamicComponent;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/stock/dynamic/domain/DynamicComponent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static DynamicComponent ColorUtilsCompanion(String p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 123;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            DynamicComponent dynamicComponentValueOf = null;
            if (p0 != null) {
                int i5 = i3 + 43;
                ColorUtils = i5 % 128;
                try {
                    if (i5 % 2 != 0) {
                        String upperCase = p0.toUpperCase();
                        Intrinsics.checkNotNullExpressionValue(upperCase, "");
                        int i6 = 91 / 0;
                        dynamicComponentValueOf = DynamicComponent.valueOf(upperCase);
                    } else {
                        String upperCase2 = p0.toUpperCase();
                        Intrinsics.checkNotNullExpressionValue(upperCase2, "");
                        dynamicComponentValueOf = DynamicComponent.valueOf(upperCase2);
                    }
                } catch (Exception unused) {
                }
            }
            int i7 = IsEnabledMessage + 25;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return dynamicComponentValueOf;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static DynamicComponent valueOf(String str) {
        int i = 2 % 2;
        int i2 = _CREATION + 115;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        DynamicComponent dynamicComponent = (DynamicComponent) Enum.valueOf(DynamicComponent.class, str);
        int i4 = _BOUNDARY + 85;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return dynamicComponent;
    }

    public static DynamicComponent[] values() {
        int i = 2 % 2;
        int i2 = _CREATION + 121;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        DynamicComponent[] dynamicComponentArr = (DynamicComponent[]) WakelockPlusApiCodec.clone();
        int i4 = _BOUNDARY + 35;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
        return dynamicComponentArr;
    }

    public final int IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = _CREATION + 75;
        int i3 = i2 % 128;
        _BOUNDARY = i3;
        int i4 = i2 % 2;
        int i5 = this.FlutterError;
        int i6 = i3 + 67;
        _CREATION = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = _CREATION;
        int i3 = i2 + 87;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        String str = this.IsEnabledMessageCompanion;
        int i5 = i2 + 83;
        _BOUNDARY = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    private static final /* synthetic */ DynamicComponent[] IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = _CREATION;
        int i3 = i2 + 103;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        DynamicComponent[] dynamicComponentArr = {WakelockPlusApiCompanion, ToggleMessageCompanion, ToggleMessage, WakelockPlusApi, ArtificialStackFrames, Messages_gKt, FlutterError, ColorUtilsCompanion, ColorUtils, IsEnabledMessageCompanion, IsEnabledMessage};
        int i5 = i2 + 109;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
        return dynamicComponentArr;
    }
}
