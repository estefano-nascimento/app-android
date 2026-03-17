package io.ktor.client.request;

import io.ktor.client.call.TypeBase;
import java.util.Random;
import kotlin.Metadata;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¸\u0006\u0002"}, d2 = {"Lio/ktor/client/call/TypeInfoJvmKt$typeInfo$base$1;", "Lio/ktor/client/call/TypeBase;", "io/ktor/client/request/BuildersJvmKt$receive$$inlined$typeInfo$2"}, k = 1, mv = {1, 4, 1})
public final class BuildersJvmKt$receive$$inlined$receive$2<T> extends TypeBase<T> {
    public static int ColorUtils;
    public static int ColorUtilsCompanion;

    public static int IsEnabledMessage() {
        int i = ColorUtils;
        int i2 = i % 5724563;
        ColorUtils = i + 1;
        if (i2 != 0) {
            return ColorUtilsCompanion;
        }
        int iNextInt = new Random().nextInt();
        ColorUtilsCompanion = iNextInt;
        return iNextInt;
    }
}
