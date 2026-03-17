package org.koin.core.instance;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.koin.core.Koin;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.error.InstanceCreationException;
import org.koin.core.logger.Level;
import org.koin.core.logger.Logger;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b&\u0018\u0000 \u0014*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0014B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\tH&¢\u0006\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0007¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012"}, d2 = {"Lorg/koin/core/instance/InstanceFactory;", "T", "", "Lorg/koin/core/Koin;", "p0", "Lorg/koin/core/definition/BeanDefinition;", "p1", "<init>", "(Lorg/koin/core/Koin;Lorg/koin/core/definition/BeanDefinition;)V", "Lorg/koin/core/instance/InstanceContext;", "IsEnabledMessage", "(Lorg/koin/core/instance/InstanceContext;)Ljava/lang/Object;", "", "ColorUtilsCompanion", "()V", "IsEnabledMessageCompanion", "Lorg/koin/core/Koin;", "ColorUtils", "Lorg/koin/core/definition/BeanDefinition;", "FlutterError", "Companion"}, k = 1, mv = {2, 2, 0})
public abstract class InstanceFactory<T> {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Koin ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final BeanDefinition<T> FlutterError;

    public abstract void ColorUtilsCompanion();

    public abstract T IsEnabledMessageCompanion(InstanceContext p0);

    public InstanceFactory(Koin koin, BeanDefinition<T> beanDefinition) {
        this.ColorUtils = koin;
        this.FlutterError = beanDefinition;
    }

    public T IsEnabledMessage(InstanceContext p0) throws InstanceCreationException {
        if (this.ColorUtils.ColorUtils.IsEnabledMessageCompanion.compareTo(Level.DEBUG) <= 0) {
            Logger logger = this.ColorUtils.ColorUtils;
            StringBuilder sb = new StringBuilder("| create instance for ");
            sb.append(this.FlutterError);
            logger.FlutterError(Level.DEBUG, sb.toString());
        }
        try {
            return this.FlutterError.ColorUtils.invoke(p0.IsEnabledMessage, p0.ColorUtils);
        } catch (Exception e) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(e.toString());
            sb2.append("\n\t");
            StackTraceElement[] stackTrace = e.getStackTrace();
            Intrinsics.checkExpressionValueIsNotNull(stackTrace, "");
            ArrayList arrayList = new ArrayList();
            for (StackTraceElement stackTraceElement : stackTrace) {
                Intrinsics.checkExpressionValueIsNotNull(stackTraceElement, "");
                Intrinsics.checkExpressionValueIsNotNull(stackTraceElement.getClassName(), "");
                if (!(!StringsKt.contains$default((CharSequence) r9, (CharSequence) "sun.reflect", false, 2, (Object) null))) {
                    break;
                }
                arrayList.add(stackTraceElement);
            }
            sb2.append(CollectionsKt.joinToString$default(arrayList, "\n\t", null, null, 0, null, null, 62, null));
            String string = sb2.toString();
            Logger logger2 = this.ColorUtils.ColorUtils;
            StringBuilder sb3 = new StringBuilder("Instance creation error : could not create instance for ");
            sb3.append(this.FlutterError);
            sb3.append(": ");
            sb3.append(string);
            logger2.FlutterError(Level.ERROR, sb3.toString());
            StringBuilder sb4 = new StringBuilder("Could not create instance for ");
            sb4.append(this.FlutterError);
            throw new InstanceCreationException(sb4.toString(), e);
        }
    }
}
