package androidx.view;

import android.os.Bundle;
import androidx.view.NavDestination;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0002 !B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00028\u00002\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0014\u001a\u00020\u00132\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0006\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0006\u0010\u0017J\u0017\u0010\u000f\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0018J\u0011\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u000f\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u000f\u0010\u001dR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\u001e\u0010\u0006\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u001a8\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001f"}, d2 = {"Landroidx/navigation/Navigator;", "Landroidx/navigation/NavDestination;", "D", "", "<init>", "()V", "FlutterError", "()Landroidx/navigation/NavDestination;", "p0", "Landroid/os/Bundle;", "p1", "Landroidx/navigation/NavOptions;", "p2", "Landroidx/navigation/Navigator$Extras;", "p3", "ColorUtilsCompanion", "(Landroidx/navigation/NavDestination;Landroid/os/Bundle;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)Landroidx/navigation/NavDestination;", "", "Landroidx/navigation/NavBackStackEntry;", "", "ColorUtils", "(Ljava/util/List;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V", "Landroidx/navigation/NavigatorState;", "(Landroidx/navigation/NavigatorState;)V", "(Landroid/os/Bundle;)V", "()Landroid/os/Bundle;", "", "IsEnabledMessage", "()Z", "(Landroidx/navigation/NavBackStackEntry;Z)V", "Landroidx/navigation/NavigatorState;", "Z", "Extras", "Name"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class Navigator<D extends NavDestination> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public NavigatorState ColorUtils;
    boolean FlutterError;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bf\u0018\u00002\u00020\u0001"}, d2 = {"Landroidx/navigation/Navigator$Extras;", ""}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface Extras {
    }

    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\u0002\u0018\u00002\u00020\u0001B\b\u0012\u0006\u0010\u0003\u001a\u00020\u0002R\u0011\u0010\u0006\u001a\u00020\u00028\u0007¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/navigation/Navigator$Name;", "", "", "value", "ColorUtils", "()Ljava/lang/String;", "IsEnabledMessage"}, k = 1, mv = {1, 6, 0}, xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.ANNOTATION_CLASS, AnnotationTarget.CLASS})
    @Retention(RetentionPolicy.RUNTIME)
    @kotlin.annotation.Retention(AnnotationRetention.RUNTIME)
    public @interface Name {
        String ColorUtils();
    }

    public Bundle ColorUtilsCompanion() {
        return null;
    }

    public abstract D FlutterError();

    public boolean IsEnabledMessage() {
        return true;
    }

    public void ColorUtils(List<NavBackStackEntry> p0, final NavOptions p1, final Extras p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        for (NavBackStackEntry navBackStackEntry : SequencesKt.filterNotNull(SequencesKt.map(CollectionsKt.asSequence(p0), new Function1<NavBackStackEntry, NavBackStackEntry>(this) { // from class: androidx.navigation.Navigator$navigate$1
            final /* synthetic */ Navigator<D> ColorUtils;

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final NavBackStackEntry invoke(NavBackStackEntry navBackStackEntry2) {
                NavDestination navDestinationColorUtilsCompanion;
                Intrinsics.checkNotNullParameter(navBackStackEntry2, "");
                NavDestination navDestination = navBackStackEntry2.ColorUtilsCompanion;
                if (!(navDestination instanceof NavDestination)) {
                    navDestination = null;
                }
                if (navDestination != null && (navDestinationColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(navDestination, navBackStackEntry2.getColorUtils(), p1, p2)) != null) {
                    if (Intrinsics.areEqual(navDestinationColorUtilsCompanion, navDestination)) {
                        return navBackStackEntry2;
                    }
                    NavigatorState navigatorState = this.ColorUtils.ColorUtils;
                    if (navigatorState != null) {
                        return navigatorState.IsEnabledMessage(navDestinationColorUtilsCompanion, navDestinationColorUtilsCompanion.FlutterError(navBackStackEntry2.getColorUtils()));
                    }
                    throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached".toString());
                }
                return null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.ColorUtils = this;
            }
        }))) {
            NavigatorState navigatorState = this.ColorUtils;
            if (navigatorState == null) {
                throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached".toString());
            }
            navigatorState.IsEnabledMessage(navBackStackEntry);
        }
    }

    public void ColorUtilsCompanion(NavBackStackEntry p0, boolean p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        NavigatorState navigatorState = this.ColorUtils;
        if (navigatorState != null) {
            List<NavBackStackEntry> listColorUtilsCompanion = navigatorState.ColorUtilsCompanion().ColorUtilsCompanion();
            if (!listColorUtilsCompanion.contains(p0)) {
                StringBuilder sb = new StringBuilder("popBackStack was called with ");
                sb.append(p0);
                sb.append(" which does not exist in back stack ");
                sb.append(listColorUtilsCompanion);
                throw new IllegalStateException(sb.toString().toString());
            }
            ListIterator<NavBackStackEntry> listIterator = listColorUtilsCompanion.listIterator(listColorUtilsCompanion.size());
            NavBackStackEntry navBackStackEntryPrevious = null;
            while (IsEnabledMessage()) {
                navBackStackEntryPrevious = listIterator.previous();
                if (Intrinsics.areEqual(navBackStackEntryPrevious, p0)) {
                    break;
                }
            }
            if (navBackStackEntryPrevious != null) {
                NavigatorState navigatorState2 = this.ColorUtils;
                if (navigatorState2 == null) {
                    throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached".toString());
                }
                navigatorState2.IsEnabledMessage(navBackStackEntryPrevious, p1);
                return;
            }
            return;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached".toString());
    }

    public void ColorUtilsCompanion(Bundle p0) {
        Intrinsics.checkNotNullParameter(p0, "");
    }

    public void FlutterError(NavigatorState p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils = p0;
        this.FlutterError = true;
    }

    public NavDestination ColorUtilsCompanion(D p0, Bundle p1, NavOptions p2, Extras p3) {
        Intrinsics.checkNotNullParameter(p0, "");
        return p0;
    }
}
