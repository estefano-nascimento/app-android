package com.xpinc.soma.alerts;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.ContentViewCallback;
import com.xpinc.soma.alerts.SomaAlert;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0003\u001c\u001d\u001eB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0019\u001a\u00020\b8\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0014\u001a\u00020\u001a8\u0006@GX\u0086\f¢\u0006\u0006\n\u0004\b\u0019\u0010\u001b"}, d2 = {"Lcom/xpinc/soma/alerts/SomaAlert;", "Lcom/google/android/material/snackbar/BaseTransientBottomBar;", "Landroid/widget/FrameLayout;", "p0", "Landroid/view/ViewGroup;", "p1", "Lcom/xpinc/soma/alerts/SomaAlert$Gravity$Type;", "p2", "", "p3", "Lcom/google/android/material/snackbar/ContentViewCallback;", "p4", "<init>", "(Landroid/widget/FrameLayout;Landroid/view/ViewGroup;Lcom/xpinc/soma/alerts/SomaAlert$Gravity$Type;JLcom/google/android/material/snackbar/ContentViewCallback;)V", "", "show", "()V", "dismiss", "IsEnabledMessageCompanion", "Landroid/view/ViewGroup;", "FlutterError", "Lcom/xpinc/soma/alerts/SomaAlert$Gravity$Type;", "ColorUtilsCompanion", "ColorUtils", "J", "IsEnabledMessage", "", "I", "Companion", "Mode", "Gravity"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAlert extends BaseTransientBottomBar<SomaAlert> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final long IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Gravity.Type ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public int FlutterError;
    public final ViewGroup IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaAlert(FrameLayout frameLayout, ViewGroup viewGroup, Gravity.Type type, long j, ContentViewCallback contentViewCallback) {
        int i;
        super(frameLayout, viewGroup, contentViewCallback);
        Intrinsics.checkNotNullParameter(frameLayout, "");
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(contentViewCallback, "");
        this.IsEnabledMessageCompanion = viewGroup;
        this.ColorUtilsCompanion = type;
        this.IsEnabledMessage = j;
        getView().setBackgroundColor(ContextCompat.getColor(this.view.getContext(), android.R.color.transparent));
        getView().setPadding(0, 0, 0, 0);
        ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        final FrameLayout.LayoutParams layoutParams3 = layoutParams2;
        if (type == Gravity.Type.ColorUtils) {
            getView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.xpinc.soma.alerts.SomaAlert$$ExternalSyntheticLambda0
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    return SomaAlert.ColorUtilsCompanion(layoutParams3, view, windowInsets);
                }
            });
            i = 48;
        } else {
            i = 80;
        }
        layoutParams2.gravity = i;
        setAnimationMode(1);
        setDuration(-2);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/xpinc/soma/alerts/SomaAlert$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ SomaAlert IsEnabledMessage(Activity activity, FrameLayout frameLayout, String str, Mode.Type type, Gravity.Type type2, long j, boolean z, int i) {
            if ((i & 2) != 0) {
                ViewParent parent = ((FrameLayout) activity.findViewById(android.R.id.content)).getParent().getParent();
                Intrinsics.checkNotNull(parent, "");
                frameLayout = (FrameLayout) parent;
            }
            if ((i & 8) != 0) {
                type = Mode.Type.IsEnabledMessage;
            }
            if ((i & 16) != 0) {
                type2 = Gravity.Type.ColorUtils;
            }
            Gravity.Type type3 = type2;
            if ((i & 32) != 0) {
                j = 4000;
            }
            long j2 = j;
            if ((i & 64) != 0) {
                z = true;
            }
            Intrinsics.checkNotNullParameter(activity, "");
            Intrinsics.checkNotNullParameter(frameLayout, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(type, "");
            Intrinsics.checkNotNullParameter(type3, "");
            AlertViewFactory alertViewFactory = AlertViewFactory.INSTANCE;
            SomaAlertView somaAlertViewIsEnabledMessage = AlertViewFactory.IsEnabledMessage(activity, type, str, z);
            final SomaAlert somaAlert = new SomaAlert(frameLayout, somaAlertViewIsEnabledMessage, type3, j2, SomaAlertKt.IsEnabledMessageCompanion());
            somaAlertViewIsEnabledMessage.setOnCloseClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.alerts.SomaAlert$Companion$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SomaAlert.Companion.FlutterError(somaAlert, view);
                }
            });
            return somaAlert;
        }

        public static /* synthetic */ SomaAlert IsEnabledMessage(Activity activity, String str, int i, Gravity.Type type, boolean z) {
            ViewParent parent = ((FrameLayout) activity.findViewById(android.R.id.content)).getParent().getParent();
            Intrinsics.checkNotNull(parent, "");
            FrameLayout frameLayout = (FrameLayout) parent;
            Intrinsics.checkNotNullParameter(activity, "");
            Intrinsics.checkNotNullParameter(frameLayout, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(type, "");
            SomaLoadingAlertView somaLoadingAlertView = new SomaLoadingAlertView(activity, null, 0, 0, 14, null);
            somaLoadingAlertView.setMessage(str);
            somaLoadingAlertView.setIcon(i);
            somaLoadingAlertView.setIndeterminate(z);
            return new SomaAlert(frameLayout, somaLoadingAlertView, type, -2L, SomaAlertKt.IsEnabledMessageCompanion());
        }

        public static /* synthetic */ void IsEnabledMessageCompanion(SomaAlert somaAlert, View view) {
            Callback.onClick_enter(view);
            try {
                Intrinsics.checkNotNullParameter(somaAlert, "");
                somaAlert.dismiss();
            } finally {
                Callback.onClick_exit();
            }
        }

        public static /* synthetic */ void FlutterError(SomaAlert somaAlert, View view) {
            Callback.onClick_enter(view);
            try {
                Intrinsics.checkNotNullParameter(somaAlert, "");
                somaAlert.dismiss();
            } finally {
                Callback.onClick_exit();
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public final void show() {
        int i;
        super.show();
        if (this.ColorUtilsCompanion == Gravity.Type.ColorUtils) {
            i = R.anim.IsEnabledMessageCompanion;
        } else {
            i = R.anim.ColorUtils;
        }
        getView().startAnimation(AnimationUtils.loadAnimation(getContext(), i));
        if (this.IsEnabledMessage > 0) {
            getView().postDelayed(new Runnable() { // from class: com.xpinc.soma.alerts.SomaAlert$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    SomaAlert.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
                }
            }, this.IsEnabledMessage);
        }
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public final void dismiss() {
        int i;
        if (this.ColorUtilsCompanion == Gravity.Type.ColorUtils) {
            i = R.anim.IsEnabledMessage;
        } else {
            i = R.anim.FlutterError;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), i);
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.xpinc.soma.alerts.SomaAlert.dismiss.1
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation p0) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation p0) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation p0) {
                SomaAlert.this.getView().setVisibility(8);
                SomaAlert.super.dismiss();
            }
        });
        getView().startAnimation(animationLoadAnimation);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\n\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002"}, d2 = {"Lcom/xpinc/soma/alerts/SomaAlert$Mode;", "", "Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "value", "Type"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface Mode {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtilsCompanion", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Type {
            public static final Type ColorUtils;
            public static final Type ColorUtilsCompanion;
            private static final /* synthetic */ EnumEntries FlutterError;
            public static final Type IsEnabledMessage;
            public static final Type IsEnabledMessageCompanion;
            private static final /* synthetic */ Type[] Messages_gKt;

            private Type(String str, int i) {
            }

            static {
                Type type = new Type("ERROR", 0);
                ColorUtilsCompanion = type;
                Type type2 = new Type("INFO", 1);
                IsEnabledMessage = type2;
                Type type3 = new Type("SUCCESS", 2);
                IsEnabledMessageCompanion = type3;
                Type type4 = new Type("WARNING", 3);
                ColorUtils = type4;
                Type[] typeArr = {type, type2, type3, type4};
                Messages_gKt = typeArr;
                FlutterError = EnumEntriesKt.enumEntries(typeArr);
            }

            public static Type valueOf(String str) {
                return (Type) Enum.valueOf(Type.class, str);
            }

            public static Type[] values() {
                return (Type[]) Messages_gKt.clone();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\n\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002"}, d2 = {"Lcom/xpinc/soma/alerts/SomaAlert$Gravity;", "", "Lcom/xpinc/soma/alerts/SomaAlert$Gravity$Type;", "value", "Type"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface Gravity {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lcom/xpinc/soma/alerts/SomaAlert$Gravity$Type;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtils", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Type {
            public static final Type ColorUtils;
            public static final Type FlutterError;
            private static final /* synthetic */ Type[] IsEnabledMessage;
            private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;

            private Type(String str, int i) {
            }

            static {
                Type type = new Type("TOP", 0);
                ColorUtils = type;
                Type type2 = new Type("BOTTOM", 1);
                FlutterError = type2;
                Type[] typeArr = {type, type2};
                IsEnabledMessage = typeArr;
                IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(typeArr);
            }

            public static Type valueOf(String str) {
                return (Type) Enum.valueOf(Type.class, str);
            }

            public static Type[] values() {
                return (Type[]) IsEnabledMessage.clone();
            }
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaAlert somaAlert) {
        Intrinsics.checkNotNullParameter(somaAlert, "");
        somaAlert.dismiss();
    }

    public static /* synthetic */ WindowInsets ColorUtilsCompanion(ViewGroup.MarginLayoutParams marginLayoutParams, View view, WindowInsets windowInsets) {
        Intrinsics.checkNotNullParameter(marginLayoutParams, "");
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(windowInsets, "");
        marginLayoutParams.topMargin = windowInsets.getSystemWindowInsetTop();
        return windowInsets;
    }
}
