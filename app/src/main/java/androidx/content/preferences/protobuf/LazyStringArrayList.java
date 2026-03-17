package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.Internal;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public class LazyStringArrayList extends AbstractProtobufList<String> implements LazyStringList, RandomAccess {
    private static final LazyStringArrayList ColorUtils;
    public static final LazyStringList IsEnabledMessageCompanion;
    final List<Object> ColorUtilsCompanion;

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, androidx.datastore.preferences.protobuf.Internal.ProtobufList
    public final /* bridge */ /* synthetic */ boolean IsEnabledMessageCompanion() {
        return super.IsEnabledMessageCompanion();
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* synthetic */ void add(int i, Object obj) {
        FlutterError();
        this.ColorUtilsCompanion.add(i, (String) obj);
        this.modCount++;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* synthetic */ Object get(int i) {
        Object obj = this.ColorUtilsCompanion.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            String strWakelockPlusApi = byteString.WakelockPlusApi();
            if (byteString.ColorUtilsCompanion()) {
                this.ColorUtilsCompanion.set(i, strWakelockPlusApi);
            }
            return strWakelockPlusApi;
        }
        byte[] bArr = (byte[]) obj;
        String strColorUtilsCompanion = Internal.ColorUtilsCompanion(bArr);
        if (Internal.FlutterError(bArr)) {
            this.ColorUtilsCompanion.set(i, strColorUtilsCompanion);
        }
        return strColorUtilsCompanion;
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* synthetic */ Object set(int i, Object obj) {
        FlutterError();
        return ColorUtils(this.ColorUtilsCompanion.set(i, (String) obj));
    }

    static {
        LazyStringArrayList lazyStringArrayList = new LazyStringArrayList();
        ColorUtils = lazyStringArrayList;
        lazyStringArrayList.ColorUtils();
        IsEnabledMessageCompanion = lazyStringArrayList;
    }

    public LazyStringArrayList() {
        this(10);
    }

    public LazyStringArrayList(int i) {
        this((ArrayList<Object>) new ArrayList(i));
    }

    private LazyStringArrayList(ArrayList<Object> arrayList) {
        this.ColorUtilsCompanion = arrayList;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.ColorUtilsCompanion.size();
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<? extends String> collection) {
        FlutterError();
        if (collection instanceof LazyStringList) {
            collection = ((LazyStringList) collection).IsEnabledMessage();
        }
        boolean zAddAll = this.ColorUtilsCompanion.addAll(i, collection);
        this.modCount++;
        return zAddAll;
    }

    public final String ColorUtils(int i) {
        FlutterError();
        Object objRemove = this.ColorUtilsCompanion.remove(i);
        this.modCount++;
        return ColorUtils(objRemove);
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        FlutterError();
        this.ColorUtilsCompanion.clear();
        this.modCount++;
    }

    @Override // androidx.content.preferences.protobuf.LazyStringList
    public final void FlutterError(ByteString byteString) {
        FlutterError();
        this.ColorUtilsCompanion.add(byteString);
        this.modCount++;
    }

    @Override // androidx.content.preferences.protobuf.LazyStringList
    public final Object ColorUtilsCompanion(int i) {
        return this.ColorUtilsCompanion.get(i);
    }

    private static String ColorUtils(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ByteString) {
            return ((ByteString) obj).WakelockPlusApi();
        }
        return Internal.ColorUtilsCompanion((byte[]) obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ByteString FlutterError(Object obj) {
        if (obj instanceof ByteString) {
            return (ByteString) obj;
        }
        if (obj instanceof String) {
            return ByteString.ColorUtilsCompanion((String) obj);
        }
        return ByteString.FlutterError((byte[]) obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] ColorUtilsCompanion(Object obj) {
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        if (obj instanceof String) {
            return Internal.IsEnabledMessageCompanion((String) obj);
        }
        return ((ByteString) obj).WakelockPlusApiCompanion();
    }

    @Override // androidx.content.preferences.protobuf.LazyStringList
    public final List<?> IsEnabledMessage() {
        return Collections.unmodifiableList(this.ColorUtilsCompanion);
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class ByteArrayListView extends AbstractList<byte[]> implements RandomAccess {
        private final LazyStringArrayList IsEnabledMessageCompanion;

        @Override // java.util.AbstractList, java.util.List
        public /* synthetic */ void add(int i, Object obj) {
            LazyStringArrayList.ColorUtils(this.IsEnabledMessageCompanion, i, (byte[]) obj);
            this.modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public /* synthetic */ Object get(int i) {
            LazyStringArrayList lazyStringArrayList = this.IsEnabledMessageCompanion;
            Object obj = lazyStringArrayList.ColorUtilsCompanion.get(i);
            Object objColorUtilsCompanion = LazyStringArrayList.ColorUtilsCompanion(obj);
            if (objColorUtilsCompanion != obj) {
                lazyStringArrayList.ColorUtilsCompanion.set(i, objColorUtilsCompanion);
            }
            return objColorUtilsCompanion;
        }

        @Override // java.util.AbstractList, java.util.List
        public /* synthetic */ Object remove(int i) {
            String strColorUtils = this.IsEnabledMessageCompanion.ColorUtils(i);
            this.modCount++;
            return LazyStringArrayList.ColorUtilsCompanion(strColorUtils);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* synthetic */ Object set(int i, Object obj) {
            Object objIsEnabledMessage = LazyStringArrayList.IsEnabledMessage(this.IsEnabledMessageCompanion, i, (byte[]) obj);
            this.modCount++;
            return LazyStringArrayList.ColorUtilsCompanion(objIsEnabledMessage);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.IsEnabledMessageCompanion.size();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class ByteStringListView extends AbstractList<ByteString> implements RandomAccess {
        private final LazyStringArrayList ColorUtils;

        @Override // java.util.AbstractList, java.util.List
        public /* synthetic */ void add(int i, Object obj) {
            LazyStringArrayList.FlutterError(this.ColorUtils, i, (ByteString) obj);
            this.modCount++;
        }

        @Override // java.util.AbstractList, java.util.List
        public /* synthetic */ Object get(int i) {
            LazyStringArrayList lazyStringArrayList = this.ColorUtils;
            Object obj = lazyStringArrayList.ColorUtilsCompanion.get(i);
            ByteString byteStringFlutterError = LazyStringArrayList.FlutterError(obj);
            if (byteStringFlutterError != obj) {
                lazyStringArrayList.ColorUtilsCompanion.set(i, byteStringFlutterError);
            }
            return byteStringFlutterError;
        }

        @Override // java.util.AbstractList, java.util.List
        public /* synthetic */ Object remove(int i) {
            String strColorUtils = this.ColorUtils.ColorUtils(i);
            this.modCount++;
            return LazyStringArrayList.FlutterError(strColorUtils);
        }

        @Override // java.util.AbstractList, java.util.List
        public /* synthetic */ Object set(int i, Object obj) {
            Object objColorUtilsCompanion = LazyStringArrayList.ColorUtilsCompanion(this.ColorUtils, i, (ByteString) obj);
            this.modCount++;
            return LazyStringArrayList.FlutterError(objColorUtilsCompanion);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.ColorUtils.size();
        }
    }

    static /* synthetic */ Object IsEnabledMessage(LazyStringArrayList lazyStringArrayList, int i, byte[] bArr) {
        lazyStringArrayList.FlutterError();
        return lazyStringArrayList.ColorUtilsCompanion.set(i, bArr);
    }

    static /* synthetic */ void ColorUtils(LazyStringArrayList lazyStringArrayList, int i, byte[] bArr) {
        lazyStringArrayList.FlutterError();
        lazyStringArrayList.ColorUtilsCompanion.add(i, bArr);
        lazyStringArrayList.modCount++;
    }

    static /* synthetic */ Object ColorUtilsCompanion(LazyStringArrayList lazyStringArrayList, int i, ByteString byteString) {
        lazyStringArrayList.FlutterError();
        return lazyStringArrayList.ColorUtilsCompanion.set(i, byteString);
    }

    static /* synthetic */ void FlutterError(LazyStringArrayList lazyStringArrayList, int i, ByteString byteString) {
        lazyStringArrayList.FlutterError();
        lazyStringArrayList.ColorUtilsCompanion.add(i, byteString);
        lazyStringArrayList.modCount++;
    }

    @Override // androidx.content.preferences.protobuf.LazyStringList
    public final LazyStringList ColorUtilsCompanion() {
        return super.IsEnabledMessageCompanion() ? new UnmodifiableLazyStringList(this) : this;
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.ProtobufList
    public final /* synthetic */ Internal.ProtobufList IsEnabledMessage(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.ColorUtilsCompanion);
        return new LazyStringArrayList((ArrayList<Object>) arrayList);
    }

    @Override // androidx.content.preferences.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public /* synthetic */ Object remove(int i) {
        FlutterError();
        Object objRemove = this.ColorUtilsCompanion.remove(i);
        this.modCount++;
        return ColorUtils(objRemove);
    }
}
