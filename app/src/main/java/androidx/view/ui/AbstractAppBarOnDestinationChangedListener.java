package androidx.view.ui;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.customview.widget.Openable;
import androidx.view.FloatingWindow;
import androidx.view.NavController;
import androidx.view.NavDestination;
import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\b \u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\fH$¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000fH$¢\u0006\u0004\b\r\u0010\u0010R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\r\u001a\u000e\u0012\b\u0012\u0006*\u00020\u001a0\u001a\u0018\u00010\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001e"}, d2 = {"Landroidx/navigation/ui/AbstractAppBarOnDestinationChangedListener;", "Landroidx/navigation/NavController$OnDestinationChangedListener;", "Landroidx/navigation/NavController;", "p0", "Landroidx/navigation/NavDestination;", "p1", "Landroid/os/Bundle;", "p2", "", "IsEnabledMessage", "(Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V", "Landroid/graphics/drawable/Drawable;", "", "IsEnabledMessageCompanion", "(Landroid/graphics/drawable/Drawable;I)V", "", "(Ljava/lang/CharSequence;)V", "Landroid/animation/ValueAnimator;", "Landroid/animation/ValueAnimator;", "ColorUtilsCompanion", "Landroidx/appcompat/graphics/drawable/DrawerArrowDrawable;", "Landroidx/appcompat/graphics/drawable/DrawerArrowDrawable;", "Landroid/content/Context;", "FlutterError", "Landroid/content/Context;", "Ljava/lang/ref/WeakReference;", "Landroidx/customview/widget/Openable;", "ColorUtils", "Ljava/lang/ref/WeakReference;", "", "Ljava/util/Set;"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class AbstractAppBarOnDestinationChangedListener implements NavController.OnDestinationChangedListener {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final WeakReference<Openable> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private DrawerArrowDrawable IsEnabledMessage;
    private final Context FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Set<Integer> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ValueAnimator ColorUtilsCompanion;

    protected abstract void IsEnabledMessageCompanion(Drawable p0, int p1);

    protected abstract void IsEnabledMessageCompanion(CharSequence p0);

    @Override // androidx.navigation.NavController.OnDestinationChangedListener
    public void IsEnabledMessage(NavController p0, NavDestination p1, Bundle p2) {
        Pair pair;
        int i;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (p1 instanceof FloatingWindow) {
            return;
        }
        WeakReference<Openable> weakReference = this.IsEnabledMessageCompanion;
        Openable openable = weakReference != null ? weakReference.get() : null;
        if (this.IsEnabledMessageCompanion != null && openable == null) {
            AbstractAppBarOnDestinationChangedListener abstractAppBarOnDestinationChangedListener = this;
            Intrinsics.checkNotNullParameter(abstractAppBarOnDestinationChangedListener, "");
            p0.ArtificialStackFrames.remove(abstractAppBarOnDestinationChangedListener);
            return;
        }
        CharSequence charSequence = p1.ToggleMessage;
        if (charSequence != null) {
            StringBuffer stringBuffer = new StringBuffer();
            Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(charSequence);
            while (matcher.find()) {
                String strGroup = matcher.group(1);
                if (p2 != null && p2.containsKey(strGroup)) {
                    matcher.appendReplacement(stringBuffer, "");
                    stringBuffer.append(String.valueOf(p2.get(strGroup)));
                } else {
                    StringBuilder sb = new StringBuilder("Could not find \"");
                    sb.append(strGroup);
                    sb.append("\" in ");
                    sb.append(p2);
                    sb.append(" to fill label \"");
                    sb.append((Object) charSequence);
                    sb.append('\"');
                    throw new IllegalArgumentException(sb.toString());
                }
            }
            matcher.appendTail(stringBuffer);
            IsEnabledMessageCompanion(stringBuffer);
        }
        boolean zIsEnabledMessage = NavigationUI.IsEnabledMessage(p1, this.ColorUtils);
        if (openable == null && zIsEnabledMessage) {
            IsEnabledMessageCompanion(null, 0);
            return;
        }
        boolean z = openable != null && zIsEnabledMessage;
        DrawerArrowDrawable drawerArrowDrawable = this.IsEnabledMessage;
        if (drawerArrowDrawable == null || (pair = TuplesKt.to(drawerArrowDrawable, Boolean.TRUE)) == null) {
            DrawerArrowDrawable drawerArrowDrawable2 = new DrawerArrowDrawable(this.FlutterError);
            this.IsEnabledMessage = drawerArrowDrawable2;
            pair = TuplesKt.to(drawerArrowDrawable2, Boolean.FALSE);
        }
        DrawerArrowDrawable drawerArrowDrawable3 = (DrawerArrowDrawable) pair.component1();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        DrawerArrowDrawable drawerArrowDrawable4 = drawerArrowDrawable3;
        if (z) {
            i = R.string.FlutterError;
        } else {
            i = R.string.IsEnabledMessage;
        }
        IsEnabledMessageCompanion(drawerArrowDrawable4, i);
        float f = z ? 0.0f : 1.0f;
        if (!zBooleanValue) {
            drawerArrowDrawable3.setProgress(f);
            return;
        }
        float f2 = drawerArrowDrawable3.ColorUtilsCompanion;
        ValueAnimator valueAnimator = this.ColorUtilsCompanion;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(drawerArrowDrawable3, "progress", f2, f);
        this.ColorUtilsCompanion = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.animation.ObjectAnimator");
        }
        objectAnimatorOfFloat.start();
    }
}
