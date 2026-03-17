package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.text2.input.TextFieldBuffer;
import androidx.compose.foundation.text2.input.TextUndoManager;
import androidx.compose.foundation.text2.input.internal.EditingBuffer;
import androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.foundation.text2.input.internal.undo.TextUndoOperation;
import androidx.compose.foundation.text2.input.internal.undo.UndoManager;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002)*B\u001d\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0015\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u001c8\u0001@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010!R+\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f8G@CX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\"\u001a\u0004\b\r\u0010#\"\u0004\b\r\u0010\u0018R\u001a\u0010\u0010\u001a\u00020\b8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b\u0017\u0010%R\u001a\u0010\r\u001a\u00020&8GX\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010'\u001a\u0004\b\u0015\u0010("}, d2 = {"Landroidx/compose/foundation/text2/input/TextFieldState;", "", "", "p0", "Landroidx/compose/ui/text/TextRange;", "p1", "<init>", "(Ljava/lang/String;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/text2/input/TextUndoManager;", "p2", "(Ljava/lang/String;JLandroidx/compose/foundation/text2/input/TextUndoManager;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/text2/input/TextFieldBuffer;", "", "FlutterError", "(Landroidx/compose/foundation/text2/input/TextFieldBuffer;)V", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "IsEnabledMessageCompanion", "(Landroidx/compose/foundation/text2/input/TextFieldCharSequence;Landroidx/compose/foundation/text2/input/TextFieldCharSequence;)V", "Landroidx/compose/foundation/text2/input/TextFieldBuffer$ChangeList;", "Landroidx/compose/foundation/text2/input/internal/undo/TextFieldEditUndoBehavior;", "p3", "ColorUtils", "(Landroidx/compose/foundation/text2/input/TextFieldCharSequence;Landroidx/compose/foundation/text2/input/TextFieldCharSequence;Landroidx/compose/foundation/text2/input/TextFieldBuffer$ChangeList;Landroidx/compose/foundation/text2/input/internal/undo/TextFieldEditUndoBehavior;)V", "ColorUtilsCompanion", "(Landroidx/compose/foundation/text2/input/TextFieldCharSequence;)V", "(Landroidx/compose/foundation/text2/input/TextFieldCharSequence;)Landroidx/compose/foundation/text2/input/TextFieldBuffer;", "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/text2/input/internal/EditingBuffer;", "Landroidx/compose/foundation/text2/input/internal/EditingBuffer;", "IsEnabledMessage", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/foundation/text2/input/TextFieldState$NotifyImeListener;", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "Landroidx/compose/foundation/text2/input/TextUndoManager;", "()Landroidx/compose/foundation/text2/input/TextUndoManager;", "Landroidx/compose/foundation/text2/input/UndoState;", "Landroidx/compose/foundation/text2/input/UndoState;", "()Landroidx/compose/foundation/text2/input/UndoState;", "NotifyImeListener", "Saver"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldState {
    private final MutableState ColorUtils;
    public final MutableVector<NotifyImeListener> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TextUndoManager IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final UndoState FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public EditingBuffer IsEnabledMessage;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bà\u0080\u0001\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text2/input/TextFieldState$NotifyImeListener;", "", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "p0", "p1", "", "ColorUtilsCompanion", "(Landroidx/compose/foundation/text2/input/TextFieldCharSequence;Landroidx/compose/foundation/text2/input/TextFieldCharSequence;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface NotifyImeListener {
        void ColorUtilsCompanion(TextFieldCharSequence p0, TextFieldCharSequence p1);
    }

    private TextFieldState(String str, long j, TextUndoManager textUndoManager) {
        this.IsEnabledMessageCompanion = textUndoManager;
        this.IsEnabledMessage = new EditingBuffer(str, TextRangeKt.ColorUtils(j, str.length()), (DefaultConstructorMarker) null);
        this.ColorUtils = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(TextFieldCharSequenceKt.IsEnabledMessage(str, j), null, 2, null);
        this.FlutterError = new UndoState(this);
        this.ColorUtilsCompanion = new MutableVector<>(new NotifyImeListener[16]);
    }

    public static final /* synthetic */ void IsEnabledMessage(TextFieldState textFieldState, TextFieldCharSequence textFieldCharSequence, InputTransformation inputTransformation, boolean z, TextFieldEditUndoBehavior textFieldEditUndoBehavior) {
        String string = textFieldState.IsEnabledMessage.toString();
        EditingBuffer editingBuffer = textFieldState.IsEnabledMessage;
        TextFieldCharSequence textFieldCharSequenceIsEnabledMessageCompanion = TextFieldCharSequenceKt.IsEnabledMessageCompanion(string, TextRangeKt.FlutterError(editingBuffer.WakelockPlusApiCompanion, editingBuffer.Messages_gKt), textFieldState.IsEnabledMessage.IsEnabledMessage());
        if (inputTransformation == null) {
            TextFieldCharSequence textFieldCharSequenceFlutterError = textFieldState.FlutterError();
            textFieldState.FlutterError(textFieldCharSequenceIsEnabledMessageCompanion);
            if (z) {
                textFieldState.IsEnabledMessageCompanion(textFieldCharSequenceFlutterError, textFieldCharSequenceIsEnabledMessageCompanion);
            }
            textFieldState.ColorUtils(textFieldCharSequence, textFieldState.FlutterError(), textFieldState.IsEnabledMessage.getFlutterError(), textFieldEditUndoBehavior);
            return;
        }
        TextFieldCharSequence textFieldCharSequenceFlutterError2 = textFieldState.FlutterError();
        if (textFieldCharSequenceIsEnabledMessageCompanion.ColorUtilsCompanion(textFieldCharSequenceFlutterError2) && TextRange.ColorUtils(textFieldCharSequenceIsEnabledMessageCompanion.getColorUtilsCompanion(), textFieldCharSequenceFlutterError2.getColorUtilsCompanion())) {
            textFieldState.FlutterError(textFieldCharSequenceIsEnabledMessageCompanion);
            if (z) {
                textFieldState.IsEnabledMessageCompanion(textFieldCharSequenceFlutterError2, textFieldCharSequenceIsEnabledMessageCompanion);
                return;
            }
            return;
        }
        TextFieldBuffer textFieldBuffer = new TextFieldBuffer(textFieldCharSequenceIsEnabledMessageCompanion, textFieldState.IsEnabledMessage.getFlutterError(), textFieldCharSequenceFlutterError2);
        inputTransformation.IsEnabledMessage(textFieldCharSequenceFlutterError2, textFieldBuffer);
        TextFieldCharSequence textFieldCharSequenceIsEnabledMessageCompanion2 = TextFieldCharSequenceKt.IsEnabledMessageCompanion(textFieldBuffer.ColorUtils.toString(), textFieldBuffer.IsEnabledMessageCompanion, textFieldCharSequenceIsEnabledMessageCompanion.getIsEnabledMessageCompanion());
        if (Intrinsics.areEqual(textFieldCharSequenceIsEnabledMessageCompanion2, textFieldCharSequenceIsEnabledMessageCompanion)) {
            textFieldState.FlutterError(textFieldCharSequenceIsEnabledMessageCompanion2);
            if (z) {
                textFieldState.IsEnabledMessageCompanion(textFieldCharSequenceFlutterError2, textFieldCharSequenceIsEnabledMessageCompanion);
            }
        } else {
            textFieldState.ColorUtilsCompanion(textFieldCharSequenceIsEnabledMessageCompanion2);
        }
        TextFieldCharSequence textFieldCharSequenceFlutterError3 = textFieldState.FlutterError();
        TextFieldBuffer.ChangeList changeList = textFieldBuffer.FlutterError;
        if (changeList == null) {
            changeList = EmptyChangeList.INSTANCE;
        }
        textFieldState.ColorUtils(textFieldCharSequence, textFieldCharSequenceFlutterError3, changeList, textFieldEditUndoBehavior);
    }

    private TextFieldState(String str, long j) {
        this(str, j, new TextUndoManager(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0), null);
    }

    public final TextFieldCharSequence FlutterError() {
        return (TextFieldCharSequence) this.ColorUtils.getIsEnabledMessage();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextFieldState(selectionInChars=");
        sb.append((Object) TextRange.WakelockPlusApiCompanioncodec2(FlutterError().getColorUtilsCompanion()));
        sb.append(", text=\"");
        sb.append((Object) FlutterError());
        sb.append("\")");
        return sb.toString();
    }

    public static TextFieldBuffer ColorUtils(TextFieldCharSequence p0) {
        return new TextFieldBuffer(p0, null, null, 6, null);
    }

    public final void FlutterError(TextFieldBuffer p0) {
        TextFieldBuffer.ChangeList changeList = p0.FlutterError;
        if (changeList == null) {
            changeList = EmptyChangeList.INSTANCE;
        }
        boolean z = changeList.ColorUtilsCompanion() > 0;
        long j = p0.IsEnabledMessageCompanion;
        EditingBuffer editingBuffer = this.IsEnabledMessage;
        boolean zColorUtils = TextRange.ColorUtils(j, TextRangeKt.FlutterError(editingBuffer.WakelockPlusApiCompanion, editingBuffer.Messages_gKt));
        if (z || (!zColorUtils)) {
            ColorUtilsCompanion(TextFieldCharSequenceKt.IsEnabledMessageCompanion(p0.ColorUtils.toString(), p0.IsEnabledMessageCompanion, null));
        }
        TextUndoManager textUndoManager = this.IsEnabledMessageCompanion;
        textUndoManager.ColorUtils((TextUndoOperation) null);
        UndoManager<TextUndoOperation> undoManager = textUndoManager.ColorUtilsCompanion;
        undoManager.ColorUtils.clear();
        undoManager.ColorUtilsCompanion.clear();
    }

    private final void ColorUtils(TextFieldCharSequence p0, TextFieldCharSequence p1, TextFieldBuffer.ChangeList p2, TextFieldEditUndoBehavior p3) {
        int i = WhenMappings.$EnumSwitchMapping$0[p3.ordinal()];
        if (i == 1) {
            TextUndoManager textUndoManager = this.IsEnabledMessageCompanion;
            textUndoManager.ColorUtils((TextUndoOperation) null);
            UndoManager<TextUndoOperation> undoManager = textUndoManager.ColorUtilsCompanion;
            undoManager.ColorUtils.clear();
            undoManager.ColorUtilsCompanion.clear();
            return;
        }
        if (i == 2) {
            TextUndoManagerKt.FlutterError(this.IsEnabledMessageCompanion, p0, p1, p2, true);
        } else if (i == 3) {
            TextUndoManagerKt.FlutterError(this.IsEnabledMessageCompanion, p0, p1, p2, false);
        }
    }

    private void ColorUtilsCompanion(TextFieldCharSequence p0) {
        boolean z;
        String string = this.IsEnabledMessage.toString();
        EditingBuffer editingBuffer = this.IsEnabledMessage;
        TextFieldCharSequence textFieldCharSequenceIsEnabledMessageCompanion = TextFieldCharSequenceKt.IsEnabledMessageCompanion(string, TextRangeKt.FlutterError(editingBuffer.WakelockPlusApiCompanion, editingBuffer.Messages_gKt), this.IsEnabledMessage.IsEnabledMessage());
        boolean zAreEqual = Intrinsics.areEqual(p0.getIsEnabledMessageCompanion(), this.IsEnabledMessage.IsEnabledMessage());
        boolean z2 = false;
        if (!textFieldCharSequenceIsEnabledMessageCompanion.ColorUtilsCompanion(p0)) {
            this.IsEnabledMessage = new EditingBuffer(p0.toString(), p0.getColorUtilsCompanion(), (DefaultConstructorMarker) null);
            z = false;
            z2 = true;
        } else if (TextRange.ColorUtils(textFieldCharSequenceIsEnabledMessageCompanion.getColorUtilsCompanion(), p0.getColorUtilsCompanion())) {
            z = false;
        } else {
            EditingBuffer editingBuffer2 = this.IsEnabledMessage;
            int iMessages_gKt = TextRange.Messages_gKt(p0.getColorUtilsCompanion());
            int iIsEnabledMessage = TextRange.IsEnabledMessage(p0.getColorUtilsCompanion());
            int iCoerceIn = RangesKt.coerceIn(iMessages_gKt, 0, editingBuffer2.ColorUtils.length());
            int iCoerceIn2 = RangesKt.coerceIn(iIsEnabledMessage, 0, editingBuffer2.ColorUtils.length());
            editingBuffer2.FlutterError(iCoerceIn);
            editingBuffer2.IsEnabledMessageCompanion(iCoerceIn2);
            z = true;
        }
        TextRange isEnabledMessageCompanion = p0.getIsEnabledMessageCompanion();
        if (isEnabledMessageCompanion != null && !TextRange.ColorUtils(isEnabledMessageCompanion.Messages_gKt)) {
            this.IsEnabledMessage.FlutterError(TextRange.ToggleMessageCompanion(isEnabledMessageCompanion.Messages_gKt), TextRange.ToggleMessage(isEnabledMessageCompanion.Messages_gKt));
        } else {
            EditingBuffer editingBuffer3 = this.IsEnabledMessage;
            editingBuffer3.IsEnabledMessage = -1;
            editingBuffer3.ColorUtilsCompanion = -1;
        }
        if (z2 || (!z && (!zAreEqual))) {
            EditingBuffer editingBuffer4 = this.IsEnabledMessage;
            editingBuffer4.IsEnabledMessage = -1;
            editingBuffer4.ColorUtilsCompanion = -1;
        }
        if (!z2) {
            p0 = textFieldCharSequenceIsEnabledMessageCompanion;
        }
        EditingBuffer editingBuffer5 = this.IsEnabledMessage;
        TextFieldCharSequence textFieldCharSequenceIsEnabledMessageCompanion2 = TextFieldCharSequenceKt.IsEnabledMessageCompanion(p0, TextRangeKt.FlutterError(editingBuffer5.WakelockPlusApiCompanion, editingBuffer5.Messages_gKt), this.IsEnabledMessage.IsEnabledMessage());
        FlutterError(textFieldCharSequenceIsEnabledMessageCompanion2);
        IsEnabledMessageCompanion(textFieldCharSequenceIsEnabledMessageCompanion, textFieldCharSequenceIsEnabledMessageCompanion2);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/text2/input/TextFieldState$Saver;", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/text2/input/TextFieldState;", "", "<init>", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Saver implements androidx.compose.runtime.saveable.Saver<TextFieldState, Object> {
        public static final Saver INSTANCE = new Saver();

        private Saver() {
        }

        @Override // androidx.compose.runtime.saveable.Saver
        public final /* synthetic */ Object ColorUtils(SaverScope saverScope, TextFieldState textFieldState) {
            TextFieldState textFieldState2 = textFieldState;
            String string = textFieldState2.FlutterError().toString();
            Integer numValueOf = Integer.valueOf(TextRange.Messages_gKt(textFieldState2.FlutterError().getColorUtilsCompanion()));
            Integer numValueOf2 = Integer.valueOf(TextRange.IsEnabledMessage(textFieldState2.FlutterError().getColorUtilsCompanion()));
            TextUndoManager.Companion.Saver saver = TextUndoManager.Companion.Saver.INSTANCE;
            return CollectionsKt.listOf(string, numValueOf, numValueOf2, TextUndoManager.Companion.Saver.ColorUtils2(saverScope, textFieldState2.getIsEnabledMessageCompanion()));
        }

        @Override // androidx.compose.runtime.saveable.Saver
        public final /* synthetic */ TextFieldState ColorUtils(Object obj) {
            Intrinsics.checkNotNull(obj, "");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Object obj3 = list.get(1);
            Object obj4 = list.get(2);
            Object obj5 = list.get(3);
            Intrinsics.checkNotNull(obj2, "");
            String str = (String) obj2;
            Intrinsics.checkNotNull(obj3, "");
            int iIntValue = ((Integer) obj3).intValue();
            Intrinsics.checkNotNull(obj4, "");
            long jFlutterError = TextRangeKt.FlutterError(iIntValue, ((Integer) obj4).intValue());
            TextUndoManager.Companion.Saver saver = TextUndoManager.Companion.Saver.INSTANCE;
            Intrinsics.checkNotNull(obj5);
            TextUndoManager textUndoManagerColorUtilsCompanion = TextUndoManager.Companion.Saver.ColorUtilsCompanion(obj5);
            Intrinsics.checkNotNull(textUndoManagerColorUtilsCompanion);
            return new TextFieldState(str, jFlutterError, textUndoManagerColorUtilsCompanion, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void FlutterError(TextFieldCharSequence textFieldCharSequence) {
        this.ColorUtils.IsEnabledMessage(textFieldCharSequence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void IsEnabledMessageCompanion(TextFieldCharSequence p0, TextFieldCharSequence p1) {
        MutableVector<NotifyImeListener> mutableVector = this.ColorUtilsCompanion;
        int i = mutableVector.ColorUtils;
        if (i > 0) {
            NotifyImeListener[] notifyImeListenerArr = mutableVector.IsEnabledMessage;
            int i2 = 0;
            do {
                notifyImeListenerArr[i2].ColorUtilsCompanion(p0, p1);
                i2++;
            } while (i2 < i);
        }
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final UndoState getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final TextUndoManager getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TextFieldEditUndoBehavior.values().length];
            try {
                iArr[TextFieldEditUndoBehavior.ClearHistory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TextFieldEditUndoBehavior.MergeIfPossible.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TextFieldEditUndoBehavior.NeverMerge.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ TextFieldState(String str, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j);
    }

    public /* synthetic */ TextFieldState(String str, long j, TextUndoManager textUndoManager, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, textUndoManager);
    }
}
