package com.adobe.marketing.mobile.internal;

import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.services.ServiceProvider;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013"}, d2 = {"Lcom/adobe/marketing/mobile/internal/AppResourceStore;", "", "<init>", "()V", "", "getLargeIconResourceID", "()I", "getSmallIconResourceID", "resourceID", "", "setLargeIconResourceID", "(I)V", "setSmallIconResourceID", "", "DATASTORE_NAME", "Ljava/lang/String;", "LARGE_ICON_RESOURCE_ID_KEY", "SMALL_ICON_RESOURCE_ID_KEY", "largeIconResourceID", "I", "smallIconResourceID"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AppResourceStore {
    private static final String DATASTORE_NAME = "ADOBE_MOBILE_APP_STATE";
    private static final String LARGE_ICON_RESOURCE_ID_KEY = "LARGE_ICON_RESOURCE_ID";
    private static final String SMALL_ICON_RESOURCE_ID_KEY = "SMALL_ICON_RESOURCE_ID";
    public static final AppResourceStore INSTANCE = new AppResourceStore();
    private static volatile int smallIconResourceID = -1;
    private static volatile int largeIconResourceID = -1;

    private AppResourceStore() {
    }

    public final void setSmallIconResourceID(int resourceID) {
        smallIconResourceID = resourceID;
        NamedCollection namedCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection(DATASTORE_NAME);
        if (namedCollection != null) {
            namedCollection.setInt(SMALL_ICON_RESOURCE_ID_KEY, smallIconResourceID);
        }
    }

    public final int getSmallIconResourceID() {
        NamedCollection namedCollection;
        if (smallIconResourceID == -1 && (namedCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection(DATASTORE_NAME)) != null) {
            smallIconResourceID = namedCollection.getInt(SMALL_ICON_RESOURCE_ID_KEY, -1);
        }
        return smallIconResourceID;
    }

    public final void setLargeIconResourceID(int resourceID) {
        largeIconResourceID = resourceID;
        NamedCollection namedCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection(DATASTORE_NAME);
        if (namedCollection != null) {
            namedCollection.setInt(LARGE_ICON_RESOURCE_ID_KEY, largeIconResourceID);
        }
    }

    public final int getLargeIconResourceID() {
        NamedCollection namedCollection;
        if (largeIconResourceID == -1 && (namedCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection(DATASTORE_NAME)) != null) {
            largeIconResourceID = namedCollection.getInt(LARGE_ICON_RESOURCE_ID_KEY, -1);
        }
        return largeIconResourceID;
    }
}
