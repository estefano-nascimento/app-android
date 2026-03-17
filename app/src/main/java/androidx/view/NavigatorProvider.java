package androidx.view;

import androidx.view.Navigator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\t\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ%\u0010\f\u001a\u00028\u0000\"\f\b\u0000\u0010\u000b*\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rR(\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f"}, d2 = {"Landroidx/navigation/NavigatorProvider;", "", "<init>", "()V", "", "p0", "Landroidx/navigation/Navigator;", "Landroidx/navigation/NavDestination;", "p1", "ColorUtilsCompanion", "(Ljava/lang/String;Landroidx/navigation/Navigator;)Landroidx/navigation/Navigator;", "T", "IsEnabledMessage", "(Ljava/lang/String;)Landroidx/navigation/Navigator;", "", "Ljava/util/Map;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class NavigatorProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<Class<?>, String> IsEnabledMessageCompanion = new LinkedHashMap();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final Map<String, Navigator<? extends NavDestination>> IsEnabledMessageCompanion = new LinkedHashMap();

    public <T extends Navigator<?>> T IsEnabledMessage(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (!Companion.ColorUtilsCompanion(p0)) {
            throw new IllegalArgumentException("navigator name cannot be an empty string".toString());
        }
        Navigator<? extends NavDestination> navigator = this.IsEnabledMessageCompanion.get(p0);
        if (navigator != null) {
            return navigator;
        }
        StringBuilder sb = new StringBuilder("Could not find Navigator with name \"");
        sb.append(p0);
        sb.append("\". You must call NavController.addNavigator() for each navigation type.");
        throw new IllegalStateException(sb.toString());
    }

    public final Navigator<? extends NavDestination> ColorUtilsCompanion(String p0, Navigator<? extends NavDestination> p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (!Companion.ColorUtilsCompanion(p0)) {
            throw new IllegalArgumentException("navigator name cannot be an empty string".toString());
        }
        Navigator<? extends NavDestination> navigator = this.IsEnabledMessageCompanion.get(p0);
        if (Intrinsics.areEqual(navigator, p1)) {
            return p1;
        }
        boolean z = false;
        if (navigator != null && navigator.FlutterError) {
            z = true;
        }
        if (!(!z)) {
            StringBuilder sb = new StringBuilder("Navigator ");
            sb.append(p1);
            sb.append(" is replacing an already attached ");
            sb.append(navigator);
            throw new IllegalStateException(sb.toString().toString());
        }
        if (!(!p1.FlutterError)) {
            StringBuilder sb2 = new StringBuilder("Navigator ");
            sb2.append(p1);
            sb2.append(" is already attached to another NavController");
            throw new IllegalStateException(sb2.toString().toString());
        }
        return this.IsEnabledMessageCompanion.put(p0, p1);
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0001¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\u000b\u0010\fR&\u0010\b\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000e"}, d2 = {"Landroidx/navigation/NavigatorProvider$Companion;", "", "<init>", "()V", "Ljava/lang/Class;", "Landroidx/navigation/Navigator;", "p0", "", "IsEnabledMessageCompanion", "(Ljava/lang/Class;)Ljava/lang/String;", "", "ColorUtilsCompanion", "(Ljava/lang/String;)Z", "", "Ljava/util/Map;"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static boolean ColorUtilsCompanion(String p0) {
            return p0 != null && p0.length() > 0;
        }

        @JvmStatic
        public static String IsEnabledMessageCompanion(Class<? extends Navigator<?>> p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            String strColorUtils = (String) NavigatorProvider.IsEnabledMessageCompanion.get(p0);
            if (strColorUtils == null) {
                Navigator.Name name = (Navigator.Name) p0.getAnnotation(Navigator.Name.class);
                strColorUtils = name != null ? name.ColorUtils() : null;
                if (strColorUtils == null || strColorUtils.length() <= 0) {
                    StringBuilder sb = new StringBuilder("No @Navigator.Name annotation found for ");
                    sb.append(p0.getSimpleName());
                    throw new IllegalArgumentException(sb.toString().toString());
                }
                NavigatorProvider.IsEnabledMessageCompanion.put(p0, strColorUtils);
            }
            Intrinsics.checkNotNull(strColorUtils);
            return strColorUtils;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
