package androidx.collection;

import kotlin.Metadata;
import kotlin.collections.IntIterator;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\b\u0010\t"}, d2 = {"Landroidx/collection/SparseArrayKt$keyIterator$1;", "Lkotlin/collections/IntIterator;", "", "hasNext", "()Z", "", "nextInt", "()I", "IsEnabledMessage", "I", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SparseArrayKt$keyIterator$1 extends IntIterator {
    final /* synthetic */ SparseArrayCompat<T> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public int FlutterError;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.FlutterError < this.ColorUtilsCompanion.IsEnabledMessage();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.collections.IntIterator
    public final int nextInt() {
        SparseArrayCompat<T> sparseArrayCompat = this.ColorUtilsCompanion;
        int i = this.FlutterError;
        this.FlutterError = i + 1;
        return sparseArrayCompat.ColorUtilsCompanion(i);
    }
}
