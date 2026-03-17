package org.koin.core.instance;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.koin.core.Koin;
import org.koin.core.definition.BeanDefinition;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000bR\u0018\u0010\n\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0010"}, d2 = {"Lorg/koin/core/instance/SingleInstanceFactory;", "T", "Lorg/koin/core/instance/InstanceFactory;", "Lorg/koin/core/Koin;", "p0", "Lorg/koin/core/definition/BeanDefinition;", "p1", "<init>", "(Lorg/koin/core/Koin;Lorg/koin/core/definition/BeanDefinition;)V", "Lorg/koin/core/instance/InstanceContext;", "IsEnabledMessage", "(Lorg/koin/core/instance/InstanceContext;)Ljava/lang/Object;", "", "ColorUtilsCompanion", "()V", "IsEnabledMessageCompanion", "Ljava/lang/Object;"}, k = 1, mv = {2, 2, 0})
public final class SingleInstanceFactory<T> extends InstanceFactory<T> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private T IsEnabledMessage;

    public SingleInstanceFactory(Koin koin, BeanDefinition<T> beanDefinition) {
        super(koin, beanDefinition);
    }

    @Override // org.koin.core.instance.InstanceFactory
    public final T IsEnabledMessage(InstanceContext p0) {
        T t;
        synchronized (this) {
            t = this.IsEnabledMessage;
            if (t == null) {
                t = (T) super.IsEnabledMessage(p0);
            } else if (t == null) {
                throw new IllegalStateException("Single instance created couldn't return value".toString());
            }
        }
        return t;
    }

    @Override // org.koin.core.instance.InstanceFactory
    public final void ColorUtilsCompanion() {
        Function1<T, Unit> function1 = this.FlutterError.IsEnabledMessageCompanion.IsEnabledMessage;
        if (function1 != null) {
            function1.invoke(this.IsEnabledMessage);
        }
        this.IsEnabledMessage = null;
    }

    @Override // org.koin.core.instance.InstanceFactory
    public final T IsEnabledMessageCompanion(InstanceContext p0) {
        if (this.IsEnabledMessage == null) {
            this.IsEnabledMessage = IsEnabledMessage(p0);
        }
        T t = this.IsEnabledMessage;
        if (t != null) {
            return t;
        }
        throw new IllegalStateException("Single instance created couldn't return value".toString());
    }
}
