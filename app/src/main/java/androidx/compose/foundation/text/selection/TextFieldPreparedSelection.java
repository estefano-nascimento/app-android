package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.CommitTextCommand;
import androidx.compose.ui.text.input.EditCommand;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.SetSelectionCommand;
import androidx.compose.ui.text.input.TextFieldValue;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ0\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000f2\u0019\u0010\u0003\u001a\u0015\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\r0\f¢\u0006\u0002\b\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0013J\u001b\u0010\u0016\u001a\u00020\u0015*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b"}, d2 = {"Landroidx/compose/foundation/text/selection/TextFieldPreparedSelection;", "Landroidx/compose/foundation/text/selection/BaseTextPreparedSelection;", "Landroidx/compose/ui/text/input/TextFieldValue;", "p0", "Landroidx/compose/ui/text/input/OffsetMapping;", "p1", "Landroidx/compose/foundation/text/TextLayoutResultProxy;", "p2", "Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "p3", "<init>", "(Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/ui/text/input/OffsetMapping;Landroidx/compose/foundation/text/TextLayoutResultProxy;Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;)V", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/EditCommand;", "Lkotlin/ExtensionFunctionType;", "", "IsEnabledMessage", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "ICustomTabsCallbackDefault", "()Landroidx/compose/foundation/text/selection/TextFieldPreparedSelection;", "_BOUNDARY", "", "ColorUtils", "(Landroidx/compose/foundation/text/TextLayoutResultProxy;I)I", "Landroidx/compose/ui/text/input/TextFieldValue;", "IsEnabledMessageCompanion", "ToggleMessageCompanion", "Landroidx/compose/foundation/text/TextLayoutResultProxy;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldPreparedSelection extends BaseTextPreparedSelection<TextFieldPreparedSelection> {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final TextFieldValue IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final TextLayoutResultProxy ColorUtils;

    public TextFieldPreparedSelection(TextFieldValue textFieldValue, OffsetMapping offsetMapping, TextLayoutResultProxy textLayoutResultProxy, TextPreparedSelectionState textPreparedSelectionState) {
        super(textFieldValue.getColorUtilsCompanion(), textFieldValue.getIsEnabledMessage(), textLayoutResultProxy != null ? textLayoutResultProxy.getColorUtilsCompanion() : null, offsetMapping, textPreparedSelectionState, null);
        this.IsEnabledMessageCompanion = textFieldValue;
        this.ColorUtils = textLayoutResultProxy;
    }

    public final TextFieldPreparedSelection _BOUNDARY() {
        TextLayoutResultProxy textLayoutResultProxy;
        TextFieldPreparedSelection textFieldPreparedSelection = this;
        if (textFieldPreparedSelection.IsEnabledMessage.getColorUtils().length() > 0 && (textLayoutResultProxy = this.ColorUtils) != null) {
            int iColorUtils = ColorUtils(textLayoutResultProxy, -1);
            this.ToggleMessageCompanion = TextRangeKt.FlutterError(iColorUtils, iColorUtils);
        }
        Intrinsics.checkNotNull(this, "");
        return textFieldPreparedSelection;
    }

    public final TextFieldPreparedSelection ICustomTabsCallbackDefault() {
        TextLayoutResultProxy textLayoutResultProxy;
        TextFieldPreparedSelection textFieldPreparedSelection = this;
        if (textFieldPreparedSelection.IsEnabledMessage.getColorUtils().length() > 0 && (textLayoutResultProxy = this.ColorUtils) != null) {
            int iColorUtils = ColorUtils(textLayoutResultProxy, 1);
            this.ToggleMessageCompanion = TextRangeKt.FlutterError(iColorUtils, iColorUtils);
        }
        Intrinsics.checkNotNull(this, "");
        return textFieldPreparedSelection;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int ColorUtils(androidx.compose.foundation.text.TextLayoutResultProxy r6, int r7) {
        /*
            r5 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r6.FlutterError
            if (r0 == 0) goto L10
            androidx.compose.ui.layout.LayoutCoordinates r1 = r6.IsEnabledMessageCompanion
            if (r1 == 0) goto Ld
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.layout.LayoutCoordinates.CC.ColorUtils(r1, r0)
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 != 0) goto L16
        L10:
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.INSTANCE
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.geometry.Rect.Companion.ColorUtilsCompanion()
        L16:
            androidx.compose.ui.text.input.OffsetMapping r1 = r5.getFlutterError()
            androidx.compose.ui.text.input.TextFieldValue r2 = r5.IsEnabledMessageCompanion
            long r2 = r2.getIsEnabledMessage()
            int r2 = androidx.compose.ui.text.TextRange.IsEnabledMessage(r2)
            int r1 = r1.IsEnabledMessageCompanion(r2)
            androidx.compose.ui.text.TextLayoutResult r2 = r6.getColorUtilsCompanion()
            androidx.compose.ui.text.MultiParagraph r2 = r2.FlutterError
            androidx.compose.ui.geometry.Rect r1 = r2.IsEnabledMessageCompanion(r1)
            float r2 = r1.getColorUtils()
            float r1 = r1.getFlutterError()
            float r3 = r0.IsEnabledMessageCompanion
            float r4 = r0.ColorUtils
            float r3 = r3 - r4
            float r4 = r0.IsEnabledMessage
            float r0 = r0.FlutterError
            float r4 = r4 - r0
            long r3 = androidx.compose.ui.geometry.SizeKt.ColorUtils(r3, r4)
            float r0 = androidx.compose.ui.geometry.Size.FlutterError(r3)
            float r7 = (float) r7
            androidx.compose.ui.text.input.OffsetMapping r3 = r5.getFlutterError()
            androidx.compose.ui.text.TextLayoutResult r6 = r6.getColorUtilsCompanion()
            float r0 = r0 * r7
            float r1 = r1 + r0
            long r0 = androidx.compose.ui.geometry.OffsetKt.ColorUtils(r2, r1)
            androidx.compose.ui.text.MultiParagraph r6 = r6.FlutterError
            int r6 = r6.FlutterError(r0)
            int r6 = r3.IsEnabledMessage(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldPreparedSelection.ColorUtils(androidx.compose.foundation.text.TextLayoutResultProxy, int):int");
    }

    public final List<EditCommand> IsEnabledMessage(Function1<? super TextFieldPreparedSelection, ? extends EditCommand> p0) {
        if (TextRange.ColorUtils(this.ToggleMessageCompanion)) {
            EditCommand editCommandInvoke = p0.invoke(this);
            if (editCommandInvoke != null) {
                return CollectionsKt.listOf(editCommandInvoke);
            }
            return null;
        }
        return CollectionsKt.listOf((Object[]) new EditCommand[]{new CommitTextCommand("", 0), new SetSelectionCommand(TextRange.ToggleMessageCompanion(this.ToggleMessageCompanion), TextRange.ToggleMessageCompanion(this.ToggleMessageCompanion))});
    }
}
