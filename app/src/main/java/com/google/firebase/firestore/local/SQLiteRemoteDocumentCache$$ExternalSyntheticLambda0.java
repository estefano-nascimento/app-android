package com.google.firebase.firestore.local;

import android.os.Process;
import com.google.firebase.firestore.core.Query;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.util.Function;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0 implements Function {
    public static int FlutterError;
    public static int IsEnabledMessageCompanion;
    public final /* synthetic */ Query f$0;
    public final /* synthetic */ Set f$1;

    public static int IsEnabledMessage() {
        int i = FlutterError;
        int i2 = i % 8402939;
        FlutterError = i + 1;
        if (i2 != 0) {
            return IsEnabledMessageCompanion;
        }
        int iMyTid = Process.myTid();
        IsEnabledMessageCompanion = iMyTid;
        return iMyTid;
    }

    @Override // com.google.firebase.firestore.util.Function
    public final Object apply(Object obj) {
        MutableDocument mutableDocument = (MutableDocument) obj;
        return Boolean.valueOf(this.f$0.matches(mutableDocument) || this.f$1.contains(mutableDocument.getKey()));
    }

    public /* synthetic */ SQLiteRemoteDocumentCache$$ExternalSyntheticLambda0(Query query, Set set) {
        this.f$0 = query;
        this.f$1 = set;
    }
}
