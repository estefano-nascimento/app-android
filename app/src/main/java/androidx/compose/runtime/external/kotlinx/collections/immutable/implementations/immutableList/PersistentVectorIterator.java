package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import io.ktor.http.LinkHeader;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B=\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\bX\u0088\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorIterator;", "T", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/AbstractListIterator;", "", "", "p0", "p1", "", "p2", "p3", "p4", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;III)V", LinkHeader.Rel.Next, "()Ljava/lang/Object;", "previous", "IsEnabledMessageCompanion", "[Ljava/lang/Object;", "ColorUtilsCompanion", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/TrieIterator;", "IsEnabledMessage", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/TrieIterator;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PersistentVectorIterator<T> extends AbstractListIterator<T> {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final TrieIterator<T> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final T[] ColorUtilsCompanion;

    public PersistentVectorIterator(Object[] objArr, T[] tArr, int i, int i2, int i3) {
        super(i, i2);
        this.ColorUtilsCompanion = tArr;
        int iIsEnabledMessageCompanion = UtilsKt.IsEnabledMessageCompanion(i2);
        this.ColorUtils = new TrieIterator<>(objArr, RangesKt.coerceAtMost(i, iIsEnabledMessageCompanion), iIsEnabledMessageCompanion, i3);
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator, java.util.ListIterator, java.util.Iterator
    public final T next() {
        if (hasNext()) {
            if (this.ColorUtils.hasNext()) {
                FlutterError(getColorUtilsCompanion() + 1);
                return this.ColorUtils.next();
            }
            T[] tArr = this.ColorUtilsCompanion;
            int colorUtilsCompanion = getColorUtilsCompanion();
            FlutterError(colorUtilsCompanion + 1);
            return tArr[colorUtilsCompanion - this.ColorUtils.getFlutterError()];
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final T previous() {
        if (hasPrevious()) {
            if (getColorUtilsCompanion() > this.ColorUtils.getFlutterError()) {
                T[] tArr = this.ColorUtilsCompanion;
                FlutterError(getColorUtilsCompanion() - 1);
                return tArr[getColorUtilsCompanion() - this.ColorUtils.getFlutterError()];
            }
            FlutterError(getColorUtilsCompanion() - 1);
            return this.ColorUtils.previous();
        }
        throw new NoSuchElementException();
    }
}
