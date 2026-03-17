package androidx.compose.ui.node;

import androidx.compose.ui.Modifier;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010*\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002,-B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0004J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\r\u001a\u00020\fH\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0014\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0014\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0018J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001c2\u0006\u0010\b\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\u001d\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\u0004J3\u0010\"\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\u0004\b\"\u0010\u0015J%\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\b\u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00020\u001fH\u0016¢\u0006\u0004\b#\u0010$R\u0016\u0010!\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010&R\u0016\u0010\r\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001e\u0010'\u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020\u001f8\u0017@RX\u0096\u000e¢\u0006\u0006\n\u0004\b\r\u0010(R\u001e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010+\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/node/HitTestResult;", "", "Landroidx/compose/ui/Modifier$Node;", "<init>", "()V", "", "clear", "", "p0", "", "containsAll", "(Ljava/util/Collection;)Z", "Landroidx/compose/ui/node/DistanceAndInLayer;", "FlutterError", "()J", "", "p1", "p2", "Lkotlin/Function0;", "p3", "ColorUtils", "(Landroidx/compose/ui/Modifier$Node;FZLkotlin/jvm/functions/Function0;)V", "isEmpty", "()Z", "(FZ)Z", "", "iterator", "()Ljava/util/Iterator;", "", "listIterator", "()Ljava/util/ListIterator;", "", "(I)Ljava/util/ListIterator;", "IsEnabledMessage", "ColorUtilsCompanion", "subList", "(II)Ljava/util/List;", "", "[J", "IsEnabledMessageCompanion", "I", "", "", "[Ljava/lang/Object;", "HitTestResultIterator", "SubList"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class HitTestResult implements List<Modifier.Node>, KMappedMarker {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public int IsEnabledMessageCompanion;
    private Object[] ColorUtils = new Object[16];

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private long[] IsEnabledMessage = new long[16];

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    int FlutterError = -1;

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof Modifier.Node) && indexOf((Modifier.Node) obj) != -1;
    }

    @Override // java.util.List
    public final /* synthetic */ Modifier.Node get(int i) {
        Object obj = this.ColorUtils[i];
        Intrinsics.checkNotNull(obj, "");
        return (Modifier.Node) obj;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Modifier.Node)) {
            return -1;
        }
        Modifier.Node node = (Modifier.Node) obj;
        int lastIndex = CollectionsKt.getLastIndex(this);
        if (lastIndex >= 0) {
            int i = 0;
            while (!Intrinsics.areEqual(this.ColorUtils[i], node)) {
                if (i != lastIndex) {
                    i++;
                }
            }
            return i;
        }
        return -1;
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Modifier.Node)) {
            return -1;
        }
        Modifier.Node node = (Modifier.Node) obj;
        for (int lastIndex = CollectionsKt.getLastIndex(this); lastIndex >= 0; lastIndex--) {
            if (Intrinsics.areEqual(this.ColorUtils[lastIndex], node)) {
                return lastIndex;
            }
        }
        return -1;
    }

    private final void IsEnabledMessage() {
        int i = this.FlutterError + 1;
        int lastIndex = CollectionsKt.getLastIndex(this);
        if (i <= lastIndex) {
            while (true) {
                this.ColorUtils[i] = null;
                if (i == lastIndex) {
                    break;
                } else {
                    i++;
                }
            }
        }
        this.IsEnabledMessageCompanion = this.FlutterError + 1;
    }

    /* JADX WARN: Failed to inline method: androidx.compose.ui.node.HitTestResultKt.ColorUtils(float, boolean):long */
    /* JADX WARN: Unknown register number '(r7v0 'p2' boolean)' in method call: androidx.compose.ui.node.HitTestResultKt.ColorUtils(float, boolean):long */
    public final boolean ColorUtils(float p0, boolean p1) {
        if (this.FlutterError == CollectionsKt.getLastIndex(this)) {
            return true;
        }
        return DistanceAndInLayer.IsEnabledMessage(FlutterError(), HitTestResultKt.ColorUtils(p0, p1)) > 0;
    }

    /* JADX WARN: Failed to inline method: androidx.compose.ui.node.HitTestResultKt.ColorUtils(float, boolean):long */
    /* JADX WARN: Unknown register number '(r7v0 'p2' boolean)' in method call: androidx.compose.ui.node.HitTestResultKt.ColorUtils(float, boolean):long */
    final long FlutterError() {
        long jColorUtils = HitTestResultKt.ColorUtils(Float.POSITIVE_INFINITY, false);
        int i = this.FlutterError + 1;
        int lastIndex = CollectionsKt.getLastIndex(this);
        if (i <= lastIndex) {
            while (true) {
                long jIsEnabledMessage = DistanceAndInLayer.IsEnabledMessage(this.IsEnabledMessage[i]);
                if (DistanceAndInLayer.IsEnabledMessage(jIsEnabledMessage, jColorUtils) < 0) {
                    jColorUtils = jIsEnabledMessage;
                }
                if (DistanceAndInLayer.FlutterError(jColorUtils) < 0.0f && DistanceAndInLayer.ColorUtils(jColorUtils)) {
                    return jColorUtils;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return jColorUtils;
    }

    /* JADX WARN: Failed to inline method: androidx.compose.ui.node.HitTestResultKt.ColorUtils(float, boolean):long */
    /* JADX WARN: Unknown register number '(r7v0 'p2' boolean)' in method call: androidx.compose.ui.node.HitTestResultKt.ColorUtils(float, boolean):long */
    public final void ColorUtils(Modifier.Node p0, float p1, boolean p2, Function0<Unit> p3) {
        int i = this.FlutterError;
        int i2 = i + 1;
        this.FlutterError = i2;
        Object[] objArr = this.ColorUtils;
        if (i2 >= objArr.length) {
            int length = objArr.length + 16;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
            this.ColorUtils = objArrCopyOf;
            long[] jArrCopyOf = Arrays.copyOf(this.IsEnabledMessage, length);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "");
            this.IsEnabledMessage = jArrCopyOf;
        }
        Object[] objArr2 = this.ColorUtils;
        int i3 = this.FlutterError;
        objArr2[i3] = p0;
        this.IsEnabledMessage[i3] = HitTestResultKt.ColorUtils(p1, p2);
        IsEnabledMessage();
        p3.invoke();
        this.FlutterError = i;
    }

    public final void ColorUtilsCompanion(Modifier.Node p0, float p1, boolean p2, Function0<Unit> p3) {
        HitTestResult hitTestResult = this;
        if (this.FlutterError == CollectionsKt.getLastIndex(hitTestResult)) {
            ColorUtils(p0, p1, p2, p3);
            if (this.FlutterError + 1 == CollectionsKt.getLastIndex(hitTestResult)) {
                IsEnabledMessage();
                return;
            }
            return;
        }
        long jFlutterError = FlutterError();
        int i = this.FlutterError;
        this.FlutterError = CollectionsKt.getLastIndex(hitTestResult);
        ColorUtils(p0, p1, p2, p3);
        if (this.FlutterError + 1 < CollectionsKt.getLastIndex(hitTestResult) && DistanceAndInLayer.IsEnabledMessage(jFlutterError, FlutterError()) > 0) {
            int i2 = this.FlutterError + 1;
            int i3 = i + 1;
            Object[] objArr = this.ColorUtils;
            ArraysKt.copyInto(objArr, objArr, i3, i2, getIsEnabledMessageCompanion());
            long[] jArr = this.IsEnabledMessage;
            ArraysKt.copyInto(jArr, jArr, i3, i2, getIsEnabledMessageCompanion());
            this.FlutterError = ((getIsEnabledMessageCompanion() + i) - this.FlutterError) - 1;
        }
        IsEnabledMessage();
        this.FlutterError = i;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection<? extends Object> p0) {
        Iterator<T> it = p0.iterator();
        while (it.hasNext()) {
            if (!contains((Modifier.Node) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return getIsEnabledMessageCompanion() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator<Modifier.Node> iterator() {
        return new HitTestResultIterator(this, 0, 0, 0, 7, null);
    }

    @Override // java.util.List
    public final ListIterator<Modifier.Node> listIterator() {
        return new HitTestResultIterator(this, 0, 0, 0, 7, null);
    }

    @Override // java.util.List
    public final ListIterator<Modifier.Node> listIterator(int p0) {
        return new HitTestResultIterator(this, p0, 0, 0, 6, null);
    }

    @Override // java.util.List
    public final List<Modifier.Node> subList(int p0, int p1) {
        return new SubList(p0, p1);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.FlutterError = -1;
        IsEnabledMessage();
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010*\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u00038\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0010\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011"}, d2 = {"Landroidx/compose/ui/node/HitTestResult$HitTestResultIterator;", "", "Landroidx/compose/ui/Modifier$Node;", "", "p0", "p1", "p2", "<init>", "(Landroidx/compose/ui/node/HitTestResult;III)V", "", "hasNext", "()Z", "hasPrevious", "nextIndex", "()I", "previousIndex", "ColorUtils", "I", "ColorUtilsCompanion", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class HitTestResultIterator implements ListIterator<Modifier.Node>, KMappedMarker {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        public int ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final int ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final int IsEnabledMessage;

        public HitTestResultIterator(int i, int i2, int i3) {
            this.ColorUtilsCompanion = i;
            this.IsEnabledMessage = i2;
            this.ColorUtils = i3;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final /* synthetic */ Object next() {
            Object[] objArr = HitTestResult.this.ColorUtils;
            int i = this.ColorUtilsCompanion;
            this.ColorUtilsCompanion = i + 1;
            Object obj = objArr[i];
            Intrinsics.checkNotNull(obj, "");
            return (Modifier.Node) obj;
        }

        @Override // java.util.ListIterator
        public final /* synthetic */ Modifier.Node previous() {
            Object[] objArr = HitTestResult.this.ColorUtils;
            int i = this.ColorUtilsCompanion - 1;
            this.ColorUtilsCompanion = i;
            Object obj = objArr[i];
            Intrinsics.checkNotNull(obj, "");
            return (Modifier.Node) obj;
        }

        public /* synthetic */ HitTestResultIterator(HitTestResult hitTestResult, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? hitTestResult.getIsEnabledMessageCompanion() : i3);
        }

        @Override // java.util.ListIterator
        public final /* synthetic */ void set(Modifier.Node node) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return (this.ColorUtilsCompanion - this.IsEnabledMessage) - 1;
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.ColorUtilsCompanion - this.IsEnabledMessage;
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.ColorUtilsCompanion > this.IsEnabledMessage;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public final boolean hasNext() {
            return this.ColorUtilsCompanion < this.ColorUtils;
        }

        @Override // java.util.ListIterator
        public final /* synthetic */ void add(Modifier.Node node) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010*\n\u0002\b\t\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0014J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0017\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018"}, d2 = {"Landroidx/compose/ui/node/HitTestResult$SubList;", "", "Landroidx/compose/ui/Modifier$Node;", "", "p0", "p1", "<init>", "(Landroidx/compose/ui/node/HitTestResult;II)V", "", "", "containsAll", "(Ljava/util/Collection;)Z", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "subList", "(II)Ljava/util/List;", "ColorUtils", "I", "FlutterError", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class SubList implements List<Modifier.Node>, KMappedMarker {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final int ColorUtils;

        public SubList(int i, int i2) {
            this.ColorUtils = i;
            this.FlutterError = i2;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean contains(Object obj) {
            return (obj instanceof Modifier.Node) && indexOf((Modifier.Node) obj) != -1;
        }

        @Override // java.util.List
        public final /* synthetic */ Modifier.Node get(int i) {
            Object obj = HitTestResult.this.ColorUtils[i + this.ColorUtils];
            Intrinsics.checkNotNull(obj, "");
            return (Modifier.Node) obj;
        }

        @Override // java.util.List
        public final int indexOf(Object obj) {
            if (!(obj instanceof Modifier.Node)) {
                return -1;
            }
            Modifier.Node node = (Modifier.Node) obj;
            int i = this.ColorUtils;
            int i2 = this.FlutterError;
            if (i <= i2) {
                while (!Intrinsics.areEqual(HitTestResult.this.ColorUtils[i], node)) {
                    if (i != i2) {
                        i++;
                    }
                }
                return i - this.ColorUtils;
            }
            return -1;
        }

        @Override // java.util.List
        public final int lastIndexOf(Object obj) {
            if (!(obj instanceof Modifier.Node)) {
                return -1;
            }
            Modifier.Node node = (Modifier.Node) obj;
            int i = this.FlutterError;
            int i2 = this.ColorUtils;
            if (i2 <= i) {
                while (!Intrinsics.areEqual(HitTestResult.this.ColorUtils[i], node)) {
                    if (i != i2) {
                        i--;
                    }
                }
                return i - this.ColorUtils;
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean containsAll(Collection<? extends Object> p0) {
            Iterator<T> it = p0.iterator();
            while (it.hasNext()) {
                if (!contains((Modifier.Node) it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List, java.util.Collection
        public final boolean isEmpty() {
            return size() == 0;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public final Iterator<Modifier.Node> iterator() {
            HitTestResult hitTestResult = HitTestResult.this;
            int i = this.ColorUtils;
            return hitTestResult.new HitTestResultIterator(i, i, this.FlutterError);
        }

        @Override // java.util.List
        public final ListIterator<Modifier.Node> listIterator() {
            HitTestResult hitTestResult = HitTestResult.this;
            int i = this.ColorUtils;
            return hitTestResult.new HitTestResultIterator(i, i, this.FlutterError);
        }

        @Override // java.util.List
        public final ListIterator<Modifier.Node> listIterator(int p0) {
            HitTestResult hitTestResult = HitTestResult.this;
            int i = this.ColorUtils;
            return hitTestResult.new HitTestResultIterator(p0 + i, i, this.FlutterError);
        }

        @Override // java.util.List
        public final List<Modifier.Node> subList(int p0, int p1) {
            HitTestResult hitTestResult = HitTestResult.this;
            int i = this.ColorUtils;
            return hitTestResult.new SubList(p0 + i, i + p1);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return this.FlutterError - this.ColorUtils;
        }

        @Override // java.util.List, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) CollectionToArray.toArray(this, tArr);
        }

        @Override // java.util.List, java.util.Collection
        public final Object[] toArray() {
            return CollectionToArray.toArray(this);
        }

        @Override // java.util.List
        public final void sort(Comparator<? super Modifier.Node> comparator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public final /* synthetic */ Modifier.Node set(int i, Modifier.Node node) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final boolean retainAll(Collection<? extends Object> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public final void replaceAll(UnaryOperator<Modifier.Node> unaryOperator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final boolean removeAll(Collection<? extends Object> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public final /* synthetic */ Modifier.Node remove(int i) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final boolean addAll(Collection<? extends Modifier.Node> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public final boolean addAll(int i, Collection<? extends Modifier.Node> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final /* synthetic */ boolean add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public final /* synthetic */ void add(int i, Modifier.Node node) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.List, java.util.Collection
    /* JADX INFO: renamed from: size, reason: from getter */
    public final /* bridge */ int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // java.util.List, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.toArray(this, tArr);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.List
    public final void sort(Comparator<? super Modifier.Node> comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* synthetic */ Modifier.Node set(int i, Modifier.Node node) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator<Modifier.Node> unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* synthetic */ Modifier.Node remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection<? extends Modifier.Node> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection<? extends Modifier.Node> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* synthetic */ void add(int i, Modifier.Node node) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
