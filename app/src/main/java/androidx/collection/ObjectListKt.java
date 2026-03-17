package androidx.collection;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u001c\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "IsEnabledMessage", "[Ljava/lang/Object;", "ColorUtils", "Landroidx/collection/ObjectList;", "IsEnabledMessageCompanion", "Landroidx/collection/ObjectList;", "ColorUtilsCompanion"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ObjectListKt {
    private static final Object[] IsEnabledMessage = new Object[0];
    private static final ObjectList<Object> IsEnabledMessageCompanion = new MutableObjectList(0);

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
