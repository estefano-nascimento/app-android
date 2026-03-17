package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.collection.ArrayMap;
import androidx.core.os.CancellationSignal;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupCompat;
import androidx.fragment.app.DefaultSpecialEffectsController;
import androidx.fragment.app.FragmentAnim;
import androidx.fragment.app.SpecialEffectsController;
import androidx.view.BackEventCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001:\b\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0010\u001a\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\t\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController;", "Landroidx/fragment/app/SpecialEffectsController;", "Landroid/view/ViewGroup;", "p0", "<init>", "(Landroid/view/ViewGroup;)V", "", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "", "p1", "", "FlutterError", "(Ljava/util/List;Z)V", "", "", "Landroid/view/View;", "IsEnabledMessageCompanion", "(Ljava/util/Map;Landroid/view/View;)V", "AnimationEffect", "AnimationInfo", "AnimatorEffect", "Api24Impl", "Api26Impl", "SpecialEffectsInfo", "TransitionEffect", "TransitionInfo"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DefaultSpecialEffectsController extends SpecialEffectsController {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultSpecialEffectsController(ViewGroup viewGroup) {
        super(viewGroup);
        Intrinsics.checkNotNullParameter(viewGroup, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:144:0x048d A[LOOP:16: B:142:0x0487->B:144:0x048d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0510  */
    @Override // androidx.fragment.app.SpecialEffectsController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(java.util.List<? extends androidx.fragment.app.SpecialEffectsController.Operation> r27, boolean r28) {
        /*
            Method dump skipped, instruction units count: 1340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.DefaultSpecialEffectsController.FlutterError(java.util.List, boolean):void");
    }

    private final void IsEnabledMessageCompanion(Map<String, View> p0, View p1) {
        String strICustomTabsCallback_Parcel = ViewCompat.ICustomTabsCallback_Parcel(p1);
        if (strICustomTabsCallback_Parcel != null) {
            p0.put(strICustomTabsCallback_Parcel, p1);
        }
        if (p1 instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) p1;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    Intrinsics.checkNotNullExpressionValue(childAt, "");
                    IsEnabledMessageCompanion(p0, childAt);
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0007\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$SpecialEffectsInfo;", "", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "p0", "<init>", "(Landroidx/fragment/app/SpecialEffectsController$Operation;)V", "", "FlutterError", "()Z", "IsEnabledMessage", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "()Landroidx/fragment/app/SpecialEffectsController$Operation;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static class SpecialEffectsInfo {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final SpecialEffectsController.Operation ColorUtilsCompanion;

        public SpecialEffectsInfo(SpecialEffectsController.Operation operation) {
            Intrinsics.checkNotNullParameter(operation, "");
            this.ColorUtilsCompanion = operation;
        }

        public final boolean FlutterError() {
            SpecialEffectsController.Operation.State stateIsEnabledMessage;
            View view = this.ColorUtilsCompanion.getIsEnabledMessage().mView;
            if (view != null) {
                SpecialEffectsController.Operation.State.Companion companion = SpecialEffectsController.Operation.State.INSTANCE;
                stateIsEnabledMessage = SpecialEffectsController.Operation.State.Companion.IsEnabledMessage(view);
            } else {
                stateIsEnabledMessage = null;
            }
            SpecialEffectsController.Operation.State state = this.ColorUtilsCompanion.ColorUtils;
            return stateIsEnabledMessage == state || !(stateIsEnabledMessage == SpecialEffectsController.Operation.State.VISIBLE || state == SpecialEffectsController.Operation.State.VISIBLE);
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final SpecialEffectsController.Operation getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\n\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0010"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationInfo;", "Landroidx/fragment/app/DefaultSpecialEffectsController$SpecialEffectsInfo;", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "p0", "", "p1", "<init>", "(Landroidx/fragment/app/SpecialEffectsController$Operation;Z)V", "Landroid/content/Context;", "Landroidx/fragment/app/FragmentAnim$AnimationOrAnimator;", "FlutterError", "(Landroid/content/Context;)Landroidx/fragment/app/FragmentAnim$AnimationOrAnimator;", "IsEnabledMessage", "Landroidx/fragment/app/FragmentAnim$AnimationOrAnimator;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class AnimationInfo extends SpecialEffectsInfo {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final boolean IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private FragmentAnim.AnimationOrAnimator ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private boolean FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnimationInfo(SpecialEffectsController.Operation operation, boolean z) {
            super(operation);
            Intrinsics.checkNotNullParameter(operation, "");
            this.IsEnabledMessage = z;
        }

        public final FragmentAnim.AnimationOrAnimator FlutterError(Context p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            if (this.FlutterError) {
                return this.ColorUtilsCompanion;
            }
            FragmentAnim.AnimationOrAnimator animationOrAnimatorIsEnabledMessage = FragmentAnim.IsEnabledMessage(p0, getColorUtilsCompanion().getIsEnabledMessage(), getColorUtilsCompanion().ColorUtils == SpecialEffectsController.Operation.State.VISIBLE, this.IsEnabledMessage);
            this.ColorUtilsCompanion = animationOrAnimatorIsEnabledMessage;
            this.FlutterError = true;
            return animationOrAnimatorIsEnabledMessage;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\n8G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\r\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$TransitionInfo;", "Landroidx/fragment/app/DefaultSpecialEffectsController$SpecialEffectsInfo;", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "p0", "", "p1", "p2", "<init>", "(Landroidx/fragment/app/SpecialEffectsController$Operation;ZZ)V", "", "Landroidx/fragment/app/FragmentTransitionImpl;", "IsEnabledMessage", "(Ljava/lang/Object;)Landroidx/fragment/app/FragmentTransitionImpl;", "ColorUtilsCompanion", "()Landroidx/fragment/app/FragmentTransitionImpl;", "IsEnabledMessageCompanion", "Z", "WakelockPlusApiCompanion", "()Z", "Ljava/lang/Object;", "()Ljava/lang/Object;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class TransitionInfo extends SpecialEffectsInfo {
        private final Object ColorUtils;
        final Object ColorUtilsCompanion;
        private final boolean IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TransitionInfo(SpecialEffectsController.Operation operation, boolean z, boolean z2) {
            Object returnTransition;
            boolean allowEnterTransitionOverlap;
            Object sharedElementEnterTransition;
            super(operation);
            Intrinsics.checkNotNullParameter(operation, "");
            if (operation.ColorUtils == SpecialEffectsController.Operation.State.VISIBLE) {
                Fragment isEnabledMessage = operation.getIsEnabledMessage();
                returnTransition = z ? isEnabledMessage.getReenterTransition() : isEnabledMessage.getEnterTransition();
            } else {
                Fragment isEnabledMessage2 = operation.getIsEnabledMessage();
                returnTransition = z ? isEnabledMessage2.getReturnTransition() : isEnabledMessage2.getExitTransition();
            }
            this.ColorUtils = returnTransition;
            if (operation.ColorUtils != SpecialEffectsController.Operation.State.VISIBLE) {
                allowEnterTransitionOverlap = true;
            } else if (z) {
                allowEnterTransitionOverlap = operation.getIsEnabledMessage().getAllowReturnTransitionOverlap();
            } else {
                allowEnterTransitionOverlap = operation.getIsEnabledMessage().getAllowEnterTransitionOverlap();
            }
            this.IsEnabledMessage = allowEnterTransitionOverlap;
            if (!z2) {
                sharedElementEnterTransition = null;
            } else if (z) {
                sharedElementEnterTransition = operation.getIsEnabledMessage().getSharedElementReturnTransition();
            } else {
                sharedElementEnterTransition = operation.getIsEnabledMessage().getSharedElementEnterTransition();
            }
            this.ColorUtilsCompanion = sharedElementEnterTransition;
        }

        public final FragmentTransitionImpl ColorUtilsCompanion() {
            FragmentTransitionImpl fragmentTransitionImplIsEnabledMessage = IsEnabledMessage(this.ColorUtils);
            FragmentTransitionImpl fragmentTransitionImplIsEnabledMessage2 = IsEnabledMessage(this.ColorUtilsCompanion);
            if (fragmentTransitionImplIsEnabledMessage == null || fragmentTransitionImplIsEnabledMessage2 == null || fragmentTransitionImplIsEnabledMessage == fragmentTransitionImplIsEnabledMessage2) {
                return fragmentTransitionImplIsEnabledMessage == null ? fragmentTransitionImplIsEnabledMessage2 : fragmentTransitionImplIsEnabledMessage;
            }
            StringBuilder sb = new StringBuilder("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
            sb.append(getColorUtilsCompanion().getIsEnabledMessage());
            sb.append(" returned Transition ");
            sb.append(this.ColorUtils);
            sb.append(" which uses a different Transition  type than its shared element transition ");
            sb.append(this.ColorUtilsCompanion);
            throw new IllegalArgumentException(sb.toString().toString());
        }

        private final FragmentTransitionImpl IsEnabledMessage(Object p0) {
            if (p0 == null) {
                return null;
            }
            if (FragmentTransition.IsEnabledMessageCompanion != null && FragmentTransition.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0)) {
                return FragmentTransition.IsEnabledMessageCompanion;
            }
            if (FragmentTransition.FlutterError != null && FragmentTransition.FlutterError.IsEnabledMessageCompanion(p0)) {
                return FragmentTransition.FlutterError;
            }
            StringBuilder sb = new StringBuilder("Transition ");
            sb.append(p0);
            sb.append(" for fragment ");
            sb.append(getColorUtilsCompanion().getIsEnabledMessage());
            sb.append(" is not a valid framework Transition or AndroidX Transition");
            throw new IllegalArgumentException(sb.toString());
        }

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
        public final boolean getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final Object getColorUtils() {
            return this.ColorUtils;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final Object getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tR\u0017\u0010\r\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\f"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationEffect;", "Landroidx/fragment/app/SpecialEffectsController$Effect;", "Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationInfo;", "p0", "<init>", "(Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationInfo;)V", "Landroid/view/ViewGroup;", "", "IsEnabledMessage", "(Landroid/view/ViewGroup;)V", "FlutterError", "Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationInfo;", "()Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationInfo;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class AnimationEffect extends SpecialEffectsController.Effect {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final AnimationInfo ColorUtilsCompanion;

        public AnimationEffect(AnimationInfo animationInfo) {
            Intrinsics.checkNotNullParameter(animationInfo, "");
            this.ColorUtilsCompanion = animationInfo;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public final void FlutterError(ViewGroup p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            if (this.ColorUtilsCompanion.FlutterError()) {
                this.ColorUtilsCompanion.getColorUtilsCompanion().ColorUtilsCompanion(this);
                return;
            }
            Context context = p0.getContext();
            SpecialEffectsController.Operation colorUtilsCompanion = this.ColorUtilsCompanion.getColorUtilsCompanion();
            View view = colorUtilsCompanion.getIsEnabledMessage().mView;
            AnimationInfo animationInfo = this.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(context, "");
            FragmentAnim.AnimationOrAnimator animationOrAnimatorFlutterError = animationInfo.FlutterError(context);
            if (animationOrAnimatorFlutterError == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            Animation animation = animationOrAnimatorFlutterError.ColorUtilsCompanion;
            if (animation == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            if (colorUtilsCompanion.ColorUtils != SpecialEffectsController.Operation.State.REMOVED) {
                view.startAnimation(animation);
                this.ColorUtilsCompanion.getColorUtilsCompanion().ColorUtilsCompanion(this);
                return;
            }
            p0.startViewTransition(view);
            FragmentAnim.EndViewTransitionAnimation endViewTransitionAnimation = new FragmentAnim.EndViewTransitionAnimation(animation, p0, view);
            endViewTransitionAnimation.setAnimationListener(new DefaultSpecialEffectsController$AnimationEffect$onCommit$1(colorUtilsCompanion, p0, view, this));
            view.startAnimation(endViewTransitionAnimation);
            FragmentManager.FlutterError(2);
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public final void IsEnabledMessage(ViewGroup p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            View view = this.ColorUtilsCompanion.getColorUtilsCompanion().getIsEnabledMessage().mView;
            view.clearAnimation();
            p0.endViewTransition(view);
            this.ColorUtilsCompanion.getColorUtilsCompanion().ColorUtilsCompanion(this);
            FragmentManager.FlutterError(2);
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final AnimationInfo getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\tR\u0018\u0010\n\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0017\u0010\u000e\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$AnimatorEffect;", "Landroidx/fragment/app/SpecialEffectsController$Effect;", "Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationInfo;", "p0", "<init>", "(Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationInfo;)V", "Landroid/view/ViewGroup;", "", "IsEnabledMessage", "(Landroid/view/ViewGroup;)V", "FlutterError", "Landroidx/activity/BackEventCompat;", "p1", "(Landroidx/activity/BackEventCompat;Landroid/view/ViewGroup;)V", "ColorUtils", "Landroid/animation/AnimatorSet;", "Landroid/animation/AnimatorSet;", "Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationInfo;", "ColorUtilsCompanion", "()Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationInfo;", "", "IsEnabledMessageCompanion", "()Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class AnimatorEffect extends SpecialEffectsController.Effect {
        public AnimatorSet FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final AnimationInfo ColorUtils;

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        /* JADX INFO: renamed from: IsEnabledMessageCompanion */
        public final boolean getIsEnabledMessageCompanion() {
            return true;
        }

        public AnimatorEffect(AnimationInfo animationInfo) {
            Intrinsics.checkNotNullParameter(animationInfo, "");
            this.ColorUtils = animationInfo;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public final void ColorUtils(final ViewGroup p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            if (this.ColorUtils.FlutterError()) {
                return;
            }
            Context context = p0.getContext();
            AnimationInfo animationInfo = this.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(context, "");
            FragmentAnim.AnimationOrAnimator animationOrAnimatorFlutterError = animationInfo.FlutterError(context);
            this.FlutterError = animationOrAnimatorFlutterError != null ? animationOrAnimatorFlutterError.FlutterError : null;
            final SpecialEffectsController.Operation colorUtilsCompanion = this.ColorUtils.getColorUtilsCompanion();
            Fragment isEnabledMessage = colorUtilsCompanion.getIsEnabledMessage();
            final boolean z = colorUtilsCompanion.ColorUtils == SpecialEffectsController.Operation.State.GONE;
            final View view = isEnabledMessage.mView;
            p0.startViewTransition(view);
            AnimatorSet animatorSet = this.FlutterError;
            if (animatorSet != null) {
                animatorSet.addListener(new AnimatorListenerAdapter() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$AnimatorEffect$onStart$1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator p02) {
                        Intrinsics.checkNotNullParameter(p02, "");
                        p0.endViewTransition(view);
                        if (z) {
                            SpecialEffectsController.Operation.State state = colorUtilsCompanion.ColorUtils;
                            View view2 = view;
                            Intrinsics.checkNotNullExpressionValue(view2, "");
                            state.IsEnabledMessageCompanion(view2, p0);
                        }
                        this.getColorUtils().getColorUtilsCompanion().ColorUtilsCompanion(this);
                        FragmentManager.FlutterError(2);
                    }
                });
            }
            AnimatorSet animatorSet2 = this.FlutterError;
            if (animatorSet2 != null) {
                animatorSet2.setTarget(view);
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public final void FlutterError(BackEventCompat p0, ViewGroup p1) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            SpecialEffectsController.Operation colorUtilsCompanion = this.ColorUtils.getColorUtilsCompanion();
            AnimatorSet animatorSet = this.FlutterError;
            if (animatorSet == null) {
                this.ColorUtils.getColorUtilsCompanion().ColorUtilsCompanion(this);
                return;
            }
            if (Build.VERSION.SDK_INT < 34 || !colorUtilsCompanion.getIsEnabledMessage().mTransitioning) {
                return;
            }
            FragmentManager.FlutterError(2);
            long jColorUtils = Api24Impl.INSTANCE.ColorUtils(animatorSet);
            long isEnabledMessageCompanion = (long) (p0.getIsEnabledMessageCompanion() * jColorUtils);
            if (isEnabledMessageCompanion == 0) {
                isEnabledMessageCompanion = 1;
            }
            if (isEnabledMessageCompanion == jColorUtils) {
                isEnabledMessageCompanion = jColorUtils - 1;
            }
            FragmentManager.FlutterError(2);
            Api26Impl.INSTANCE.ColorUtils(animatorSet, isEnabledMessageCompanion);
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public final void FlutterError(ViewGroup p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtils.getColorUtilsCompanion();
            AnimatorSet animatorSet = this.FlutterError;
            if (animatorSet == null) {
                this.ColorUtils.getColorUtilsCompanion().ColorUtilsCompanion(this);
            } else {
                animatorSet.start();
                FragmentManager.FlutterError(2);
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public final void IsEnabledMessage(ViewGroup p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            AnimatorSet animatorSet = this.FlutterError;
            if (animatorSet == null) {
                this.ColorUtils.getColorUtilsCompanion().ColorUtilsCompanion(this);
                return;
            }
            SpecialEffectsController.Operation colorUtilsCompanion = this.ColorUtils.getColorUtilsCompanion();
            if (colorUtilsCompanion.ToggleMessageCompanion) {
                if (Build.VERSION.SDK_INT >= 26) {
                    Api26Impl.INSTANCE.FlutterError(animatorSet);
                }
            } else {
                animatorSet.end();
            }
            if (FragmentManager.FlutterError(2)) {
                boolean z = colorUtilsCompanion.ToggleMessageCompanion;
            }
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final AnimationInfo getColorUtils() {
            return this.ColorUtils;
        }
    }

    @Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001Bß\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e\u0012\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u0011\u0012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u0011\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001d\u001a\u00020\u001c2\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010\u0006\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJG\u0010!\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e\u0012\u0004\u0012\u00020\n0 2\u0006\u0010\u0004\u001a\u00020\u001f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u001fH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\u001d\u0010$J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0004\u001a\u00020%2\u0006\u0010\u0006\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\u001d\u0010&J\u0017\u0010'\u001a\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u001fH\u0016¢\u0006\u0004\b'\u0010$J=\u0010#\u001a\u00020\u001c2\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010\u0006\u001a\u00020\u001f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u001c0(H\u0002¢\u0006\u0004\b#\u0010)R\u0018\u0010'\u001a\u0004\u0018\u00010\n8\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b#\u0010*R!\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e8\u0006¢\u0006\u0006\n\u0004\b\u001d\u0010+R!\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u00120\fj\b\u0012\u0004\u0012\u00020\u0012`\u000e8\u0006¢\u0006\u0006\n\u0004\b,\u0010+R\u0019\u0010,\u001a\u0004\u0018\u00010\u00058\u0007¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b#\u0010/R \u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010-\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00102\u001a\u00020\u00188WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u00104R\u001c\u00105\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010.\u001a\u0004\b,\u0010/R \u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\r0\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b6\u00101R$\u00100\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b7\u0010+R$\u00108\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u0010+R \u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b9\u00101R\u0016\u00109\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b:\u0010*R\u001a\u0010:\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b\u001d\u0010=R \u0010;\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b'\u0010@R\u0014\u0010D\u001a\u00020A8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0011\u0010E\u001a\u00020\u00188G¢\u0006\u0006\u001a\u0004\b2\u00104"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$TransitionEffect;", "Landroidx/fragment/app/SpecialEffectsController$Effect;", "", "Landroidx/fragment/app/DefaultSpecialEffectsController$TransitionInfo;", "p0", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "p1", "p2", "Landroidx/fragment/app/FragmentTransitionImpl;", "p3", "", "p4", "Ljava/util/ArrayList;", "Landroid/view/View;", "Lkotlin/collections/ColorUtilsCompanion;", "p5", "p6", "Landroidx/collection/ArrayMap;", "", "p7", "p8", "p9", "p10", "p11", "", "p12", "<init>", "(Ljava/util/List;Landroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/fragment/app/FragmentTransitionImpl;Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;Landroidx/collection/ArrayMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Landroidx/collection/ArrayMap;Landroidx/collection/ArrayMap;Z)V", "", "FlutterError", "(Ljava/util/ArrayList;Landroid/view/View;)V", "Landroid/view/ViewGroup;", "Lkotlin/Pair;", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;Landroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/fragment/app/SpecialEffectsController$Operation;)Lkotlin/Pair;", "IsEnabledMessage", "(Landroid/view/ViewGroup;)V", "Landroidx/activity/BackEventCompat;", "(Landroidx/activity/BackEventCompat;Landroid/view/ViewGroup;)V", "ColorUtils", "Lkotlin/Function0;", "(Ljava/util/ArrayList;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function0;)V", "Ljava/lang/Object;", "Ljava/util/ArrayList;", "ColorUtilsCompanion", "ToggleMessageCompanion", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "()Landroidx/fragment/app/SpecialEffectsController$Operation;", "Messages_gKt", "Landroidx/collection/ArrayMap;", "ToggleMessage", "Z", "()Z", "WakelockPlusApiCompanion", "WakelockPlusApi", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCodec", "Landroidx/fragment/app/FragmentTransitionImpl;", "()Landroidx/fragment/app/FragmentTransitionImpl;", "_BOUNDARY", "Ljava/util/List;", "()Ljava/util/List;", "Landroidx/core/os/CancellationSignal;", "CoroutineDebuggingKt", "Landroidx/core/os/CancellationSignal;", "ICustomTabsCallbackDefault", "_CREATION"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class TransitionEffect extends SpecialEffectsController.Effect {

        /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
        private final ArrayList<View> Messages_gKt;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final ArrayList<String> FlutterError;

        /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
        private final CancellationSignal ICustomTabsCallbackDefault;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final ArrayList<String> IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        Object ColorUtils;

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        private final ArrayMap<String, View> IsEnabledMessage;

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        private final boolean ToggleMessageCompanion;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        private final SpecialEffectsController.Operation ColorUtilsCompanion;
        private final ArrayMap<String, View> WakelockPlusApi;

        /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
        private final FragmentTransitionImpl WakelockPlusApiCompanioncodec2;
        private final SpecialEffectsController.Operation WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
        private final ArrayMap<String, String> ArtificialStackFrames;
        private final ArrayList<View> WakelockPlusApiCompanionExternalSyntheticLambda1;

        /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
        private final Object WakelockPlusApiCompanionExternalSyntheticLambda0;

        /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
        private final List<TransitionInfo> WakelockPlusApiCodec;

        public TransitionEffect(List<TransitionInfo> list, SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2, FragmentTransitionImpl fragmentTransitionImpl, Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2, ArrayMap<String, String> arrayMap, ArrayList<String> arrayList3, ArrayList<String> arrayList4, ArrayMap<String, View> arrayMap2, ArrayMap<String, View> arrayMap3, boolean z) {
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(fragmentTransitionImpl, "");
            Intrinsics.checkNotNullParameter(arrayList, "");
            Intrinsics.checkNotNullParameter(arrayList2, "");
            Intrinsics.checkNotNullParameter(arrayMap, "");
            Intrinsics.checkNotNullParameter(arrayList3, "");
            Intrinsics.checkNotNullParameter(arrayList4, "");
            Intrinsics.checkNotNullParameter(arrayMap2, "");
            Intrinsics.checkNotNullParameter(arrayMap3, "");
            this.WakelockPlusApiCodec = list;
            this.ColorUtilsCompanion = operation;
            this.WakelockPlusApiCompanion = operation2;
            this.WakelockPlusApiCompanioncodec2 = fragmentTransitionImpl;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = obj;
            this.Messages_gKt = arrayList;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = arrayList2;
            this.ArtificialStackFrames = arrayMap;
            this.IsEnabledMessageCompanion = arrayList3;
            this.FlutterError = arrayList4;
            this.IsEnabledMessage = arrayMap2;
            this.WakelockPlusApi = arrayMap3;
            this.ToggleMessageCompanion = z;
            this.ICustomTabsCallbackDefault = new CancellationSignal();
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        /* JADX INFO: renamed from: IsEnabledMessageCompanion */
        public final boolean getIsEnabledMessageCompanion() {
            Object obj;
            if (this.WakelockPlusApiCompanioncodec2.FlutterError()) {
                List<TransitionInfo> list = this.WakelockPlusApiCodec;
                if ((list instanceof Collection) && list.isEmpty()) {
                    obj = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    if (obj != null) {
                    }
                    return true;
                }
                for (TransitionInfo transitionInfo : list) {
                    if (Build.VERSION.SDK_INT < 34 || transitionInfo.getColorUtils() == null || !this.WakelockPlusApiCompanioncodec2.ColorUtils(transitionInfo.getColorUtils())) {
                        break;
                    }
                }
                obj = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                if (obj != null || this.WakelockPlusApiCompanioncodec2.ColorUtils(obj)) {
                    return true;
                }
            }
            return false;
        }

        private boolean ToggleMessage() {
            List<TransitionInfo> list = this.WakelockPlusApiCodec;
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((TransitionInfo) it.next()).getColorUtilsCompanion().getIsEnabledMessage().mTransitioning) {
                    return false;
                }
            }
            return true;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public final void ColorUtils(final ViewGroup p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            if (p0.isLaidOut()) {
                if (ToggleMessage() && this.WakelockPlusApiCompanionExternalSyntheticLambda0 != null) {
                    getIsEnabledMessageCompanion();
                }
                if (getIsEnabledMessageCompanion() && ToggleMessage()) {
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    Pair<ArrayList<View>, Object> pairIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0, this.WakelockPlusApiCompanion, this.ColorUtilsCompanion);
                    ArrayList<View> arrayListComponent1 = pairIsEnabledMessageCompanion.component1();
                    final Object objComponent2 = pairIsEnabledMessageCompanion.component2();
                    List<TransitionInfo> list = this.WakelockPlusApiCodec;
                    ArrayList<SpecialEffectsController.Operation> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((TransitionInfo) it.next()).getColorUtilsCompanion());
                    }
                    for (final SpecialEffectsController.Operation operation : arrayList) {
                        this.WakelockPlusApiCompanioncodec2.ColorUtils(operation.getIsEnabledMessage(), objComponent2, this.ICustomTabsCallbackDefault, new Runnable() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() {
                                DefaultSpecialEffectsController.TransitionEffect.IsEnabledMessageCompanion(objectRef);
                            }
                        }, new Runnable() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() {
                                DefaultSpecialEffectsController.TransitionEffect.ColorUtilsCompanion(operation, this);
                            }
                        });
                    }
                    IsEnabledMessage(arrayListComponent1, p0, new Function0<Unit>() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4
                        @Override // kotlin.jvm.functions.Function0
                        public final /* synthetic */ Unit invoke() {
                            ColorUtils();
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Type inference failed for: r1v6, types: [T, androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4$2] */
                        public final void ColorUtils() {
                            DefaultSpecialEffectsController.TransitionEffect transitionEffect = this.FlutterError;
                            transitionEffect.ColorUtils = transitionEffect.getWakelockPlusApiCompanioncodec2().IsEnabledMessageCompanion(p0, objComponent2);
                            boolean z = this.FlutterError.ColorUtils != null;
                            Object obj = objComponent2;
                            ViewGroup viewGroup = p0;
                            if (!z) {
                                StringBuilder sb = new StringBuilder("Unable to start transition ");
                                sb.append(obj);
                                sb.append(" for container ");
                                sb.append(viewGroup);
                                sb.append('.');
                                throw new IllegalStateException(sb.toString().toString());
                            }
                            objectRef.element = new AnonymousClass2(this.FlutterError, p0);
                            if (FragmentManager.FlutterError(2)) {
                                this.FlutterError.getColorUtilsCompanion();
                                this.FlutterError.getWakelockPlusApiCompanion();
                            }
                        }

                        /* JADX INFO: renamed from: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4$2, reason: invalid class name */
                        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "IsEnabledMessageCompanion", "()V"}, k = 3, mv = {1, 8, 0}, xi = 48)
                        static final class AnonymousClass2 extends Lambda implements Function0<Unit> {
                            final /* synthetic */ ViewGroup $ColorUtilsCompanion;
                            final /* synthetic */ DefaultSpecialEffectsController.TransitionEffect ColorUtils;

                            @Override // kotlin.jvm.functions.Function0
                            public final /* synthetic */ Unit invoke() {
                                IsEnabledMessageCompanion();
                                return Unit.INSTANCE;
                            }

                            public final void IsEnabledMessageCompanion() {
                                FragmentManager.FlutterError(2);
                                FragmentTransitionImpl wakelockPlusApiCompanioncodec2 = this.ColorUtils.getWakelockPlusApiCompanioncodec2();
                                Object obj = this.ColorUtils.ColorUtils;
                                Intrinsics.checkNotNull(obj);
                                final DefaultSpecialEffectsController.TransitionEffect transitionEffect = this.ColorUtils;
                                final ViewGroup viewGroup = this.$ColorUtilsCompanion;
                                wakelockPlusApiCompanioncodec2.ColorUtils(obj, 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x001a: INVOKE 
                                      (r0v2 'wakelockPlusApiCompanioncodec2' androidx.fragment.app.FragmentTransitionImpl)
                                      (r1v1 'obj' java.lang.Object)
                                      (wrap:java.lang.Runnable:0x0017: CONSTRUCTOR 
                                      (r3v0 'transitionEffect' androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect A[DONT_INLINE])
                                      (r4v0 'viewGroup' android.view.ViewGroup A[DONT_INLINE])
                                     A[MD:(androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect, android.view.ViewGroup):void (m), WRAPPED] call: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4$2$$ExternalSyntheticLambda0.<init>(androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect, android.view.ViewGroup):void type: CONSTRUCTOR)
                                     VIRTUAL call: androidx.fragment.app.FragmentTransitionImpl.ColorUtils(java.lang.Object, java.lang.Runnable):void A[MD:(java.lang.Object, java.lang.Runnable):void (m)] in method: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4.2.IsEnabledMessageCompanion():void, file: classes2.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:303)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
                                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
                                    	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:312)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:301)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:845)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:303)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
                                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
                                    	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:312)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:301)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
                                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
                                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
                                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
                                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
                                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
                                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                    	at jadx.core.ProcessClass.process(ProcessClass.java:88)
                                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:126)
                                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
                                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
                                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:311)
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4$2$$ExternalSyntheticLambda0, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 119 more
                                    */
                                /*
                                    this = this;
                                    r0 = 2
                                    androidx.fragment.app.FragmentManager.FlutterError(r0)
                                    androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect r0 = r5.ColorUtils
                                    androidx.fragment.app.FragmentTransitionImpl r0 = r0.getWakelockPlusApiCompanioncodec2()
                                    androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect r1 = r5.ColorUtils
                                    java.lang.Object r1 = r1.ColorUtils
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                                    androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4$2$$ExternalSyntheticLambda0 r2 = new androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4$2$$ExternalSyntheticLambda0
                                    androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect r3 = r5.ColorUtils
                                    android.view.ViewGroup r4 = r5.$ColorUtilsCompanion
                                    r2.<init>(r3, r4)
                                    r0.ColorUtils(r1, r2)
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4.AnonymousClass2.IsEnabledMessageCompanion():void");
                            }

                            public static /* synthetic */ void FlutterError(DefaultSpecialEffectsController.TransitionEffect transitionEffect, ViewGroup viewGroup) {
                                Intrinsics.checkNotNullParameter(transitionEffect, "");
                                Intrinsics.checkNotNullParameter(viewGroup, "");
                                Iterator<T> it = transitionEffect.ColorUtils().iterator();
                                while (it.hasNext()) {
                                    SpecialEffectsController.Operation colorUtilsCompanion = ((DefaultSpecialEffectsController.TransitionInfo) it.next()).getColorUtilsCompanion();
                                    View view = colorUtilsCompanion.getIsEnabledMessage().getView();
                                    if (view != null) {
                                        colorUtilsCompanion.ColorUtils.IsEnabledMessageCompanion(view, viewGroup);
                                    }
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            AnonymousClass2(DefaultSpecialEffectsController.TransitionEffect transitionEffect, ViewGroup viewGroup) {
                                super(0);
                                this.ColorUtils = transitionEffect;
                                this.$ColorUtilsCompanion = viewGroup;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }
                    });
                    return;
                }
                return;
            }
            Iterator<T> it2 = this.WakelockPlusApiCodec.iterator();
            while (it2.hasNext()) {
                ((TransitionInfo) it2.next()).getColorUtilsCompanion();
                FragmentManager.FlutterError(2);
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public final void FlutterError(BackEventCompat p0, ViewGroup p1) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Object obj = this.ColorUtils;
            if (obj != null) {
                this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion(obj, p0.getIsEnabledMessageCompanion());
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public final void FlutterError(final ViewGroup p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            if (!p0.isLaidOut()) {
                for (TransitionInfo transitionInfo : this.WakelockPlusApiCodec) {
                    transitionInfo.getColorUtilsCompanion();
                    FragmentManager.FlutterError(2);
                    transitionInfo.getColorUtilsCompanion().ColorUtilsCompanion(this);
                }
                return;
            }
            Object obj = this.ColorUtils;
            if (obj != null) {
                FragmentTransitionImpl fragmentTransitionImpl = this.WakelockPlusApiCompanioncodec2;
                Intrinsics.checkNotNull(obj);
                fragmentTransitionImpl.ColorUtilsCompanion(obj);
                FragmentManager.FlutterError(2);
                return;
            }
            Pair<ArrayList<View>, Object> pairIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0, this.WakelockPlusApiCompanion, this.ColorUtilsCompanion);
            ArrayList<View> arrayListComponent1 = pairIsEnabledMessageCompanion.component1();
            final Object objComponent2 = pairIsEnabledMessageCompanion.component2();
            List<TransitionInfo> list = this.WakelockPlusApiCodec;
            ArrayList<SpecialEffectsController.Operation> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((TransitionInfo) it.next()).getColorUtilsCompanion());
            }
            for (final SpecialEffectsController.Operation operation : arrayList) {
                this.WakelockPlusApiCompanioncodec2.FlutterError(operation.getIsEnabledMessage(), objComponent2, this.ICustomTabsCallbackDefault, new Runnable() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultSpecialEffectsController.TransitionEffect.IsEnabledMessage(operation, this);
                    }
                });
            }
            IsEnabledMessage(arrayListComponent1, p0, new Function0<Unit>() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onCommit$4
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    ColorUtilsCompanion();
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion() {
                    this.IsEnabledMessageCompanion.getWakelockPlusApiCompanioncodec2().ColorUtils(p0, objComponent2);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            });
            FragmentManager.FlutterError(2);
        }

        private final Pair<ArrayList<View>, Object> IsEnabledMessageCompanion(ViewGroup p0, SpecialEffectsController.Operation p1, SpecialEffectsController.Operation p2) {
            Iterator<TransitionInfo> it;
            final SpecialEffectsController.Operation operation = p1;
            final SpecialEffectsController.Operation operation2 = p2;
            View view = new View(p0.getContext());
            final Rect rect = new Rect();
            Iterator<TransitionInfo> it2 = this.WakelockPlusApiCodec.iterator();
            boolean z = false;
            View view2 = null;
            while (it2.hasNext()) {
                if (it2.next().ColorUtilsCompanion != null && operation2 != null && operation != null && (!this.ArtificialStackFrames.isEmpty()) && this.WakelockPlusApiCompanionExternalSyntheticLambda0 != null) {
                    FragmentTransition.FlutterError(p1.getIsEnabledMessage(), p2.getIsEnabledMessage(), this.ToggleMessageCompanion, this.IsEnabledMessage);
                    ViewGroup viewGroup = p0;
                    OneShotPreDrawListener.ColorUtils(viewGroup, new Runnable() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            DefaultSpecialEffectsController.TransitionEffect.IsEnabledMessage(operation, operation2, this);
                        }
                    });
                    this.Messages_gKt.addAll(this.IsEnabledMessage.values());
                    if (!this.FlutterError.isEmpty()) {
                        String str = this.FlutterError.get(0);
                        Intrinsics.checkNotNullExpressionValue(str, "");
                        view2 = this.IsEnabledMessage.get(str);
                        this.WakelockPlusApiCompanioncodec2.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda0, view2);
                    }
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.addAll(this.WakelockPlusApi.values());
                    if (!this.IsEnabledMessageCompanion.isEmpty()) {
                        String str2 = this.IsEnabledMessageCompanion.get(0);
                        Intrinsics.checkNotNullExpressionValue(str2, "");
                        final View view3 = this.WakelockPlusApi.get(str2);
                        if (view3 != null) {
                            final FragmentTransitionImpl fragmentTransitionImpl = this.WakelockPlusApiCompanioncodec2;
                            OneShotPreDrawListener.ColorUtils(viewGroup, new Runnable() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda4
                                @Override // java.lang.Runnable
                                public final void run() {
                                    DefaultSpecialEffectsController.TransitionEffect.FlutterError(fragmentTransitionImpl, view3, rect);
                                }
                            });
                            z = true;
                        }
                    }
                    this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0, view, this.Messages_gKt);
                    FragmentTransitionImpl fragmentTransitionImpl2 = this.WakelockPlusApiCompanioncodec2;
                    Object obj = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    fragmentTransitionImpl2.ColorUtils(obj, null, null, null, null, obj, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator<TransitionInfo> it3 = this.WakelockPlusApiCodec.iterator();
            Object objFlutterError = null;
            Object objFlutterError2 = null;
            while (it3.hasNext()) {
                TransitionInfo next = it3.next();
                SpecialEffectsController.Operation colorUtilsCompanion = next.getColorUtilsCompanion();
                Object objFlutterError3 = this.WakelockPlusApiCompanioncodec2.FlutterError(next.getColorUtils());
                if (objFlutterError3 != null) {
                    final ArrayList<View> arrayList2 = new ArrayList<>();
                    it = it3;
                    View view4 = colorUtilsCompanion.getIsEnabledMessage().mView;
                    Intrinsics.checkNotNullExpressionValue(view4, "");
                    FlutterError(arrayList2, view4);
                    if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 != null && (colorUtilsCompanion == operation2 || colorUtilsCompanion == operation)) {
                        if (colorUtilsCompanion == operation2) {
                            arrayList2.removeAll(CollectionsKt.toSet(this.Messages_gKt));
                        } else {
                            arrayList2.removeAll(CollectionsKt.toSet(this.WakelockPlusApiCompanionExternalSyntheticLambda1));
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        this.WakelockPlusApiCompanioncodec2.FlutterError(objFlutterError3, view);
                    } else {
                        this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(objFlutterError3, arrayList2);
                        this.WakelockPlusApiCompanioncodec2.ColorUtils(objFlutterError3, objFlutterError3, arrayList2, null, null, null, null);
                        if (colorUtilsCompanion.ColorUtils == SpecialEffectsController.Operation.State.GONE) {
                            colorUtilsCompanion.ToggleMessage = false;
                            ArrayList<View> arrayList3 = new ArrayList<>(arrayList2);
                            arrayList3.remove(colorUtilsCompanion.getIsEnabledMessage().mView);
                            this.WakelockPlusApiCompanioncodec2.IsEnabledMessage(objFlutterError3, colorUtilsCompanion.getIsEnabledMessage().mView, arrayList3);
                            OneShotPreDrawListener.ColorUtils(p0, new Runnable() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$$ExternalSyntheticLambda5
                                @Override // java.lang.Runnable
                                public final void run() {
                                    DefaultSpecialEffectsController.TransitionEffect.IsEnabledMessage(arrayList2);
                                }
                            });
                        }
                    }
                    if (colorUtilsCompanion.ColorUtils == SpecialEffectsController.Operation.State.VISIBLE) {
                        arrayList.addAll(arrayList2);
                        if (z) {
                            this.WakelockPlusApiCompanioncodec2.FlutterError(objFlutterError3, rect);
                        }
                        if (FragmentManager.FlutterError(2)) {
                            Iterator<View> it4 = arrayList2.iterator();
                            while (it4.hasNext()) {
                                Intrinsics.checkNotNullExpressionValue(it4.next(), "");
                            }
                        }
                    } else {
                        this.WakelockPlusApiCompanioncodec2.IsEnabledMessage(objFlutterError3, view2);
                        if (FragmentManager.FlutterError(2)) {
                            Iterator<View> it5 = arrayList2.iterator();
                            while (it5.hasNext()) {
                                Intrinsics.checkNotNullExpressionValue(it5.next(), "");
                            }
                        }
                    }
                    if (next.getIsEnabledMessage()) {
                        objFlutterError = this.WakelockPlusApiCompanioncodec2.FlutterError(objFlutterError, objFlutterError3, null);
                    } else {
                        objFlutterError2 = this.WakelockPlusApiCompanioncodec2.FlutterError(objFlutterError2, objFlutterError3, null);
                    }
                } else {
                    it = it3;
                }
                operation = p1;
                operation2 = p2;
                it3 = it;
            }
            Object objColorUtils = this.WakelockPlusApiCompanioncodec2.ColorUtils(objFlutterError, objFlutterError2, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
            FragmentManager.FlutterError(2);
            return new Pair<>(arrayList, objColorUtils);
        }

        private final void IsEnabledMessage(ArrayList<View> p0, ViewGroup p1, Function0<Unit> p2) {
            ArrayList<View> arrayList = p0;
            FragmentTransition.FlutterError(arrayList, 4);
            ArrayList<String> arrayListFlutterError = this.WakelockPlusApiCompanioncodec2.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            if (FragmentManager.FlutterError(2)) {
                for (View view : this.Messages_gKt) {
                    Intrinsics.checkNotNullExpressionValue(view, "");
                    ViewCompat.ICustomTabsCallback_Parcel(view);
                }
                for (View view2 : this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                    Intrinsics.checkNotNullExpressionValue(view2, "");
                    ViewCompat.ICustomTabsCallback_Parcel(view2);
                }
            }
            p2.invoke();
            this.WakelockPlusApiCompanioncodec2.IsEnabledMessage(p1, this.Messages_gKt, this.WakelockPlusApiCompanionExternalSyntheticLambda1, arrayListFlutterError, this.ArtificialStackFrames);
            FragmentTransition.FlutterError(arrayList, 0);
            this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.Messages_gKt, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public final void IsEnabledMessage(ViewGroup p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ICustomTabsCallbackDefault.FlutterError();
        }

        private final void FlutterError(ArrayList<View> p0, View p1) {
            if (p1 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) p1;
                if (ViewGroupCompat.ColorUtilsCompanion(viewGroup)) {
                    if (p0.contains(p1)) {
                        return;
                    }
                    p0.add(p1);
                    return;
                }
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        Intrinsics.checkNotNullExpressionValue(childAt, "");
                        FlutterError(p0, childAt);
                    }
                }
                return;
            }
            if (p0.contains(p1)) {
                return;
            }
            p0.add(p1);
        }

        public static /* synthetic */ void IsEnabledMessageCompanion(Ref.ObjectRef objectRef) {
            Intrinsics.checkNotNullParameter(objectRef, "");
            Function0 function0 = (Function0) objectRef.element;
            if (function0 != null) {
                function0.invoke();
            }
        }

        public static /* synthetic */ void FlutterError(FragmentTransitionImpl fragmentTransitionImpl, View view, Rect rect) {
            Intrinsics.checkNotNullParameter(fragmentTransitionImpl, "");
            Intrinsics.checkNotNullParameter(rect, "");
            fragmentTransitionImpl.ColorUtilsCompanion(view, rect);
        }

        public static /* synthetic */ void IsEnabledMessage(SpecialEffectsController.Operation operation, TransitionEffect transitionEffect) {
            Intrinsics.checkNotNullParameter(operation, "");
            Intrinsics.checkNotNullParameter(transitionEffect, "");
            FragmentManager.FlutterError(2);
            operation.ColorUtilsCompanion(transitionEffect);
        }

        public static /* synthetic */ void IsEnabledMessage(SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2, TransitionEffect transitionEffect) {
            Intrinsics.checkNotNullParameter(transitionEffect, "");
            FragmentTransition.FlutterError(operation.getIsEnabledMessage(), operation2.getIsEnabledMessage(), transitionEffect.ToggleMessageCompanion, transitionEffect.WakelockPlusApi);
        }

        public static /* synthetic */ void IsEnabledMessage(ArrayList arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "");
            FragmentTransition.FlutterError(arrayList, 4);
        }

        public static /* synthetic */ void ColorUtilsCompanion(SpecialEffectsController.Operation operation, TransitionEffect transitionEffect) {
            Intrinsics.checkNotNullParameter(operation, "");
            Intrinsics.checkNotNullParameter(transitionEffect, "");
            FragmentManager.FlutterError(2);
            operation.ColorUtilsCompanion(transitionEffect);
        }

        public final List<TransitionInfo> ColorUtils() {
            return this.WakelockPlusApiCodec;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final FragmentTransitionImpl getWakelockPlusApiCompanioncodec2() {
            return this.WakelockPlusApiCompanioncodec2;
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final SpecialEffectsController.Operation getWakelockPlusApiCompanion() {
            return this.WakelockPlusApiCompanion;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final SpecialEffectsController.Operation getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$Api24Impl;", "", "<init>", "()V", "Landroid/animation/AnimatorSet;", "p0", "", "ColorUtils", "(Landroid/animation/AnimatorSet;)J"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Api24Impl {
        public static final Api24Impl INSTANCE = new Api24Impl();

        private Api24Impl() {
        }

        public final long ColorUtils(AnimatorSet p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return p0.getTotalDuration();
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$Api26Impl;", "", "<init>", "()V", "Landroid/animation/AnimatorSet;", "p0", "", "FlutterError", "(Landroid/animation/AnimatorSet;)V", "", "p1", "ColorUtils", "(Landroid/animation/AnimatorSet;J)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Api26Impl {
        public static final Api26Impl INSTANCE = new Api26Impl();

        private Api26Impl() {
        }

        public final void FlutterError(AnimatorSet p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.reverse();
        }

        public final void ColorUtils(AnimatorSet p0, long p1) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.setCurrentPlayTime(p1);
        }
    }

    public static /* synthetic */ void FlutterError(DefaultSpecialEffectsController defaultSpecialEffectsController, SpecialEffectsController.Operation operation) {
        Intrinsics.checkNotNullParameter(defaultSpecialEffectsController, "");
        Intrinsics.checkNotNullParameter(operation, "");
        defaultSpecialEffectsController.ColorUtilsCompanion(operation);
    }
}
