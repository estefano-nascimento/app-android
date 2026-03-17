package androidx.compose.foundation.text;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import androidx.compose.foundation.text.TextFieldDelegate;
import androidx.compose.foundation.text.selection.SelectionManagerKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextPainter;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.EditCommand;
import androidx.compose.ui.text.input.EditProcessor;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.text.input.TextInputSession;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/text/TextFieldDelegate;", "", "<init>", "()V", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldDelegate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ7\u0010\b\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\b\u0010\u0013JF\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000e0\u00172\u0006\u0010\u0005\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0001ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0019JG\u0010\b\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\fH\u0001¢\u0006\u0004\b\b\u0010\u001fJ3\u0010\"\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020 2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00120!H\u0001¢\u0006\u0004\b\"\u0010#JC\u0010&\u001a\u00020\u00122\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010\u0007\u001a\u00020 2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00120!2\b\u0010\u000f\u001a\u0004\u0018\u00010\u001bH\u0001¢\u0006\u0004\b&\u0010'JW\u0010\"\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020(2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020)2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00120!2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00120!H\u0001¢\u0006\u0004\b\"\u0010+JF\u0010.\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020,2\u0006\u0010\u0007\u001a\u00020-2\u0006\u0010\r\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00120!H\u0001ø\u0001\u0000¢\u0006\u0004\b.\u0010/J/\u0010&\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020-H\u0001¢\u0006\u0004\b&\u00100\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/text/TextFieldDelegate$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/TextRange;", "p0", "Landroidx/compose/ui/text/input/TransformedText;", "p1", "ColorUtilsCompanion", "(JLandroidx/compose/ui/text/input/TransformedText;)Landroidx/compose/ui/text/input/TransformedText;", "Landroidx/compose/ui/graphics/Canvas;", "Landroidx/compose/ui/text/input/TextFieldValue;", "Landroidx/compose/ui/text/input/OffsetMapping;", "p2", "Landroidx/compose/ui/text/TextLayoutResult;", "p3", "Landroidx/compose/ui/graphics/Paint;", "p4", "", "(Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/ui/text/input/OffsetMapping;Landroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/graphics/Paint;)V", "Landroidx/compose/foundation/text/TextDelegate;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/unit/LayoutDirection;", "Lkotlin/Triple;", "", "(Landroidx/compose/foundation/text/TextDelegate;JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/TextLayoutResult;)Lkotlin/Triple;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/text/input/TextInputSession;", "", "p5", "p6", "(Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/foundation/text/TextDelegate;Landroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/text/input/TextInputSession;ZLandroidx/compose/ui/text/input/OffsetMapping;)V", "Landroidx/compose/ui/text/input/EditProcessor;", "Lkotlin/Function1;", "IsEnabledMessage", "(Landroidx/compose/ui/text/input/TextInputSession;Landroidx/compose/ui/text/input/EditProcessor;Lkotlin/jvm/functions/Function1;)V", "", "Landroidx/compose/ui/text/input/EditCommand;", "ColorUtils", "(Ljava/util/List;Landroidx/compose/ui/text/input/EditProcessor;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/input/TextInputSession;)V", "Landroidx/compose/ui/text/input/TextInputService;", "Landroidx/compose/ui/text/input/ImeOptions;", "Landroidx/compose/ui/text/input/ImeAction;", "(Landroidx/compose/ui/text/input/TextInputService;Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/ui/text/input/EditProcessor;Landroidx/compose/ui/text/input/ImeOptions;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/text/input/TextInputSession;", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/foundation/text/TextLayoutResultProxy;", "IsEnabledMessageCompanion", "(JLandroidx/compose/foundation/text/TextLayoutResultProxy;Landroidx/compose/ui/text/input/EditProcessor;Landroidx/compose/ui/text/input/OffsetMapping;Lkotlin/jvm/functions/Function1;)V", "(Landroidx/compose/ui/text/input/TextInputSession;Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/ui/text/input/OffsetMapping;Landroidx/compose/foundation/text/TextLayoutResultProxy;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public static Triple<Integer, Integer, TextLayoutResult> ColorUtilsCompanion(TextDelegate p0, long p1, LayoutDirection p2, TextLayoutResult p3) {
            TextLayoutResult textLayoutResultFlutterError = p0.FlutterError(p1, p2, p3);
            return new Triple<>(Integer.valueOf(IntSize.ColorUtilsCompanion(textLayoutResultFlutterError.getToggleMessageCompanion())), Integer.valueOf(IntSize.IsEnabledMessageCompanion(textLayoutResultFlutterError.getToggleMessageCompanion())), textLayoutResultFlutterError);
        }

        @JvmStatic
        public static void ColorUtilsCompanion(Canvas p0, TextFieldValue p1, OffsetMapping p2, TextLayoutResult p3, Paint p4) {
            int iIsEnabledMessageCompanion;
            int iIsEnabledMessageCompanion2;
            if (!TextRange.ColorUtils(p1.getIsEnabledMessage()) && (iIsEnabledMessageCompanion = p2.IsEnabledMessageCompanion(TextRange.ToggleMessageCompanion(p1.getIsEnabledMessage()))) != (iIsEnabledMessageCompanion2 = p2.IsEnabledMessageCompanion(TextRange.ToggleMessage(p1.getIsEnabledMessage())))) {
                p0.IsEnabledMessage(p3.FlutterError.FlutterError(iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2), p4);
            }
            TextPainter textPainter = TextPainter.INSTANCE;
            TextPainter.ColorUtils(p0, p3);
        }

        @JvmStatic
        public static void ColorUtilsCompanion(TextFieldValue p0, TextDelegate p1, TextLayoutResult p2, LayoutCoordinates p3, TextInputSession p4, boolean p5, OffsetMapping p6) {
            Rect rect;
            if (p5) {
                int iIsEnabledMessageCompanion = p6.IsEnabledMessageCompanion(TextRange.ToggleMessage(p0.getIsEnabledMessage()));
                if (iIsEnabledMessageCompanion < p2.getIsEnabledMessageCompanion().getWakelockPlusApiCodec().length()) {
                    rect = p2.FlutterError.FlutterError(iIsEnabledMessageCompanion);
                } else if (iIsEnabledMessageCompanion != 0) {
                    rect = p2.FlutterError.FlutterError(iIsEnabledMessageCompanion - 1);
                } else {
                    rect = new Rect(0.0f, 0.0f, 1.0f, IntSize.IsEnabledMessageCompanion(TextFieldDelegateKt.FlutterError(p1.getWakelockPlusApi(), p1.getIsEnabledMessageCompanion(), p1.getColorUtilsCompanion(), TextFieldDelegateKt.FlutterError, 1)));
                }
                long jIsEnabledMessage = p3.IsEnabledMessage(OffsetKt.ColorUtils(rect.getColorUtils(), rect.getFlutterError()));
                Rect rectColorUtilsCompanion = RectKt.ColorUtilsCompanion(OffsetKt.ColorUtils(Offset.ToggleMessage(jIsEnabledMessage), Offset.Messages_gKt(jIsEnabledMessage)), SizeKt.ColorUtils(rect.IsEnabledMessageCompanion - rect.ColorUtils, rect.IsEnabledMessage - rect.FlutterError));
                if (Intrinsics.areEqual(p4.IsEnabledMessage.IsEnabledMessageCompanion.get(), p4)) {
                    p4.FlutterError.IsEnabledMessage(rectColorUtilsCompanion);
                }
            }
        }

        @JvmStatic
        public static void ColorUtils(List<? extends EditCommand> p0, EditProcessor p1, Function1<? super TextFieldValue, Unit> p2, TextInputSession p3) {
            TextFieldValue textFieldValueColorUtils = p1.ColorUtils(p0);
            if (p3 != null && Intrinsics.areEqual(p3.IsEnabledMessage.IsEnabledMessageCompanion.get(), p3)) {
                p3.FlutterError.ColorUtilsCompanion(null, textFieldValueColorUtils);
            }
            p2.invoke(textFieldValueColorUtils);
        }

        @JvmStatic
        public static void IsEnabledMessageCompanion(long p0, TextLayoutResultProxy p1, EditProcessor p2, OffsetMapping p3, Function1<? super TextFieldValue, Unit> p4) {
            p4.invoke(TextFieldValue.FlutterError(p2.FlutterError, null, TextRangeKt.FlutterError(p3.IsEnabledMessage(p1.IsEnabledMessage(p0, true))), null, 5));
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [T, androidx.compose.ui.text.input.TextInputSession, java.lang.Object] */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @JvmStatic
        public static TextInputSession IsEnabledMessage(TextInputService p0, TextFieldValue p1, final EditProcessor p2, ImeOptions p3, final Function1<? super TextFieldValue, Unit> p4, Function1<? super ImeAction, Unit> p5) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            p0.IsEnabledMessage.IsEnabledMessageCompanion(p1, p3, new Function1<List<? extends EditCommand>, Unit>() { // from class: androidx.compose.foundation.text.TextFieldDelegate$Companion$restartInput$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(List<? extends EditCommand> list) {
                    IsEnabledMessageCompanion(list);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(List<? extends EditCommand> list) {
                    TextFieldDelegate.Companion companion = TextFieldDelegate.INSTANCE;
                    TextFieldDelegate.Companion.ColorUtils(list, p2, p4, objectRef.element);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }
            }, p5);
            ?? textInputSession = new TextInputSession(p0, p0.IsEnabledMessage);
            p0.IsEnabledMessageCompanion.set((TextInputSession) textInputSession);
            objectRef.element = textInputSession;
            return (TextInputSession) objectRef.element;
        }

        public static TransformedText ColorUtilsCompanion(long p0, TransformedText p1) {
            int iIsEnabledMessageCompanion = p1.getIsEnabledMessageCompanion().IsEnabledMessageCompanion(TextRange.Messages_gKt(p0));
            int iIsEnabledMessageCompanion2 = p1.getIsEnabledMessageCompanion().IsEnabledMessageCompanion(TextRange.IsEnabledMessage(p0));
            int iMin = Math.min(iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2);
            int iMax = Math.max(iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2);
            AnnotatedString.Builder builder = new AnnotatedString.Builder(p1.getIsEnabledMessage());
            TextDecoration.Companion companion = TextDecoration.INSTANCE;
            builder.FlutterError.add(new AnnotatedString.Builder.MutableRange<>(new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, TextDecoration.Companion.FlutterError(), null, null, null, 61439, null), iMin, iMax, null, 8, null));
            return new TransformedText(builder.ColorUtilsCompanion(), p1.getIsEnabledMessageCompanion());
        }

        @JvmStatic
        public static void IsEnabledMessage(TextInputSession p0, EditProcessor p1, Function1<? super TextFieldValue, Unit> p2) {
            p2.invoke(TextFieldValue.FlutterError(p1.FlutterError, null, 0L, null, 3));
            TextInputService textInputService = p0.IsEnabledMessage;
            if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(textInputService.IsEnabledMessageCompanion, p0, null)) {
                textInputService.IsEnabledMessage.ColorUtils();
            }
        }

        @JvmStatic
        public static void ColorUtils(TextInputSession p0, TextFieldValue p1, OffsetMapping p2, TextLayoutResultProxy p3) {
            LayoutCoordinates layoutCoordinates;
            final LayoutCoordinates layoutCoordinates2 = p3.FlutterError;
            if (layoutCoordinates2 == null || !layoutCoordinates2.Messages_gKt() || (layoutCoordinates = p3.IsEnabledMessageCompanion) == null) {
                return;
            }
            TextLayoutResult colorUtilsCompanion = p3.getColorUtilsCompanion();
            Function1<Matrix, Unit> function1 = new Function1<Matrix, Unit>() { // from class: androidx.compose.foundation.text.TextFieldDelegate$Companion$updateTextLayoutResult$1$1$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Matrix matrix) {
                    ColorUtils(matrix.IsEnabledMessage);
                    return Unit.INSTANCE;
                }

                public final void ColorUtils(float[] fArr) {
                    LayoutCoordinatesKt.IsEnabledMessage(layoutCoordinates2).IsEnabledMessage(layoutCoordinates2, fArr);
                }

                {
                    super(1);
                }
            };
            Rect rectColorUtilsCompanion = SelectionManagerKt.ColorUtilsCompanion(layoutCoordinates2);
            Rect rectColorUtilsCompanion2 = layoutCoordinates2.ColorUtilsCompanion(layoutCoordinates, false);
            if (Intrinsics.areEqual(p0.IsEnabledMessage.IsEnabledMessageCompanion.get(), p0)) {
                p0.FlutterError.IsEnabledMessageCompanion(p1, p2, colorUtilsCompanion, function1, rectColorUtilsCompanion, rectColorUtilsCompanion2);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
