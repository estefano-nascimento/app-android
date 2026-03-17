package com.appsamurai.storyly.util;

import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class j {
    public static final Iterator<JSONObject> a(JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, "");
        return SequencesKt.mapNotNull(CollectionsKt.asSequence(RangesKt.until(0, jSONArray.length())), new a(jSONArray)).iterator();
    }

    public static final class a extends Lambda implements Function1<Integer, JSONObject> {
        public final /* synthetic */ JSONArray a;

        @Override // kotlin.jvm.functions.Function1
        public final JSONObject invoke(Integer num) throws JSONException {
            Object obj = this.a.get(num.intValue());
            if (obj instanceof JSONObject) {
                return (JSONObject) obj;
            }
            return null;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(JSONArray jSONArray) {
            super(1);
            this.a = jSONArray;
        }
    }
}
