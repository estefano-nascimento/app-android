package androidx.compose.foundation.text2;

import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text2.input.EmptyChangeList;
import androidx.compose.foundation.text2.input.InputTransformation;
import androidx.compose.foundation.text2.input.TextFieldBuffer;
import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.ui.text.TextRange;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR+\u0010\n\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\f8A@CX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\n\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0012"}, d2 = {"Landroidx/compose/foundation/text2/PasswordRevealFilter;", "Landroidx/compose/foundation/text2/input/InputTransformation;", "Lkotlin/Function0;", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "Landroidx/compose/foundation/text2/input/TextFieldBuffer;", "p1", "IsEnabledMessage", "(Landroidx/compose/foundation/text2/input/TextFieldCharSequence;Landroidx/compose/foundation/text2/input/TextFieldBuffer;)V", "", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/MutableIntState;", "ColorUtilsCompanion", "()I", "(I)V", "Lkotlin/jvm/functions/Function0;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PasswordRevealFilter implements InputTransformation {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function0<Unit> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableIntState IsEnabledMessage = SnapshotIntStateKt.ColorUtils(-1);

    public PasswordRevealFilter(Function0<Unit> function0) {
        this.FlutterError = function0;
    }

    public final int ColorUtilsCompanion() {
        return this.IsEnabledMessage.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.foundation.text2.input.InputTransformation
    public final void IsEnabledMessage(TextFieldCharSequence p0, TextFieldBuffer p1) {
        TextFieldBuffer.ChangeList changeList = p1.FlutterError;
        if (changeList == null) {
            changeList = EmptyChangeList.INSTANCE;
        }
        if (changeList.ColorUtilsCompanion() == 1) {
            TextFieldBuffer.ChangeList changeList2 = p1.FlutterError;
            if (changeList2 == null) {
                changeList2 = EmptyChangeList.INSTANCE;
            }
            if (TextRange.FlutterError(changeList2.ColorUtils(0)) == 1) {
                TextFieldBuffer.ChangeList changeList3 = p1.FlutterError;
                if (changeList3 == null) {
                    changeList3 = EmptyChangeList.INSTANCE;
                }
                if (TextRange.FlutterError(changeList3.IsEnabledMessage(0)) == 0 && !(!TextRange.ColorUtils(p1.IsEnabledMessageCompanion))) {
                    TextFieldBuffer.ChangeList changeList4 = p1.FlutterError;
                    if (changeList4 == null) {
                        changeList4 = EmptyChangeList.INSTANCE;
                    }
                    int iToggleMessageCompanion = TextRange.ToggleMessageCompanion(changeList4.ColorUtils(0));
                    if (ColorUtilsCompanion() != iToggleMessageCompanion) {
                        this.FlutterError.invoke();
                        IsEnabledMessage(iToggleMessageCompanion);
                        return;
                    }
                    return;
                }
            }
        }
        IsEnabledMessage(-1);
    }

    final void IsEnabledMessage(int i) {
        this.IsEnabledMessage.IsEnabledMessageCompanion(i);
    }

    @Override // androidx.compose.foundation.text2.input.InputTransformation
    public final /* synthetic */ KeyboardOptions IsEnabledMessage() {
        return InputTransformation.CC.FlutterError();
    }
}
