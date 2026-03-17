package com.appsamurai.storyly.data.managers.product.feed;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final List<g> a;
    public JSONObject b;

    public b(List<g> list, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(jSONObject, "");
        this.a = list;
        this.b = jSONObject;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProductFeedTemplate(placeholders=");
        sb.append(this.a);
        sb.append(", storyJSON=");
        sb.append(this.b);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(this.a, bVar.a) && Intrinsics.areEqual(this.b, bVar.b);
    }
}
