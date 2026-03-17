package androidx.view;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.collection.SparseArrayCompat;
import androidx.collection.SparseArrayKt;
import androidx.view.NavDeepLink;
import androidx.view.NavigatorProvider;
import androidx.view.common.R;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000 X2\u00020\u0001:\u0003WXYB\u0017\b\u0016\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0003¢\u0006\u0002\u0010\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u00062\u0006\u00103\u001a\u00020\nJ\u000e\u00104\u001a\u0002012\u0006\u00105\u001a\u00020\u0014J\u000e\u00104\u001a\u0002012\u0006\u00106\u001a\u00020\u0006J\u0014\u00107\u001a\u0004\u0018\u0001082\b\u00109\u001a\u0004\u0018\u000108H\u0007J\u0014\u0010:\u001a\u00020;2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u0000H\u0007J\u0013\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0012\u0010@\u001a\u0004\u0018\u00010\r2\b\b\u0001\u0010\u0018\u001a\u00020\u0019J\u0010\u0010A\u001a\u00020>2\u0006\u0010B\u001a\u00020CH\u0016J\u0010\u0010A\u001a\u00020>2\u0006\u0010D\u001a\u00020EH\u0016J\b\u0010F\u001a\u00020\u0019H\u0016J\u0012\u0010G\u001a\u0004\u0018\u00010H2\u0006\u0010I\u001a\u00020EH\u0017J\u0018\u0010J\u001a\u0002012\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020NH\u0017J\u0018\u0010O\u001a\u0002012\b\b\u0001\u0010P\u001a\u00020\u00192\u0006\u0010Q\u001a\u00020\rJ\u001a\u0010O\u001a\u0002012\b\b\u0001\u0010P\u001a\u00020\u00192\b\b\u0001\u0010R\u001a\u00020\u0019J\u0010\u0010S\u001a\u0002012\b\b\u0001\u0010P\u001a\u00020\u0019J\u000e\u0010T\u001a\u0002012\u0006\u00102\u001a\u00020\u0006J\b\u0010U\u001a\u00020>H\u0017J\b\u0010V\u001a\u00020\u0006H\u0016R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R(\u0010\u0018\u001a\u00020\u00192\b\b\u0001\u0010\u0018\u001a\u00020\u00198G@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R(\u0010(\u001a\u0004\u0018\u00010'2\b\u0010&\u001a\u0004\u0018\u00010'@GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R(\u0010-\u001a\u0004\u0018\u00010\u00062\b\u0010-\u001a\u0004\u0018\u00010\u0006@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0017\"\u0004\b/\u0010\u0007¨\u0006Z"}, d2 = {"Landroidx/navigation/NavDestination;", "", "navigator", "Landroidx/navigation/Navigator;", "(Landroidx/navigation/Navigator;)V", "navigatorName", "", "(Ljava/lang/String;)V", "_arguments", "", "Landroidx/navigation/NavArgument;", "actions", "Landroidx/collection/SparseArrayCompat;", "Landroidx/navigation/NavAction;", "arguments", "", "getArguments", "()Ljava/util/Map;", "deepLinks", "", "Landroidx/navigation/NavDeepLink;", "displayName", "getDisplayName", "()Ljava/lang/String;", "id", "", "getId", "()I", "setId", "(I)V", "idName", "label", "", "getLabel", "()Ljava/lang/CharSequence;", "setLabel", "(Ljava/lang/CharSequence;)V", "getNavigatorName", "<set-?>", "Landroidx/navigation/NavGraph;", "parent", "getParent", "()Landroidx/navigation/NavGraph;", "setParent", "(Landroidx/navigation/NavGraph;)V", "route", "getRoute", "setRoute", "addArgument", "", "argumentName", "argument", "addDeepLink", "navDeepLink", "uriPattern", "addInDefaultArgs", "Landroid/os/Bundle;", "args", "buildDeepLinkIds", "", "previousDestination", "equals", "", "other", "getAction", "hasDeepLink", "deepLink", "Landroid/net/Uri;", "deepLinkRequest", "Landroidx/navigation/NavDeepLinkRequest;", "hashCode", "matchDeepLink", "Landroidx/navigation/NavDestination$DeepLinkMatch;", "navDeepLinkRequest", "onInflate", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "putAction", "actionId", "action", "destId", "removeAction", "removeArgument", "supportsActions", "toString", "ClassType", "Companion", "DeepLinkMatch", "navigation-common_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class NavDestination {
    final SparseArrayCompat<NavAction> ColorUtilsCompanion;
    Map<String, NavArgument> FlutterError;
    private final List<NavDeepLink> IsEnabledMessage;
    public int Messages_gKt;
    public CharSequence ToggleMessage;
    private String ToggleMessageCompanion;
    public NavGraph WakelockPlusApi;
    String WakelockPlusApiCompanion;
    private final String WakelockPlusApiCompanionExternalSyntheticLambda0;
    public static final Companion IsEnabledMessageCompanion = new Companion(null);
    private static final Map<String, Class<?>> ColorUtils = new LinkedHashMap();

    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\f\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002"}, d2 = {"Landroidx/navigation/NavDestination$ClassType;", "", "Lkotlin/reflect/KClass;", "value"}, k = 1, mv = {1, 6, 0}, xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.ANNOTATION_CLASS, AnnotationTarget.CLASS})
    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention(AnnotationRetention.BINARY)
    public @interface ClassType {
    }

    public boolean IsEnabledMessage() {
        return true;
    }

    public NavDestination(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = str;
        this.IsEnabledMessage = new ArrayList();
        this.ColorUtilsCompanion = new SparseArrayCompat<>();
        this.FlutterError = new LinkedHashMap();
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\r\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0016\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018"}, d2 = {"Landroidx/navigation/NavDestination$DeepLinkMatch;", "", "Landroidx/navigation/NavDestination;", "p0", "Landroid/os/Bundle;", "p1", "", "p2", "p3", "", "p4", "<init>", "(Landroidx/navigation/NavDestination;Landroid/os/Bundle;ZZI)V", "FlutterError", "(Landroidx/navigation/NavDestination$DeepLinkMatch;)I", "Landroidx/navigation/NavDestination;", "ColorUtilsCompanion", "()Landroidx/navigation/NavDestination;", "IsEnabledMessageCompanion", "Z", "IsEnabledMessage", "Landroid/os/Bundle;", "ColorUtils", "()Landroid/os/Bundle;", "I"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class DeepLinkMatch implements Comparable<DeepLinkMatch> {
        private final int ColorUtils;
        private final Bundle ColorUtilsCompanion;
        private final NavDestination FlutterError;
        private final boolean IsEnabledMessage;
        private final boolean IsEnabledMessageCompanion;

        public DeepLinkMatch(NavDestination navDestination, Bundle bundle, boolean z, boolean z2, int i) {
            Intrinsics.checkNotNullParameter(navDestination, "");
            this.FlutterError = navDestination;
            this.ColorUtilsCompanion = bundle;
            this.IsEnabledMessage = z;
            this.IsEnabledMessageCompanion = z2;
            this.ColorUtils = i;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: FlutterError */
        public final int compareTo(DeepLinkMatch p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            boolean z = this.IsEnabledMessage;
            if (z && !p0.IsEnabledMessage) {
                return 1;
            }
            if (!z && p0.IsEnabledMessage) {
                return -1;
            }
            Bundle bundle = this.ColorUtilsCompanion;
            if (bundle != null && p0.ColorUtilsCompanion == null) {
                return 1;
            }
            if (bundle == null && p0.ColorUtilsCompanion != null) {
                return -1;
            }
            if (bundle != null) {
                int size = bundle.size();
                Bundle bundle2 = p0.ColorUtilsCompanion;
                Intrinsics.checkNotNull(bundle2);
                int size2 = size - bundle2.size();
                if (size2 > 0) {
                    return 1;
                }
                if (size2 < 0) {
                    return -1;
                }
            }
            boolean z2 = this.IsEnabledMessageCompanion;
            if (z2 && !p0.IsEnabledMessageCompanion) {
                return 1;
            }
            if (z2 || !p0.IsEnabledMessageCompanion) {
                return this.ColorUtils - p0.ColorUtils;
            }
            return -1;
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final Bundle getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final NavDestination getFlutterError() {
            return this.FlutterError;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavDestination(Navigator<? extends NavDestination> navigator) {
        this(NavigatorProvider.Companion.IsEnabledMessageCompanion(navigator.getClass()));
        Intrinsics.checkNotNullParameter(navigator, "");
        NavigatorProvider.Companion companion = NavigatorProvider.INSTANCE;
    }

    public void IsEnabledMessageCompanion(Context context, AttributeSet attributeSet) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, R.styleable.ICustomTabsCallback_Parcel);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "");
        String string = typedArrayObtainAttributes.getString(R.styleable.ICustomTabsServiceStubProxy);
        if (string != null) {
            if (!(!StringsKt.isBlank(string))) {
                throw new IllegalArgumentException("Cannot have an empty route".toString());
            }
            String strIsEnabledMessageCompanion = Companion.IsEnabledMessageCompanion(string);
            this.Messages_gKt = strIsEnabledMessageCompanion.hashCode();
            this.ToggleMessageCompanion = null;
            Intrinsics.checkNotNullParameter(strIsEnabledMessageCompanion, "");
            NavDeepLink.Builder builder = new NavDeepLink.Builder();
            Intrinsics.checkNotNullParameter(strIsEnabledMessageCompanion, "");
            builder.IsEnabledMessageCompanion = strIsEnabledMessageCompanion;
            ColorUtilsCompanion(new NavDeepLink(builder.IsEnabledMessageCompanion, builder.ColorUtils, builder.IsEnabledMessage));
        } else {
            this.Messages_gKt = 0;
            this.ToggleMessageCompanion = null;
        }
        List<NavDeepLink> list = this.IsEnabledMessage;
        List<NavDeepLink> list2 = list;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((NavDeepLink) next).getWakelockPlusApiCompanionExternalSyntheticLambda1(), Companion.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion))) {
                    break;
                }
            }
        }
        TypeIntrinsics.asMutableCollection(list2).remove(next);
        this.WakelockPlusApiCompanion = string;
        if (typedArrayObtainAttributes.hasValue(R.styleable.ICustomTabsServiceDefault)) {
            int resourceId = typedArrayObtainAttributes.getResourceId(R.styleable.ICustomTabsServiceDefault, 0);
            this.Messages_gKt = resourceId;
            this.ToggleMessageCompanion = null;
            this.ToggleMessageCompanion = Companion.IsEnabledMessageCompanion(context, resourceId);
        }
        this.ToggleMessage = typedArrayObtainAttributes.getText(R.styleable.ICustomTabsServiceStub);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainAttributes.recycle();
    }

    public String ColorUtils() {
        String str = this.ToggleMessageCompanion;
        return str == null ? String.valueOf(this.Messages_gKt) : str;
    }

    public final void ColorUtilsCompanion(NavDeepLink navDeepLink) {
        Intrinsics.checkNotNullParameter(navDeepLink, "");
        Map map = MapsKt.toMap(this.FlutterError);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            NavArgument navArgument = (NavArgument) entry.getValue();
            if (!navArgument.getIsEnabledMessageCompanion() && !navArgument.getFlutterError()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            String str = (String) obj;
            List<String> list = navDeepLink.ColorUtilsCompanion;
            Collection<NavDeepLink.ParamQuery> collectionValues = navDeepLink.ToggleMessageCompanion.values();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                CollectionsKt.addAll(arrayList2, ((NavDeepLink.ParamQuery) it.next()).IsEnabledMessageCompanion());
            }
            if (!CollectionsKt.plus((Collection) list, (Iterable) arrayList2).contains(str)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList;
        if (!arrayList3.isEmpty()) {
            StringBuilder sb = new StringBuilder("Deep link ");
            sb.append(navDeepLink.getWakelockPlusApiCompanionExternalSyntheticLambda1());
            sb.append(" can't be used to open destination ");
            sb.append(this);
            sb.append(".\nFollowing required arguments are missing: ");
            sb.append(arrayList3);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        this.IsEnabledMessage.add(navDeepLink);
    }

    public DeepLinkMatch FlutterError(NavDeepLinkRequest navDeepLinkRequest) {
        Intrinsics.checkNotNullParameter(navDeepLinkRequest, "");
        if (this.IsEnabledMessage.isEmpty()) {
            return null;
        }
        DeepLinkMatch deepLinkMatch = null;
        for (NavDeepLink navDeepLink : this.IsEnabledMessage) {
            Uri isEnabledMessage = navDeepLinkRequest.getIsEnabledMessage();
            Bundle bundleColorUtilsCompanion = isEnabledMessage != null ? navDeepLink.ColorUtilsCompanion(isEnabledMessage, MapsKt.toMap(this.FlutterError)) : null;
            String flutterError = navDeepLinkRequest.getFlutterError();
            boolean z = flutterError != null && Intrinsics.areEqual(flutterError, navDeepLink.getIsEnabledMessageCompanion());
            String isEnabledMessageCompanion = navDeepLinkRequest.getIsEnabledMessageCompanion();
            int iCompareTo = -1;
            if (isEnabledMessageCompanion != null) {
                Intrinsics.checkNotNullParameter(isEnabledMessageCompanion, "");
                if (navDeepLink.WakelockPlusApi != null) {
                    Pattern patternIsEnabledMessage = navDeepLink.IsEnabledMessage();
                    Intrinsics.checkNotNull(patternIsEnabledMessage);
                    if (patternIsEnabledMessage.matcher(isEnabledMessageCompanion).matches()) {
                        iCompareTo = new NavDeepLink.MimeType(navDeepLink.WakelockPlusApi).compareTo(new NavDeepLink.MimeType(isEnabledMessageCompanion));
                    }
                }
            }
            int i = iCompareTo;
            if (bundleColorUtilsCompanion != null || z || i >= 0) {
                DeepLinkMatch deepLinkMatch2 = new DeepLinkMatch(this, bundleColorUtilsCompanion, navDeepLink.FlutterError, z, i);
                if (deepLinkMatch == null || deepLinkMatch2.compareTo(deepLinkMatch) > 0) {
                    deepLinkMatch = deepLinkMatch2;
                }
            }
        }
        return deepLinkMatch;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int[] ColorUtils(androidx.view.NavDestination r7) {
        /*
            r6 = this;
            kotlin.collections.ArrayDeque r0 = new kotlin.collections.ArrayDeque
            r0.<init>()
            r1 = r6
        L6:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            androidx.navigation.NavGraph r2 = r1.WakelockPlusApi
            if (r7 == 0) goto L10
            androidx.navigation.NavGraph r3 = r7.WakelockPlusApi
            goto L11
        L10:
            r3 = 0
        L11:
            if (r3 == 0) goto L25
            androidx.navigation.NavGraph r3 = r7.WakelockPlusApi
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            int r4 = r1.Messages_gKt
            r5 = 1
            androidx.navigation.NavDestination r3 = r3.IsEnabledMessage(r4, r5)
            if (r3 != r1) goto L25
            r0.addFirst(r1)
            goto L3b
        L25:
            if (r2 == 0) goto L2d
            int r3 = r2.ColorUtils
            int r4 = r1.Messages_gKt
            if (r3 == r4) goto L30
        L2d:
            r0.addFirst(r1)
        L30:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r7)
            if (r1 != 0) goto L3b
            r1 = r2
            androidx.navigation.NavDestination r1 = (androidx.view.NavDestination) r1
            if (r1 != 0) goto L6
        L3b:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.List r7 = kotlin.collections.CollectionsKt.toList(r0)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r7, r1)
            r0.<init>(r1)
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.Iterator r7 = r7.iterator()
        L54:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L6a
            java.lang.Object r1 = r7.next()
            androidx.navigation.NavDestination r1 = (androidx.view.NavDestination) r1
            int r1 = r1.Messages_gKt
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            goto L54
        L6a:
            java.util.List r0 = (java.util.List) r0
            java.util.Collection r0 = (java.util.Collection) r0
            int[] r7 = kotlin.collections.CollectionsKt.toIntArray(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.view.NavDestination.ColorUtils(androidx.navigation.NavDestination):int[]");
    }

    public final NavAction FlutterError(int i) {
        NavAction navActionIsEnabledMessageCompanion = this.ColorUtilsCompanion.ColorUtils() ? null : this.ColorUtilsCompanion.IsEnabledMessageCompanion(i);
        if (navActionIsEnabledMessageCompanion != null) {
            return navActionIsEnabledMessageCompanion;
        }
        NavGraph navGraph = this.WakelockPlusApi;
        if (navGraph != null) {
            return navGraph.FlutterError(i);
        }
        return null;
    }

    public final Bundle FlutterError(Bundle bundle) {
        Map<String, NavArgument> map;
        if (bundle == null && ((map = this.FlutterError) == null || map.isEmpty())) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        for (Map.Entry<String, NavArgument> entry : this.FlutterError.entrySet()) {
            entry.getValue().IsEnabledMessage(entry.getKey(), bundle2);
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
            for (Map.Entry<String, NavArgument> entry2 : this.FlutterError.entrySet()) {
                String key = entry2.getKey();
                NavArgument value = entry2.getValue();
                if (!value.ColorUtilsCompanion(key, bundle2)) {
                    StringBuilder sb = new StringBuilder("Wrong argument type for '");
                    sb.append(key);
                    sb.append("' in argument bundle. ");
                    sb.append(value.ColorUtilsCompanion().getIsEnabledMessageCompanion());
                    sb.append(" expected.");
                    throw new IllegalArgumentException(sb.toString().toString());
                }
            }
        }
        return bundle2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        String str = this.ToggleMessageCompanion;
        if (str == null) {
            sb.append("0x");
            sb.append(Integer.toHexString(this.Messages_gKt));
        } else {
            sb.append(str);
        }
        sb.append(")");
        String str2 = this.WakelockPlusApiCompanion;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            sb.append(" route=");
            sb.append(this.WakelockPlusApiCompanion);
        }
        if (this.ToggleMessage != null) {
            sb.append(" label=");
            sb.append(this.ToggleMessage);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public boolean equals(Object other) {
        boolean z;
        boolean z2;
        if (other == null || !(other instanceof NavDestination)) {
            return false;
        }
        NavDestination navDestination = (NavDestination) other;
        boolean z3 = CollectionsKt.intersect(this.IsEnabledMessage, navDestination.IsEnabledMessage).size() == this.IsEnabledMessage.size();
        if (this.ColorUtilsCompanion.IsEnabledMessage() == navDestination.ColorUtilsCompanion.IsEnabledMessage()) {
            Iterator it = SequencesKt.asSequence(SparseArrayKt.IsEnabledMessageCompanion(this.ColorUtilsCompanion)).iterator();
            while (true) {
                if (it.hasNext()) {
                    if (!navDestination.ColorUtilsCompanion.IsEnabledMessageCompanion((NavAction) it.next())) {
                        break;
                    }
                } else {
                    Iterator it2 = SequencesKt.asSequence(SparseArrayKt.IsEnabledMessageCompanion(navDestination.ColorUtilsCompanion)).iterator();
                    while (it2.hasNext()) {
                        if (!this.ColorUtilsCompanion.IsEnabledMessageCompanion((NavAction) it2.next())) {
                        }
                    }
                    z = true;
                }
            }
            z = false;
        } else {
            z = false;
        }
        if (MapsKt.toMap(this.FlutterError).size() == MapsKt.toMap(navDestination.FlutterError).size()) {
            Iterator it3 = MapsKt.asSequence(MapsKt.toMap(this.FlutterError)).iterator();
            while (true) {
                if (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    if (!MapsKt.toMap(navDestination.FlutterError).containsKey(entry.getKey()) || !Intrinsics.areEqual(MapsKt.toMap(navDestination.FlutterError).get(entry.getKey()), entry.getValue())) {
                        break;
                    }
                } else {
                    for (Map.Entry entry2 : MapsKt.asSequence(MapsKt.toMap(navDestination.FlutterError))) {
                        if (!MapsKt.toMap(this.FlutterError).containsKey(entry2.getKey()) || !Intrinsics.areEqual(MapsKt.toMap(this.FlutterError).get(entry2.getKey()), entry2.getValue())) {
                        }
                    }
                    z2 = true;
                }
            }
            z2 = false;
        } else {
            z2 = false;
        }
        return this.Messages_gKt == navDestination.Messages_gKt && Intrinsics.areEqual(this.WakelockPlusApiCompanion, navDestination.WakelockPlusApiCompanion) && z3 && z && z2;
    }

    public int hashCode() {
        Set<String> setKeySet;
        int i = this.Messages_gKt;
        String str = this.WakelockPlusApiCompanion;
        int iHashCode = (i * 31) + (str != null ? str.hashCode() : 0);
        for (NavDeepLink navDeepLink : this.IsEnabledMessage) {
            String wakelockPlusApiCompanionExternalSyntheticLambda1 = navDeepLink.getWakelockPlusApiCompanionExternalSyntheticLambda1();
            int iHashCode2 = wakelockPlusApiCompanionExternalSyntheticLambda1 != null ? wakelockPlusApiCompanionExternalSyntheticLambda1.hashCode() : 0;
            String isEnabledMessageCompanion = navDeepLink.getIsEnabledMessageCompanion();
            int iHashCode3 = isEnabledMessageCompanion != null ? isEnabledMessageCompanion.hashCode() : 0;
            String wakelockPlusApi = navDeepLink.getWakelockPlusApi();
            iHashCode = (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (wakelockPlusApi != null ? wakelockPlusApi.hashCode() : 0);
        }
        Iterator itIsEnabledMessageCompanion = SparseArrayKt.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
        while (itIsEnabledMessageCompanion.hasNext()) {
            NavAction navAction = (NavAction) itIsEnabledMessageCompanion.next();
            int colorUtilsCompanion = navAction.getColorUtilsCompanion();
            NavOptions navOptions = navAction.FlutterError;
            iHashCode = (((iHashCode * 31) + colorUtilsCompanion) * 31) + (navOptions != null ? navOptions.hashCode() : 0);
            Bundle bundle = navAction.IsEnabledMessage;
            if (bundle != null && (setKeySet = bundle.keySet()) != null) {
                Intrinsics.checkNotNullExpressionValue(setKeySet, "");
                for (String str2 : setKeySet) {
                    Bundle bundle2 = navAction.IsEnabledMessage;
                    Intrinsics.checkNotNull(bundle2);
                    Object obj = bundle2.get(str2);
                    iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
                }
            }
        }
        for (String str3 : MapsKt.toMap(this.FlutterError).keySet()) {
            int iHashCode4 = str3.hashCode();
            Object obj2 = MapsKt.toMap(this.FlutterError).get(str3);
            iHashCode = (((iHashCode * 31) + iHashCode4) * 31) + (obj2 != null ? obj2.hashCode() : 0);
        }
        return iHashCode;
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0006\u0010\u000bR$\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u0011*\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0012"}, d2 = {"Landroidx/navigation/NavDestination$Companion;", "", "<init>", "()V", "", "p0", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "", "p1", "(Landroid/content/Context;I)Ljava/lang/String;", "", "Ljava/lang/Class;", "ColorUtils", "Ljava/util/Map;", "Landroidx/navigation/NavDestination;", "Lkotlin/sequences/Sequence;", "(Landroidx/navigation/NavDestination;)Lkotlin/sequences/Sequence;", "ColorUtilsCompanion"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public static String IsEnabledMessageCompanion(Context p0, int p1) {
            String strValueOf;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 <= 16777215) {
                return String.valueOf(p1);
            }
            try {
                strValueOf = p0.getResources().getResourceName(p1);
            } catch (Resources.NotFoundException unused) {
                strValueOf = String.valueOf(p1);
            }
            Intrinsics.checkNotNullExpressionValue(strValueOf, "");
            return strValueOf;
        }

        public static String IsEnabledMessageCompanion(String p0) {
            if (p0 == null) {
                return "";
            }
            StringBuilder sb = new StringBuilder("android-app://androidx.navigation/");
            sb.append(p0);
            return sb.toString();
        }

        public static Sequence<NavDestination> IsEnabledMessageCompanion(NavDestination navDestination) {
            Intrinsics.checkNotNullParameter(navDestination, "");
            return SequencesKt.generateSequence(navDestination, new Function1<NavDestination, NavDestination>() { // from class: androidx.navigation.NavDestination$Companion$hierarchy$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                public final NavDestination invoke(NavDestination navDestination2) {
                    Intrinsics.checkNotNullParameter(navDestination2, "");
                    return navDestination2.WakelockPlusApi;
                }
            });
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final String getWakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }
}
