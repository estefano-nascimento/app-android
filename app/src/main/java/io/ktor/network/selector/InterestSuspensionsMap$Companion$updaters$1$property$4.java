package io.ktor.network.selector;

import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KMutableProperty1;
import kotlinx.coroutines.CancellableContinuation;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
final /* synthetic */ class InterestSuspensionsMap$Companion$updaters$1$property$4 extends MutablePropertyReference1Impl {
    public static final KMutableProperty1 INSTANCE = new InterestSuspensionsMap$Companion$updaters$1$property$4();

    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
    public final Object get(Object obj) {
        return ((InterestSuspensionsMap) obj).connectHandlerReference;
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
    public final void set(Object obj, Object obj2) {
        ((InterestSuspensionsMap) obj).connectHandlerReference = (CancellableContinuation) obj2;
    }

    InterestSuspensionsMap$Companion$updaters$1$property$4() {
        super(InterestSuspensionsMap.class, "connectHandlerReference", "getConnectHandlerReference()Lkotlinx/coroutines/CancellableContinuation;", 0);
    }
}
