package io.flutter.embedding.engine.plugins.contentprovider;

import android.content.ContentProvider;
import androidx.view.Lifecycle;

/* JADX INFO: loaded from: classes5.dex */
public interface ContentProviderControlSurface {
    void attachToContentProvider(ContentProvider contentProvider, Lifecycle lifecycle);

    void detachFromContentProvider();
}
