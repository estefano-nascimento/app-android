package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.IntrinsicMeasurable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R5\u0010\b\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00048\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR8\u0010\f\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\b\u0010\u000bR8\u0010\n\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\r\u0010\u000bR8\u0010\u000e\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bR8\u0010\r\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\f\u0010\u000bR8\u0010\u0010\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u0011\u0010\u000bR8\u0010\u0012\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0013\u0010\u000bR8\u0010\u0013\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u0012\u0010\u000b"}, d2 = {"Landroidx/compose/foundation/layout/IntrinsicMeasureBlocks;", "", "<init>", "()V", "Lkotlin/Function3;", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "IsEnabledMessage", "Lkotlin/jvm/functions/Function3;", "ColorUtilsCompanion", "()Lkotlin/jvm/functions/Function3;", "IsEnabledMessageCompanion", "ColorUtils", "FlutterError", "WakelockPlusApiCompanion", "ToggleMessage", "Messages_gKt", "WakelockPlusApi", "ToggleMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class IntrinsicMeasureBlocks {
    public static final IntrinsicMeasureBlocks INSTANCE = new IntrinsicMeasureBlocks();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer> FlutterError = new Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMinWidth$1
        @Override // kotlin.jvm.functions.Function3
        public final /* synthetic */ Integer invoke(List<? extends IntrinsicMeasurable> list, Integer num, Integer num2) {
            return IsEnabledMessage(list, num.intValue(), num2.intValue());
        }

        public final Integer IsEnabledMessage(List<? extends IntrinsicMeasurable> list, int i, int i2) {
            return Integer.valueOf(RowColumnImplKt.FlutterError(list, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMinWidth$1.1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                    return FlutterError(intrinsicMeasurable, num.intValue());
                }

                public final Integer FlutterError(IntrinsicMeasurable intrinsicMeasurable, int i3) {
                    return Integer.valueOf(intrinsicMeasurable.IsEnabledMessageCompanion(i3));
                }
            }, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMinWidth$1.2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                    return ColorUtilsCompanion(intrinsicMeasurable, num.intValue());
                }

                public final Integer ColorUtilsCompanion(IntrinsicMeasurable intrinsicMeasurable, int i3) {
                    return Integer.valueOf(intrinsicMeasurable.ColorUtilsCompanion(i3));
                }
            }, i, i2, LayoutOrientation.Horizontal, LayoutOrientation.Horizontal));
        }
    };

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private static final Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer> ToggleMessageCompanion = new Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMinWidth$1
        @Override // kotlin.jvm.functions.Function3
        public final /* synthetic */ Integer invoke(List<? extends IntrinsicMeasurable> list, Integer num, Integer num2) {
            return FlutterError(list, num.intValue(), num2.intValue());
        }

        public final Integer FlutterError(List<? extends IntrinsicMeasurable> list, int i, int i2) {
            return Integer.valueOf(RowColumnImplKt.FlutterError(list, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMinWidth$1.1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                    return IsEnabledMessage(intrinsicMeasurable, num.intValue());
                }

                public final Integer IsEnabledMessage(IntrinsicMeasurable intrinsicMeasurable, int i3) {
                    return Integer.valueOf(intrinsicMeasurable.IsEnabledMessageCompanion(i3));
                }
            }, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMinWidth$1.2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                    return FlutterError(intrinsicMeasurable, num.intValue());
                }

                public final Integer FlutterError(IntrinsicMeasurable intrinsicMeasurable, int i3) {
                    return Integer.valueOf(intrinsicMeasurable.ColorUtilsCompanion(i3));
                }
            }, i, i2, LayoutOrientation.Vertical, LayoutOrientation.Horizontal));
        }
    };
    private static final Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer> ColorUtilsCompanion = new Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMinHeight$1
        @Override // kotlin.jvm.functions.Function3
        public final /* synthetic */ Integer invoke(List<? extends IntrinsicMeasurable> list, Integer num, Integer num2) {
            return ColorUtils(list, num.intValue(), num2.intValue());
        }

        public final Integer ColorUtils(List<? extends IntrinsicMeasurable> list, int i, int i2) {
            return Integer.valueOf(RowColumnImplKt.FlutterError(list, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMinHeight$1.1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                    return IsEnabledMessage(intrinsicMeasurable, num.intValue());
                }

                public final Integer IsEnabledMessage(IntrinsicMeasurable intrinsicMeasurable, int i3) {
                    return Integer.valueOf(intrinsicMeasurable.IsEnabledMessage(i3));
                }
            }, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMinHeight$1.2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                    return IsEnabledMessageCompanion(intrinsicMeasurable, num.intValue());
                }

                public final Integer IsEnabledMessageCompanion(IntrinsicMeasurable intrinsicMeasurable, int i3) {
                    return Integer.valueOf(intrinsicMeasurable.ColorUtils(i3));
                }
            }, i, i2, LayoutOrientation.Horizontal, LayoutOrientation.Vertical));
        }
    };
    private static final Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer> WakelockPlusApi = new Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMinHeight$1
        @Override // kotlin.jvm.functions.Function3
        public final /* synthetic */ Integer invoke(List<? extends IntrinsicMeasurable> list, Integer num, Integer num2) {
            return IsEnabledMessageCompanion(list, num.intValue(), num2.intValue());
        }

        public final Integer IsEnabledMessageCompanion(List<? extends IntrinsicMeasurable> list, int i, int i2) {
            return Integer.valueOf(RowColumnImplKt.FlutterError(list, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMinHeight$1.1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                    return ColorUtils(intrinsicMeasurable, num.intValue());
                }

                public final Integer ColorUtils(IntrinsicMeasurable intrinsicMeasurable, int i3) {
                    return Integer.valueOf(intrinsicMeasurable.IsEnabledMessage(i3));
                }
            }, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMinHeight$1.2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                    return ColorUtilsCompanion(intrinsicMeasurable, num.intValue());
                }

                public final Integer ColorUtilsCompanion(IntrinsicMeasurable intrinsicMeasurable, int i3) {
                    return Integer.valueOf(intrinsicMeasurable.ColorUtils(i3));
                }
            }, i, i2, LayoutOrientation.Vertical, LayoutOrientation.Vertical));
        }
    };
    private static final Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer> IsEnabledMessageCompanion = new Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMaxWidth$1
        @Override // kotlin.jvm.functions.Function3
        public final /* synthetic */ Integer invoke(List<? extends IntrinsicMeasurable> list, Integer num, Integer num2) {
            return IsEnabledMessage(list, num.intValue(), num2.intValue());
        }

        public final Integer IsEnabledMessage(List<? extends IntrinsicMeasurable> list, int i, int i2) {
            return Integer.valueOf(RowColumnImplKt.FlutterError(list, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMaxWidth$1.1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                    return IsEnabledMessage(intrinsicMeasurable, num.intValue());
                }

                public final Integer IsEnabledMessage(IntrinsicMeasurable intrinsicMeasurable, int i3) {
                    return Integer.valueOf(intrinsicMeasurable.ColorUtils(i3));
                }
            }, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMaxWidth$1.2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                    return ColorUtils(intrinsicMeasurable, num.intValue());
                }

                public final Integer ColorUtils(IntrinsicMeasurable intrinsicMeasurable, int i3) {
                    return Integer.valueOf(intrinsicMeasurable.ColorUtilsCompanion(i3));
                }
            }, i, i2, LayoutOrientation.Horizontal, LayoutOrientation.Horizontal));
        }
    };
    private static final Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer> ToggleMessage = new Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMaxWidth$1
        @Override // kotlin.jvm.functions.Function3
        public final /* synthetic */ Integer invoke(List<? extends IntrinsicMeasurable> list, Integer num, Integer num2) {
            return ColorUtils(list, num.intValue(), num2.intValue());
        }

        public final Integer ColorUtils(List<? extends IntrinsicMeasurable> list, int i, int i2) {
            return Integer.valueOf(RowColumnImplKt.FlutterError(list, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMaxWidth$1.1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                    return ColorUtilsCompanion(intrinsicMeasurable, num.intValue());
                }

                public final Integer ColorUtilsCompanion(IntrinsicMeasurable intrinsicMeasurable, int i3) {
                    return Integer.valueOf(intrinsicMeasurable.ColorUtils(i3));
                }
            }, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMaxWidth$1.2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                    return ColorUtils(intrinsicMeasurable, num.intValue());
                }

                public final Integer ColorUtils(IntrinsicMeasurable intrinsicMeasurable, int i3) {
                    return Integer.valueOf(intrinsicMeasurable.ColorUtilsCompanion(i3));
                }
            }, i, i2, LayoutOrientation.Vertical, LayoutOrientation.Horizontal));
        }
    };
    private static final Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer> IsEnabledMessage = new Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMaxHeight$1
        @Override // kotlin.jvm.functions.Function3
        public final /* synthetic */ Integer invoke(List<? extends IntrinsicMeasurable> list, Integer num, Integer num2) {
            return ColorUtils(list, num.intValue(), num2.intValue());
        }

        public final Integer ColorUtils(List<? extends IntrinsicMeasurable> list, int i, int i2) {
            return Integer.valueOf(RowColumnImplKt.FlutterError(list, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMaxHeight$1.1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                    return ColorUtilsCompanion(intrinsicMeasurable, num.intValue());
                }

                public final Integer ColorUtilsCompanion(IntrinsicMeasurable intrinsicMeasurable, int i3) {
                    return Integer.valueOf(intrinsicMeasurable.ColorUtilsCompanion(i3));
                }
            }, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$HorizontalMaxHeight$1.2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                    return ColorUtils(intrinsicMeasurable, num.intValue());
                }

                public final Integer ColorUtils(IntrinsicMeasurable intrinsicMeasurable, int i3) {
                    return Integer.valueOf(intrinsicMeasurable.ColorUtils(i3));
                }
            }, i, i2, LayoutOrientation.Horizontal, LayoutOrientation.Vertical));
        }
    };

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private static final Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer> ColorUtils = new Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMaxHeight$1
        @Override // kotlin.jvm.functions.Function3
        public final /* synthetic */ Integer invoke(List<? extends IntrinsicMeasurable> list, Integer num, Integer num2) {
            return ColorUtilsCompanion(list, num.intValue(), num2.intValue());
        }

        public final Integer ColorUtilsCompanion(List<? extends IntrinsicMeasurable> list, int i, int i2) {
            return Integer.valueOf(RowColumnImplKt.FlutterError(list, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMaxHeight$1.1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                    return IsEnabledMessageCompanion(intrinsicMeasurable, num.intValue());
                }

                public final Integer IsEnabledMessageCompanion(IntrinsicMeasurable intrinsicMeasurable, int i3) {
                    return Integer.valueOf(intrinsicMeasurable.ColorUtilsCompanion(i3));
                }
            }, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.foundation.layout.IntrinsicMeasureBlocks$VerticalMaxHeight$1.2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                    return IsEnabledMessage(intrinsicMeasurable, num.intValue());
                }

                public final Integer IsEnabledMessage(IntrinsicMeasurable intrinsicMeasurable, int i3) {
                    return Integer.valueOf(intrinsicMeasurable.ColorUtils(i3));
                }
            }, i, i2, LayoutOrientation.Vertical, LayoutOrientation.Vertical));
        }
    };

    private IntrinsicMeasureBlocks() {
    }

    public static Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer> WakelockPlusApi() {
        return ToggleMessageCompanion;
    }

    public static Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer> ToggleMessageCompanion() {
        return WakelockPlusApi;
    }

    public static Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer> Messages_gKt() {
        return ToggleMessage;
    }

    public static Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer> IsEnabledMessageCompanion() {
        return ColorUtils;
    }

    public static Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer> FlutterError() {
        return FlutterError;
    }

    public static Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer> ColorUtils() {
        return ColorUtilsCompanion;
    }

    public static Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer> IsEnabledMessage() {
        return IsEnabledMessageCompanion;
    }

    public static Function3<List<? extends IntrinsicMeasurable>, Integer, Integer, Integer> ColorUtilsCompanion() {
        return IsEnabledMessage;
    }
}
