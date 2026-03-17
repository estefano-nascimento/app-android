package com.jakewharton.retrofit2.adapter.rxjava2;

import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import retrofit2.CallAdapter;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.Utils;

/* JADX INFO: loaded from: classes5.dex */
public final class RxJava2CallAdapterFactory extends CallAdapter.Factory {
    private final Scheduler ColorUtils = null;

    public static RxJava2CallAdapterFactory IsEnabledMessageCompanion() {
        return new RxJava2CallAdapterFactory();
    }

    private RxJava2CallAdapterFactory() {
    }

    @Override // retrofit2.CallAdapter.Factory
    public final CallAdapter<?> ColorUtilsCompanion(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        Type typeColorUtilsCompanion;
        boolean z;
        boolean z2;
        Class<?> clsIsEnabledMessage = Utils.IsEnabledMessage(type);
        if (clsIsEnabledMessage == Completable.class) {
            return new RxJava2CallAdapter(Void.class, this.ColorUtils, false, true, false, false, false, true);
        }
        boolean z3 = clsIsEnabledMessage == Flowable.class;
        boolean z4 = clsIsEnabledMessage == Single.class;
        boolean z5 = clsIsEnabledMessage == Maybe.class;
        if (clsIsEnabledMessage != Observable.class && !z3 && !z4 && !z5) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            String str = !z3 ? z4 ? "Single" : "Observable" : "Flowable";
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" return type must be parameterized as ");
            sb.append(str);
            sb.append("<Foo> or ");
            sb.append(str);
            sb.append("<? extends Foo>");
            throw new IllegalStateException(sb.toString());
        }
        Type typeColorUtilsCompanion2 = Utils.ColorUtilsCompanion(0, (ParameterizedType) type);
        Class<?> clsIsEnabledMessage2 = Utils.IsEnabledMessage(typeColorUtilsCompanion2);
        if (clsIsEnabledMessage2 == Response.class) {
            if (!(typeColorUtilsCompanion2 instanceof ParameterizedType)) {
                throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
            }
            typeColorUtilsCompanion = Utils.ColorUtilsCompanion(0, (ParameterizedType) typeColorUtilsCompanion2);
            z2 = false;
            z = false;
        } else if (clsIsEnabledMessage2 != Result.class) {
            typeColorUtilsCompanion = typeColorUtilsCompanion2;
            z = true;
            z2 = false;
        } else {
            if (!(typeColorUtilsCompanion2 instanceof ParameterizedType)) {
                throw new IllegalStateException("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
            }
            typeColorUtilsCompanion = Utils.ColorUtilsCompanion(0, (ParameterizedType) typeColorUtilsCompanion2);
            z2 = true;
            z = false;
        }
        return new RxJava2CallAdapter(typeColorUtilsCompanion, this.ColorUtils, z2, z, z3, z4, z5, false);
    }
}
