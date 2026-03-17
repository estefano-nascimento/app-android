package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "", "IsEnabledMessageCompanion", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class TrieNodeKt$filterTo$1 extends Lambda implements Function1<Object, Boolean> {
    public static final TrieNodeKt$filterTo$1 ColorUtilsCompanion = new TrieNodeKt$filterTo$1();

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(Object obj) {
        TrieNode.Companion companion = TrieNode.INSTANCE;
        return Boolean.valueOf(obj != TrieNode.Companion.IsEnabledMessageCompanion());
    }

    public TrieNodeKt$filterTo$1() {
        super(1);
    }
}
