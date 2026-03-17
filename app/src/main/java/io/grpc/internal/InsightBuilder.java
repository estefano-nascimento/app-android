package io.grpc.internal;

import java.util.ArrayList;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class InsightBuilder {
    final ArrayList<String> FlutterError = new ArrayList<>();

    public final InsightBuilder IsEnabledMessageCompanion(String str, @Nullable Object obj) {
        ArrayList<String> arrayList = this.FlutterError;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("=");
        sb.append(obj);
        arrayList.add(sb.toString());
        return this;
    }

    public final String toString() {
        return this.FlutterError.toString();
    }
}
