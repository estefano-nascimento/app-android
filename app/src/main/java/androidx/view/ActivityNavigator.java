package androidx.view;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.core.app.ActivityCompat;
import androidx.core.app.ActivityOptionsCompat;
import androidx.view.Navigator;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Navigator.Name(ColorUtils = "activity")
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u000f\u0010\u0011B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\b\u001a\u00020\u00038\u0007¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\r"}, d2 = {"Landroidx/navigation/ActivityNavigator;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/ActivityNavigator$Destination;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "", "IsEnabledMessage", "()Z", "IsEnabledMessageCompanion", "Landroid/content/Context;", "Landroid/app/Activity;", "Landroid/app/Activity;", "FlutterError", "Companion", "Destination", "Extras"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class ActivityNavigator extends Navigator<Destination> {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Activity FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Context IsEnabledMessage;

    @Override // androidx.view.Navigator
    public final /* synthetic */ NavDestination ColorUtilsCompanion(NavDestination navDestination, Bundle bundle, NavOptions navOptions, Navigator.Extras extras) {
        ActivityOptionsCompat colorUtilsCompanion;
        Intent intent;
        int intExtra;
        Destination destination = (Destination) navDestination;
        Intrinsics.checkNotNullParameter(destination, "");
        if (destination.IsEnabledMessage == null) {
            StringBuilder sb = new StringBuilder("Destination ");
            sb.append(destination.Messages_gKt);
            sb.append(" does not have an Intent set.");
            throw new IllegalStateException(sb.toString().toString());
        }
        Intent intent2 = new Intent(destination.IsEnabledMessage);
        if (bundle != null) {
            intent2.putExtras(bundle);
            String str = destination.IsEnabledMessageCompanion;
            String str2 = str;
            if (str2 != null && str2.length() != 0) {
                StringBuffer stringBuffer = new StringBuffer();
                Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(str2);
                while (matcher.find()) {
                    String strGroup = matcher.group(1);
                    if (bundle.containsKey(strGroup)) {
                        matcher.appendReplacement(stringBuffer, "");
                        stringBuffer.append(Uri.encode(String.valueOf(bundle.get(strGroup))));
                    } else {
                        StringBuilder sb2 = new StringBuilder("Could not find ");
                        sb2.append(strGroup);
                        sb2.append(" in ");
                        sb2.append(bundle);
                        sb2.append(" to fill data pattern ");
                        sb2.append(str);
                        throw new IllegalArgumentException(sb2.toString());
                    }
                }
                matcher.appendTail(stringBuffer);
                intent2.setData(Uri.parse(stringBuffer.toString()));
            }
        }
        boolean z = extras instanceof Extras;
        if (z) {
            intent2.addFlags(((Extras) extras).getIsEnabledMessage());
        }
        if (this.FlutterError == null) {
            intent2.addFlags(268435456);
        }
        if (navOptions != null && navOptions.WakelockPlusApi) {
            intent2.addFlags(536870912);
        }
        Activity activity = this.FlutterError;
        if (activity != null && (intent = activity.getIntent()) != null && (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) != 0) {
            intent2.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
        }
        intent2.putExtra("android-support-navigation:ActivityNavigator:current", destination.Messages_gKt);
        Resources resources = this.IsEnabledMessage.getResources();
        if (navOptions != null) {
            int flutterError = navOptions.getFlutterError();
            int isEnabledMessageCompanion = navOptions.getIsEnabledMessageCompanion();
            if ((flutterError > 0 && Intrinsics.areEqual(resources.getResourceTypeName(flutterError), "animator")) || (isEnabledMessageCompanion > 0 && Intrinsics.areEqual(resources.getResourceTypeName(isEnabledMessageCompanion), "animator"))) {
                resources.getResourceName(flutterError);
                resources.getResourceName(isEnabledMessageCompanion);
            } else {
                intent2.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", flutterError);
                intent2.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", isEnabledMessageCompanion);
            }
        }
        if (z && (colorUtilsCompanion = ((Extras) extras).getColorUtilsCompanion()) != null) {
            ActivityCompat.startActivity(this.IsEnabledMessage, intent2, colorUtilsCompanion.IsEnabledMessageCompanion());
        } else {
            this.IsEnabledMessage.startActivity(intent2);
        }
        if (navOptions == null || this.FlutterError == null) {
            return null;
        }
        int colorUtilsCompanion2 = navOptions.getColorUtilsCompanion();
        int isEnabledMessage = navOptions.getIsEnabledMessage();
        if ((colorUtilsCompanion2 > 0 && Intrinsics.areEqual(resources.getResourceTypeName(colorUtilsCompanion2), "animator")) || (isEnabledMessage > 0 && Intrinsics.areEqual(resources.getResourceTypeName(isEnabledMessage), "animator"))) {
            resources.getResourceName(colorUtilsCompanion2);
            resources.getResourceName(isEnabledMessage);
            return null;
        }
        if (colorUtilsCompanion2 < 0 && isEnabledMessage < 0) {
            return null;
        }
        this.FlutterError.overridePendingTransition(RangesKt.coerceAtLeast(colorUtilsCompanion2, 0), RangesKt.coerceAtLeast(isEnabledMessage, 0));
        return null;
    }

    public ActivityNavigator(Context context) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = context;
        Iterator it = SequencesKt.generateSequence(context, new Function1<Context, Context>() { // from class: androidx.navigation.ActivityNavigator$hostActivity$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final android.content.Context invoke(android.content.Context context2) {
                Intrinsics.checkNotNullParameter(context2, "");
                if (context2 instanceof ContextWrapper) {
                    return ((ContextWrapper) context2).getBaseContext();
                }
                return null;
            }
        }).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Context) next) instanceof Activity) {
                    break;
                }
            }
        }
        this.FlutterError = (Activity) next;
    }

    @Override // androidx.view.Navigator
    public final boolean IsEnabledMessage() {
        Activity activity = this.FlutterError;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00152\b\u0010\u0003\u001a\u0004\u0018\u00010\u00158\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00192\b\u0010\u0003\u001a\u0004\u0018\u00010\u00198\u0007@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b"}, d2 = {"Landroidx/navigation/ActivityNavigator$Destination;", "Landroidx/navigation/NavDestination;", "Landroidx/navigation/Navigator;", "p0", "<init>", "(Landroidx/navigation/Navigator;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroid/content/Context;", "Landroid/util/AttributeSet;", "p1", "", "IsEnabledMessageCompanion", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "IsEnabledMessage", "()Z", "", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "Landroid/content/Intent;", "ColorUtils", "Landroid/content/Intent;"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static class Destination extends NavDestination {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        Intent IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        String IsEnabledMessageCompanion;

        @Override // androidx.view.NavDestination
        public final boolean IsEnabledMessage() {
            return false;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Destination(Navigator<? extends Destination> navigator) {
            super(navigator);
            Intrinsics.checkNotNullParameter(navigator, "");
        }

        @Override // androidx.view.NavDestination
        public final void IsEnabledMessageCompanion(Context p0, AttributeSet p1) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            super.IsEnabledMessageCompanion(p0, p1);
            TypedArray typedArrayObtainAttributes = p0.getResources().obtainAttributes(p1, C0322R.styleable.IsEnabledMessage);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "");
            String string = typedArrayObtainAttributes.getString(C0322R.styleable.ToggleMessage);
            if (string != null) {
                String packageName = p0.getPackageName();
                Intrinsics.checkNotNullExpressionValue(packageName, "");
                string = StringsKt.replace$default(string, "${applicationId}", packageName, false, 4, (Object) null);
            }
            if (this.IsEnabledMessage == null) {
                this.IsEnabledMessage = new Intent();
            }
            Intent intent = this.IsEnabledMessage;
            Intrinsics.checkNotNull(intent);
            intent.setPackage(string);
            String string2 = typedArrayObtainAttributes.getString(C0322R.styleable.ColorUtilsCompanion);
            if (string2 != null) {
                if (string2.charAt(0) == '.') {
                    StringBuilder sb = new StringBuilder();
                    sb.append(p0.getPackageName());
                    sb.append(string2);
                    string2 = sb.toString();
                }
                ComponentName componentName = new ComponentName(p0, string2);
                if (this.IsEnabledMessage == null) {
                    this.IsEnabledMessage = new Intent();
                }
                Intent intent2 = this.IsEnabledMessage;
                Intrinsics.checkNotNull(intent2);
                intent2.setComponent(componentName);
            }
            String string3 = typedArrayObtainAttributes.getString(C0322R.styleable.FlutterError);
            if (this.IsEnabledMessage == null) {
                this.IsEnabledMessage = new Intent();
            }
            Intent intent3 = this.IsEnabledMessage;
            Intrinsics.checkNotNull(intent3);
            intent3.setAction(string3);
            String string4 = typedArrayObtainAttributes.getString(C0322R.styleable.IsEnabledMessageCompanion);
            if (string4 != null) {
                Uri uri = Uri.parse(string4);
                if (this.IsEnabledMessage == null) {
                    this.IsEnabledMessage = new Intent();
                }
                Intent intent4 = this.IsEnabledMessage;
                Intrinsics.checkNotNull(intent4);
                intent4.setData(uri);
            }
            this.IsEnabledMessageCompanion = typedArrayObtainAttributes.getString(C0322R.styleable.ColorUtils);
            typedArrayObtainAttributes.recycle();
        }

        @Override // androidx.view.NavDestination
        public String toString() {
            Intent intent = this.IsEnabledMessage;
            ComponentName component = intent != null ? intent.getComponent() : null;
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            if (component != null) {
                sb.append(" class=");
                sb.append(component.getClassName());
            } else {
                Intent intent2 = this.IsEnabledMessage;
                String action = intent2 != null ? intent2.getAction() : null;
                if (action != null) {
                    sb.append(" action=");
                    sb.append(action);
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            return string;
        }

        @Override // androidx.view.NavDestination
        public boolean equals(Object p0) {
            if (p0 == null || !(p0 instanceof Destination) || !super.equals(p0)) {
                return false;
            }
            Intent intent = this.IsEnabledMessage;
            if (intent != null) {
                if (!intent.filterEquals(((Destination) p0).IsEnabledMessage)) {
                    return false;
                }
            } else if (((Destination) p0).IsEnabledMessage != null) {
                return false;
            }
            return Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((Destination) p0).IsEnabledMessageCompanion);
        }

        @Override // androidx.view.NavDestination
        public int hashCode() {
            int iHashCode = super.hashCode();
            Intent intent = this.IsEnabledMessage;
            int iFilterHashCode = intent != null ? intent.filterHashCode() : 0;
            String str = this.IsEnabledMessageCompanion;
            return (((iHashCode * 31) + iFilterHashCode) * 31) + (str != null ? str.hashCode() : 0);
        }
    }

    @Override // androidx.view.Navigator
    public final /* synthetic */ NavDestination FlutterError() {
        return new Destination(this);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n"}, d2 = {"Landroidx/navigation/ActivityNavigator$Extras;", "Landroidx/navigation/Navigator$Extras;", "Landroidx/core/app/ActivityOptionsCompat;", "ColorUtilsCompanion", "Landroidx/core/app/ActivityOptionsCompat;", "FlutterError", "()Landroidx/core/app/ActivityOptionsCompat;", "", "ColorUtils", "I", "()I", "IsEnabledMessage", "Builder"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Extras implements Navigator.Extras {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final int IsEnabledMessage;
        private final ActivityOptionsCompat ColorUtilsCompanion;

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/navigation/ActivityNavigator$Extras$Builder;", "", "<init>", "()V"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class Builder {
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final int getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final ActivityOptionsCompat getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }
}
