package com.bumptech.glide.provider;

import com.bumptech.glide.load.ResourceEncoder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ResourceEncoderRegistry {
    private final List<Entry<?>> IsEnabledMessage = new ArrayList();

    public final <Z> void IsEnabledMessageCompanion(Class<Z> cls, ResourceEncoder<Z> resourceEncoder) {
        synchronized (this) {
            this.IsEnabledMessage.add(new Entry<>(cls, resourceEncoder));
        }
    }

    public final <Z> ResourceEncoder<Z> IsEnabledMessageCompanion(Class<Z> cls) {
        synchronized (this) {
            int size = this.IsEnabledMessage.size();
            for (int i = 0; i < size; i++) {
                Entry<?> entry = this.IsEnabledMessage.get(i);
                if (entry.ColorUtils.isAssignableFrom(cls)) {
                    return (ResourceEncoder<Z>) entry.IsEnabledMessageCompanion;
                }
            }
            return null;
        }
    }

    static final class Entry<T> {
        final Class<T> ColorUtils;
        final ResourceEncoder<T> IsEnabledMessageCompanion;

        Entry(Class<T> cls, ResourceEncoder<T> resourceEncoder) {
            this.ColorUtils = cls;
            this.IsEnabledMessageCompanion = resourceEncoder;
        }
    }
}
