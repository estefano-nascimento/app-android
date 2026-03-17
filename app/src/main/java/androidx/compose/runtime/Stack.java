package androidx.compose.runtime;

import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0006\u0010\u0007R$\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00028\u00000\bj\b\u0012\u0004\u0012\u00028\u0000`\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\n"}, d2 = {"Landroidx/compose/runtime/Stack;", "T", "", "<init>", "()V", "", "IsEnabledMessage", "()[Ljava/lang/Object;", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "Ljava/util/ArrayList;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Stack<T> {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final ArrayList<T> IsEnabledMessageCompanion = new ArrayList<>();

    public final T[] IsEnabledMessage() {
        int size = this.IsEnabledMessageCompanion.size();
        T[] tArr = (T[]) new Object[size];
        for (int i = 0; i < size; i++) {
            tArr[i] = this.IsEnabledMessageCompanion.get(i);
        }
        return tArr;
    }
}
