package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.R;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001@B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\nB!\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0004\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u0015H\u0016¢\u0006\u0004\b!\u0010\u0017J\u000f\u0010\"\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b$\u0010 J\u0017\u0010%\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b'\u0010 J\u001f\u0010(\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b*\u0010)J\u0017\u0010,\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u001cH\u0000¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u00020\u00122\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00122\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b6\u0010 R\u0018\u00109\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00100:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010;R\u0016\u0010?\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00100:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;"}, d2 = {"Landroidx/fragment/app/FragmentContainerView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "p0", "p1", "Landroidx/fragment/app/FragmentManager;", "p2", "(Landroid/content/Context;Landroid/util/AttributeSet;Landroidx/fragment/app/FragmentManager;)V", "Landroid/view/View;", "Landroid/view/ViewGroup$LayoutParams;", "", "addView", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "Landroid/view/WindowInsets;", "dispatchApplyWindowInsets", "(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;", "Landroid/graphics/Canvas;", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "", "", "drawChild", "(Landroid/graphics/Canvas;Landroid/view/View;J)Z", "endViewTransition", "(Landroid/view/View;)V", "onApplyWindowInsets", "removeAllViewsInLayout", "()V", "removeView", "removeViewAt", "(I)V", "removeViewInLayout", "removeViews", "(II)V", "removeViewsInLayout", "drawDisappearingViewsFirst", "setDrawDisappearingViewsLast", "(Z)V", "Landroid/animation/LayoutTransition;", "transition", "setLayoutTransition", "(Landroid/animation/LayoutTransition;)V", "Landroid/view/View$OnApplyWindowInsetsListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnApplyWindowInsetsListener", "(Landroid/view/View$OnApplyWindowInsetsListener;)V", "startViewTransition", "ColorUtilsCompanion", "Landroid/view/View$OnApplyWindowInsetsListener;", "ColorUtils", "", "Ljava/util/List;", "IsEnabledMessageCompanion", "IsEnabledMessage", "Z", "FlutterError", "Api20Impl"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FragmentContainerView extends FrameLayout {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final List<View> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private View.OnApplyWindowInsetsListener ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final List<View> IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = new ArrayList();
        this.IsEnabledMessage = new ArrayList();
        this.FlutterError = true;
    }

    public /* synthetic */ FragmentContainerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet, int i) {
        String str;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = new ArrayList();
        this.IsEnabledMessage = new ArrayList();
        this.FlutterError = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            int[] iArr = R.styleable.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(iArr, "");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
            if (classAttribute == null) {
                classAttribute = typedArrayObtainStyledAttributes.getString(R.styleable.IsEnabledMessage);
                str = "android:name";
            } else {
                str = Constants.CLASS;
            }
            typedArrayObtainStyledAttributes.recycle();
            if (classAttribute == null || isInEditMode()) {
                return;
            }
            StringBuilder sb = new StringBuilder("FragmentContainerView must be within a FragmentActivity to use ");
            sb.append(str);
            sb.append("=\"");
            sb.append(classAttribute);
            sb.append('\"');
            throw new UnsupportedOperationException(sb.toString());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet, FragmentManager fragmentManager) {
        super(context, attributeSet);
        String string = "";
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(attributeSet, "");
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        this.IsEnabledMessageCompanion = new ArrayList();
        this.IsEnabledMessage = new ArrayList();
        this.FlutterError = true;
        String classAttribute = attributeSet.getClassAttribute();
        int[] iArr = R.styleable.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(iArr, "");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(R.styleable.IsEnabledMessage) : classAttribute;
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.ColorUtilsCompanion);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        Fragment fragmentFindFragmentById = fragmentManager.findFragmentById(id);
        if (classAttribute != null && fragmentFindFragmentById == null) {
            if (id == -1) {
                if (string2 != null) {
                    StringBuilder sb = new StringBuilder(" with tag ");
                    sb.append(string2);
                    string = sb.toString();
                }
                StringBuilder sb2 = new StringBuilder("FragmentContainerView must have an android:id to add Fragment ");
                sb2.append(classAttribute);
                sb2.append(string);
                throw new IllegalStateException(sb2.toString());
            }
            Fragment fragmentFlutterError = fragmentManager._BOUNDARY().FlutterError(context.getClassLoader(), classAttribute);
            Intrinsics.checkNotNullExpressionValue(fragmentFlutterError, "");
            fragmentFlutterError.mFragmentId = id;
            fragmentFlutterError.mContainerId = id;
            fragmentFlutterError.mTag = string2;
            fragmentFlutterError.mFragmentManager = fragmentManager;
            fragmentFlutterError.mHost = fragmentManager.WakelockPlusApiCodec;
            fragmentFlutterError.onInflate(context, attributeSet, (Bundle) null);
            BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
            backStackRecord._CREATION = true;
            FragmentContainerView fragmentContainerView = this;
            fragmentFlutterError.mContainer = fragmentContainerView;
            backStackRecord.ColorUtils(fragmentContainerView.getId(), fragmentFlutterError, string2, 1);
            backStackRecord.IsEnabledMessage();
        }
        for (FragmentStateManager fragmentStateManager : fragmentManager.ToggleMessage.ColorUtils()) {
            Fragment fragment = fragmentStateManager.ColorUtils;
            if (fragment.mContainerId == getId() && fragment.mView != null && fragment.mView.getParent() == null) {
                fragment.mContainer = this;
                fragmentStateManager.ColorUtilsCompanion();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void setLayoutTransition(LayoutTransition transition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets p0) {
        WindowInsetsCompat windowInsetsCompatIsEnabledMessageCompanion;
        Intrinsics.checkNotNullParameter(p0, "");
        WindowInsetsCompat windowInsetsCompatColorUtilsCompanion = WindowInsetsCompat.ColorUtilsCompanion(p0);
        Intrinsics.checkNotNullExpressionValue(windowInsetsCompatColorUtilsCompanion, "");
        if (this.ColorUtils != null) {
            Api20Impl api20Impl = Api20Impl.INSTANCE;
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.ColorUtils;
            Intrinsics.checkNotNull(onApplyWindowInsetsListener);
            windowInsetsCompatIsEnabledMessageCompanion = WindowInsetsCompat.ColorUtilsCompanion(api20Impl.ColorUtils(onApplyWindowInsetsListener, this, p0));
        } else {
            windowInsetsCompatIsEnabledMessageCompanion = ViewCompat.IsEnabledMessageCompanion(this, windowInsetsCompatColorUtilsCompanion);
        }
        Intrinsics.checkNotNullExpressionValue(windowInsetsCompatIsEnabledMessageCompanion, "");
        if (!windowInsetsCompatIsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                ViewCompat.ColorUtils(getChildAt(i), windowInsetsCompatIsEnabledMessageCompanion);
            }
        }
        return p0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void dispatchDraw(Canvas p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.FlutterError) {
            Iterator<T> it = this.IsEnabledMessageCompanion.iterator();
            while (it.hasNext()) {
                super.drawChild(p0, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(p0);
    }

    @Override // android.view.ViewGroup
    protected final boolean drawChild(Canvas p0, View p1, long p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (this.FlutterError && (!this.IsEnabledMessageCompanion.isEmpty()) && this.IsEnabledMessageCompanion.contains(p1)) {
            return false;
        }
        return super.drawChild(p0, p1, p2);
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0.getParent() == this) {
            this.IsEnabledMessage.add(p0);
        }
        super.startViewTransition(p0);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage.remove(p0);
        if (this.IsEnabledMessageCompanion.remove(p0)) {
            this.FlutterError = true;
        }
        super.endViewTransition(p0);
    }

    @Override // android.view.ViewGroup
    public final void addView(View p0, int p1, ViewGroup.LayoutParams p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (FragmentManager.IsEnabledMessageCompanion(p0) == null) {
            StringBuilder sb = new StringBuilder("Views added to a FragmentContainerView must be associated with a Fragment. View ");
            sb.append(p0);
            sb.append(" is not associated with a Fragment.");
            throw new IllegalStateException(sb.toString().toString());
        }
        super.addView(p0, p1, p2);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int p0) {
        View childAt = getChildAt(p0);
        Intrinsics.checkNotNullExpressionValue(childAt, "");
        if (this.IsEnabledMessage.contains(childAt)) {
            this.IsEnabledMessageCompanion.add(childAt);
        }
        super.removeViewAt(p0);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.IsEnabledMessage.contains(p0)) {
            this.IsEnabledMessageCompanion.add(p0);
        }
        super.removeViewInLayout(p0);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.IsEnabledMessage.contains(p0)) {
            this.IsEnabledMessageCompanion.add(p0);
        }
        super.removeView(p0);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int p0, int p1) {
        for (int i = p0; i < p0 + p1; i++) {
            View childAt = getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "");
            if (this.IsEnabledMessage.contains(childAt)) {
                this.IsEnabledMessageCompanion.add(childAt);
            }
        }
        super.removeViews(p0, p1);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int p0, int p1) {
        for (int i = p0; i < p0 + p1; i++) {
            View childAt = getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "");
            if (this.IsEnabledMessage.contains(childAt)) {
                this.IsEnabledMessageCompanion.add(childAt);
            }
        }
        super.removeViewsInLayout(p0, p1);
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            Intrinsics.checkNotNullExpressionValue(childAt, "");
            if (this.IsEnabledMessage.contains(childAt)) {
                this.IsEnabledMessageCompanion.add(childAt);
            }
        }
        super.removeAllViewsInLayout();
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Landroidx/fragment/app/FragmentContainerView$Api20Impl;", "", "<init>", "()V", "Landroid/view/View$OnApplyWindowInsetsListener;", "p0", "Landroid/view/View;", "p1", "Landroid/view/WindowInsets;", "p2", "ColorUtils", "(Landroid/view/View$OnApplyWindowInsetsListener;Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Api20Impl {
        public static final Api20Impl INSTANCE = new Api20Impl();

        private Api20Impl() {
        }

        public final WindowInsets ColorUtils(View.OnApplyWindowInsetsListener p0, View p1, WindowInsets p2) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            WindowInsets windowInsetsOnApplyWindowInsets = p0.onApplyWindowInsets(p1, p2);
            Intrinsics.checkNotNullExpressionValue(windowInsetsOnApplyWindowInsets, "");
            return windowInsetsOnApplyWindowInsets;
        }
    }

    @Override // android.view.View
    public final void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener listener) {
        Intrinsics.checkNotNullParameter(listener, "");
        this.ColorUtils = listener;
    }

    public final void setDrawDisappearingViewsLast(boolean drawDisappearingViewsFirst) {
        this.FlutterError = drawDisappearingViewsFirst;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return p0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
