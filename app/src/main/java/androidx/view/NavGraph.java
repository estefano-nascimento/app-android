package androidx.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.collection.SparseArrayCompat;
import androidx.collection.SparseArrayKt;
import androidx.view.NavDestination;
import androidx.view.common.R;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 -2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002:\u0001-B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u0017H\u0086\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\b\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0004\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0012H\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u001f\u001a\u00020\u00128WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\"R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010#8GX\u0087\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\b\u0010&R\u0016\u0010\u0013\u001a\u00020\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010(R\u001e\u0010\b\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000e8G@CX\u0086\u000e¢\u0006\u0006\"\u0004\b\u0013\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010\u00128\u0007@CX\u0087\f¢\u0006\u0006\n\u0004\b+\u0010("}, d2 = {"Landroidx/navigation/NavGraph;", "Landroidx/navigation/NavDestination;", "", "Landroidx/navigation/Navigator;", "p0", "<init>", "(Landroidx/navigation/Navigator;)V", "", "FlutterError", "(Landroidx/navigation/NavDestination;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "p1", "IsEnabledMessage", "(IZ)Landroidx/navigation/NavDestination;", "", "ColorUtils", "(Ljava/lang/String;Z)Landroidx/navigation/NavDestination;", "hashCode", "()I", "", "iterator", "()Ljava/util/Iterator;", "Landroidx/navigation/NavDeepLinkRequest;", "Landroidx/navigation/NavDestination$DeepLinkMatch;", "(Landroidx/navigation/NavDeepLinkRequest;)Landroidx/navigation/NavDestination$DeepLinkMatch;", "Landroid/content/Context;", "Landroid/util/AttributeSet;", "IsEnabledMessageCompanion", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "toString", "()Ljava/lang/String;", "Landroidx/collection/SparseArrayCompat;", "WakelockPlusApiCompanioncodec2", "Landroidx/collection/SparseArrayCompat;", "()Landroidx/collection/SparseArrayCompat;", "I", "Ljava/lang/String;", "ColorUtilsCompanion", "(I)V", "ToggleMessageCompanion", "ToggleMessage", "Companion"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class NavGraph extends NavDestination implements Iterable<NavDestination>, KMappedMarker {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public int ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    String ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final SparseArrayCompat<NavDestination> IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavGraph(Navigator<? extends NavGraph> navigator) {
        super(navigator);
        Intrinsics.checkNotNullParameter(navigator, "");
        this.IsEnabledMessage = new SparseArrayCompat<>();
    }

    @Override // androidx.view.NavDestination
    public final void IsEnabledMessageCompanion(Context p0, AttributeSet p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        super.IsEnabledMessageCompanion(p0, p1);
        TypedArray typedArrayObtainAttributes = p0.getResources().obtainAttributes(p1, R.styleable.ICustomTabsCallbackStub);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "");
        ColorUtils(typedArrayObtainAttributes.getResourceId(R.styleable.ICustomTabsService, 0));
        this.ColorUtilsCompanion = NavDestination.Companion.IsEnabledMessageCompanion(p0, this.ColorUtils);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainAttributes.recycle();
    }

    @Override // androidx.view.NavDestination
    public final NavDestination.DeepLinkMatch FlutterError(NavDeepLinkRequest p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        NavDestination.DeepLinkMatch deepLinkMatchFlutterError = super.FlutterError(p0);
        ArrayList arrayList = new ArrayList();
        Iterator<NavDestination> it = iterator();
        while (it.hasNext()) {
            NavDestination.DeepLinkMatch deepLinkMatchFlutterError2 = it.next().FlutterError(p0);
            if (deepLinkMatchFlutterError2 != null) {
                arrayList.add(deepLinkMatchFlutterError2);
            }
        }
        return (NavDestination.DeepLinkMatch) CollectionsKt.maxOrNull((Iterable) CollectionsKt.listOfNotNull((Object[]) new NavDestination.DeepLinkMatch[]{deepLinkMatchFlutterError, (NavDestination.DeepLinkMatch) CollectionsKt.maxOrNull((Iterable) arrayList)}));
    }

    public final NavDestination IsEnabledMessage(int p0, boolean p1) {
        NavDestination navDestinationIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(p0);
        if (navDestinationIsEnabledMessageCompanion != null) {
            return navDestinationIsEnabledMessageCompanion;
        }
        if (!p1 || this.WakelockPlusApi == null) {
            return null;
        }
        NavGraph navGraph = this.WakelockPlusApi;
        Intrinsics.checkNotNull(navGraph);
        return navGraph.IsEnabledMessage(p0, true);
    }

    public final NavDestination ColorUtils(String p0, boolean p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        NavDestination navDestinationIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(NavDestination.Companion.IsEnabledMessageCompanion(p0).hashCode());
        if (navDestinationIsEnabledMessageCompanion != null) {
            return navDestinationIsEnabledMessageCompanion;
        }
        if (!p1 || this.WakelockPlusApi == null) {
            return null;
        }
        NavGraph navGraph = this.WakelockPlusApi;
        Intrinsics.checkNotNull(navGraph);
        String str = p0;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return navGraph.ColorUtils(p0, true);
    }

    /* JADX INFO: renamed from: androidx.navigation.NavGraph$iterator$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/navigation/NavGraph$iterator$1;", "", "Landroidx/navigation/NavDestination;", "", "hasNext", "()Z", "", ProductAction.ACTION_REMOVE, "()V", "", "FlutterError", "I", "ColorUtilsCompanion", "ColorUtils", "Z", "IsEnabledMessage"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AnonymousClass1 implements Iterator<NavDestination>, KMutableIterator {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private boolean IsEnabledMessage;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private int ColorUtilsCompanion = -1;

        AnonymousClass1() {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.ColorUtilsCompanion + 1 < NavGraph.this.FlutterError().IsEnabledMessage();
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.IsEnabledMessage) {
                throw new IllegalStateException("You must call next() before you can remove an element".toString());
            }
            SparseArrayCompat<NavDestination> sparseArrayCompatFlutterError = NavGraph.this.FlutterError();
            sparseArrayCompatFlutterError.WakelockPlusApiCompanion(this.ColorUtilsCompanion).WakelockPlusApi = null;
            sparseArrayCompatFlutterError.FlutterError(this.ColorUtilsCompanion);
            this.ColorUtilsCompanion--;
            this.IsEnabledMessage = false;
        }

        @Override // java.util.Iterator
        public final /* synthetic */ NavDestination next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.IsEnabledMessage = true;
            SparseArrayCompat<NavDestination> sparseArrayCompatFlutterError = NavGraph.this.FlutterError();
            int i = this.ColorUtilsCompanion + 1;
            this.ColorUtilsCompanion = i;
            NavDestination navDestinationWakelockPlusApiCompanion = sparseArrayCompatFlutterError.WakelockPlusApiCompanion(i);
            Intrinsics.checkNotNullExpressionValue(navDestinationWakelockPlusApiCompanion, "");
            return navDestinationWakelockPlusApiCompanion;
        }
    }

    @Override // java.lang.Iterable
    public final Iterator<NavDestination> iterator() {
        return new AnonymousClass1();
    }

    @Override // androidx.view.NavDestination
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        String str = this.ToggleMessage;
        String str2 = str;
        NavDestination navDestinationColorUtils = (str2 == null || StringsKt.isBlank(str2)) ? null : ColorUtils(str, true);
        if (navDestinationColorUtils == null) {
            navDestinationColorUtils = IsEnabledMessage(this.ColorUtils, true);
        }
        sb.append(" startDestination=");
        if (navDestinationColorUtils == null) {
            String str3 = this.ToggleMessage;
            if (str3 != null) {
                sb.append(str3);
            } else {
                String str4 = this.ColorUtilsCompanion;
                if (str4 != null) {
                    sb.append(str4);
                } else {
                    StringBuilder sb2 = new StringBuilder("0x");
                    sb2.append(Integer.toHexString(this.ColorUtils));
                    sb.append(sb2.toString());
                }
            }
        } else {
            sb.append("{");
            sb.append(navDestinationColorUtils.toString());
            sb.append("}");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    @Override // androidx.view.NavDestination
    public boolean equals(Object p0) {
        if (p0 == null || !(p0 instanceof NavGraph)) {
            return false;
        }
        List mutableList = SequencesKt.toMutableList(SequencesKt.asSequence(SparseArrayKt.IsEnabledMessageCompanion(this.IsEnabledMessage)));
        NavGraph navGraph = (NavGraph) p0;
        Iterator itIsEnabledMessageCompanion = SparseArrayKt.IsEnabledMessageCompanion(navGraph.IsEnabledMessage);
        while (itIsEnabledMessageCompanion.hasNext()) {
            mutableList.remove((NavDestination) itIsEnabledMessageCompanion.next());
        }
        return super.equals(p0) && this.IsEnabledMessage.IsEnabledMessage() == navGraph.IsEnabledMessage.IsEnabledMessage() && this.ColorUtils == navGraph.ColorUtils && mutableList.isEmpty();
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/navigation/NavGraph$Companion;", "", "<init>", "()V", "Landroidx/navigation/NavGraph;", "Landroidx/navigation/NavDestination;", "ColorUtilsCompanion", "(Landroidx/navigation/NavGraph;)Landroidx/navigation/NavDestination;"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public static NavDestination ColorUtilsCompanion(NavGraph navGraph) {
            Intrinsics.checkNotNullParameter(navGraph, "");
            return (NavDestination) SequencesKt.last(SequencesKt.generateSequence(navGraph.IsEnabledMessage(navGraph.ColorUtils, true), new Function1<NavDestination, NavDestination>() { // from class: androidx.navigation.NavGraph$Companion$findStartDestination$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                public final NavDestination invoke(NavDestination navDestination) {
                    Intrinsics.checkNotNullParameter(navDestination, "");
                    if (!(navDestination instanceof NavGraph)) {
                        return null;
                    }
                    NavGraph navGraph2 = (NavGraph) navDestination;
                    return navGraph2.IsEnabledMessage(navGraph2.ColorUtils, true);
                }
            }));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void ColorUtils(int i) {
        if (i != this.Messages_gKt) {
            if (this.ToggleMessage != null) {
                this.ColorUtils = 0;
                this.ToggleMessage = null;
            }
            this.ColorUtils = i;
            this.ColorUtilsCompanion = null;
            return;
        }
        StringBuilder sb = new StringBuilder("Start destination ");
        sb.append(i);
        sb.append(" cannot use the same id as the graph ");
        sb.append(this);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public final void FlutterError(NavDestination p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        int i = p0.Messages_gKt;
        String str = p0.WakelockPlusApiCompanion;
        if (i == 0 && str == null) {
            throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.".toString());
        }
        if (this.WakelockPlusApiCompanion != null && !(!Intrinsics.areEqual(str, this.WakelockPlusApiCompanion))) {
            StringBuilder sb = new StringBuilder("Destination ");
            sb.append(p0);
            sb.append(" cannot have the same route as graph ");
            sb.append(this);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (i == this.Messages_gKt) {
            StringBuilder sb2 = new StringBuilder("Destination ");
            sb2.append(p0);
            sb2.append(" cannot have the same id as graph ");
            sb2.append(this);
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        NavDestination navDestinationIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(i);
        if (navDestinationIsEnabledMessageCompanion == p0) {
            return;
        }
        if (p0.WakelockPlusApi != null) {
            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.".toString());
        }
        if (navDestinationIsEnabledMessageCompanion != null) {
            navDestinationIsEnabledMessageCompanion.WakelockPlusApi = null;
        }
        p0.WakelockPlusApi = this;
        this.IsEnabledMessage.ColorUtilsCompanion(p0.Messages_gKt, p0);
    }

    @Override // androidx.view.NavDestination
    public final String ColorUtils() {
        return this.Messages_gKt != 0 ? super.ColorUtils() : "the root navigation";
    }

    @Override // androidx.view.NavDestination
    public int hashCode() {
        int iColorUtilsCompanion = this.ColorUtils;
        SparseArrayCompat<NavDestination> sparseArrayCompat = this.IsEnabledMessage;
        int iIsEnabledMessage = sparseArrayCompat.IsEnabledMessage();
        for (int i = 0; i < iIsEnabledMessage; i++) {
            iColorUtilsCompanion = (((iColorUtilsCompanion * 31) + sparseArrayCompat.ColorUtilsCompanion(i)) * 31) + sparseArrayCompat.WakelockPlusApiCompanion(i).hashCode();
        }
        return iColorUtilsCompanion;
    }

    public final SparseArrayCompat<NavDestination> FlutterError() {
        return this.IsEnabledMessage;
    }
}
