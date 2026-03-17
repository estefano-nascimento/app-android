package br.com.xpinc.stock.widget.feedbacktoast;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.stock.widget.databinding.FeedbackToastBinding;
import br.com.xpinc.stock.widget.feedbacktoast.FeedbackToastView;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.ContentViewCallback;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u001a\u001bB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0014\u001a\u00020\b8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/widget/feedbacktoast/FeedbackToastView;", "Lcom/google/android/material/snackbar/BaseTransientBottomBar;", "Landroid/widget/FrameLayout;", "p0", "Landroid/view/ViewGroup;", "p1", "Lbr/com/xpinc/stock/widget/feedbacktoast/FeedbackToastGravity;", "p2", "", "p3", "Lcom/google/android/material/snackbar/ContentViewCallback;", "p4", "<init>", "(Landroid/widget/FrameLayout;Landroid/view/ViewGroup;Lbr/com/xpinc/stock/widget/feedbacktoast/FeedbackToastGravity;JLcom/google/android/material/snackbar/ContentViewCallback;)V", "", "ColorUtils", "()V", "(Lbr/com/xpinc/stock/widget/feedbacktoast/FeedbackToastGravity;)V", "show", "dismiss", "IsEnabledMessageCompanion", "Landroid/view/ViewGroup;", "IsEnabledMessage", "Lbr/com/xpinc/stock/widget/feedbacktoast/FeedbackToastGravity;", "ColorUtilsCompanion", "J", "Companion", "FeedbackToast"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeedbackToastView extends BaseTransientBottomBar<FeedbackToastView> {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FeedbackToastGravity ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ViewGroup IsEnabledMessage;

    public static final /* synthetic */ void ColorUtils(FeedbackToastView feedbackToastView) {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.dismiss();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ BaseTransientBottomBar.SnackbarBaseLayout ColorUtilsCompanion(FeedbackToastView feedbackToastView) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        BaseTransientBottomBar.SnackbarBaseLayout snackbarBaseLayout = feedbackToastView.view;
        int i4 = FlutterError + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return snackbarBaseLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackToastView(FrameLayout frameLayout, ViewGroup viewGroup, FeedbackToastGravity feedbackToastGravity, long j, ContentViewCallback contentViewCallback) {
        super(frameLayout, viewGroup, contentViewCallback);
        Intrinsics.checkNotNullParameter(frameLayout, "");
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(feedbackToastGravity, "");
        Intrinsics.checkNotNullParameter(contentViewCallback, "");
        this.IsEnabledMessage = viewGroup;
        this.ColorUtils = feedbackToastGravity;
        this.IsEnabledMessageCompanion = j;
        ColorUtils();
        ColorUtils(feedbackToastGravity);
        setAnimationMode(1);
        this.IsEnabledMessageCompanion = 4000L;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            this.view.setBackgroundColor(ContextCompat.getColor(this.view.getContext(), R.color.transparent));
            this.view.setPadding(1, 1, 0, 1);
        } else {
            this.view.setBackgroundColor(ContextCompat.getColor(this.view.getContext(), R.color.transparent));
            this.view.setPadding(0, 0, 0, 0);
        }
    }

    private final void ColorUtils(FeedbackToastGravity p0) {
        int i = 2 % 2;
        ViewGroup.LayoutParams layoutParams = this.view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int i2 = 1;
        if (WhenMappings.$EnumSwitchMapping$0[p0.ordinal()] != 1) {
            int i3 = ColorUtils + 111;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            i2 = 80;
        }
        layoutParams2.gravity = i2;
        int i5 = ColorUtils + 9;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    private static final void IsEnabledMessageCompanion(FeedbackToastView feedbackToastView) {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(feedbackToastView, "");
        feedbackToastView.dismiss();
        int i4 = FlutterError + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public final void show() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        super.show();
        if (this.ColorUtils != FeedbackToastGravity.ColorUtilsCompanion) {
            i = com.xpinc.soma.alerts.R.anim.ColorUtils;
        } else {
            int i5 = FlutterError + 35;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = com.xpinc.soma.alerts.R.anim.IsEnabledMessageCompanion;
                throw null;
            }
            i = com.xpinc.soma.alerts.R.anim.IsEnabledMessageCompanion;
        }
        getView().startAnimation(AnimationUtils.loadAnimation(getContext(), i));
        if (this.IsEnabledMessageCompanion > 0) {
            getView().postDelayed(new Runnable() { // from class: br.com.xpinc.stock.widget.feedbacktoast.FeedbackToastView$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessage = 1;

                @Override // java.lang.Runnable
                public final void run() {
                    int i7 = 2 % 2;
                    int i8 = IsEnabledMessage + 57;
                    ColorUtilsCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    FeedbackToastView.FlutterError(this.FlutterError);
                    if (i9 != 0) {
                        throw null;
                    }
                }
            }, this.IsEnabledMessageCompanion);
        }
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public final void dismiss() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 125;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            FeedbackToastGravity feedbackToastGravity = FeedbackToastGravity.ColorUtilsCompanion;
            throw null;
        }
        if (this.ColorUtils == FeedbackToastGravity.ColorUtilsCompanion) {
            int i4 = ColorUtils + 99;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            i = com.xpinc.soma.alerts.R.anim.IsEnabledMessage;
        } else {
            i = com.xpinc.soma.alerts.R.anim.FlutterError;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), i);
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: br.com.xpinc.stock.widget.feedbacktoast.FeedbackToastView.dismiss.1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation p0) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 115;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                FeedbackToastView.ColorUtilsCompanion(FeedbackToastView.this).setVisibility(8);
                FeedbackToastView.ColorUtils(FeedbackToastView.this);
                int i9 = IsEnabledMessageCompanion + 67;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation p0) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 119;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation p0) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 113;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
            }
        });
        this.view.startAnimation(animationLoadAnimation);
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jj\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lbr/com/xpinc/stock/widget/feedbacktoast/FeedbackToastView$Companion;", "", "<init>", "()V", "DURATION_SHORT", "", "DURATION_LONG", "make", "Lbr/com/xpinc/stock/widget/feedbacktoast/FeedbackToastView;", "activity", "Landroid/app/Activity;", "parent", "Landroid/widget/FrameLayout;", "title", "", "description", "linkText", "type", "Lbr/com/xpinc/stock/widget/feedbacktoast/TypeFeedbackToast;", "linkAction", "Lkotlin/Function0;", "", "gravity", "Lbr/com/xpinc/stock/widget/feedbacktoast/FeedbackToastGravity;", "duration", "analyticsEnabled", "", "widget_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static /* synthetic */ FeedbackToastView ColorUtils(Activity activity, FrameLayout frameLayout, String str, String str2, String str3, TypeFeedbackToast typeFeedbackToast, Function0 function0, FeedbackToastGravity feedbackToastGravity, boolean z, int i) {
            FrameLayout frameLayout2;
            String str4;
            Function0 function02;
            boolean z2;
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 87;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0 ? (i & 2) == 0 : (i & 4) == 0) {
                frameLayout2 = frameLayout;
            } else {
                ViewParent parent = ((FrameLayout) activity.findViewById(R.id.content)).getParent().getParent();
                Intrinsics.checkNotNull(parent, "");
                frameLayout2 = (FrameLayout) parent;
            }
            if ((i & 16) != 0) {
                int i4 = IsEnabledMessageCompanion + 97;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                str4 = "";
            } else {
                str4 = str3;
            }
            if ((i & 64) != 0) {
                int i6 = ColorUtils + 17;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                function02 = null;
            } else {
                function02 = function0;
            }
            FeedbackToastGravity feedbackToastGravity2 = (i & 128) != 0 ? FeedbackToastGravity.ColorUtilsCompanion : feedbackToastGravity;
            if ((i & 512) != 0) {
                int i8 = IsEnabledMessageCompanion + 19;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                z2 = true;
            } else {
                z2 = z;
            }
            return FlutterError(activity, frameLayout2, str, str2, str4, typeFeedbackToast, function02, feedbackToastGravity2, 4000L, z2);
        }

        private static FeedbackToastView FlutterError(Activity activity, FrameLayout frameLayout, String str, String str2, String str3, TypeFeedbackToast typeFeedbackToast, Function0<Unit> function0, FeedbackToastGravity feedbackToastGravity, long j, boolean z) {
            int i;
            int i2 = 2 % 2;
            Intrinsics.checkNotNullParameter(activity, "");
            Intrinsics.checkNotNullParameter(frameLayout, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            Intrinsics.checkNotNullParameter(typeFeedbackToast, "");
            Intrinsics.checkNotNullParameter(feedbackToastGravity, "");
            int i3 = WhenMappings.$EnumSwitchMapping$0[typeFeedbackToast.ordinal()];
            Object obj = null;
            if (i3 != 1) {
                int i4 = IsEnabledMessageCompanion + 39;
                int i5 = i4 % 128;
                ColorUtils = i5;
                if (i4 % 2 == 0 ? i3 != 2 : i3 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                int i6 = i5 + 33;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = br.com.xpinc.stock.widget.R.style.ColorUtils;
                    obj.hashCode();
                    throw null;
                }
                i = br.com.xpinc.stock.widget.R.style.ColorUtils;
            } else {
                i = br.com.xpinc.stock.widget.R.style.IsEnabledMessageCompanion;
            }
            FeedbackToast feedbackToast = new FeedbackToast(activity, null, 0, i);
            feedbackToast.setTitle(str);
            feedbackToast.setDescription(str2);
            feedbackToast.setLinkText(str3);
            feedbackToast.setAnalyticsEnabled(z);
            feedbackToast.setLinkAction(function0);
            feedbackToast.setType(typeFeedbackToast);
            final FeedbackToastView feedbackToastView = new FeedbackToastView(frameLayout, feedbackToast, feedbackToastGravity, 4000L, FeedbackToastViewKt.ColorUtilsCompanion());
            feedbackToast.setOnCloseClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.feedbacktoast.FeedbackToastView$Companion$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i8 = 2 % 2;
                    int i9 = IsEnabledMessageCompanion + 95;
                    ColorUtilsCompanion = i9 % 128;
                    int i10 = i9 % 2;
                    FeedbackToastView.Companion.ColorUtils(feedbackToastView, view);
                    if (i10 != 0) {
                        return;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
            return feedbackToastView;
        }

        private static final void IsEnabledMessageCompanion(FeedbackToastView feedbackToastView) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 115;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(feedbackToastView, "");
                feedbackToastView.dismiss();
            } else {
                Intrinsics.checkNotNullParameter(feedbackToastView, "");
                feedbackToastView.dismiss();
                throw null;
            }
        }

        private static /* synthetic */ void ColorUtilsCompanion(FeedbackToastView feedbackToastView, View view) {
            int i = 2 % 2;
            int i2 = ColorUtils + 109;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                IsEnabledMessageCompanion(feedbackToastView);
                Callback.onClick_exit();
                int i4 = ColorUtils + 17;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 50 / 0;
                }
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            static {
                int[] iArr = new int[TypeFeedbackToast.values().length];
                try {
                    iArr[TypeFeedbackToast.FlutterError.ordinal()] = 1;
                    int i = IsEnabledMessage + 35;
                    ColorUtilsCompanion = i % 128;
                    if (i % 2 != 0) {
                        int i2 = 4 / 4;
                    } else {
                        int i3 = 2 % 2;
                    }
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TypeFeedbackToast.ColorUtils.ordinal()] = 2;
                    int i4 = IsEnabledMessage + 85;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    int i6 = 2 % 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void ColorUtils(FeedbackToastView feedbackToastView, View view) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 19;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            ColorUtilsCompanion(feedbackToastView, view);
            int i4 = IsEnabledMessageCompanion + 117;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 8 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R*\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR.\u0010 \u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR:\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010#2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R.\u0010+\u001a\u0004\u0018\u00010*2\b\u0010\u0016\u001a\u0004\u0018\u00010*8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R*\u00102\u001a\u0002012\u0006\u0010\u0016\u001a\u0002018\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107"}, d2 = {"Lbr/com/xpinc/stock/widget/feedbacktoast/FeedbackToastView$FeedbackToast;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessageCompanion", "()V", "Landroid/view/View$OnClickListener;", "onClickListener", "setOnCloseClickListener", "(Landroid/view/View$OnClickListener;)V", "Lbr/com/xpinc/stock/widget/databinding/FeedbackToastBinding;", "IsEnabledMessage", "Lbr/com/xpinc/stock/widget/databinding/FeedbackToastBinding;", "", "value", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "description", "getDescription", "setDescription", "linkText", "getLinkText", "setLinkText", "Lkotlin/Function0;", "linkAction", "Lkotlin/jvm/functions/Function0;", "getLinkAction", "()Lkotlin/jvm/functions/Function0;", "setLinkAction", "(Lkotlin/jvm/functions/Function0;)V", "Lbr/com/xpinc/stock/widget/feedbacktoast/TypeFeedbackToast;", "type", "Lbr/com/xpinc/stock/widget/feedbacktoast/TypeFeedbackToast;", "getType", "()Lbr/com/xpinc/stock/widget/feedbacktoast/TypeFeedbackToast;", "setType", "(Lbr/com/xpinc/stock/widget/feedbacktoast/TypeFeedbackToast;)V", "", "analyticsEnabled", "Z", "getAnalyticsEnabled", "()Z", "setAnalyticsEnabled", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FeedbackToast extends ConstraintLayout {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        private final FeedbackToastBinding IsEnabledMessage;
        private boolean analyticsEnabled;
        private String description;
        private Function0<Unit> linkAction;
        private String linkText;
        private String title;
        private TypeFeedbackToast type;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ FeedbackToast(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i3 & 2) != 0) {
                int i4 = ColorUtils + 99;
                int i5 = i4 % 128;
                FlutterError = i5;
                int i6 = i4 % 2;
                int i7 = i5 + 27;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                int i9 = 2 % 2;
                attributeSet = null;
            }
            i = (i3 & 4) != 0 ? br.com.xpinc.stock.widget.R.attr.IsEnabledMessageCompanion : i;
            if ((i3 & 8) != 0) {
                i2 = br.com.xpinc.stock.widget.R.style.IsEnabledMessageCompanion;
                int i10 = ColorUtils + 37;
                FlutterError = i10 % 128;
                if (i10 % 2 != 0) {
                    int i11 = 2 % 2;
                }
            }
            this(context, attributeSet, i, i2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FeedbackToast(Context context, AttributeSet attributeSet, int i, int i2) {
            super(context, attributeSet, i);
            Intrinsics.checkNotNullParameter(context, "");
            FeedbackToastBinding feedbackToastBindingColorUtilsCompanion = FeedbackToastBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
            Intrinsics.checkNotNullExpressionValue(feedbackToastBindingColorUtilsCompanion, "");
            this.IsEnabledMessage = feedbackToastBindingColorUtilsCompanion;
            this.title = "";
            this.description = "";
            this.linkText = "";
            this.analyticsEnabled = true;
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, br.com.xpinc.stock.widget.R.styleable.MediaBrowserCompatMediaBrowserImpl, i, i2);
            feedbackToastBindingColorUtilsCompanion.IsEnabledMessage.setBackgroundResource(typedArrayObtainStyledAttributes.getResourceId(br.com.xpinc.stock.widget.R.styleable.MediaBrowserCompatMediaBrowserImplApi212, 0));
            feedbackToastBindingColorUtilsCompanion.IsEnabledMessageCompanion.setImageResource(typedArrayObtainStyledAttributes.getResourceId(br.com.xpinc.stock.widget.R.styleable.MediaBrowserCompatMediaBrowserImplApi214, 0));
            AppCompatImageView appCompatImageView = feedbackToastBindingColorUtilsCompanion.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, typedArrayObtainStyledAttributes.getColor(br.com.xpinc.stock.widget.R.styleable.MediaBrowserCompatMediaBrowserImplApi215, 0));
            feedbackToastBindingColorUtilsCompanion.FlutterError.setImageResource(typedArrayObtainStyledAttributes.getResourceId(br.com.xpinc.stock.widget.R.styleable.MediaBrowserCompatMediaBrowserImplApi213, 0));
            AppCompatImageView appCompatImageView2 = feedbackToastBindingColorUtilsCompanion.FlutterError;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView2, typedArrayObtainStyledAttributes.getColor(br.com.xpinc.stock.widget.R.styleable.MediaBrowserCompatMediaBrowserImplApi216, 0));
            IsEnabledMessageCompanion();
        }

        public final void setTitle(String str) {
            int i = 2 % 2;
            int i2 = FlutterError + 87;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(str, "");
                this.title = str;
                this.IsEnabledMessage.ToggleMessageCompanion.setText(str);
            } else {
                Intrinsics.checkNotNullParameter(str, "");
                this.title = str;
                this.IsEnabledMessage.ToggleMessageCompanion.setText(str);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        public final void setDescription(String str) {
            int i = 2 % 2;
            int i2 = ColorUtils + 79;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            this.description = str;
            this.IsEnabledMessage.ColorUtilsCompanion.setText(str);
            int i4 = ColorUtils + 69;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 82 / 0;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void setLinkText(java.lang.String r5) {
            /*
                r4 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.widget.feedbacktoast.FeedbackToastView.FeedbackToast.ColorUtils
                int r1 = r1 + 53
                int r2 = r1 % 128
                br.com.xpinc.stock.widget.feedbacktoast.FeedbackToastView.FeedbackToast.FlutterError = r2
                int r1 = r1 % r0
                r4.linkText = r5
                java.lang.CharSequence r5 = (java.lang.CharSequence) r5
                java.lang.String r1 = ""
                if (r5 == 0) goto L4e
                int r2 = r2 + 65
                int r3 = r2 % 128
                br.com.xpinc.stock.widget.feedbacktoast.FeedbackToastView.FeedbackToast.ColorUtils = r3
                int r2 = r2 % r0
                if (r2 == 0) goto L28
                boolean r5 = kotlin.text.StringsKt.isBlank(r5)
                r0 = 10
                int r0 = r0 / 0
                if (r5 != 0) goto L4e
                goto L2f
            L28:
                boolean r5 = kotlin.text.StringsKt.isBlank(r5)
                if (r5 == 0) goto L2f
                goto L4e
            L2f:
                br.com.xpinc.stock.widget.feedbacktoast.TypeFeedbackToast r5 = r4.type
                br.com.xpinc.stock.widget.feedbacktoast.TypeFeedbackToast r0 = br.com.xpinc.stock.widget.feedbacktoast.TypeFeedbackToast.ColorUtils
                if (r5 == r0) goto L4e
                br.com.xpinc.stock.widget.databinding.FeedbackToastBinding r5 = r4.IsEnabledMessage
                com.xpinc.soma.typography.LinkText r5 = r5.ColorUtils
                java.lang.String r0 = r4.linkText
                if (r0 != 0) goto L3e
                r0 = r1
            L3e:
                r5.setText(r0)
                br.com.xpinc.stock.widget.databinding.FeedbackToastBinding r5 = r4.IsEnabledMessage
                com.xpinc.soma.typography.LinkText r5 = r5.ColorUtils
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r1)
                android.view.View r5 = (android.view.View) r5
                br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r5)
                return
            L4e:
                br.com.xpinc.stock.widget.databinding.FeedbackToastBinding r5 = r4.IsEnabledMessage
                com.xpinc.soma.typography.LinkText r5 = r5.ColorUtils
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r1)
                android.view.View r5 = (android.view.View) r5
                br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.feedbacktoast.FeedbackToastView.FeedbackToast.setLinkText(java.lang.String):void");
        }

        private static final void ColorUtils(FeedbackToast feedbackToast) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(feedbackToast, "");
            Function0<Unit> function0 = feedbackToast.linkAction;
            if (function0 != null) {
                int i2 = FlutterError + 105;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                function0.invoke();
            }
            int i4 = ColorUtils + 81;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }

        public final void setLinkAction(Function0<Unit> function0) {
            int i = 2 % 2;
            this.linkAction = function0;
            this.IsEnabledMessage.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.feedbacktoast.FeedbackToastView$FeedbackToast$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 95;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    FeedbackToastView.FeedbackToast.IsEnabledMessageCompanion(this.FlutterError, view);
                    int i5 = ColorUtils + 117;
                    IsEnabledMessage = i5 % 128;
                    if (i5 % 2 != 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
            int i2 = FlutterError + 35;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
        }

        private final void IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 39;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            SomaTextView somaTextView = this.IsEnabledMessage.ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            AccessibilityExtensionsKt.ColorUtils(somaTextView);
            SomaTextView somaTextView2 = this.IsEnabledMessage.ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaTextView2, true, false, null, 6);
            SomaTextView somaTextView3 = this.IsEnabledMessage.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
            AccessibilityExtensionsKt.ColorUtils(somaTextView3);
            SomaTextView somaTextView4 = this.IsEnabledMessage.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView4, "");
            AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaTextView4, true, false, null, 6);
            LinkText linkText = this.IsEnabledMessage.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(linkText, "");
            AccessibilityExtensionsKt.ColorUtils(linkText);
            LinkText linkText2 = this.IsEnabledMessage.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(linkText2, "");
            AccessibilityExtensionsKt.IsEnabledMessageCompanion(linkText2, true, false, null, 6);
            AppCompatImageView appCompatImageView = this.IsEnabledMessage.FlutterError;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            AccessibilityExtensionsKt.IsEnabledMessageCompanion(appCompatImageView, false, true, getResources().getString(com.xpinc.soma.alerts.R.string.ColorUtils), 1);
            int i4 = FlutterError + 115;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }

        public final void setOnCloseClickListener(View.OnClickListener onClickListener) {
            int i = 2 % 2;
            int i2 = ColorUtils + 7;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(onClickListener, "");
            ViewParent parent = this.IsEnabledMessage.FlutterError.getParent();
            Intrinsics.checkNotNull(parent, "");
            ((ViewGroup) parent).setOnClickListener(onClickListener);
            int i4 = FlutterError + 97;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }

        public final void setType(TypeFeedbackToast typeFeedbackToast) {
            int i = 2 % 2;
            int i2 = ColorUtils + 21;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            this.type = typeFeedbackToast;
            int i5 = i3 + 79;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }

        public final void setAnalyticsEnabled(boolean z) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 19;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            this.analyticsEnabled = z;
            if (i4 == 0) {
                int i5 = 68 / 0;
            }
            int i6 = i2 + 55;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final TypeFeedbackToast getType() {
            int i = 2 % 2;
            int i2 = FlutterError + 51;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return this.type;
            }
            throw null;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = FlutterError + 91;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 95;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 52 / 0;
            }
            return str;
        }

        public final String getLinkText() {
            int i = 2 % 2;
            int i2 = ColorUtils + 23;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this.linkText;
            }
            throw null;
        }

        public final Function0<Unit> getLinkAction() {
            int i = 2 % 2;
            int i2 = FlutterError + 65;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            Function0<Unit> function0 = this.linkAction;
            int i5 = i3 + 25;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return function0;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 9;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            String str = this.description;
            int i4 = i2 + 115;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final boolean getAnalyticsEnabled() {
            int i = 2 % 2;
            int i2 = ColorUtils + 31;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            boolean z = this.analyticsEnabled;
            if (i3 == 0) {
                int i4 = 8 / 0;
            }
            return z;
        }

        /* JADX WARN: Finally extract failed */
        private static /* synthetic */ void ColorUtils(FeedbackToast feedbackToast, View view) {
            int i = 2 % 2;
            int i2 = ColorUtils + 9;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                if (i3 == 0) {
                    ColorUtils(feedbackToast);
                    Callback.onClick_exit();
                    throw null;
                }
                ColorUtils(feedbackToast);
                Callback.onClick_exit();
                int i4 = ColorUtils + 25;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public FeedbackToast(Context context, AttributeSet attributeSet, int i) {
            this(context, attributeSet, i, 0, 8, null);
            Intrinsics.checkNotNullParameter(context, "");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public FeedbackToast(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0, 0, 12, null);
            Intrinsics.checkNotNullParameter(context, "");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public FeedbackToast(Context context) {
            this(context, null, 0, 0, 14, null);
            Intrinsics.checkNotNullParameter(context, "");
        }

        public static /* synthetic */ void IsEnabledMessageCompanion(FeedbackToast feedbackToast, View view) {
            int i = 2 % 2;
            int i2 = ColorUtils + 113;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            ColorUtils(feedbackToast, view);
            if (i3 == 0) {
                int i4 = 52 / 0;
            }
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        static {
            int[] iArr = new int[FeedbackToastGravity.values().length];
            try {
                iArr[FeedbackToastGravity.ColorUtilsCompanion.ordinal()] = 1;
                int i = ColorUtilsCompanion + 115;
                ColorUtils = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = ColorUtilsCompanion + 79;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = Messages_gKt + 89;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(FeedbackToastView feedbackToastView) {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(feedbackToastView);
        int i4 = FlutterError + 23;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
