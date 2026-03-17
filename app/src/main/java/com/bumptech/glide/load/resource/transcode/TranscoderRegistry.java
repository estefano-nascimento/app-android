package com.bumptech.glide.load.resource.transcode;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class TranscoderRegistry {
    private final List<Entry<?, ?>> ColorUtilsCompanion = new ArrayList();

    public final <Z, R> void ColorUtilsCompanion(Class<Z> cls, Class<R> cls2, ResourceTranscoder<Z, R> resourceTranscoder) {
        synchronized (this) {
            this.ColorUtilsCompanion.add(new Entry<>(cls, cls2, resourceTranscoder));
        }
    }

    public final <Z, R> ResourceTranscoder<Z, R> IsEnabledMessage(Class<Z> cls, Class<R> cls2) {
        synchronized (this) {
            if (cls2.isAssignableFrom(cls)) {
                return UnitTranscoder.IsEnabledMessage();
            }
            for (Entry<?, ?> entry : this.ColorUtilsCompanion) {
                if (entry.FlutterError.isAssignableFrom(cls) && cls2.isAssignableFrom(entry.IsEnabledMessageCompanion)) {
                    return (ResourceTranscoder<Z, R>) entry.IsEnabledMessage;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("No transcoder registered to transcode from ");
            sb.append(cls);
            sb.append(" to ");
            sb.append(cls2);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public final <Z, R> List<Class<R>> FlutterError(Class<Z> cls, Class<R> cls2) {
        synchronized (this) {
            ArrayList arrayList = new ArrayList();
            if (cls2.isAssignableFrom(cls)) {
                arrayList.add(cls2);
                return arrayList;
            }
            for (Entry<?, ?> entry : this.ColorUtilsCompanion) {
                if (entry.FlutterError.isAssignableFrom(cls) && cls2.isAssignableFrom(entry.IsEnabledMessageCompanion)) {
                    arrayList.add(cls2);
                }
            }
            return arrayList;
        }
    }

    static final class Entry<Z, R> {
        final Class<Z> FlutterError;
        final ResourceTranscoder<Z, R> IsEnabledMessage;
        final Class<R> IsEnabledMessageCompanion;

        Entry(Class<Z> cls, Class<R> cls2, ResourceTranscoder<Z, R> resourceTranscoder) {
            this.FlutterError = cls;
            this.IsEnabledMessageCompanion = cls2;
            this.IsEnabledMessage = resourceTranscoder;
        }
    }
}
