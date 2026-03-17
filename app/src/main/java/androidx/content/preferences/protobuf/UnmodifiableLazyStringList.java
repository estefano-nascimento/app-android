package androidx.content.preferences.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public class UnmodifiableLazyStringList extends AbstractList<String> implements LazyStringList, RandomAccess {
    private final LazyStringList ColorUtilsCompanion;

    @Override // androidx.content.preferences.protobuf.LazyStringList
    public final LazyStringList ColorUtilsCompanion() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int i) {
        return (String) this.ColorUtilsCompanion.get(i);
    }

    public UnmodifiableLazyStringList(LazyStringList lazyStringList) {
        this.ColorUtilsCompanion = lazyStringList;
    }

    @Override // androidx.content.preferences.protobuf.LazyStringList
    public final Object ColorUtilsCompanion(int i) {
        return this.ColorUtilsCompanion.ColorUtilsCompanion(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.ColorUtilsCompanion.size();
    }

    @Override // androidx.content.preferences.protobuf.LazyStringList
    public final void FlutterError(ByteString byteString) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(int i) {
        return new ListIterator<String>(i) { // from class: androidx.datastore.preferences.protobuf.UnmodifiableLazyStringList.1
            final /* synthetic */ int ColorUtils;
            ListIterator<String> ColorUtilsCompanion;

            {
                this.ColorUtils = i;
                this.ColorUtilsCompanion = UnmodifiableLazyStringList.this.ColorUtilsCompanion.listIterator(i);
            }

            @Override // java.util.ListIterator
            public /* synthetic */ void add(String str) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public /* bridge */ /* synthetic */ Object next() {
                return this.ColorUtilsCompanion.next();
            }

            @Override // java.util.ListIterator
            public /* bridge */ /* synthetic */ String previous() {
                return this.ColorUtilsCompanion.previous();
            }

            @Override // java.util.ListIterator
            public /* synthetic */ void set(String str) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.ColorUtilsCompanion.hasNext();
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.ColorUtilsCompanion.hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.ColorUtilsCompanion.nextIndex();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.ColorUtilsCompanion.previousIndex();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new Iterator<String>() { // from class: androidx.datastore.preferences.protobuf.UnmodifiableLazyStringList.2
            Iterator<String> FlutterError;

            {
                this.FlutterError = UnmodifiableLazyStringList.this.ColorUtilsCompanion.iterator();
            }

            @Override // java.util.Iterator
            public /* bridge */ /* synthetic */ String next() {
                return this.FlutterError.next();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.FlutterError.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }

    @Override // androidx.content.preferences.protobuf.LazyStringList
    public final List<?> IsEnabledMessage() {
        return this.ColorUtilsCompanion.IsEnabledMessage();
    }
}
