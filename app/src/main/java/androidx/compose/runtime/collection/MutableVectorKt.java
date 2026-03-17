package androidx.compose.runtime.collection;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class MutableVectorKt {
    public static final /* synthetic */ void FlutterError(List list, int i) {
        int size = list.size();
        if (i < 0 || i >= size) {
            StringBuilder sb = new StringBuilder("Index ");
            sb.append(i);
            sb.append(" is out of bounds. The list has ");
            sb.append(size);
            sb.append(" elements.");
            throw new IndexOutOfBoundsException(sb.toString());
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(List list, int i, int i2) {
        int size = list.size();
        if (i > i2) {
            StringBuilder sb = new StringBuilder("Indices are out of order. fromIndex (");
            sb.append(i);
            sb.append(") is greater than toIndex (");
            sb.append(i2);
            sb.append(").");
            throw new IllegalArgumentException(sb.toString());
        }
        if (i < 0) {
            StringBuilder sb2 = new StringBuilder("fromIndex (");
            sb2.append(i);
            sb2.append(") is less than 0.");
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i2 <= size) {
            return;
        }
        StringBuilder sb3 = new StringBuilder("toIndex (");
        sb3.append(i2);
        sb3.append(") is more than than the list size (");
        sb3.append(size);
        sb3.append(')');
        throw new IndexOutOfBoundsException(sb3.toString());
    }
}
