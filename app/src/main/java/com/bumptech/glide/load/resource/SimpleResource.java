package com.bumptech.glide.load.resource;

import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public class SimpleResource<T> implements Resource<T> {
    protected final T IsEnabledMessage;

    @Override // com.bumptech.glide.load.engine.Resource
    public final void IsEnabledMessage() {
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final int IsEnabledMessageCompanion() {
        return 1;
    }

    public SimpleResource(T t) {
        this.IsEnabledMessage = (T) Preconditions.IsEnabledMessage(t);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final Class<T> ColorUtilsCompanion() {
        return (Class<T>) this.IsEnabledMessage.getClass();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public final T FlutterError() {
        return this.IsEnabledMessage;
    }
}
