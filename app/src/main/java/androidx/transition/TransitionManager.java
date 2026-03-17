package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.collection.ArrayMap;
import androidx.core.view.ViewCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class TransitionManager {
    private static Transition ColorUtils = new AutoTransition();
    private static ThreadLocal<WeakReference<ArrayMap<ViewGroup, ArrayList<Transition>>>> ColorUtilsCompanion = new ThreadLocal<>();
    static ArrayList<ViewGroup> IsEnabledMessage = new ArrayList<>();
    private ArrayMap<Scene, Transition> FlutterError = new ArrayMap<>();
    private ArrayMap<Scene, ArrayMap<Scene, Transition>> IsEnabledMessageCompanion = new ArrayMap<>();

    static ArrayMap<ViewGroup, ArrayList<Transition>> ColorUtils() {
        ArrayMap<ViewGroup, ArrayList<Transition>> arrayMap;
        WeakReference<ArrayMap<ViewGroup, ArrayList<Transition>>> weakReference = ColorUtilsCompanion.get();
        if (weakReference != null && (arrayMap = weakReference.get()) != null) {
            return arrayMap;
        }
        ArrayMap<ViewGroup, ArrayList<Transition>> arrayMap2 = new ArrayMap<>();
        ColorUtilsCompanion.set(new WeakReference<>(arrayMap2));
        return arrayMap2;
    }

    static class MultiListener implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
        Transition ColorUtils;
        ViewGroup FlutterError;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        MultiListener(Transition transition, ViewGroup viewGroup) {
            this.ColorUtils = transition;
            this.FlutterError = viewGroup;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.FlutterError.getViewTreeObserver().removeOnPreDrawListener(this);
            this.FlutterError.removeOnAttachStateChangeListener(this);
            TransitionManager.IsEnabledMessage.remove(this.FlutterError);
            ArrayList<Transition> arrayList = TransitionManager.ColorUtils().get(this.FlutterError);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<Transition> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().resume(this.FlutterError);
                }
            }
            this.ColorUtils.clearValues(true);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.FlutterError.getViewTreeObserver().removeOnPreDrawListener(this);
            this.FlutterError.removeOnAttachStateChangeListener(this);
            if (!TransitionManager.IsEnabledMessage.remove(this.FlutterError)) {
                return true;
            }
            final ArrayMap<ViewGroup, ArrayList<Transition>> arrayMapColorUtils = TransitionManager.ColorUtils();
            ArrayList<Transition> arrayList = arrayMapColorUtils.get(this.FlutterError);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                arrayMapColorUtils.put(this.FlutterError, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.ColorUtils);
            this.ColorUtils.addListener(new TransitionListenerAdapter() { // from class: androidx.transition.TransitionManager.MultiListener.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                public void onTransitionEnd(Transition transition) {
                    ((ArrayList) arrayMapColorUtils.get(MultiListener.this.FlutterError)).remove(transition);
                    transition.removeListener(this);
                }
            });
            this.ColorUtils.captureValues(this.FlutterError, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((Transition) it.next()).resume(this.FlutterError);
                }
            }
            this.ColorUtils.playTransition(this.FlutterError);
            return true;
        }
    }

    private static void ColorUtilsCompanion(ViewGroup viewGroup, Transition transition) {
        ArrayList<Transition> arrayList = ColorUtils().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<Transition> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().pause(viewGroup);
            }
        }
        if (transition != null) {
            transition.captureValues(viewGroup, true);
        }
        Scene sceneFlutterError = Scene.FlutterError(viewGroup);
        if (sceneFlutterError != null) {
            sceneFlutterError.ColorUtils();
        }
    }

    public static void ColorUtils(ViewGroup viewGroup) {
        ColorUtils(viewGroup, null);
    }

    public static void ColorUtils(ViewGroup viewGroup, Transition transition) {
        if (IsEnabledMessage.contains(viewGroup) || !ViewCompat.IEngagementSignalsCallback_Parcel(viewGroup)) {
            return;
        }
        IsEnabledMessage.add(viewGroup);
        if (transition == null) {
            transition = ColorUtils;
        }
        Transition transitionMo21clone = transition.mo21clone();
        ColorUtilsCompanion(viewGroup, transitionMo21clone);
        Scene.IsEnabledMessageCompanion(viewGroup);
        if (transitionMo21clone == null || viewGroup == null) {
            return;
        }
        MultiListener multiListener = new MultiListener(transitionMo21clone, viewGroup);
        viewGroup.addOnAttachStateChangeListener(multiListener);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(multiListener);
    }

    public static void IsEnabledMessage(ViewGroup viewGroup) {
        IsEnabledMessage.remove(viewGroup);
        ArrayList<Transition> arrayList = ColorUtils().get(viewGroup);
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ((Transition) arrayList2.get(size)).forceToEnd(viewGroup);
        }
    }
}
