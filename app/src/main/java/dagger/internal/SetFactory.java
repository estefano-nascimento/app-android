package dagger.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class SetFactory<T> implements Factory<Set<T>> {
    private static final Factory<Set<Object>> ColorUtilsCompanion = InstanceFactory.ColorUtils(Collections.emptySet());
    private final List<Provider<T>> ColorUtils;
    private final List<Provider<Collection<T>>> FlutterError;

    public /* synthetic */ SetFactory(List list, List list2, byte b) {
        this(list, list2);
    }

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int size = this.ColorUtils.size();
        ArrayList arrayList = new ArrayList(this.FlutterError.size());
        int size2 = this.FlutterError.size();
        for (int i = 0; i < size2; i++) {
            Collection<T> collection = this.FlutterError.get(i).get();
            size += collection.size();
            arrayList.add(collection);
        }
        HashSet hashSetIsEnabledMessageCompanion = DaggerCollections.IsEnabledMessageCompanion(size);
        int size3 = this.ColorUtils.size();
        for (int i2 = 0; i2 < size3; i2++) {
            hashSetIsEnabledMessageCompanion.add(Preconditions.FlutterError(this.ColorUtils.get(i2).get()));
        }
        int size4 = arrayList.size();
        for (int i3 = 0; i3 < size4; i3++) {
            Iterator it = ((Collection) arrayList.get(i3)).iterator();
            while (it.hasNext()) {
                hashSetIsEnabledMessageCompanion.add(Preconditions.FlutterError(it.next()));
            }
        }
        return Collections.unmodifiableSet(hashSetIsEnabledMessageCompanion);
    }

    public static <T> Builder<T> IsEnabledMessage(int i) {
        byte b = 0;
        return new Builder<>(i, b, b);
    }

    public static final class Builder<T> {
        public final List<Provider<Collection<T>>> ColorUtils;
        public final List<Provider<T>> FlutterError;

        /* synthetic */ Builder(int i, int i2, byte b) {
            this(i, 0);
        }

        private Builder(int i, int i2) {
            this.FlutterError = DaggerCollections.FlutterError(i);
            this.ColorUtils = DaggerCollections.FlutterError(i2);
        }
    }

    private SetFactory(List<Provider<T>> list, List<Provider<Collection<T>>> list2) {
        this.ColorUtils = list;
        this.FlutterError = list2;
    }
}
