package com.adobe.marketing.mobile.services.ui.common;

import com.adobe.marketing.mobile.services.ui.Presentation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00020\t2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\f\u001a\u00020\t2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0000¢\u0006\u0004\b\f\u0010\u000bR*\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u000f0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/common/PresentationObserver;", "", "<init>", "()V", "", "Lcom/adobe/marketing/mobile/services/ui/Presentation;", "getVisiblePresentations$core_phoneRelease", "()Ljava/util/List;", "presentation", "", "onPresentationInvisible$core_phoneRelease", "(Lcom/adobe/marketing/mobile/services/ui/Presentation;)V", "onPresentationVisible$core_phoneRelease", "", "", "Ljava/lang/ref/WeakReference;", "visiblePresentations", "Ljava/util/Map;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PresentationObserver {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<PresentationObserver> INSTANCE$delegate = LazyKt.lazy(new Function0<PresentationObserver>() { // from class: com.adobe.marketing.mobile.services.ui.common.PresentationObserver$Companion$INSTANCE$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final PresentationObserver invoke() {
            return new PresentationObserver(null);
        }
    });
    private final Map<String, WeakReference<Presentation<?>>> visiblePresentations;

    private PresentationObserver() {
        this.visiblePresentations = new LinkedHashMap();
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048AX\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/common/PresentationObserver$Companion;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/services/ui/common/PresentationObserver;", "INSTANCE$delegate", "Lkotlin/Lazy;", "getINSTANCE$core_phoneRelease", "()Lcom/adobe/marketing/mobile/services/ui/common/PresentationObserver;", "INSTANCE"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public static int FlutterError;
        public static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public final PresentationObserver getINSTANCE$core_phoneRelease() {
            return (PresentationObserver) PresentationObserver.INSTANCE$delegate.getValue();
        }

        public static int IsEnabledMessageCompanion() {
            int i = IsEnabledMessageCompanion;
            int i2 = i % 9937227;
            IsEnabledMessageCompanion = i + 1;
            if (i2 != 0) {
                return FlutterError;
            }
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            FlutterError = iFreeMemory;
            return iFreeMemory;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void onPresentationVisible$core_phoneRelease(Presentation<?> presentation) {
        Intrinsics.checkNotNullParameter(presentation, "");
        this.visiblePresentations.put(presentation.getId(), new WeakReference<>(presentation));
    }

    public final void onPresentationInvisible$core_phoneRelease(Presentation<?> presentation) {
        Intrinsics.checkNotNullParameter(presentation, "");
        this.visiblePresentations.remove(presentation.getId());
    }

    public final List<Presentation<?>> getVisiblePresentations$core_phoneRelease() {
        Map<String, WeakReference<Presentation<?>>> map = this.visiblePresentations;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, WeakReference<Presentation<?>>> entry : map.entrySet()) {
            if (entry.getValue().get() == null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            this.visiblePresentations.remove((String) it.next());
        }
        Collection<WeakReference<Presentation<?>>> collectionValues = this.visiblePresentations.values();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = collectionValues.iterator();
        while (it2.hasNext()) {
            Presentation presentation = (Presentation) ((WeakReference) it2.next()).get();
            if (presentation != null) {
                arrayList.add(presentation);
            }
        }
        return arrayList;
    }

    public /* synthetic */ PresentationObserver(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
