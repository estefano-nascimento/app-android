package androidx.collection;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/collection/MutableIntList;", "Landroidx/collection/IntList;", "", "p0", "<init>", "(I)V", "", "IsEnabledMessage", "(I)Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MutableIntList extends IntList {
    public /* synthetic */ MutableIntList(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 16 : i);
    }

    public MutableIntList(int i) {
        super(i, null);
    }

    public final boolean IsEnabledMessage(int p0) {
        int i = this.IsEnabledMessageCompanion + 1;
        int[] iArr = this.IsEnabledMessage;
        if (iArr.length < i) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(i, (iArr.length * 3) / 2));
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "");
            this.IsEnabledMessage = iArrCopyOf;
        }
        this.IsEnabledMessage[this.IsEnabledMessageCompanion] = p0;
        this.IsEnabledMessageCompanion++;
        return true;
    }

    public MutableIntList() {
        this(0, 1, null);
    }
}
