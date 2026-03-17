package com.bumptech.glide.provider;

import com.bumptech.glide.load.Encoder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class EncoderRegistry {
    private final List<Entry<?>> IsEnabledMessage = new ArrayList();

    public final <T> Encoder<T> ColorUtilsCompanion(Class<T> cls) {
        synchronized (this) {
            for (Entry<?> entry : this.IsEnabledMessage) {
                if (entry.FlutterError.isAssignableFrom(cls)) {
                    return (Encoder<T>) entry.ColorUtils;
                }
            }
            return null;
        }
    }

    public final <T> void ColorUtilsCompanion(Class<T> cls, Encoder<T> encoder) {
        synchronized (this) {
            this.IsEnabledMessage.add(new Entry<>(cls, encoder));
        }
    }

    static final class Entry<T> {
        final Encoder<T> ColorUtils;
        final Class<T> FlutterError;

        Entry(Class<T> cls, Encoder<T> encoder) {
            this.FlutterError = cls;
            this.ColorUtils = encoder;
        }
    }
}
