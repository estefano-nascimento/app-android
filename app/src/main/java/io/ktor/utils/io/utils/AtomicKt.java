package io.ktor.utils.io.utils;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a6\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\n\b\u0000\u0010\u0007\u0018\u0001*\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\bH\u0080\b¢\u0006\u0004\b\f\u0010\r"}, d2 = {"", "name", "", "default", "getIOIntProperty", "(Ljava/lang/String;I)I", "", "Owner", "Lkotlin/reflect/KProperty1;", "", TtmlNode.TAG_P, "Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;", "longUpdater", "(Lkotlin/reflect/KProperty1;)Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;"}, k = 2, mv = {1, 4, 1})
public final class AtomicKt {
    public static final /* synthetic */ <Owner> AtomicLongFieldUpdater<Owner> longUpdater(KProperty1<Owner, Long> kProperty1) {
        Intrinsics.checkNotNullParameter(kProperty1, "");
        Intrinsics.reifiedOperationMarker(4, "Owner");
        AtomicLongFieldUpdater<Owner> atomicLongFieldUpdaterNewUpdater = AtomicLongFieldUpdater.newUpdater(Object.class, kProperty1.getName());
        Intrinsics.checkNotNullExpressionValue(atomicLongFieldUpdaterNewUpdater, "");
        return atomicLongFieldUpdaterNewUpdater;
    }

    public static final int getIOIntProperty(String str, int i) {
        String property;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(str, "");
        try {
            StringBuilder sb = new StringBuilder("io.ktor.utils.io.");
            sb.append(str);
            property = System.getProperty(sb.toString());
        } catch (SecurityException unused) {
            property = null;
        }
        return (property == null || (intOrNull = StringsKt.toIntOrNull(property)) == null) ? i : intOrNull.intValue();
    }
}
