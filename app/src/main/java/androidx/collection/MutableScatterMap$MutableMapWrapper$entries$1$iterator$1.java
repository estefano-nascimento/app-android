package androidx.collection;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0010'\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010(\n\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\t8\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\n\u0010\u000bR(\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00020\r8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\f\u0010\u000e"}, d2 = {"Landroidx/collection/MutableScatterMap$MutableMapWrapper$entries$1$iterator$1;", "", "", "", "hasNext", "()Z", "", ProductAction.ACTION_REMOVE, "()V", "", "ColorUtilsCompanion", "I", "ColorUtils", "", "Ljava/util/Iterator;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MutableScatterMap$MutableMapWrapper$entries$1$iterator$1<K, V> implements Iterator<Map.Entry<K, V>>, KMutableIterator {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public Iterator<? extends Map.Entry<K, V>> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    int ColorUtils = -1;
    final /* synthetic */ MutableScatterMap<K, V> IsEnabledMessage;

    MutableScatterMap$MutableMapWrapper$entries$1$iterator$1(MutableScatterMap<K, V> mutableScatterMap) {
        this.IsEnabledMessage = mutableScatterMap;
        this.ColorUtilsCompanion = SequencesKt.iterator(new AnonymousClass1(mutableScatterMap, this, null));
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return this.ColorUtilsCompanion.next();
    }

    /* JADX INFO: renamed from: androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010'\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00030\u0002H\u008a@"}, d2 = {"K", "V", "Lkotlin/sequences/SequenceScope;", "", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "ScatterMap.kt", FlutterError = "androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1", IsEnabledMessage = {0, 0, 0, 0, 0, 0, 0}, IsEnabledMessageCompanion = {1312}, ToggleMessage = {"L$0", "L$3", "I$0", "I$1", "J$0", "I$2", "I$3"}, ToggleMessageCompanion = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"})
    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Map.Entry<K, V>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object ArtificialStackFrames;
        int ColorUtils;
        int ColorUtilsCompanion;
        int FlutterError;
        long IsEnabledMessage;
        int IsEnabledMessageCompanion;
        final /* synthetic */ MutableScatterMap<K, V> Messages_gKt;
        Object ToggleMessage;
        Object ToggleMessageCompanion;
        int WakelockPlusApi;
        Object WakelockPlusApiCompanion;
        final /* synthetic */ MutableScatterMap$MutableMapWrapper$entries$1$iterator$1 WakelockPlusApiCompanionExternalSyntheticLambda1;

        /* JADX WARN: Removed duplicated region for block: B:13:0x005d  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0075  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00b2  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00bf  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00c2  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005d -> B:14:0x0073). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00a7 -> B:20:0x00aa). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00ad -> B:22:0x00ae). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00bf -> B:27:0x00c0). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instruction units count: 201
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create((SequenceScope) obj, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.Messages_gKt, this.WakelockPlusApiCompanionExternalSyntheticLambda1, continuation);
            anonymousClass1.ArtificialStackFrames = obj;
            return anonymousClass1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MutableScatterMap<K, V> mutableScatterMap, MutableScatterMap$MutableMapWrapper$entries$1$iterator$1 mutableScatterMap$MutableMapWrapper$entries$1$iterator$1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.Messages_gKt = mutableScatterMap;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = mutableScatterMap$MutableMapWrapper$entries$1$iterator$1;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.ColorUtilsCompanion.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.ColorUtils;
        if (i != -1) {
            this.IsEnabledMessage.IsEnabledMessageCompanion(i);
            this.ColorUtils = -1;
        }
    }
}
