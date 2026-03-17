package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultItemAnimator extends SimpleItemAnimator {
    private static TimeInterpolator WakelockPlusApi;
    private ArrayList<RecyclerView.ViewHolder> ArtificialStackFrames = new ArrayList<>();
    private ArrayList<RecyclerView.ViewHolder> ToggleMessage = new ArrayList<>();
    private ArrayList<MoveInfo> WakelockPlusApiCodec = new ArrayList<>();
    private ArrayList<ChangeInfo> Messages_gKt = new ArrayList<>();
    ArrayList<ArrayList<RecyclerView.ViewHolder>> IsEnabledMessageCompanion = new ArrayList<>();
    ArrayList<ArrayList<MoveInfo>> ToggleMessageCompanion = new ArrayList<>();
    ArrayList<ArrayList<ChangeInfo>> FlutterError = new ArrayList<>();
    ArrayList<RecyclerView.ViewHolder> ColorUtilsCompanion = new ArrayList<>();
    ArrayList<RecyclerView.ViewHolder> IsEnabledMessage = new ArrayList<>();
    ArrayList<RecyclerView.ViewHolder> WakelockPlusApiCompanion = new ArrayList<>();
    ArrayList<RecyclerView.ViewHolder> ColorUtils = new ArrayList<>();

    static class MoveInfo {
        public int ColorUtils;
        public RecyclerView.ViewHolder ColorUtilsCompanion;
        public int FlutterError;
        public int IsEnabledMessage;
        public int IsEnabledMessageCompanion;

        MoveInfo(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
            this.ColorUtilsCompanion = viewHolder;
            this.IsEnabledMessageCompanion = i;
            this.FlutterError = i2;
            this.ColorUtils = i3;
            this.IsEnabledMessage = i4;
        }
    }

    static class ChangeInfo {
        public int ColorUtils;
        public int ColorUtilsCompanion;
        public RecyclerView.ViewHolder FlutterError;
        public int IsEnabledMessage;
        public RecyclerView.ViewHolder IsEnabledMessageCompanion;
        public int WakelockPlusApiCompanion;

        private ChangeInfo(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
            this.IsEnabledMessageCompanion = viewHolder;
            this.FlutterError = viewHolder2;
        }

        ChangeInfo(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
            this(viewHolder, viewHolder2);
            this.ColorUtils = i;
            this.IsEnabledMessage = i2;
            this.ColorUtilsCompanion = i3;
            this.WakelockPlusApiCompanion = i4;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ChangeInfo{oldHolder=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", newHolder=");
            sb.append(this.FlutterError);
            sb.append(", fromX=");
            sb.append(this.ColorUtils);
            sb.append(", fromY=");
            sb.append(this.IsEnabledMessage);
            sb.append(", toX=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(", toY=");
            sb.append(this.WakelockPlusApiCompanion);
            sb.append('}');
            return sb.toString();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void runPendingAnimations() {
        boolean z = !this.ArtificialStackFrames.isEmpty();
        boolean z2 = !this.WakelockPlusApiCodec.isEmpty();
        boolean z3 = !this.Messages_gKt.isEmpty();
        boolean z4 = !this.ToggleMessage.isEmpty();
        if (z || z2 || z4 || z3) {
            for (RecyclerView.ViewHolder viewHolder : this.ArtificialStackFrames) {
                View view = viewHolder.itemView;
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                this.WakelockPlusApiCompanion.add(viewHolder);
                viewPropertyAnimatorAnimate.setDuration(getRemoveDuration()).alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.4
                    final /* synthetic */ RecyclerView.ViewHolder FlutterError;
                    final /* synthetic */ View IsEnabledMessage;
                    final /* synthetic */ ViewPropertyAnimator IsEnabledMessageCompanion;

                    AnonymousClass4(RecyclerView.ViewHolder viewHolder2, ViewPropertyAnimator viewPropertyAnimatorAnimate2, View view2) {
                        viewHolder = viewHolder2;
                        viewPropertyAnimator = viewPropertyAnimatorAnimate2;
                        view = view2;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        DefaultItemAnimator.this.dispatchRemoveStarting(viewHolder);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        viewPropertyAnimator.setListener(null);
                        view.setAlpha(1.0f);
                        DefaultItemAnimator.this.dispatchRemoveFinished(viewHolder);
                        DefaultItemAnimator.this.WakelockPlusApiCompanion.remove(viewHolder);
                        DefaultItemAnimator defaultItemAnimator = DefaultItemAnimator.this;
                        if (defaultItemAnimator.isRunning()) {
                            return;
                        }
                        defaultItemAnimator.dispatchAnimationsFinished();
                    }
                }).start();
            }
            this.ArtificialStackFrames.clear();
            if (z2) {
                ArrayList<MoveInfo> arrayList = new ArrayList<>();
                arrayList.addAll(this.WakelockPlusApiCodec);
                this.ToggleMessageCompanion.add(arrayList);
                this.WakelockPlusApiCodec.clear();
                AnonymousClass1 anonymousClass1 = new Runnable() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.1
                    final /* synthetic */ ArrayList IsEnabledMessageCompanion;

                    AnonymousClass1(ArrayList arrayList2) {
                        arrayList = arrayList2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        for (MoveInfo moveInfo : arrayList) {
                            DefaultItemAnimator defaultItemAnimator = DefaultItemAnimator.this;
                            RecyclerView.ViewHolder viewHolder2 = moveInfo.ColorUtilsCompanion;
                            int i = moveInfo.IsEnabledMessageCompanion;
                            int i2 = moveInfo.FlutterError;
                            int i3 = moveInfo.ColorUtils;
                            int i4 = moveInfo.IsEnabledMessage;
                            View view2 = viewHolder2.itemView;
                            int i5 = i3 - i;
                            int i6 = i4 - i2;
                            if (i5 != 0) {
                                view2.animate().translationX(0.0f);
                            }
                            if (i6 != 0) {
                                view2.animate().translationY(0.0f);
                            }
                            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view2.animate();
                            defaultItemAnimator.IsEnabledMessage.add(viewHolder2);
                            viewPropertyAnimatorAnimate2.setDuration(defaultItemAnimator.getMoveDuration()).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.6
                                final /* synthetic */ ViewPropertyAnimator ColorUtils;
                                final /* synthetic */ RecyclerView.ViewHolder ColorUtilsCompanion;
                                final /* synthetic */ int IsEnabledMessage;
                                final /* synthetic */ int IsEnabledMessageCompanion;
                                final /* synthetic */ View ToggleMessage;

                                AnonymousClass6(RecyclerView.ViewHolder viewHolder22, int i52, View view22, int i62, ViewPropertyAnimator viewPropertyAnimatorAnimate22) {
                                    viewHolder = viewHolder22;
                                    i = i52;
                                    view = view22;
                                    i = i62;
                                    viewPropertyAnimator = viewPropertyAnimatorAnimate22;
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public void onAnimationStart(Animator animator) {
                                    DefaultItemAnimator.this.dispatchMoveStarting(viewHolder);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public void onAnimationCancel(Animator animator) {
                                    if (i != 0) {
                                        view.setTranslationX(0.0f);
                                    }
                                    if (i != 0) {
                                        view.setTranslationY(0.0f);
                                    }
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public void onAnimationEnd(Animator animator) {
                                    viewPropertyAnimator.setListener(null);
                                    DefaultItemAnimator.this.dispatchMoveFinished(viewHolder);
                                    DefaultItemAnimator.this.IsEnabledMessage.remove(viewHolder);
                                    DefaultItemAnimator defaultItemAnimator2 = DefaultItemAnimator.this;
                                    if (defaultItemAnimator2.isRunning()) {
                                        return;
                                    }
                                    defaultItemAnimator2.dispatchAnimationsFinished();
                                }
                            }).start();
                        }
                        arrayList.clear();
                        DefaultItemAnimator.this.ToggleMessageCompanion.remove(arrayList);
                    }
                };
                if (z) {
                    ViewCompat.IsEnabledMessage(arrayList2.get(0).ColorUtilsCompanion.itemView, anonymousClass1, getRemoveDuration());
                } else {
                    anonymousClass1.run();
                }
            }
            if (z3) {
                ArrayList<ChangeInfo> arrayList2 = new ArrayList<>();
                arrayList2.addAll(this.Messages_gKt);
                this.FlutterError.add(arrayList2);
                this.Messages_gKt.clear();
                AnonymousClass2 anonymousClass2 = new Runnable() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.2
                    final /* synthetic */ ArrayList IsEnabledMessage;

                    AnonymousClass2(ArrayList arrayList22) {
                        arrayList = arrayList22;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        for (ChangeInfo changeInfo : arrayList) {
                            DefaultItemAnimator defaultItemAnimator = DefaultItemAnimator.this;
                            RecyclerView.ViewHolder viewHolder2 = changeInfo.IsEnabledMessageCompanion;
                            View view2 = viewHolder2 == null ? null : viewHolder2.itemView;
                            RecyclerView.ViewHolder viewHolder3 = changeInfo.FlutterError;
                            View view3 = viewHolder3 != null ? viewHolder3.itemView : null;
                            if (view2 != null) {
                                ViewPropertyAnimator duration = view2.animate().setDuration(defaultItemAnimator.getChangeDuration());
                                defaultItemAnimator.ColorUtils.add(changeInfo.IsEnabledMessageCompanion);
                                duration.translationX(changeInfo.ColorUtilsCompanion - changeInfo.ColorUtils);
                                duration.translationY(changeInfo.WakelockPlusApiCompanion - changeInfo.IsEnabledMessage);
                                duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                                    final /* synthetic */ ChangeInfo FlutterError;
                                    final /* synthetic */ View IsEnabledMessage;
                                    final /* synthetic */ ViewPropertyAnimator IsEnabledMessageCompanion;

                                    AnonymousClass7(ChangeInfo changeInfo2, ViewPropertyAnimator duration2, View view22) {
                                        changeInfo = changeInfo2;
                                        viewPropertyAnimator = duration2;
                                        view = view22;
                                    }

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public void onAnimationStart(Animator animator) {
                                        DefaultItemAnimator.this.dispatchChangeStarting(changeInfo.IsEnabledMessageCompanion, true);
                                    }

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public void onAnimationEnd(Animator animator) {
                                        viewPropertyAnimator.setListener(null);
                                        view.setAlpha(1.0f);
                                        view.setTranslationX(0.0f);
                                        view.setTranslationY(0.0f);
                                        DefaultItemAnimator.this.dispatchChangeFinished(changeInfo.IsEnabledMessageCompanion, true);
                                        DefaultItemAnimator.this.ColorUtils.remove(changeInfo.IsEnabledMessageCompanion);
                                        DefaultItemAnimator defaultItemAnimator2 = DefaultItemAnimator.this;
                                        if (defaultItemAnimator2.isRunning()) {
                                            return;
                                        }
                                        defaultItemAnimator2.dispatchAnimationsFinished();
                                    }
                                }).start();
                            }
                            if (view3 != null) {
                                ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view3.animate();
                                defaultItemAnimator.ColorUtils.add(changeInfo2.FlutterError);
                                viewPropertyAnimatorAnimate2.translationX(0.0f).translationY(0.0f).setDuration(defaultItemAnimator.getChangeDuration()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.8
                                    final /* synthetic */ ViewPropertyAnimator ColorUtils;
                                    final /* synthetic */ View ColorUtilsCompanion;
                                    final /* synthetic */ ChangeInfo IsEnabledMessage;

                                    AnonymousClass8(ChangeInfo changeInfo2, ViewPropertyAnimator viewPropertyAnimatorAnimate22, View view32) {
                                        changeInfo = changeInfo2;
                                        viewPropertyAnimator = viewPropertyAnimatorAnimate22;
                                        view = view32;
                                    }

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public void onAnimationStart(Animator animator) {
                                        DefaultItemAnimator.this.dispatchChangeStarting(changeInfo.FlutterError, false);
                                    }

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public void onAnimationEnd(Animator animator) {
                                        viewPropertyAnimator.setListener(null);
                                        view.setAlpha(1.0f);
                                        view.setTranslationX(0.0f);
                                        view.setTranslationY(0.0f);
                                        DefaultItemAnimator.this.dispatchChangeFinished(changeInfo.FlutterError, false);
                                        DefaultItemAnimator.this.ColorUtils.remove(changeInfo.FlutterError);
                                        DefaultItemAnimator defaultItemAnimator2 = DefaultItemAnimator.this;
                                        if (defaultItemAnimator2.isRunning()) {
                                            return;
                                        }
                                        defaultItemAnimator2.dispatchAnimationsFinished();
                                    }
                                }).start();
                            }
                        }
                        arrayList.clear();
                        DefaultItemAnimator.this.FlutterError.remove(arrayList);
                    }
                };
                if (z) {
                    ViewCompat.IsEnabledMessage(arrayList22.get(0).IsEnabledMessageCompanion.itemView, anonymousClass2, getRemoveDuration());
                } else {
                    anonymousClass2.run();
                }
            }
            if (z4) {
                ArrayList<RecyclerView.ViewHolder> arrayList3 = new ArrayList<>();
                arrayList3.addAll(this.ToggleMessage);
                this.IsEnabledMessageCompanion.add(arrayList3);
                this.ToggleMessage.clear();
                AnonymousClass3 anonymousClass3 = new Runnable() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.3
                    final /* synthetic */ ArrayList IsEnabledMessage;

                    AnonymousClass3(ArrayList arrayList32) {
                        arrayList = arrayList32;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        for (RecyclerView.ViewHolder viewHolder2 : arrayList) {
                            DefaultItemAnimator defaultItemAnimator = DefaultItemAnimator.this;
                            View view2 = viewHolder2.itemView;
                            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view2.animate();
                            defaultItemAnimator.ColorUtilsCompanion.add(viewHolder2);
                            viewPropertyAnimatorAnimate2.alpha(1.0f).setDuration(defaultItemAnimator.getAddDuration()).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.5
                                final /* synthetic */ ViewPropertyAnimator ColorUtils;
                                final /* synthetic */ View FlutterError;
                                final /* synthetic */ RecyclerView.ViewHolder IsEnabledMessageCompanion;

                                AnonymousClass5(RecyclerView.ViewHolder viewHolder22, View view22, ViewPropertyAnimator viewPropertyAnimatorAnimate22) {
                                    viewHolder = viewHolder22;
                                    view = view22;
                                    viewPropertyAnimator = viewPropertyAnimatorAnimate22;
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public void onAnimationStart(Animator animator) {
                                    DefaultItemAnimator.this.dispatchAddStarting(viewHolder);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public void onAnimationCancel(Animator animator) {
                                    view.setAlpha(1.0f);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public void onAnimationEnd(Animator animator) {
                                    viewPropertyAnimator.setListener(null);
                                    DefaultItemAnimator.this.dispatchAddFinished(viewHolder);
                                    DefaultItemAnimator.this.ColorUtilsCompanion.remove(viewHolder);
                                    DefaultItemAnimator defaultItemAnimator2 = DefaultItemAnimator.this;
                                    if (defaultItemAnimator2.isRunning()) {
                                        return;
                                    }
                                    defaultItemAnimator2.dispatchAnimationsFinished();
                                }
                            }).start();
                        }
                        arrayList.clear();
                        DefaultItemAnimator.this.IsEnabledMessageCompanion.remove(arrayList);
                    }
                };
                if (z || z2 || z3) {
                    ViewCompat.IsEnabledMessage(arrayList32.get(0).itemView, anonymousClass3, (z ? getRemoveDuration() : 0L) + Math.max(z2 ? getMoveDuration() : 0L, z3 ? getChangeDuration() : 0L));
                } else {
                    anonymousClass3.run();
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.DefaultItemAnimator$1 */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ ArrayList IsEnabledMessageCompanion;

        AnonymousClass1(ArrayList arrayList2) {
            arrayList = arrayList2;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (MoveInfo moveInfo : arrayList) {
                DefaultItemAnimator defaultItemAnimator = DefaultItemAnimator.this;
                RecyclerView.ViewHolder viewHolder22 = moveInfo.ColorUtilsCompanion;
                int i = moveInfo.IsEnabledMessageCompanion;
                int i2 = moveInfo.FlutterError;
                int i3 = moveInfo.ColorUtils;
                int i4 = moveInfo.IsEnabledMessage;
                View view22 = viewHolder22.itemView;
                int i52 = i3 - i;
                int i62 = i4 - i2;
                if (i52 != 0) {
                    view22.animate().translationX(0.0f);
                }
                if (i62 != 0) {
                    view22.animate().translationY(0.0f);
                }
                ViewPropertyAnimator viewPropertyAnimatorAnimate22 = view22.animate();
                defaultItemAnimator.IsEnabledMessage.add(viewHolder22);
                viewPropertyAnimatorAnimate22.setDuration(defaultItemAnimator.getMoveDuration()).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.6
                    final /* synthetic */ ViewPropertyAnimator ColorUtils;
                    final /* synthetic */ RecyclerView.ViewHolder ColorUtilsCompanion;
                    final /* synthetic */ int IsEnabledMessage;
                    final /* synthetic */ int IsEnabledMessageCompanion;
                    final /* synthetic */ View ToggleMessage;

                    AnonymousClass6(RecyclerView.ViewHolder viewHolder222, int i522, View view222, int i622, ViewPropertyAnimator viewPropertyAnimatorAnimate222) {
                        viewHolder = viewHolder222;
                        i = i522;
                        view = view222;
                        i = i622;
                        viewPropertyAnimator = viewPropertyAnimatorAnimate222;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        DefaultItemAnimator.this.dispatchMoveStarting(viewHolder);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                        if (i != 0) {
                            view.setTranslationX(0.0f);
                        }
                        if (i != 0) {
                            view.setTranslationY(0.0f);
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        viewPropertyAnimator.setListener(null);
                        DefaultItemAnimator.this.dispatchMoveFinished(viewHolder);
                        DefaultItemAnimator.this.IsEnabledMessage.remove(viewHolder);
                        DefaultItemAnimator defaultItemAnimator2 = DefaultItemAnimator.this;
                        if (defaultItemAnimator2.isRunning()) {
                            return;
                        }
                        defaultItemAnimator2.dispatchAnimationsFinished();
                    }
                }).start();
            }
            arrayList.clear();
            DefaultItemAnimator.this.ToggleMessageCompanion.remove(arrayList);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.DefaultItemAnimator$2 */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ ArrayList IsEnabledMessage;

        AnonymousClass2(ArrayList arrayList22) {
            arrayList = arrayList22;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (ChangeInfo changeInfo2 : arrayList) {
                DefaultItemAnimator defaultItemAnimator = DefaultItemAnimator.this;
                RecyclerView.ViewHolder viewHolder2 = changeInfo2.IsEnabledMessageCompanion;
                View view22 = viewHolder2 == null ? null : viewHolder2.itemView;
                RecyclerView.ViewHolder viewHolder3 = changeInfo2.FlutterError;
                View view32 = viewHolder3 != null ? viewHolder3.itemView : null;
                if (view22 != null) {
                    ViewPropertyAnimator duration2 = view22.animate().setDuration(defaultItemAnimator.getChangeDuration());
                    defaultItemAnimator.ColorUtils.add(changeInfo2.IsEnabledMessageCompanion);
                    duration2.translationX(changeInfo2.ColorUtilsCompanion - changeInfo2.ColorUtils);
                    duration2.translationY(changeInfo2.WakelockPlusApiCompanion - changeInfo2.IsEnabledMessage);
                    duration2.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.7
                        final /* synthetic */ ChangeInfo FlutterError;
                        final /* synthetic */ View IsEnabledMessage;
                        final /* synthetic */ ViewPropertyAnimator IsEnabledMessageCompanion;

                        AnonymousClass7(ChangeInfo changeInfo22, ViewPropertyAnimator duration22, View view222) {
                            changeInfo = changeInfo22;
                            viewPropertyAnimator = duration22;
                            view = view222;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationStart(Animator animator) {
                            DefaultItemAnimator.this.dispatchChangeStarting(changeInfo.IsEnabledMessageCompanion, true);
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            viewPropertyAnimator.setListener(null);
                            view.setAlpha(1.0f);
                            view.setTranslationX(0.0f);
                            view.setTranslationY(0.0f);
                            DefaultItemAnimator.this.dispatchChangeFinished(changeInfo.IsEnabledMessageCompanion, true);
                            DefaultItemAnimator.this.ColorUtils.remove(changeInfo.IsEnabledMessageCompanion);
                            DefaultItemAnimator defaultItemAnimator2 = DefaultItemAnimator.this;
                            if (defaultItemAnimator2.isRunning()) {
                                return;
                            }
                            defaultItemAnimator2.dispatchAnimationsFinished();
                        }
                    }).start();
                }
                if (view32 != null) {
                    ViewPropertyAnimator viewPropertyAnimatorAnimate22 = view32.animate();
                    defaultItemAnimator.ColorUtils.add(changeInfo22.FlutterError);
                    viewPropertyAnimatorAnimate22.translationX(0.0f).translationY(0.0f).setDuration(defaultItemAnimator.getChangeDuration()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.8
                        final /* synthetic */ ViewPropertyAnimator ColorUtils;
                        final /* synthetic */ View ColorUtilsCompanion;
                        final /* synthetic */ ChangeInfo IsEnabledMessage;

                        AnonymousClass8(ChangeInfo changeInfo22, ViewPropertyAnimator viewPropertyAnimatorAnimate222, View view322) {
                            changeInfo = changeInfo22;
                            viewPropertyAnimator = viewPropertyAnimatorAnimate222;
                            view = view322;
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationStart(Animator animator) {
                            DefaultItemAnimator.this.dispatchChangeStarting(changeInfo.FlutterError, false);
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            viewPropertyAnimator.setListener(null);
                            view.setAlpha(1.0f);
                            view.setTranslationX(0.0f);
                            view.setTranslationY(0.0f);
                            DefaultItemAnimator.this.dispatchChangeFinished(changeInfo.FlutterError, false);
                            DefaultItemAnimator.this.ColorUtils.remove(changeInfo.FlutterError);
                            DefaultItemAnimator defaultItemAnimator2 = DefaultItemAnimator.this;
                            if (defaultItemAnimator2.isRunning()) {
                                return;
                            }
                            defaultItemAnimator2.dispatchAnimationsFinished();
                        }
                    }).start();
                }
            }
            arrayList.clear();
            DefaultItemAnimator.this.FlutterError.remove(arrayList);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.DefaultItemAnimator$3 */
    class AnonymousClass3 implements Runnable {
        final /* synthetic */ ArrayList IsEnabledMessage;

        AnonymousClass3(ArrayList arrayList32) {
            arrayList = arrayList32;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (RecyclerView.ViewHolder viewHolder22 : arrayList) {
                DefaultItemAnimator defaultItemAnimator = DefaultItemAnimator.this;
                View view22 = viewHolder22.itemView;
                ViewPropertyAnimator viewPropertyAnimatorAnimate22 = view22.animate();
                defaultItemAnimator.ColorUtilsCompanion.add(viewHolder22);
                viewPropertyAnimatorAnimate22.alpha(1.0f).setDuration(defaultItemAnimator.getAddDuration()).setListener(new AnimatorListenerAdapter() { // from class: androidx.recyclerview.widget.DefaultItemAnimator.5
                    final /* synthetic */ ViewPropertyAnimator ColorUtils;
                    final /* synthetic */ View FlutterError;
                    final /* synthetic */ RecyclerView.ViewHolder IsEnabledMessageCompanion;

                    AnonymousClass5(RecyclerView.ViewHolder viewHolder222, View view222, ViewPropertyAnimator viewPropertyAnimatorAnimate222) {
                        viewHolder = viewHolder222;
                        view = view222;
                        viewPropertyAnimator = viewPropertyAnimatorAnimate222;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        DefaultItemAnimator.this.dispatchAddStarting(viewHolder);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                        view.setAlpha(1.0f);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        viewPropertyAnimator.setListener(null);
                        DefaultItemAnimator.this.dispatchAddFinished(viewHolder);
                        DefaultItemAnimator.this.ColorUtilsCompanion.remove(viewHolder);
                        DefaultItemAnimator defaultItemAnimator2 = DefaultItemAnimator.this;
                        if (defaultItemAnimator2.isRunning()) {
                            return;
                        }
                        defaultItemAnimator2.dispatchAnimationsFinished();
                    }
                }).start();
            }
            arrayList.clear();
            DefaultItemAnimator.this.IsEnabledMessageCompanion.remove(arrayList);
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        ColorUtils(viewHolder);
        this.ArtificialStackFrames.add(viewHolder);
        return true;
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.DefaultItemAnimator$4 */
    class AnonymousClass4 extends AnimatorListenerAdapter {
        final /* synthetic */ RecyclerView.ViewHolder FlutterError;
        final /* synthetic */ View IsEnabledMessage;
        final /* synthetic */ ViewPropertyAnimator IsEnabledMessageCompanion;

        AnonymousClass4(RecyclerView.ViewHolder viewHolder2, ViewPropertyAnimator viewPropertyAnimatorAnimate2, View view2) {
            viewHolder = viewHolder2;
            viewPropertyAnimator = viewPropertyAnimatorAnimate2;
            view = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            DefaultItemAnimator.this.dispatchRemoveStarting(viewHolder);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            viewPropertyAnimator.setListener(null);
            view.setAlpha(1.0f);
            DefaultItemAnimator.this.dispatchRemoveFinished(viewHolder);
            DefaultItemAnimator.this.WakelockPlusApiCompanion.remove(viewHolder);
            DefaultItemAnimator defaultItemAnimator = DefaultItemAnimator.this;
            if (defaultItemAnimator.isRunning()) {
                return;
            }
            defaultItemAnimator.dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        ColorUtils(viewHolder);
        viewHolder.itemView.setAlpha(0.0f);
        this.ToggleMessage.add(viewHolder);
        return true;
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.DefaultItemAnimator$5 */
    class AnonymousClass5 extends AnimatorListenerAdapter {
        final /* synthetic */ ViewPropertyAnimator ColorUtils;
        final /* synthetic */ View FlutterError;
        final /* synthetic */ RecyclerView.ViewHolder IsEnabledMessageCompanion;

        AnonymousClass5(RecyclerView.ViewHolder viewHolder222, View view222, ViewPropertyAnimator viewPropertyAnimatorAnimate222) {
            viewHolder = viewHolder222;
            view = view222;
            viewPropertyAnimator = viewPropertyAnimatorAnimate222;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            DefaultItemAnimator.this.dispatchAddStarting(viewHolder);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            view.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            viewPropertyAnimator.setListener(null);
            DefaultItemAnimator.this.dispatchAddFinished(viewHolder);
            DefaultItemAnimator.this.ColorUtilsCompanion.remove(viewHolder);
            DefaultItemAnimator defaultItemAnimator2 = DefaultItemAnimator.this;
            if (defaultItemAnimator2.isRunning()) {
                return;
            }
            defaultItemAnimator2.dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateMove(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        View view = viewHolder.itemView;
        int translationX = i + ((int) viewHolder.itemView.getTranslationX());
        int translationY = i2 + ((int) viewHolder.itemView.getTranslationY());
        ColorUtils(viewHolder);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            dispatchMoveFinished(viewHolder);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.WakelockPlusApiCodec.add(new MoveInfo(viewHolder, translationX, translationY, i3, i4));
        return true;
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.DefaultItemAnimator$6 */
    class AnonymousClass6 extends AnimatorListenerAdapter {
        final /* synthetic */ ViewPropertyAnimator ColorUtils;
        final /* synthetic */ RecyclerView.ViewHolder ColorUtilsCompanion;
        final /* synthetic */ int IsEnabledMessage;
        final /* synthetic */ int IsEnabledMessageCompanion;
        final /* synthetic */ View ToggleMessage;

        AnonymousClass6(RecyclerView.ViewHolder viewHolder222, int i522, View view222, int i622, ViewPropertyAnimator viewPropertyAnimatorAnimate222) {
            viewHolder = viewHolder222;
            i = i522;
            view = view222;
            i = i622;
            viewPropertyAnimator = viewPropertyAnimatorAnimate222;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            DefaultItemAnimator.this.dispatchMoveStarting(viewHolder);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (i != 0) {
                view.setTranslationX(0.0f);
            }
            if (i != 0) {
                view.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            viewPropertyAnimator.setListener(null);
            DefaultItemAnimator.this.dispatchMoveFinished(viewHolder);
            DefaultItemAnimator.this.IsEnabledMessage.remove(viewHolder);
            DefaultItemAnimator defaultItemAnimator2 = DefaultItemAnimator.this;
            if (defaultItemAnimator2.isRunning()) {
                return;
            }
            defaultItemAnimator2.dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        if (viewHolder == viewHolder2) {
            return animateMove(viewHolder, i, i2, i3, i4);
        }
        float translationX = viewHolder.itemView.getTranslationX();
        float translationY = viewHolder.itemView.getTranslationY();
        float alpha = viewHolder.itemView.getAlpha();
        ColorUtils(viewHolder);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        viewHolder.itemView.setTranslationX(translationX);
        viewHolder.itemView.setTranslationY(translationY);
        viewHolder.itemView.setAlpha(alpha);
        if (viewHolder2 != null) {
            ColorUtils(viewHolder2);
            viewHolder2.itemView.setTranslationX(-i5);
            viewHolder2.itemView.setTranslationY(-i6);
            viewHolder2.itemView.setAlpha(0.0f);
        }
        this.Messages_gKt.add(new ChangeInfo(viewHolder, viewHolder2, i, i2, i3, i4));
        return true;
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.DefaultItemAnimator$7 */
    class AnonymousClass7 extends AnimatorListenerAdapter {
        final /* synthetic */ ChangeInfo FlutterError;
        final /* synthetic */ View IsEnabledMessage;
        final /* synthetic */ ViewPropertyAnimator IsEnabledMessageCompanion;

        AnonymousClass7(ChangeInfo changeInfo22, ViewPropertyAnimator duration22, View view222) {
            changeInfo = changeInfo22;
            viewPropertyAnimator = duration22;
            view = view222;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            DefaultItemAnimator.this.dispatchChangeStarting(changeInfo.IsEnabledMessageCompanion, true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            viewPropertyAnimator.setListener(null);
            view.setAlpha(1.0f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            DefaultItemAnimator.this.dispatchChangeFinished(changeInfo.IsEnabledMessageCompanion, true);
            DefaultItemAnimator.this.ColorUtils.remove(changeInfo.IsEnabledMessageCompanion);
            DefaultItemAnimator defaultItemAnimator2 = DefaultItemAnimator.this;
            if (defaultItemAnimator2.isRunning()) {
                return;
            }
            defaultItemAnimator2.dispatchAnimationsFinished();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.DefaultItemAnimator$8 */
    class AnonymousClass8 extends AnimatorListenerAdapter {
        final /* synthetic */ ViewPropertyAnimator ColorUtils;
        final /* synthetic */ View ColorUtilsCompanion;
        final /* synthetic */ ChangeInfo IsEnabledMessage;

        AnonymousClass8(ChangeInfo changeInfo22, ViewPropertyAnimator viewPropertyAnimatorAnimate222, View view322) {
            changeInfo = changeInfo22;
            viewPropertyAnimator = viewPropertyAnimatorAnimate222;
            view = view322;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            DefaultItemAnimator.this.dispatchChangeStarting(changeInfo.FlutterError, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            viewPropertyAnimator.setListener(null);
            view.setAlpha(1.0f);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            DefaultItemAnimator.this.dispatchChangeFinished(changeInfo.FlutterError, false);
            DefaultItemAnimator.this.ColorUtils.remove(changeInfo.FlutterError);
            DefaultItemAnimator defaultItemAnimator2 = DefaultItemAnimator.this;
            if (defaultItemAnimator2.isRunning()) {
                return;
            }
            defaultItemAnimator2.dispatchAnimationsFinished();
        }
    }

    private void IsEnabledMessage(List<ChangeInfo> list, RecyclerView.ViewHolder viewHolder) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ChangeInfo changeInfo = list.get(size);
            if (IsEnabledMessage(changeInfo, viewHolder) && changeInfo.IsEnabledMessageCompanion == null && changeInfo.FlutterError == null) {
                list.remove(changeInfo);
            }
        }
    }

    private void ColorUtils(ChangeInfo changeInfo) {
        if (changeInfo.IsEnabledMessageCompanion != null) {
            IsEnabledMessage(changeInfo, changeInfo.IsEnabledMessageCompanion);
        }
        if (changeInfo.FlutterError != null) {
            IsEnabledMessage(changeInfo, changeInfo.FlutterError);
        }
    }

    private boolean IsEnabledMessage(ChangeInfo changeInfo, RecyclerView.ViewHolder viewHolder) {
        boolean z = false;
        if (changeInfo.FlutterError == viewHolder) {
            changeInfo.FlutterError = null;
        } else {
            if (changeInfo.IsEnabledMessageCompanion != viewHolder) {
                return false;
            }
            changeInfo.IsEnabledMessageCompanion = null;
            z = true;
        }
        viewHolder.itemView.setAlpha(1.0f);
        viewHolder.itemView.setTranslationX(0.0f);
        viewHolder.itemView.setTranslationY(0.0f);
        dispatchChangeFinished(viewHolder, z);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void endAnimation(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        view.animate().cancel();
        int size = this.WakelockPlusApiCodec.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.WakelockPlusApiCodec.get(size).ColorUtilsCompanion == viewHolder) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                dispatchMoveFinished(viewHolder);
                this.WakelockPlusApiCodec.remove(size);
            }
        }
        IsEnabledMessage(this.Messages_gKt, viewHolder);
        if (this.ArtificialStackFrames.remove(viewHolder)) {
            view.setAlpha(1.0f);
            dispatchRemoveFinished(viewHolder);
        }
        if (this.ToggleMessage.remove(viewHolder)) {
            view.setAlpha(1.0f);
            dispatchAddFinished(viewHolder);
        }
        for (int size2 = this.FlutterError.size() - 1; size2 >= 0; size2--) {
            ArrayList<ChangeInfo> arrayList = this.FlutterError.get(size2);
            IsEnabledMessage(arrayList, viewHolder);
            if (arrayList.isEmpty()) {
                this.FlutterError.remove(size2);
            }
        }
        for (int size3 = this.ToggleMessageCompanion.size() - 1; size3 >= 0; size3--) {
            ArrayList<MoveInfo> arrayList2 = this.ToggleMessageCompanion.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (arrayList2.get(size4).ColorUtilsCompanion == viewHolder) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    dispatchMoveFinished(viewHolder);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.ToggleMessageCompanion.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.IsEnabledMessageCompanion.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.ViewHolder> arrayList3 = this.IsEnabledMessageCompanion.get(size5);
            if (arrayList3.remove(viewHolder)) {
                view.setAlpha(1.0f);
                dispatchAddFinished(viewHolder);
                if (arrayList3.isEmpty()) {
                    this.IsEnabledMessageCompanion.remove(size5);
                }
            }
        }
        this.WakelockPlusApiCompanion.remove(viewHolder);
        this.ColorUtilsCompanion.remove(viewHolder);
        this.ColorUtils.remove(viewHolder);
        this.IsEnabledMessage.remove(viewHolder);
        if (isRunning()) {
            return;
        }
        dispatchAnimationsFinished();
    }

    private void ColorUtils(RecyclerView.ViewHolder viewHolder) {
        if (WakelockPlusApi == null) {
            WakelockPlusApi = new ValueAnimator().getInterpolator();
        }
        viewHolder.itemView.animate().setInterpolator(WakelockPlusApi);
        endAnimation(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean isRunning() {
        return (this.ToggleMessage.isEmpty() && this.Messages_gKt.isEmpty() && this.WakelockPlusApiCodec.isEmpty() && this.ArtificialStackFrames.isEmpty() && this.IsEnabledMessage.isEmpty() && this.WakelockPlusApiCompanion.isEmpty() && this.ColorUtilsCompanion.isEmpty() && this.ColorUtils.isEmpty() && this.ToggleMessageCompanion.isEmpty() && this.IsEnabledMessageCompanion.isEmpty() && this.FlutterError.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void endAnimations() {
        int size = this.WakelockPlusApiCodec.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            MoveInfo moveInfo = this.WakelockPlusApiCodec.get(size);
            View view = moveInfo.ColorUtilsCompanion.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchMoveFinished(moveInfo.ColorUtilsCompanion);
            this.WakelockPlusApiCodec.remove(size);
        }
        for (int size2 = this.ArtificialStackFrames.size() - 1; size2 >= 0; size2--) {
            dispatchRemoveFinished(this.ArtificialStackFrames.get(size2));
            this.ArtificialStackFrames.remove(size2);
        }
        int size3 = this.ToggleMessage.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.ViewHolder viewHolder = this.ToggleMessage.get(size3);
            viewHolder.itemView.setAlpha(1.0f);
            dispatchAddFinished(viewHolder);
            this.ToggleMessage.remove(size3);
        }
        for (int size4 = this.Messages_gKt.size() - 1; size4 >= 0; size4--) {
            ColorUtils(this.Messages_gKt.get(size4));
        }
        this.Messages_gKt.clear();
        if (isRunning()) {
            for (int size5 = this.ToggleMessageCompanion.size() - 1; size5 >= 0; size5--) {
                ArrayList<MoveInfo> arrayList = this.ToggleMessageCompanion.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    MoveInfo moveInfo2 = arrayList.get(size6);
                    View view2 = moveInfo2.ColorUtilsCompanion.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    dispatchMoveFinished(moveInfo2.ColorUtilsCompanion);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.ToggleMessageCompanion.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.IsEnabledMessageCompanion.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.ViewHolder> arrayList2 = this.IsEnabledMessageCompanion.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.ViewHolder viewHolder2 = arrayList2.get(size8);
                    viewHolder2.itemView.setAlpha(1.0f);
                    dispatchAddFinished(viewHolder2);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.IsEnabledMessageCompanion.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.FlutterError.size() - 1; size9 >= 0; size9--) {
                ArrayList<ChangeInfo> arrayList3 = this.FlutterError.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    ColorUtils(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.FlutterError.remove(arrayList3);
                    }
                }
            }
            ColorUtilsCompanion(this.WakelockPlusApiCompanion);
            ColorUtilsCompanion(this.IsEnabledMessage);
            ColorUtilsCompanion(this.ColorUtilsCompanion);
            ColorUtilsCompanion(this.ColorUtils);
            dispatchAnimationsFinished();
        }
    }

    private static void ColorUtilsCompanion(List<RecyclerView.ViewHolder> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).itemView.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean canReuseUpdatedViewHolder(RecyclerView.ViewHolder viewHolder, List<Object> list) {
        return !list.isEmpty() || super.canReuseUpdatedViewHolder(viewHolder, list);
    }
}
