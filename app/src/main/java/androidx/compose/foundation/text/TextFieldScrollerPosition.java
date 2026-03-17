package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.TextRange;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0002\u0010\bJ'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011R+\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@CX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R+\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0010\u0010\u0014\"\u0004\b\u0017\u0010\u0016R\u001d\u0010\u0010\u001a\u00020\u00048G@FX\u0087\u008c\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b\u0015\u0010\u0019R\u0016\u0010\u0015\u001a\u00020\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0017\u001a\u00020\u001c8\u0006@\u0007X\u0087\fø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0017\u0010\u001d\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text/TextFieldScrollerPosition;", "", "<init>", "()V", "Landroidx/compose/foundation/gestures/Orientation;", "p0", "", "p1", "(Landroidx/compose/foundation/gestures/Orientation;F)V", "", "p2", "", "ColorUtilsCompanion", "(FFI)V", "Landroidx/compose/ui/geometry/Rect;", "p3", "FlutterError", "(Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/ui/geometry/Rect;II)V", "Landroidx/compose/runtime/MutableFloatState;", "ColorUtils", "()F", "IsEnabledMessage", "(F)V", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/foundation/gestures/Orientation;", "WakelockPlusApi", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/text/TextRange;", "J", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldScrollerPosition {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Saver<TextFieldScrollerPosition, Object> IsEnabledMessage = ListSaverKt.FlutterError(new Function2<SaverScope, TextFieldScrollerPosition, List<? extends Object>>() { // from class: androidx.compose.foundation.text.TextFieldScrollerPosition$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final List<Object> invoke(SaverScope saverScope, TextFieldScrollerPosition textFieldScrollerPosition) {
            Object[] objArr = new Object[2];
            objArr[0] = Float.valueOf(textFieldScrollerPosition.FlutterError());
            objArr[1] = Boolean.valueOf(textFieldScrollerPosition.IsEnabledMessage() == Orientation.Vertical);
            return CollectionsKt.listOf(objArr);
        }
    }, new Function1<List<? extends Object>, TextFieldScrollerPosition>() { // from class: androidx.compose.foundation.text.TextFieldScrollerPosition$Companion$Saver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final TextFieldScrollerPosition invoke(List<? extends Object> list) {
            Object obj = list.get(1);
            Intrinsics.checkNotNull(obj, "");
            Orientation orientation = ((Boolean) obj).booleanValue() ? Orientation.Vertical : Orientation.Horizontal;
            Object obj2 = list.get(0);
            Intrinsics.checkNotNull(obj2, "");
            return new TextFieldScrollerPosition(orientation, ((Float) obj2).floatValue());
        }
    });

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableFloatState ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableFloatState ColorUtils;
    private final MutableState FlutterError;
    long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private Rect IsEnabledMessage;

    public TextFieldScrollerPosition(Orientation orientation, float f) {
        this.ColorUtilsCompanion = PrimitiveSnapshotStateKt.ColorUtils(f);
        this.ColorUtils = PrimitiveSnapshotStateKt.ColorUtils(0.0f);
        Rect.Companion companion = Rect.INSTANCE;
        this.IsEnabledMessage = Rect.Companion.ColorUtilsCompanion();
        TextRange.Companion companion2 = TextRange.INSTANCE;
        this.IsEnabledMessageCompanion = TextRange.Companion.FlutterError();
        this.FlutterError = SnapshotStateKt.IsEnabledMessageCompanion(orientation, (SnapshotMutationPolicy<Orientation>) SnapshotStateKt.WakelockPlusApiCompanion());
    }

    public /* synthetic */ TextFieldScrollerPosition(Orientation orientation, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(orientation, (i & 2) != 0 ? 0.0f : f);
    }

    public TextFieldScrollerPosition() {
        this(Orientation.Vertical, 0.0f, 2, null);
    }

    public final float FlutterError() {
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion();
    }

    public final float ColorUtils() {
        return this.ColorUtils.IsEnabledMessageCompanion();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Orientation IsEnabledMessage() {
        return (Orientation) this.FlutterError.IsEnabledMessage();
    }

    public final void FlutterError(Orientation p0, Rect p1, int p2, int p3) {
        float f = p3 - p2;
        IsEnabledMessage(f);
        if (p1.getColorUtils() != this.IsEnabledMessage.getColorUtils() || p1.getFlutterError() != this.IsEnabledMessage.getFlutterError()) {
            boolean z = p0 == Orientation.Vertical;
            ColorUtilsCompanion(z ? p1.getFlutterError() : p1.getColorUtils(), z ? p1.getIsEnabledMessage() : p1.getIsEnabledMessageCompanion(), p2);
            this.IsEnabledMessage = p1;
        }
        IsEnabledMessageCompanion(RangesKt.coerceIn(FlutterError(), 0.0f, f));
    }

    private void ColorUtilsCompanion(float p0, float p1, int p2) {
        float fFlutterError = FlutterError();
        float f = p2;
        float f2 = fFlutterError + f;
        IsEnabledMessageCompanion(FlutterError() + ((p1 <= f2 && (p0 >= fFlutterError || p1 - p0 <= f)) ? (p0 >= fFlutterError || p1 - p0 > f) ? 0.0f : p0 - fFlutterError : p1 - f2));
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/foundation/text/TextFieldScrollerPosition$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/text/TextFieldScrollerPosition;", "IsEnabledMessage", "Landroidx/compose/runtime/saveable/Saver;", "IsEnabledMessageCompanion", "()Landroidx/compose/runtime/saveable/Saver;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static Saver<TextFieldScrollerPosition, Object> IsEnabledMessageCompanion() {
            return TextFieldScrollerPosition.IsEnabledMessage;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void IsEnabledMessageCompanion(float f) {
        this.ColorUtilsCompanion.IsEnabledMessage(f);
    }

    private final void IsEnabledMessage(float f) {
        this.ColorUtils.IsEnabledMessage(f);
    }
}
