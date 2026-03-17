package br.com.xpinc.mobile.commons.network.mapper;

import androidx.databinding.ObservableArrayList;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0001j\b\u0012\u0004\u0012\u00028\u0000`\u0002\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0002\b\u00030\u0001j\u0006\u0012\u0002\b\u0003`\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "p0", "Ljava/lang/Class;", "p1", "ColorUtils", "(Ljava/util/ArrayList;Ljava/lang/Class;)Ljava/util/ArrayList;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AnyMapperKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public static final <T> ArrayList<T> ColorUtils(ArrayList<?> arrayList, Class<T> cls) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(arrayList, "");
        Intrinsics.checkNotNullParameter(cls, "");
        ObservableArrayList observableArrayList = (ArrayList<T>) new ArrayList();
        Iterator<T> it = arrayList.iterator();
        int i2 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            observableArrayList.add(new ObjectMapper().convertValue(it.next(), cls));
        }
        return observableArrayList;
    }
}
