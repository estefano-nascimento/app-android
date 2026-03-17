package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.foundation.text.selection.TextPreparedSelectionState;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.EditCommand;
import androidx.compose.ui.text.input.EditProcessor;
import androidx.compose.ui.text.input.FinishComposingTextCommand;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0000\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u0016*\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0011\u0010\u001e\u001a\u00020\b8\u0006¢\u0006\u0006\n\u0004\b\u001e\u0010 R\u0017\u0010#\u001a\u00020\u00188\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0011\u0010&\u001a\u00020\r8\u0006¢\u0006\u0006\n\u0004\b%\u0010)R \u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010*R\u0011\u0010+\u001a\u00020\u000b8\u0006¢\u0006\u0006\n\u0004\b+\u0010,R\u0017\u00100\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b\u001e\u0010/R\u001a\u00103\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010 \u001a\u0004\b#\u00102R\u001a\u00106\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b0\u00104\u001a\u0004\b%\u00105R\u001c\u00109\u001a\u0004\u0018\u00010\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b(\u00108R\u0014\u00101\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b3\u0010:\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text/TextFieldKeyInput;", "", "Landroidx/compose/foundation/text/TextFieldState;", "p0", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "p1", "Landroidx/compose/ui/text/input/TextFieldValue;", "p2", "", "p3", "p4", "Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "p5", "Landroidx/compose/ui/text/input/OffsetMapping;", "p6", "Landroidx/compose/foundation/text/UndoManager;", "p7", "Landroidx/compose/foundation/text/DeadKeyCombiner;", "p8", "Landroidx/compose/foundation/text/KeyMapping;", "p9", "Lkotlin/Function1;", "", "p10", "Landroidx/compose/ui/text/input/ImeAction;", "p11", "<init>", "(Landroidx/compose/foundation/text/TextFieldState;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Landroidx/compose/ui/text/input/TextFieldValue;ZZLandroidx/compose/foundation/text/selection/TextPreparedSelectionState;Landroidx/compose/ui/text/input/OffsetMapping;Landroidx/compose/foundation/text/UndoManager;Landroidx/compose/foundation/text/DeadKeyCombiner;Landroidx/compose/foundation/text/KeyMapping;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Landroidx/compose/ui/text/input/EditCommand;", "FlutterError", "(Ljava/util/List;)V", "Z", "WakelockPlusApiCompanion", "I", "ColorUtilsCompanion", "Landroidx/compose/foundation/text/DeadKeyCombiner;", "ColorUtils", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/text/KeyMapping;", "IsEnabledMessage", "Landroidx/compose/ui/text/input/OffsetMapping;", "Lkotlin/jvm/functions/Function1;", "ToggleMessage", "Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "()Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "ToggleMessageCompanion", "WakelockPlusApiCompanioncodec2", "()Z", "WakelockPlusApi", "Landroidx/compose/foundation/text/TextFieldState;", "()Landroidx/compose/foundation/text/TextFieldState;", "Messages_gKt", "Landroidx/compose/foundation/text/UndoManager;", "()Landroidx/compose/foundation/text/UndoManager;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/ui/text/input/TextFieldValue;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldKeyInput {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final OffsetMapping IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final DeadKeyCombiner ColorUtils;
    final boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final Function1<TextFieldValue, Unit> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final KeyMapping IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    final UndoManager WakelockPlusApiCompanionExternalSyntheticLambda1;
    final TextPreparedSelectionState ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    final TextFieldState Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    final TextFieldValue WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final TextFieldSelectionManager ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final boolean WakelockPlusApi;

    /* JADX WARN: Multi-variable type inference failed */
    private TextFieldKeyInput(TextFieldState textFieldState, TextFieldSelectionManager textFieldSelectionManager, TextFieldValue textFieldValue, boolean z, boolean z2, TextPreparedSelectionState textPreparedSelectionState, OffsetMapping offsetMapping, UndoManager undoManager, DeadKeyCombiner deadKeyCombiner, KeyMapping keyMapping, Function1<? super TextFieldValue, Unit> function1, int i) {
        this.Messages_gKt = textFieldState;
        this.ToggleMessageCompanion = textFieldSelectionManager;
        this.WakelockPlusApiCompanioncodec2 = textFieldValue;
        this.FlutterError = z;
        this.WakelockPlusApi = z2;
        this.ToggleMessage = textPreparedSelectionState;
        this.IsEnabledMessageCompanion = offsetMapping;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = undoManager;
        this.ColorUtils = deadKeyCombiner;
        this.IsEnabledMessage = keyMapping;
        this.WakelockPlusApiCompanion = function1;
        this.ColorUtilsCompanion = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TextFieldKeyInput(TextFieldState textFieldState, TextFieldSelectionManager textFieldSelectionManager, TextFieldValue textFieldValue, boolean z, boolean z2, TextPreparedSelectionState textPreparedSelectionState, OffsetMapping offsetMapping, UndoManager undoManager, DeadKeyCombiner deadKeyCombiner, KeyMapping keyMapping, Function1 function1, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        OffsetMapping offsetMappingFlutterError;
        TextFieldValue textFieldValue2 = (i2 & 4) != 0 ? new TextFieldValue((String) null, 0L, (TextRange) null, 7, (DefaultConstructorMarker) null) : textFieldValue;
        boolean z3 = (i2 & 8) != 0 ? true : z;
        boolean z4 = (i2 & 16) != 0 ? false : z2;
        if ((i2 & 64) != 0) {
            OffsetMapping.Companion companion = OffsetMapping.INSTANCE;
            offsetMappingFlutterError = OffsetMapping.Companion.FlutterError();
        } else {
            offsetMappingFlutterError = offsetMapping;
        }
        this(textFieldState, textFieldSelectionManager, textFieldValue2, z3, z4, textPreparedSelectionState, offsetMappingFlutterError, (i2 & 128) != 0 ? null : undoManager, deadKeyCombiner, (i2 & 512) != 0 ? KeyMapping_androidKt.ColorUtilsCompanion() : keyMapping, (i2 & 1024) != 0 ? new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.foundation.text.TextFieldKeyInput.1
            public final void IsEnabledMessageCompanion(TextFieldValue textFieldValue3) {
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(TextFieldValue textFieldValue3) {
                IsEnabledMessageCompanion(textFieldValue3);
                return Unit.INSTANCE;
            }
        } : function1, i, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void FlutterError(List<? extends EditCommand> list) {
        EditProcessor wakelockPlusApiCompanioncodec2 = this.Messages_gKt.getWakelockPlusApiCompanioncodec2();
        List<? extends EditCommand> mutableList = CollectionsKt.toMutableList((Collection) list);
        mutableList.add(0, new FinishComposingTextCommand());
        this.WakelockPlusApiCompanion.invoke(wakelockPlusApiCompanioncodec2.ColorUtils(mutableList));
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final UndoManager getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final TextFieldState getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final boolean getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final TextFieldSelectionManager getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    public /* synthetic */ TextFieldKeyInput(TextFieldState textFieldState, TextFieldSelectionManager textFieldSelectionManager, TextFieldValue textFieldValue, boolean z, boolean z2, TextPreparedSelectionState textPreparedSelectionState, OffsetMapping offsetMapping, UndoManager undoManager, DeadKeyCombiner deadKeyCombiner, KeyMapping keyMapping, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textFieldState, textFieldSelectionManager, textFieldValue, z, z2, textPreparedSelectionState, offsetMapping, undoManager, deadKeyCombiner, keyMapping, function1, i);
    }
}
