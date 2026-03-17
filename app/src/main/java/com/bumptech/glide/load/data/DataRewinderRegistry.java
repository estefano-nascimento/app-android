package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.util.Preconditions;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class DataRewinderRegistry {
    private static final DataRewinder.Factory<?> ColorUtilsCompanion = new DataRewinder.Factory<Object>() { // from class: com.bumptech.glide.load.data.DataRewinderRegistry.1
        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        public final DataRewinder<Object> FlutterError(Object obj) {
            return new DefaultRewinder(obj);
        }

        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        public final Class<Object> FlutterError() {
            throw new UnsupportedOperationException("Not implemented");
        }
    };
    public final Map<Class<?>, DataRewinder.Factory<?>> IsEnabledMessageCompanion = new HashMap();

    public final <T> DataRewinder<T> IsEnabledMessageCompanion(T t) {
        DataRewinder<T> dataRewinder;
        synchronized (this) {
            Preconditions.IsEnabledMessage(t);
            DataRewinder.Factory<?> factory = this.IsEnabledMessageCompanion.get(t.getClass());
            if (factory == null) {
                Iterator<DataRewinder.Factory<?>> it = this.IsEnabledMessageCompanion.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    DataRewinder.Factory<?> next = it.next();
                    if (next.FlutterError().isAssignableFrom(t.getClass())) {
                        factory = next;
                        break;
                    }
                }
            }
            if (factory == null) {
                factory = ColorUtilsCompanion;
            }
            dataRewinder = (DataRewinder<T>) factory.FlutterError(t);
        }
        return dataRewinder;
    }

    static final class DefaultRewinder implements DataRewinder<Object> {
        private final Object ColorUtilsCompanion;

        @Override // com.bumptech.glide.load.data.DataRewinder
        public final void FlutterError() {
        }

        DefaultRewinder(Object obj) {
            this.ColorUtilsCompanion = obj;
        }

        @Override // com.bumptech.glide.load.data.DataRewinder
        public final Object ColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }
}
