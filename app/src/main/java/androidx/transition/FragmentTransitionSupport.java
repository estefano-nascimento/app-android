package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.CancellationSignal;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransitionImpl;
import androidx.transition.Transition;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentTransitionSupport extends FragmentTransitionImpl {
    @Override // androidx.fragment.app.FragmentTransitionImpl
    public boolean IsEnabledMessageCompanion(Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public Object FlutterError(Object obj) {
        if (obj != null) {
            return ((Transition) obj).mo21clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public Object IsEnabledMessage(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.IsEnabledMessageCompanion((Transition) obj);
        return transitionSet;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void IsEnabledMessageCompanion(Object obj, View view, ArrayList<View> arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            IsEnabledMessageCompanion(targets, arrayList.get(i));
        }
        targets.add(view);
        arrayList.add(view);
        IsEnabledMessageCompanion(transitionSet, arrayList);
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void IsEnabledMessage(Object obj, View view) {
        if (view != null) {
            final Rect rect = new Rect();
            ColorUtilsCompanion(view, rect);
            ((Transition) obj).setEpicenterCallback(new Transition.EpicenterCallback() { // from class: androidx.transition.FragmentTransitionSupport.1
                @Override // androidx.transition.Transition.EpicenterCallback
                public final Rect IsEnabledMessageCompanion() {
                    return rect;
                }
            });
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void IsEnabledMessageCompanion(Object obj, ArrayList<View> arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int size = transitionSet.IsEnabledMessageCompanion.size();
            while (i < size) {
                IsEnabledMessageCompanion((i < 0 || i >= transitionSet.IsEnabledMessageCompanion.size()) ? null : transitionSet.IsEnabledMessageCompanion.get(i), arrayList);
                i++;
            }
            return;
        }
        if (ColorUtilsCompanion(transition) || !IsEnabledMessage((List) transition.getTargets())) {
            return;
        }
        int size2 = arrayList.size();
        while (i < size2) {
            transition.addTarget(arrayList.get(i));
            i++;
        }
    }

    private static boolean ColorUtilsCompanion(Transition transition) {
        return (IsEnabledMessage((List) transition.getTargetIds()) && IsEnabledMessage((List) transition.getTargetNames()) && IsEnabledMessage((List) transition.getTargetTypes())) ? false : true;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public Object FlutterError(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.IsEnabledMessageCompanion((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.IsEnabledMessageCompanion((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.IsEnabledMessageCompanion((Transition) obj3);
        }
        return transitionSet;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void IsEnabledMessage(Object obj, final View view, final ArrayList<View> arrayList) {
        ((Transition) obj).addListener(new Transition.TransitionListener() { // from class: androidx.transition.FragmentTransitionSupport.2
            @Override // androidx.transition.Transition.TransitionListener
            public void onTransitionCancel(Transition transition) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            public void onTransitionPause(Transition transition) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            public void onTransitionResume(Transition transition) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            public void onTransitionStart(Transition transition) {
                transition.removeListener(this);
                transition.addListener(this);
            }

            @Override // androidx.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition) {
                transition.removeListener(this);
                view.setVisibility(8);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((View) arrayList.get(i)).setVisibility(0);
                }
            }
        });
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public Object ColorUtils(Object obj, Object obj2, Object obj3) {
        Transition transitionColorUtils = (Transition) obj;
        Transition transition = (Transition) obj2;
        Transition transition2 = (Transition) obj3;
        if (transitionColorUtils != null && transition != null) {
            transitionColorUtils = new TransitionSet().IsEnabledMessageCompanion(transitionColorUtils).IsEnabledMessageCompanion(transition).ColorUtils(1);
        } else if (transitionColorUtils == null) {
            transitionColorUtils = transition != null ? transition : null;
        }
        if (transition2 == null) {
            return transitionColorUtils;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (transitionColorUtils != null) {
            transitionSet.IsEnabledMessageCompanion(transitionColorUtils);
        }
        transitionSet.IsEnabledMessageCompanion(transition2);
        return transitionSet;
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void ColorUtils(ViewGroup viewGroup, Object obj) {
        TransitionManager.ColorUtils(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void ColorUtils(Object obj, final Object obj2, final ArrayList<View> arrayList, final Object obj3, final ArrayList<View> arrayList2, final Object obj4, final ArrayList<View> arrayList3) {
        ((Transition) obj).addListener(new TransitionListenerAdapter() { // from class: androidx.transition.FragmentTransitionSupport.3
            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            public void onTransitionStart(Transition transition) {
                Object obj5 = obj2;
                if (obj5 != null) {
                    FragmentTransitionSupport.this.ColorUtils(obj5, arrayList, (ArrayList<View>) null);
                }
                Object obj6 = obj3;
                if (obj6 != null) {
                    FragmentTransitionSupport.this.ColorUtils(obj6, arrayList2, (ArrayList<View>) null);
                }
                Object obj7 = obj4;
                if (obj7 != null) {
                    FragmentTransitionSupport.this.ColorUtils(obj7, arrayList3, (ArrayList<View>) null);
                }
            }

            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition) {
                transition.removeListener(this);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void FlutterError(Fragment fragment, Object obj, CancellationSignal cancellationSignal, final Runnable runnable) {
        final Transition transition = (Transition) obj;
        CancellationSignal.OnCancelListener onCancelListener = new CancellationSignal.OnCancelListener() { // from class: androidx.transition.FragmentTransitionSupport.4
            @Override // androidx.core.os.CancellationSignal.OnCancelListener
            public final void ColorUtilsCompanion() {
                transition.cancel();
            }
        };
        synchronized (cancellationSignal) {
            while (cancellationSignal.ColorUtilsCompanion) {
                try {
                    cancellationSignal.wait();
                } catch (InterruptedException unused) {
                }
            }
            if (cancellationSignal.FlutterError != onCancelListener) {
                cancellationSignal.FlutterError = onCancelListener;
                if (cancellationSignal.IsEnabledMessageCompanion) {
                    onCancelListener.ColorUtilsCompanion();
                }
            }
        }
        transition.addListener(new Transition.TransitionListener() { // from class: androidx.transition.FragmentTransitionSupport.5
            @Override // androidx.transition.Transition.TransitionListener
            public void onTransitionCancel(Transition transition2) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            public void onTransitionPause(Transition transition2) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            public void onTransitionResume(Transition transition2) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            public void onTransitionStart(Transition transition2) {
            }

            @Override // androidx.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition2) {
                runnable.run();
            }
        });
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void ColorUtilsCompanion(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            ColorUtils((Object) transitionSet, arrayList, arrayList2);
        }
    }

    public final void ColorUtils(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int size = transitionSet.IsEnabledMessageCompanion.size();
            while (i < size) {
                ColorUtils((Object) ((i < 0 || i >= transitionSet.IsEnabledMessageCompanion.size()) ? null : transitionSet.IsEnabledMessageCompanion.get(i)), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (ColorUtilsCompanion(transition)) {
            return;
        }
        List<View> targets = transition.getTargets();
        if (targets.size() == arrayList.size() && targets.containsAll(arrayList)) {
            int size2 = arrayList2 == null ? 0 : arrayList2.size();
            while (i < size2) {
                transition.addTarget(arrayList2.get(i));
                i++;
            }
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                transition.removeTarget(arrayList.get(size3));
            }
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void FlutterError(Object obj, View view) {
        if (obj != null) {
            ((Transition) obj).addTarget(view);
        }
    }

    @Override // androidx.fragment.app.FragmentTransitionImpl
    public void FlutterError(Object obj, final Rect rect) {
        if (obj != null) {
            ((Transition) obj).setEpicenterCallback(new Transition.EpicenterCallback() { // from class: androidx.transition.FragmentTransitionSupport.6
                @Override // androidx.transition.Transition.EpicenterCallback
                public final Rect IsEnabledMessageCompanion() {
                    Rect rect2 = rect;
                    if (rect2 == null || rect2.isEmpty()) {
                        return null;
                    }
                    return rect;
                }
            });
        }
    }
}
