package androidx.view;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.view.NavArgument;
import androidx.view.NavType;
import androidx.view.common.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u000f\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0012J'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Landroidx/navigation/NavInflater;", "", "Landroid/content/Context;", "p0", "Landroidx/navigation/NavigatorProvider;", "p1", "<init>", "(Landroid/content/Context;Landroidx/navigation/NavigatorProvider;)V", "Landroid/content/res/Resources;", "Landroid/content/res/XmlResourceParser;", "Landroid/util/AttributeSet;", "p2", "", "p3", "Landroidx/navigation/NavDestination;", "IsEnabledMessage", "(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;I)Landroidx/navigation/NavDestination;", "Landroidx/navigation/NavGraph;", "(I)Landroidx/navigation/NavGraph;", "Landroid/content/res/TypedArray;", "Landroidx/navigation/NavArgument;", "ColorUtilsCompanion", "(Landroid/content/res/TypedArray;Landroid/content/res/Resources;I)Landroidx/navigation/NavArgument;", "Landroid/content/Context;", "FlutterError", "Landroidx/navigation/NavigatorProvider;", "Companion"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NavInflater {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final NavigatorProvider IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Context ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ThreadLocal<TypedValue> ColorUtils = new ThreadLocal<>();

    public NavInflater(Context context, NavigatorProvider navigatorProvider) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(navigatorProvider, "");
        this.ColorUtilsCompanion = context;
        this.IsEnabledMessage = navigatorProvider;
    }

    public final NavGraph IsEnabledMessage(int p0) {
        int next;
        Resources resources = this.ColorUtilsCompanion.getResources();
        XmlResourceParser xml = resources.getXml(p0);
        Intrinsics.checkNotNullExpressionValue(xml, "");
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            try {
                try {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } catch (Exception e) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Exception inflating ");
                    sb.append(resources.getResourceName(p0));
                    sb.append(" line ");
                    sb.append(xml.getLineNumber());
                    throw new RuntimeException(sb.toString(), e);
                }
            } finally {
                xml.close();
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        Intrinsics.checkNotNullExpressionValue(resources, "");
        Intrinsics.checkNotNullExpressionValue(attributeSetAsAttributeSet, "");
        NavDestination navDestinationIsEnabledMessage = IsEnabledMessage(resources, xml, attributeSetAsAttributeSet, p0);
        if (!(navDestinationIsEnabledMessage instanceof NavGraph)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Root element <");
            sb2.append(name);
            sb2.append("> did not inflate into a NavGraph");
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        return (NavGraph) navDestinationIsEnabledMessage;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0154, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x02c1, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final androidx.view.NavDestination IsEnabledMessage(android.content.res.Resources r25, android.content.res.XmlResourceParser r26, android.util.AttributeSet r27, int r28) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 706
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.view.NavInflater.IsEnabledMessage(android.content.res.Resources, android.content.res.XmlResourceParser, android.util.AttributeSet, int):androidx.navigation.NavDestination");
    }

    private static NavArgument ColorUtilsCompanion(TypedArray p0, Resources p1, int p2) throws XmlPullParserException {
        NavType<?> navTypeColorUtils;
        NavArgument.Builder builder = new NavArgument.Builder();
        int i = 0;
        builder.ColorUtils = p0.getBoolean(R.styleable._BOUNDARY, false);
        ThreadLocal<TypedValue> threadLocal = ColorUtils;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        String string = p0.getString(R.styleable.ICustomTabsCallback);
        Object objIsEnabledMessageCompanion = null;
        if (string != null) {
            NavType.Companion companion = NavType.INSTANCE;
            navTypeColorUtils = NavType.Companion.ColorUtilsCompanion(string, p1.getResourcePackageName(p2));
        } else {
            navTypeColorUtils = null;
        }
        if (p0.getValue(R.styleable.WakelockPlusApiCompanionExternalSyntheticLambda0, typedValue)) {
            if (navTypeColorUtils == NavType.Messages_gKt) {
                if (typedValue.resourceId != 0) {
                    i = typedValue.resourceId;
                } else if (typedValue.type != 16 || typedValue.data != 0) {
                    StringBuilder sb = new StringBuilder("unsupported value '");
                    sb.append((Object) typedValue.string);
                    sb.append("' for ");
                    sb.append(navTypeColorUtils.getIsEnabledMessageCompanion());
                    sb.append(". Must be a reference to a resource.");
                    throw new XmlPullParserException(sb.toString());
                }
                objIsEnabledMessageCompanion = Integer.valueOf(i);
            } else if (typedValue.resourceId != 0) {
                if (navTypeColorUtils == null) {
                    navTypeColorUtils = NavType.Messages_gKt;
                    objIsEnabledMessageCompanion = Integer.valueOf(typedValue.resourceId);
                } else {
                    StringBuilder sb2 = new StringBuilder("unsupported value '");
                    sb2.append((Object) typedValue.string);
                    sb2.append("' for ");
                    sb2.append(navTypeColorUtils.getIsEnabledMessageCompanion());
                    sb2.append(". You must use a \"");
                    sb2.append(NavType.Messages_gKt.getIsEnabledMessageCompanion());
                    sb2.append("\" type to reference other resources.");
                    throw new XmlPullParserException(sb2.toString());
                }
            } else if (navTypeColorUtils == NavType.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                objIsEnabledMessageCompanion = p0.getString(R.styleable.WakelockPlusApiCompanionExternalSyntheticLambda0);
            } else {
                int i2 = typedValue.type;
                if (i2 == 3) {
                    String string2 = typedValue.string.toString();
                    if (navTypeColorUtils == null) {
                        NavType.Companion companion2 = NavType.INSTANCE;
                        navTypeColorUtils = NavType.Companion.ColorUtils(string2);
                    }
                    objIsEnabledMessageCompanion = navTypeColorUtils.IsEnabledMessageCompanion(string2);
                } else if (i2 == 4) {
                    navTypeColorUtils = Companion.ColorUtilsCompanion(typedValue, navTypeColorUtils, NavType.ColorUtilsCompanion, string, "float");
                    objIsEnabledMessageCompanion = Float.valueOf(typedValue.getFloat());
                } else if (i2 == 5) {
                    navTypeColorUtils = Companion.ColorUtilsCompanion(typedValue, navTypeColorUtils, NavType.WakelockPlusApi, string, "dimension");
                    objIsEnabledMessageCompanion = Integer.valueOf((int) typedValue.getDimension(p1.getDisplayMetrics()));
                } else if (i2 == 18) {
                    navTypeColorUtils = Companion.ColorUtilsCompanion(typedValue, navTypeColorUtils, NavType.ColorUtils, string, "boolean");
                    objIsEnabledMessageCompanion = Boolean.valueOf(typedValue.data != 0);
                } else if (typedValue.type >= 16 && typedValue.type <= 31) {
                    if (navTypeColorUtils == NavType.ColorUtilsCompanion) {
                        navTypeColorUtils = Companion.ColorUtilsCompanion(typedValue, navTypeColorUtils, NavType.ColorUtilsCompanion, string, "float");
                        objIsEnabledMessageCompanion = Float.valueOf(typedValue.data);
                    } else {
                        navTypeColorUtils = Companion.ColorUtilsCompanion(typedValue, navTypeColorUtils, NavType.WakelockPlusApi, string, "integer");
                        objIsEnabledMessageCompanion = Integer.valueOf(typedValue.data);
                    }
                } else {
                    StringBuilder sb3 = new StringBuilder("unsupported argument type ");
                    sb3.append(typedValue.type);
                    throw new XmlPullParserException(sb3.toString());
                }
            }
        }
        if (objIsEnabledMessageCompanion != null) {
            builder.IsEnabledMessage = objIsEnabledMessageCompanion;
            builder.ColorUtilsCompanion = true;
        }
        if (navTypeColorUtils != null) {
            Intrinsics.checkNotNullParameter(navTypeColorUtils, "");
            builder.FlutterError = navTypeColorUtils;
        }
        return builder.IsEnabledMessageCompanion();
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroidx/navigation/NavInflater$Companion;", "", "<init>", "()V", "Landroid/util/TypedValue;", "p0", "Landroidx/navigation/NavType;", "p1", "p2", "", "p3", "p4", "ColorUtilsCompanion", "(Landroid/util/TypedValue;Landroidx/navigation/NavType;Landroidx/navigation/NavType;Ljava/lang/String;Ljava/lang/String;)Landroidx/navigation/NavType;", "Ljava/lang/ThreadLocal;", "ColorUtils", "Ljava/lang/ThreadLocal;", "FlutterError"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static NavType<?> ColorUtilsCompanion(TypedValue p0, NavType<?> p1, NavType<?> p2, String p3, String p4) throws XmlPullParserException {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p2, "");
            Intrinsics.checkNotNullParameter(p4, "");
            if (p1 == null || p1 == p2) {
                return p1 == null ? p2 : p1;
            }
            StringBuilder sb = new StringBuilder("Type is ");
            sb.append(p3);
            sb.append(" but found ");
            sb.append(p4);
            sb.append(": ");
            sb.append(p0.data);
            throw new XmlPullParserException(sb.toString());
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
