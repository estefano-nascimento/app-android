package org.koin.experimental.builder;

import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "T", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {2, 2, 0})
public final class InstanceBuilderKt$create$1 extends Lambda implements Function0<Object> {
    final /* synthetic */ Constructor $FlutterError;
    final /* synthetic */ Object[] $IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return InstanceBuilderKt.IsEnabledMessage(this.$IsEnabledMessage, this.$FlutterError);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstanceBuilderKt$create$1(Object[] objArr, Constructor constructor) {
        super(0);
        this.$IsEnabledMessage = objArr;
        this.$FlutterError = constructor;
    }
}
