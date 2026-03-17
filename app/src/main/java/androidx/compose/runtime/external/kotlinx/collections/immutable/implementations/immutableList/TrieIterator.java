package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import io.ktor.http.LinkHeader;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B/\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0011J\u0010\u0010\u0012\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\rJ7\u0010\u0014\u001a\u00020\u000e2\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0014\u0010\u000bR\u0016\u0010\u0015\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\f\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u001e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0019"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/TrieIterator;", "E", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/AbstractListIterator;", "", "", "p0", "", "p1", "p2", "p3", "<init>", "([Ljava/lang/Object;III)V", "ColorUtils", "()Ljava/lang/Object;", "", "IsEnabledMessageCompanion", "(II)V", "(I)V", LinkHeader.Rel.Next, "previous", "IsEnabledMessage", "FlutterError", "I", "", "Z", "[Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TrieIterator<E> extends AbstractListIterator<E> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Object[] IsEnabledMessageCompanion;
    private int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private boolean ColorUtils;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public TrieIterator(Object[] objArr, int i, int i2, int i3) {
        super(i, i2);
        this.FlutterError = i3;
        Object[] objArr2 = new Object[i3];
        this.IsEnabledMessageCompanion = objArr2;
        ?? r5 = i == i2 ? 1 : 0;
        this.ColorUtils = r5;
        objArr2[0] = objArr;
        IsEnabledMessageCompanion(i - r5, 1);
    }

    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final void IsEnabledMessage(Object[] p0, int p1, int p2, int p3) {
        FlutterError(p1);
        ColorUtilsCompanion(p2);
        this.FlutterError = p3;
        if (this.IsEnabledMessageCompanion.length < p3) {
            this.IsEnabledMessageCompanion = new Object[p3];
        }
        this.IsEnabledMessageCompanion[0] = p0;
        ?? r0 = p1 == p2 ? 1 : 0;
        this.ColorUtils = r0;
        IsEnabledMessageCompanion(p1 - r0, 1);
    }

    private final void IsEnabledMessageCompanion(int p0, int p1) {
        int i = (this.FlutterError - p1) * 5;
        while (p1 < this.FlutterError) {
            Object[] objArr = this.IsEnabledMessageCompanion;
            Object obj = objArr[p1 - 1];
            Intrinsics.checkNotNull(obj, "");
            objArr[p1] = ((Object[]) obj)[UtilsKt.FlutterError(p0, i)];
            i -= 5;
            p1++;
        }
    }

    private final void IsEnabledMessageCompanion(int p0) {
        int i = 0;
        while (UtilsKt.FlutterError(getColorUtilsCompanion(), i) == p0) {
            i += 5;
        }
        if (i > 0) {
            IsEnabledMessageCompanion(getColorUtilsCompanion(), ((this.FlutterError - 1) - (i / 5)) + 1);
        }
    }

    private final E ColorUtils() {
        int colorUtilsCompanion = getColorUtilsCompanion();
        Object obj = this.IsEnabledMessageCompanion[this.FlutterError - 1];
        Intrinsics.checkNotNull(obj, "");
        return (E) ((Object[]) obj)[colorUtilsCompanion & 31];
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractListIterator, java.util.ListIterator, java.util.Iterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        E eColorUtils = ColorUtils();
        FlutterError(getColorUtilsCompanion() + 1);
        if (getColorUtilsCompanion() == getFlutterError()) {
            this.ColorUtils = true;
            return eColorUtils;
        }
        IsEnabledMessageCompanion(0);
        return eColorUtils;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        FlutterError(getColorUtilsCompanion() - 1);
        if (this.ColorUtils) {
            this.ColorUtils = false;
            return ColorUtils();
        }
        IsEnabledMessageCompanion(31);
        return ColorUtils();
    }
}
