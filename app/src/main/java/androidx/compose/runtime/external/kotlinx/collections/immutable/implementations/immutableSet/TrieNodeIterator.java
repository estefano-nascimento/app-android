package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\u0006\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\r"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNodeIterator;", "E", "", "<init>", "()V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "FlutterError", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "", "IsEnabledMessageCompanion", "[Ljava/lang/Object;", "ColorUtilsCompanion", "", "I"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TrieNodeIterator<E> {
    int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    Object[] ColorUtilsCompanion;

    public TrieNodeIterator() {
        TrieNode.Companion companion = TrieNode.INSTANCE;
        this.ColorUtilsCompanion = TrieNode.Companion.IsEnabledMessageCompanion().IsEnabledMessageCompanion;
    }

    public static /* synthetic */ void FlutterError(TrieNodeIterator trieNodeIterator, Object[] objArr) {
        trieNodeIterator.ColorUtilsCompanion = objArr;
        trieNodeIterator.FlutterError = 0;
    }

    public final TrieNode<? extends E> FlutterError() {
        int i = this.FlutterError;
        Object[] objArr = this.ColorUtilsCompanion;
        if (i < objArr.length) {
            Object obj = objArr[i];
        }
        CommonFunctionsKt.IsEnabledMessage();
        Object obj2 = this.ColorUtilsCompanion[this.FlutterError];
        Intrinsics.checkNotNull(obj2, "");
        return (TrieNode) obj2;
    }
}
