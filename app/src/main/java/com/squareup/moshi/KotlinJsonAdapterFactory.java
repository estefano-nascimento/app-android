package com.squareup.moshi;

import com.squareup.moshi.JsonAdapter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "this moved to avoid a package name conflict in the Java Platform Module System.", replaceWith = @ReplaceWith(expression = "com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory", imports = {}))
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\u001b\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JP\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f2\n\u0010\u0005\u001a\u0006*\u00020\u00040\u00042 \u0010\t\u001a\u001c\u0012\n\b\u0001\u0012\u0006*\u00020\u00070\u0007*\f\u0012\b\u0012\u0006*\u00020\u00070\u00070\b0\u00062\n\u0010\u000b\u001a\u0006*\u00020\n0\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lcom/squareup/moshi/KotlinJsonAdapterFactory;", "Lcom/squareup/moshi/JsonAdapter$Factory;", "<init>", "()V", "Ljava/lang/reflect/Type;", "p0", "", "", "", "p1", "Lcom/squareup/moshi/Moshi;", "p2", "Lcom/squareup/moshi/JsonAdapter;", "create", "(Ljava/lang/reflect/Type;Ljava/util/Set;Lcom/squareup/moshi/Moshi;)Lcom/squareup/moshi/JsonAdapter;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class KotlinJsonAdapterFactory implements JsonAdapter.Factory {
    private final /* synthetic */ com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory $$delegate_0 = new com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory();

    @Override // com.squareup.moshi.JsonAdapter.Factory
    public final JsonAdapter<?> create(Type p0, Set<? extends Annotation> p1, Moshi p2) {
        com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory kotlinJsonAdapterFactory = this.$$delegate_0;
        Intrinsics.checkNotNullExpressionValue(p0, "");
        Intrinsics.checkNotNullExpressionValue(p1, "");
        Intrinsics.checkNotNullExpressionValue(p2, "");
        return kotlinJsonAdapterFactory.create(p0, p1, p2);
    }
}
