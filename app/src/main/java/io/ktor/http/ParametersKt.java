package io.ktor.http;

import android.os.Process;
import io.ktor.http.Parameters;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\n\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001aE\u0010\u0001\u001a\u00020\u000026\u0010\u0007\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00060\u00040\u0003\"\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00060\u0004¢\u0006\u0004\b\u0001\u0010\b\u001a\u001d\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u0001\u0010\u000b\u001a#\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0006¢\u0006\u0004\b\u0001\u0010\r\u001a\u001c\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lio/ktor/http/Parameters;", "parametersOf", "()Lio/ktor/http/Parameters;", "", "Lkotlin/Pair;", "", "", "pairs", "([Lkotlin/Pair;)Lio/ktor/http/Parameters;", "name", "value", "(Ljava/lang/String;Ljava/lang/String;)Lio/ktor/http/Parameters;", "values", "(Ljava/lang/String;Ljava/util/List;)Lio/ktor/http/Parameters;", "other", "plus", "(Lio/ktor/http/Parameters;Lio/ktor/http/Parameters;)Lio/ktor/http/Parameters;"}, k = 2, mv = {1, 4, 1})
public final class ParametersKt {
    public static int ColorUtilsCompanion;
    public static int FlutterError;

    public static final Parameters parametersOf() {
        return Parameters.INSTANCE.getEmpty();
    }

    public static final Parameters parametersOf(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        return new ParametersSingleImpl(str, CollectionsKt.listOf(str2));
    }

    public static final Parameters parametersOf(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        return new ParametersSingleImpl(str, list);
    }

    public static final Parameters parametersOf(Pair<String, ? extends List<String>>... pairArr) {
        Intrinsics.checkNotNullParameter(pairArr, "");
        return new ParametersImpl(MapsKt.toMap(ArraysKt.asList(pairArr)));
    }

    public static final Parameters plus(Parameters parameters, Parameters parameters2) {
        Intrinsics.checkNotNullParameter(parameters, "");
        Intrinsics.checkNotNullParameter(parameters2, "");
        if (parameters.getCaseInsensitiveName() == parameters2.getCaseInsensitiveName()) {
            if (parameters.isEmpty()) {
                return parameters2;
            }
            if (parameters2.isEmpty()) {
                return parameters;
            }
            Parameters.Companion companion = Parameters.INSTANCE;
            ParametersBuilder parametersBuilder = new ParametersBuilder(0, 1, null);
            parametersBuilder.appendAll(parameters);
            parametersBuilder.appendAll(parameters2);
            return parametersBuilder.build();
        }
        throw new IllegalArgumentException("Cannot concatenate Parameters with case-sensitive and case-insensitive names");
    }

    public static int IsEnabledMessage() {
        int i = ColorUtilsCompanion;
        int i2 = i % 5170654;
        ColorUtilsCompanion = i + 1;
        if (i2 != 0) {
            return FlutterError;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        FlutterError = elapsedCpuTime;
        return elapsedCpuTime;
    }
}
