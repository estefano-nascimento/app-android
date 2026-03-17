package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.text2.input.TextFieldBuffer;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\t\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/text2/input/EmptyChangeList;", "Landroidx/compose/foundation/text2/input/TextFieldBuffer$ChangeList;", "<init>", "()V", "", "p0", "Landroidx/compose/ui/text/TextRange;", "IsEnabledMessage", "(I)J", "ColorUtils", "ColorUtilsCompanion", "()I"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EmptyChangeList implements TextFieldBuffer.ChangeList {
    public static final EmptyChangeList INSTANCE = new EmptyChangeList();

    @Override // androidx.compose.foundation.text2.input.TextFieldBuffer.ChangeList
    public final int ColorUtilsCompanion() {
        return 0;
    }

    private EmptyChangeList() {
    }

    @Override // androidx.compose.foundation.text2.input.TextFieldBuffer.ChangeList
    public final long ColorUtils(int p0) {
        throw new IndexOutOfBoundsException();
    }

    @Override // androidx.compose.foundation.text2.input.TextFieldBuffer.ChangeList
    public final long IsEnabledMessage(int p0) {
        throw new IndexOutOfBoundsException();
    }
}
