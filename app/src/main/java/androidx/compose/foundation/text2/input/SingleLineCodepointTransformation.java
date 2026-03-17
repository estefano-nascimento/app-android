package androidx.compose.foundation.text2.input;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/compose/foundation/text2/input/SingleLineCodepointTransformation;", "Landroidx/compose/foundation/text2/input/CodepointTransformation;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "p0", "p1", "IsEnabledMessage", "(II)I"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SingleLineCodepointTransformation implements CodepointTransformation {
    public static final SingleLineCodepointTransformation INSTANCE = new SingleLineCodepointTransformation();

    @Override // androidx.compose.foundation.text2.input.CodepointTransformation
    public final int IsEnabledMessage(int p0, int p1) {
        if (p1 == 10) {
            return 32;
        }
        if (p1 == 13) {
            return 65279;
        }
        return p1;
    }

    private SingleLineCodepointTransformation() {
    }

    public final String toString() {
        return "SingleLineCodepointTransformation";
    }
}
