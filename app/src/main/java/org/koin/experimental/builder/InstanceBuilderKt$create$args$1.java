package org.koin.experimental.builder;

import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "T", "", "FlutterError", "()[Ljava/lang/Object;"}, k = 3, mv = {2, 2, 0})
public final class InstanceBuilderKt$create$args$1 extends Lambda implements Function0<Object[]> {
    final /* synthetic */ Constructor $ColorUtils;
    final /* synthetic */ Scope $IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
    public final Object[] invoke() {
        return InstanceBuilderKt.IsEnabledMessageCompanion(this.$ColorUtils, this.$IsEnabledMessage);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstanceBuilderKt$create$args$1(Scope scope, Constructor constructor) {
        super(0);
        this.$IsEnabledMessage = scope;
        this.$ColorUtils = constructor;
    }
}
