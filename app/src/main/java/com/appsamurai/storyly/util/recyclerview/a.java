package com.appsamurai.storyly.util.recyclerview;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends SimpleItemAnimator {
    public static TimeInterpolator m;
    public final g a;
    public final ArrayList<RecyclerView.ViewHolder> b;
    public final ArrayList<RecyclerView.ViewHolder> c;
    public final ArrayList<b> d;
    public final ArrayList<C0205a> e;
    public ArrayList<ArrayList<RecyclerView.ViewHolder>> f;
    public ArrayList<ArrayList<b>> g;
    public ArrayList<ArrayList<C0205a>> h;
    public ArrayList<RecyclerView.ViewHolder> i;
    public ArrayList<RecyclerView.ViewHolder> j;
    public ArrayList<RecyclerView.ViewHolder> k;
    public ArrayList<RecyclerView.ViewHolder> l;

    /* JADX INFO: renamed from: com.appsamurai.storyly.util.recyclerview.a$a, reason: collision with other inner class name */
    public static final class C0205a {
        public RecyclerView.ViewHolder a;
        public RecyclerView.ViewHolder b;
        public int c;
        public int d;
        public int e;
        public int f;

        public C0205a(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
            this.a = viewHolder;
            this.b = viewHolder2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ChangeInfo{oldHolder=");
            sb.append(this.a);
            sb.append(", newHolder=");
            sb.append(this.b);
            sb.append(", fromX=");
            sb.append(this.c);
            sb.append(", fromY=");
            sb.append(this.d);
            sb.append(", toX=");
            sb.append(this.e);
            sb.append(", toY=");
            sb.append(this.f);
            sb.append('}');
            return sb.toString();
        }
    }

    public static final class b {
        public RecyclerView.ViewHolder a;
        public int b;
        public int c;
        public int d;
        public int e;

        public b(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(viewHolder, "");
            this.a = viewHolder;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
        }
    }

    public a(g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "");
        this.a = gVar;
        this.b = new ArrayList<>();
        this.c = new ArrayList<>();
        this.d = new ArrayList<>();
        this.e = new ArrayList<>();
        this.f = new ArrayList<>();
        this.g = new ArrayList<>();
        this.h = new ArrayList<>();
        this.i = new ArrayList<>();
        this.j = new ArrayList<>();
        this.k = new ArrayList<>();
        this.l = new ArrayList<>();
    }

    public static final void b(ArrayList arrayList, a aVar) {
        Intrinsics.checkNotNullParameter(arrayList, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0205a c0205a = (C0205a) it.next();
            Intrinsics.checkNotNullExpressionValue(c0205a, "");
            Intrinsics.checkNotNullParameter(c0205a, "");
            RecyclerView.ViewHolder viewHolder = c0205a.a;
            View view = viewHolder == null ? null : viewHolder.itemView;
            RecyclerView.ViewHolder viewHolder2 = c0205a.b;
            View view2 = viewHolder2 != null ? viewHolder2.itemView : null;
            if (view != null) {
                ViewPropertyAnimator duration = view.animate().setDuration(aVar.getChangeDuration());
                aVar.l.add(c0205a.a);
                duration.translationX(c0205a.e - c0205a.c);
                duration.translationY(c0205a.f - c0205a.d);
                duration.alpha(0.0f).setListener(new c(aVar, c0205a, duration, view)).start();
            }
            if (view2 != null) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                aVar.l.add(c0205a.b);
                viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(aVar.getChangeDuration()).alpha(1.0f).setListener(new d(aVar, c0205a, viewPropertyAnimatorAnimate, view2)).start();
            }
        }
        arrayList.clear();
        aVar.h.remove(arrayList);
    }

    public static final void c(ArrayList arrayList, a aVar) {
        Intrinsics.checkNotNullParameter(arrayList, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) it.next();
            Intrinsics.checkNotNullExpressionValue(viewHolder, "");
            Intrinsics.checkNotNullParameter(viewHolder, "");
            View view = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "");
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            aVar.i.add(viewHolder);
            viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(aVar.getAddDuration()).setListener(new com.appsamurai.storyly.util.recyclerview.b(aVar, viewHolder, view, viewPropertyAnimatorAnimate)).start();
        }
        arrayList.clear();
        aVar.f.remove(arrayList);
    }

    public final boolean a(C0205a c0205a, RecyclerView.ViewHolder viewHolder) {
        boolean z = false;
        if (c0205a.b == viewHolder) {
            c0205a.b = null;
        } else {
            if (c0205a.a != viewHolder) {
                return false;
            }
            c0205a.a = null;
            z = true;
        }
        viewHolder.itemView.setAlpha(1.0f);
        viewHolder.itemView.setTranslationX(0.0f);
        viewHolder.itemView.setTranslationY(0.0f);
        dispatchChangeFinished(viewHolder, z);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "");
        a(viewHolder);
        viewHolder.itemView.setAlpha(0.0f);
        this.c.add(viewHolder);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(viewHolder, "");
        if (viewHolder == viewHolder2) {
            return animateMove(viewHolder, i, i2, i3, i4);
        }
        float translationX = viewHolder.itemView.getTranslationX();
        float translationY = viewHolder.itemView.getTranslationY();
        float alpha = viewHolder.itemView.getAlpha();
        a(viewHolder);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        viewHolder.itemView.setTranslationX(translationX);
        viewHolder.itemView.setTranslationY(translationY);
        viewHolder.itemView.setAlpha(alpha);
        if (viewHolder2 != null) {
            a(viewHolder2);
            viewHolder2.itemView.setTranslationX(-i5);
            viewHolder2.itemView.setTranslationY(-i6);
            viewHolder2.itemView.setAlpha(0.0f);
        }
        ArrayList<C0205a> arrayList = this.e;
        C0205a c0205a = new C0205a(viewHolder, viewHolder2);
        c0205a.c = i;
        c0205a.d = i2;
        c0205a.e = i3;
        c0205a.f = i4;
        arrayList.add(c0205a);
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateMove(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(viewHolder, "");
        View view = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "");
        int translationX = i + ((int) viewHolder.itemView.getTranslationX());
        int translationY = i2 + ((int) viewHolder.itemView.getTranslationY());
        a(viewHolder);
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
        this.d.add(new b(viewHolder, translationX, translationY, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "");
        a(viewHolder);
        this.b.add(viewHolder);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean canReuseUpdatedViewHolder(RecyclerView.ViewHolder viewHolder, List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(viewHolder, "");
        Intrinsics.checkNotNullParameter(list, "");
        return !list.isEmpty() || super.canReuseUpdatedViewHolder(viewHolder, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimation(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "");
        View view = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "");
        view.animate().cancel();
        int size = this.d.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                b bVar = this.d.get(size);
                Intrinsics.checkNotNullExpressionValue(bVar, "");
                if (bVar.a == viewHolder) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    dispatchMoveFinished(viewHolder);
                    this.d.remove(size);
                }
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        a(this.e, viewHolder);
        if (this.b.remove(viewHolder)) {
            view.setAlpha(1.0f);
            dispatchRemoveFinished(viewHolder);
        }
        if (this.c.remove(viewHolder)) {
            view.setAlpha(1.0f);
            dispatchAddFinished(viewHolder);
        }
        int size2 = this.h.size() - 1;
        if (size2 >= 0) {
            while (true) {
                int i2 = size2 - 1;
                ArrayList<C0205a> arrayList = this.h.get(size2);
                Intrinsics.checkNotNullExpressionValue(arrayList, "");
                ArrayList<C0205a> arrayList2 = arrayList;
                a(arrayList2, viewHolder);
                if (arrayList2.isEmpty()) {
                    this.h.remove(size2);
                }
                if (i2 < 0) {
                    break;
                } else {
                    size2 = i2;
                }
            }
        }
        int size3 = this.g.size() - 1;
        if (size3 >= 0) {
            while (true) {
                int i3 = size3 - 1;
                ArrayList<b> arrayList3 = this.g.get(size3);
                Intrinsics.checkNotNullExpressionValue(arrayList3, "");
                ArrayList<b> arrayList4 = arrayList3;
                int size4 = arrayList4.size() - 1;
                if (size4 >= 0) {
                    while (true) {
                        int i4 = size4 - 1;
                        b bVar2 = arrayList4.get(size4);
                        Intrinsics.checkNotNullExpressionValue(bVar2, "");
                        if (bVar2.a != viewHolder) {
                            if (i4 < 0) {
                                break;
                            } else {
                                size4 = i4;
                            }
                        } else {
                            view.setTranslationY(0.0f);
                            view.setTranslationX(0.0f);
                            dispatchMoveFinished(viewHolder);
                            arrayList4.remove(size4);
                            if (arrayList4.isEmpty()) {
                                this.g.remove(size3);
                            }
                        }
                    }
                }
                if (i3 < 0) {
                    break;
                } else {
                    size3 = i3;
                }
            }
        }
        int size5 = this.f.size() - 1;
        if (size5 >= 0) {
            while (true) {
                int i5 = size5 - 1;
                ArrayList<RecyclerView.ViewHolder> arrayList5 = this.f.get(size5);
                Intrinsics.checkNotNullExpressionValue(arrayList5, "");
                ArrayList<RecyclerView.ViewHolder> arrayList6 = arrayList5;
                if (arrayList6.remove(viewHolder)) {
                    view.setAlpha(1.0f);
                    dispatchAddFinished(viewHolder);
                    if (arrayList6.isEmpty()) {
                        this.f.remove(size5);
                    }
                }
                if (i5 < 0) {
                    break;
                } else {
                    size5 = i5;
                }
            }
        }
        this.k.remove(viewHolder);
        this.i.remove(viewHolder);
        this.l.remove(viewHolder);
        this.j.remove(viewHolder);
        a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        int size = this.d.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                b bVar = this.d.get(size);
                Intrinsics.checkNotNullExpressionValue(bVar, "");
                b bVar2 = bVar;
                View view = bVar2.a.itemView;
                Intrinsics.checkNotNullExpressionValue(view, "");
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                dispatchMoveFinished(bVar2.a);
                this.d.remove(size);
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        int size2 = this.b.size() - 1;
        if (size2 >= 0) {
            while (true) {
                int i2 = size2 - 1;
                RecyclerView.ViewHolder viewHolder = this.b.get(size2);
                Intrinsics.checkNotNullExpressionValue(viewHolder, "");
                dispatchRemoveFinished(viewHolder);
                this.b.remove(size2);
                if (i2 < 0) {
                    break;
                } else {
                    size2 = i2;
                }
            }
        }
        int size3 = this.c.size() - 1;
        if (size3 >= 0) {
            while (true) {
                int i3 = size3 - 1;
                RecyclerView.ViewHolder viewHolder2 = this.c.get(size3);
                Intrinsics.checkNotNullExpressionValue(viewHolder2, "");
                RecyclerView.ViewHolder viewHolder3 = viewHolder2;
                viewHolder3.itemView.setAlpha(1.0f);
                dispatchAddFinished(viewHolder3);
                this.c.remove(size3);
                if (i3 < 0) {
                    break;
                } else {
                    size3 = i3;
                }
            }
        }
        int size4 = this.e.size() - 1;
        if (size4 >= 0) {
            while (true) {
                int i4 = size4 - 1;
                C0205a c0205a = this.e.get(size4);
                Intrinsics.checkNotNullExpressionValue(c0205a, "");
                C0205a c0205a2 = c0205a;
                RecyclerView.ViewHolder viewHolder4 = c0205a2.a;
                if (viewHolder4 != null) {
                    Intrinsics.checkNotNull(viewHolder4);
                    a(c0205a2, viewHolder4);
                }
                RecyclerView.ViewHolder viewHolder5 = c0205a2.b;
                if (viewHolder5 != null) {
                    Intrinsics.checkNotNull(viewHolder5);
                    a(c0205a2, viewHolder5);
                }
                if (i4 < 0) {
                    break;
                } else {
                    size4 = i4;
                }
            }
        }
        this.e.clear();
        if (isRunning()) {
            int size5 = this.g.size() - 1;
            if (size5 >= 0) {
                while (true) {
                    int i5 = size5 - 1;
                    ArrayList<b> arrayList = this.g.get(size5);
                    Intrinsics.checkNotNullExpressionValue(arrayList, "");
                    ArrayList<b> arrayList2 = arrayList;
                    int size6 = arrayList2.size() - 1;
                    if (size6 >= 0) {
                        while (true) {
                            int i6 = size6 - 1;
                            b bVar3 = arrayList2.get(size6);
                            Intrinsics.checkNotNullExpressionValue(bVar3, "");
                            b bVar4 = bVar3;
                            View view2 = bVar4.a.itemView;
                            Intrinsics.checkNotNullExpressionValue(view2, "");
                            view2.setTranslationY(0.0f);
                            view2.setTranslationX(0.0f);
                            dispatchMoveFinished(bVar4.a);
                            arrayList2.remove(size6);
                            if (arrayList2.isEmpty()) {
                                this.g.remove(arrayList2);
                            }
                            if (i6 < 0) {
                                break;
                            } else {
                                size6 = i6;
                            }
                        }
                    }
                    if (i5 < 0) {
                        break;
                    } else {
                        size5 = i5;
                    }
                }
            }
            int size7 = this.f.size() - 1;
            if (size7 >= 0) {
                while (true) {
                    int i7 = size7 - 1;
                    ArrayList<RecyclerView.ViewHolder> arrayList3 = this.f.get(size7);
                    Intrinsics.checkNotNullExpressionValue(arrayList3, "");
                    ArrayList<RecyclerView.ViewHolder> arrayList4 = arrayList3;
                    int size8 = arrayList4.size() - 1;
                    if (size8 >= 0) {
                        while (true) {
                            int i8 = size8 - 1;
                            RecyclerView.ViewHolder viewHolder6 = arrayList4.get(size8);
                            Intrinsics.checkNotNullExpressionValue(viewHolder6, "");
                            RecyclerView.ViewHolder viewHolder7 = viewHolder6;
                            View view3 = viewHolder7.itemView;
                            Intrinsics.checkNotNullExpressionValue(view3, "");
                            view3.setAlpha(1.0f);
                            dispatchAddFinished(viewHolder7);
                            arrayList4.remove(size8);
                            if (arrayList4.isEmpty()) {
                                this.f.remove(arrayList4);
                            }
                            if (i8 < 0) {
                                break;
                            } else {
                                size8 = i8;
                            }
                        }
                    }
                    if (i7 < 0) {
                        break;
                    } else {
                        size7 = i7;
                    }
                }
            }
            int size9 = this.h.size() - 1;
            if (size9 >= 0) {
                while (true) {
                    int i9 = size9 - 1;
                    ArrayList<C0205a> arrayList5 = this.h.get(size9);
                    Intrinsics.checkNotNullExpressionValue(arrayList5, "");
                    ArrayList<C0205a> arrayList6 = arrayList5;
                    int size10 = arrayList6.size() - 1;
                    if (size10 >= 0) {
                        while (true) {
                            int i10 = size10 - 1;
                            C0205a c0205a3 = arrayList6.get(size10);
                            Intrinsics.checkNotNullExpressionValue(c0205a3, "");
                            C0205a c0205a4 = c0205a3;
                            RecyclerView.ViewHolder viewHolder8 = c0205a4.a;
                            if (viewHolder8 != null) {
                                Intrinsics.checkNotNull(viewHolder8);
                                a(c0205a4, viewHolder8);
                            }
                            RecyclerView.ViewHolder viewHolder9 = c0205a4.b;
                            if (viewHolder9 != null) {
                                Intrinsics.checkNotNull(viewHolder9);
                                a(c0205a4, viewHolder9);
                            }
                            if (arrayList6.isEmpty()) {
                                this.h.remove(arrayList6);
                            }
                            if (i10 < 0) {
                                break;
                            } else {
                                size10 = i10;
                            }
                        }
                    }
                    if (i9 < 0) {
                        break;
                    } else {
                        size9 = i9;
                    }
                }
            }
            a(this.k);
            a(this.j);
            a(this.i);
            a(this.l);
            dispatchAnimationsFinished();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        return (this.c.isEmpty() && this.e.isEmpty() && this.d.isEmpty() && this.b.isEmpty() && this.j.isEmpty() && this.k.isEmpty() && this.i.isEmpty() && this.l.isEmpty() && this.g.isEmpty() && this.f.isEmpty() && this.h.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        boolean z = !this.b.isEmpty();
        boolean z2 = !this.d.isEmpty();
        boolean z3 = !this.e.isEmpty();
        boolean z4 = !this.c.isEmpty();
        if (z || z2 || z4 || z3) {
            for (RecyclerView.ViewHolder viewHolder : this.b) {
                Intrinsics.checkNotNullExpressionValue(viewHolder, "");
                View view = viewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(view, "");
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                this.k.add(viewHolder);
                viewPropertyAnimatorAnimate.setDuration(getRemoveDuration()).alpha(0.0f).setListener(new f(this, viewHolder, viewPropertyAnimatorAnimate, view)).start();
            }
            this.b.clear();
            if (z2) {
                final ArrayList<b> arrayList = new ArrayList<>();
                arrayList.addAll(this.d);
                this.g.add(arrayList);
                this.d.clear();
                Runnable runnable = new Runnable() { // from class: com.appsamurai.storyly.util.recyclerview.a$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.a(arrayList, this);
                    }
                };
                if (z) {
                    View view2 = arrayList.get(0).a.itemView;
                    Intrinsics.checkNotNullExpressionValue(view2, "");
                    ViewCompat.IsEnabledMessage(view2, runnable, getRemoveDuration());
                } else {
                    runnable.run();
                }
            }
            if (z3) {
                final ArrayList<C0205a> arrayList2 = new ArrayList<>();
                arrayList2.addAll(this.e);
                this.h.add(arrayList2);
                this.e.clear();
                Runnable runnable2 = new Runnable() { // from class: com.appsamurai.storyly.util.recyclerview.a$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.b(arrayList2, this);
                    }
                };
                if (z) {
                    RecyclerView.ViewHolder viewHolder2 = arrayList2.get(0).a;
                    Intrinsics.checkNotNull(viewHolder2);
                    ViewCompat.IsEnabledMessage(viewHolder2.itemView, runnable2, getRemoveDuration());
                } else {
                    runnable2.run();
                }
            }
            if (z4) {
                final ArrayList<RecyclerView.ViewHolder> arrayList3 = new ArrayList<>();
                arrayList3.addAll(this.c);
                this.f.add(arrayList3);
                this.c.clear();
                Runnable runnable3 = new Runnable() { // from class: com.appsamurai.storyly.util.recyclerview.a$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.c(arrayList3, this);
                    }
                };
                if (!z && !z2 && !z3) {
                    runnable3.run();
                    return;
                }
                long removeDuration = (long) ((z ? getRemoveDuration() : 0L) + Math.max(z2 ? getMoveDuration() : 0L, z3 ? getChangeDuration() : 0L));
                View view3 = arrayList3.get(0).itemView;
                Intrinsics.checkNotNullExpressionValue(view3, "");
                ViewCompat.IsEnabledMessage(view3, runnable3, removeDuration);
            }
        }
    }

    public static final void a(ArrayList arrayList, a aVar) {
        Intrinsics.checkNotNullParameter(arrayList, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            RecyclerView.ViewHolder viewHolder = bVar.a;
            int i = bVar.b;
            int i2 = bVar.c;
            int i3 = bVar.d;
            int i4 = bVar.e;
            Intrinsics.checkNotNullParameter(viewHolder, "");
            View view = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "");
            int i5 = i3 - i;
            int i6 = i4 - i2;
            if (i5 != 0) {
                view.animate().translationX(0.0f);
            }
            if (i6 != 0) {
                view.animate().translationY(0.0f);
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            aVar.j.add(viewHolder);
            viewPropertyAnimatorAnimate.setDuration(aVar.getMoveDuration()).setListener(new e(aVar, viewHolder, i5, view, i6, viewPropertyAnimatorAnimate)).start();
        }
        arrayList.clear();
        aVar.g.remove(arrayList);
    }

    public final void a(List<C0205a> list, RecyclerView.ViewHolder viewHolder) {
        int size = list.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            C0205a c0205a = list.get(size);
            if (a(c0205a, viewHolder) && c0205a.a == null && c0205a.b == null) {
                list.remove(c0205a);
            }
            if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    public final void a(RecyclerView.ViewHolder viewHolder) {
        if (m == null) {
            m = new ValueAnimator().getInterpolator();
        }
        viewHolder.itemView.animate().setInterpolator(m);
        endAnimation(viewHolder);
    }

    public final void a() {
        if (isRunning()) {
            return;
        }
        dispatchAnimationsFinished();
    }

    public final void a(List<? extends RecyclerView.ViewHolder> list) {
        Intrinsics.checkNotNullParameter(list, "");
        int size = list.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            RecyclerView.ViewHolder viewHolder = list.get(size);
            Intrinsics.checkNotNull(viewHolder);
            viewHolder.itemView.animate().cancel();
            if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }
}
