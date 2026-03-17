package br.com.xpinc.mobile.filters.category.bottomsheets;

import br.com.xpinc.mobile.filters.category.SomaXpCategoryFilterVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aBa\u0012\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00050\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR0\u0010\u0014\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00050\u00028\u0006@\u0007X\u0086\u000e¢\u0006\f\n\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R0\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00050\u00028\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0011\"\u0004\b\u0014\u0010\u0013R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0016\"\u0004\b\u0015\u0010\u0017R$\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u0018\"\u0004\b\u0010\u0010\u0019"}, d2 = {"Lbr/com/xpinc/mobile/filters/category/bottomsheets/SomaXpFilterBottomSheetBuilder;", "", "Lkotlin/Function1;", "", "Lbr/com/xpinc/mobile/filters/category/SomaXpCategoryFilterVO;", "", "p0", "p1", "", "p2", "p3", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/lang/Integer;Ljava/util/List;)V", "Lbr/com/xpinc/mobile/filters/category/bottomsheets/SomaXpFilterBottomSheet;", "ColorUtilsCompanion", "()Lbr/com/xpinc/mobile/filters/category/bottomsheets/SomaXpFilterBottomSheet;", "IsEnabledMessage", "Lkotlin/jvm/functions/Function1;", "FlutterError", "(Lkotlin/jvm/functions/Function1;)V", "IsEnabledMessageCompanion", "ColorUtils", "Ljava/lang/Integer;", "(Ljava/lang/Integer;)V", "Ljava/util/List;", "(Ljava/util/List;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpFilterBottomSheetBuilder {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private List<SomaXpCategoryFilterVO> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Integer ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Function1<? super List<SomaXpCategoryFilterVO>, Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Function1<? super List<SomaXpCategoryFilterVO>, Unit> ColorUtils;

    private SomaXpFilterBottomSheetBuilder(Function1<? super List<SomaXpCategoryFilterVO>, Unit> function1, Function1<? super List<SomaXpCategoryFilterVO>, Unit> function12, Integer num, List<SomaXpCategoryFilterVO> list) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(function12, "");
        this.IsEnabledMessageCompanion = function1;
        this.ColorUtils = function12;
        this.ColorUtilsCompanion = num;
        this.IsEnabledMessage = list;
    }

    public /* synthetic */ SomaXpFilterBottomSheetBuilder(Function1 function1, Function1 function12, Integer num, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            function1 = new Function1() { // from class: br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheetBuilder$$ExternalSyntheticLambda0
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 117;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unitColorUtils = SomaXpFilterBottomSheetBuilder.ColorUtils();
                    int i5 = FlutterError + 41;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    return unitColorUtils;
                }
            };
            int i2 = WakelockPlusApiCompanion + 35;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
        }
        if ((i & 2) != 0) {
            function12 = new Function1() { // from class: br.com.xpinc.mobile.filters.category.bottomsheets.SomaXpFilterBottomSheetBuilder$$ExternalSyntheticLambda1
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 71;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unitFlutterError = SomaXpFilterBottomSheetBuilder.FlutterError();
                    int i7 = FlutterError + 123;
                    IsEnabledMessageCompanion = i7 % 128;
                    if (i7 % 2 != 0) {
                        return unitFlutterError;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            };
            int i4 = WakelockPlusApiCompanion + 27;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 2;
            }
        }
        if ((i & 4) != 0) {
            int i6 = ColorUtils + 19;
            WakelockPlusApiCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 82 / 0;
            }
            int i8 = 2 % 2;
            num = null;
        }
        this(function1, function12, num, (i & 8) != 0 ? null : list);
    }

    private static final Unit IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            int i4 = 8 / 0;
        }
        return unit;
    }

    private static final Unit IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 103;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SomaXpFilterBottomSheet ColorUtilsCompanion() {
        int i = 2 % 2;
        SomaXpFilterBottomSheet somaXpFilterBottomSheet = new SomaXpFilterBottomSheet();
        somaXpFilterBottomSheet.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
        somaXpFilterBottomSheet.IsEnabledMessageCompanion(this.IsEnabledMessage);
        somaXpFilterBottomSheet.ColorUtils(this.IsEnabledMessageCompanion);
        somaXpFilterBottomSheet.IsEnabledMessageCompanion(this.ColorUtils);
        int i2 = WakelockPlusApiCompanion + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return somaXpFilterBottomSheet;
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/filters/category/bottomsheets/SomaXpFilterBottomSheetBuilder$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void IsEnabledMessage(List<SomaXpCategoryFilterVO> list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        this.IsEnabledMessage = list;
        int i5 = i3 + 55;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 3 / 0;
        }
    }

    public final void IsEnabledMessageCompanion(Function1<? super List<SomaXpCategoryFilterVO>, Unit> function1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        this.ColorUtils = function1;
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 89;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void FlutterError(Function1<? super List<SomaXpCategoryFilterVO>, Unit> function1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessageCompanion = function1;
        int i4 = ColorUtils + 107;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void ColorUtils(Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        this.ColorUtilsCompanion = num;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 107;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public SomaXpFilterBottomSheetBuilder() {
        this(null, null, null, null, 15, null);
    }

    static {
        int i = ToggleMessageCompanion + 111;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit FlutterError() {
        Unit unitIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            unitIsEnabledMessage = IsEnabledMessage();
            int i3 = 18 / 0;
        } else {
            unitIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = ColorUtils + 93;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 121;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }
}
