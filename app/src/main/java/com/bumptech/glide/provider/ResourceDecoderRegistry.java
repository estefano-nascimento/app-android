package com.bumptech.glide.provider;

import com.bumptech.glide.load.ResourceDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ResourceDecoderRegistry {
    public final List<String> FlutterError = new ArrayList();
    private final Map<String, List<Entry<?, ?>>> ColorUtilsCompanion = new HashMap();

    public final <T, R> List<ResourceDecoder<T, R>> IsEnabledMessage(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList();
            Iterator<String> it = this.FlutterError.iterator();
            while (it.hasNext()) {
                List<Entry<?, ?>> list = this.ColorUtilsCompanion.get(it.next());
                if (list != null) {
                    for (Entry<?, ?> entry : list) {
                        if (entry.IsEnabledMessage(cls, cls2)) {
                            arrayList.add(entry.ColorUtils);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final <T, R> List<Class<R>> FlutterError(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList();
            Iterator<String> it = this.FlutterError.iterator();
            while (it.hasNext()) {
                List<Entry<?, ?>> list = this.ColorUtilsCompanion.get(it.next());
                if (list != null) {
                    for (Entry<?, ?> entry : list) {
                        if (entry.IsEnabledMessage(cls, cls2) && !arrayList.contains(entry.FlutterError)) {
                            arrayList.add(entry.FlutterError);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public final <T, R> void ColorUtilsCompanion(String str, ResourceDecoder<T, R> resourceDecoder, Class<T> cls, Class<R> cls2) {
        synchronized (this) {
            ColorUtils(str).add(new Entry<>(cls, cls2, resourceDecoder));
        }
    }

    private List<Entry<?, ?>> ColorUtils(String str) {
        List<Entry<?, ?>> arrayList;
        synchronized (this) {
            if (!this.FlutterError.contains(str)) {
                this.FlutterError.add(str);
            }
            arrayList = this.ColorUtilsCompanion.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.ColorUtilsCompanion.put(str, arrayList);
            }
        }
        return arrayList;
    }

    static class Entry<T, R> {
        final ResourceDecoder<T, R> ColorUtils;
        final Class<R> FlutterError;
        private final Class<T> IsEnabledMessageCompanion;

        public Entry(Class<T> cls, Class<R> cls2, ResourceDecoder<T, R> resourceDecoder) {
            this.IsEnabledMessageCompanion = cls;
            this.FlutterError = cls2;
            this.ColorUtils = resourceDecoder;
        }

        public final boolean IsEnabledMessage(Class<?> cls, Class<?> cls2) {
            return this.IsEnabledMessageCompanion.isAssignableFrom(cls) && cls2.isAssignableFrom(this.FlutterError);
        }
    }
}
