package com.google.firebase.firestore;

import android.content.Context;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseAppLifecycleListener;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.appcheck.interop.InternalAppCheckTokenProvider;
import com.google.firebase.auth.internal.InternalAuthProvider;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.remote.GrpcMetadataProvider;
import com.google.firebase.firestore.util.Assert;
import com.google.firebase.inject.Deferred;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class FirestoreMultiDbComponent implements FirebaseAppLifecycleListener, FirebaseFirestore.InstanceRegistry {
    private final FirebaseApp app;
    private final Deferred<InternalAppCheckTokenProvider> appCheckProvider;
    private final Deferred<InternalAuthProvider> authProvider;
    private final Context context;
    private final Map<String, FirebaseFirestore> instances = new HashMap();
    private final GrpcMetadataProvider metadataProvider;

    FirestoreMultiDbComponent(Context context, FirebaseApp firebaseApp, Deferred<InternalAuthProvider> deferred, Deferred<InternalAppCheckTokenProvider> deferred2, GrpcMetadataProvider grpcMetadataProvider) {
        this.context = context;
        this.app = firebaseApp;
        this.authProvider = deferred;
        this.appCheckProvider = deferred2;
        this.metadataProvider = grpcMetadataProvider;
        firebaseApp.addLifecycleEventListener(this);
    }

    FirebaseFirestore get(String str) {
        FirebaseFirestore firebaseFirestoreNewInstance;
        synchronized (this) {
            firebaseFirestoreNewInstance = this.instances.get(str);
            if (firebaseFirestoreNewInstance == null) {
                firebaseFirestoreNewInstance = FirebaseFirestore.newInstance(this.context, this.app, this.authProvider, this.appCheckProvider, str, this, this.metadataProvider);
                this.instances.put(str, firebaseFirestoreNewInstance);
            }
        }
        return firebaseFirestoreNewInstance;
    }

    @Override // com.google.firebase.firestore.FirebaseFirestore.InstanceRegistry
    public void remove(String str) {
        synchronized (this) {
            this.instances.remove(str);
        }
    }

    @Override // com.google.firebase.FirebaseAppLifecycleListener
    public void onDeleted(String str, FirebaseOptions firebaseOptions) {
        synchronized (this) {
            for (Map.Entry entry : new ArrayList(this.instances.entrySet())) {
                ((FirebaseFirestore) entry.getValue()).terminate();
                Assert.hardAssert(!this.instances.containsKey(entry.getKey()), "terminate() should have removed its entry from `instances` for key: %s", entry.getKey());
            }
        }
    }
}
