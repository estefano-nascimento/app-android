package androidx.transition;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.TypedArrayUtils;
import androidx.transition.Transition;
import com.dynatrace.android.agent.Global;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class TransitionSet extends Transition {
    boolean ColorUtils;
    private int ColorUtilsCompanion;
    private boolean FlutterError;
    int IsEnabledMessage;
    public ArrayList<Transition> IsEnabledMessageCompanion;

    @Override // androidx.transition.Transition
    public /* synthetic */ Transition addTarget(int i) {
        for (int i2 = 0; i2 < this.IsEnabledMessageCompanion.size(); i2++) {
            this.IsEnabledMessageCompanion.get(i2).addTarget(i);
        }
        return (TransitionSet) super.addTarget(i);
    }

    @Override // androidx.transition.Transition
    public /* synthetic */ Transition addTarget(Class cls) {
        for (int i = 0; i < this.IsEnabledMessageCompanion.size(); i++) {
            this.IsEnabledMessageCompanion.get(i).addTarget((Class<?>) cls);
        }
        return (TransitionSet) super.addTarget((Class<?>) cls);
    }

    @Override // androidx.transition.Transition
    public /* synthetic */ Transition addTarget(String str) {
        for (int i = 0; i < this.IsEnabledMessageCompanion.size(); i++) {
            this.IsEnabledMessageCompanion.get(i).addTarget(str);
        }
        return (TransitionSet) super.addTarget(str);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: clone */
    public /* bridge */ /* synthetic */ Object mo21clone() throws CloneNotSupportedException {
        return mo21clone();
    }

    @Override // androidx.transition.Transition
    public /* synthetic */ Transition removeTarget(int i) {
        for (int i2 = 0; i2 < this.IsEnabledMessageCompanion.size(); i2++) {
            this.IsEnabledMessageCompanion.get(i2).removeTarget(i);
        }
        return (TransitionSet) super.removeTarget(i);
    }

    @Override // androidx.transition.Transition
    public /* synthetic */ Transition removeTarget(View view) {
        for (int i = 0; i < this.IsEnabledMessageCompanion.size(); i++) {
            this.IsEnabledMessageCompanion.get(i).removeTarget(view);
        }
        return (TransitionSet) super.removeTarget(view);
    }

    @Override // androidx.transition.Transition
    public /* synthetic */ Transition removeTarget(Class cls) {
        for (int i = 0; i < this.IsEnabledMessageCompanion.size(); i++) {
            this.IsEnabledMessageCompanion.get(i).removeTarget((Class<?>) cls);
        }
        return (TransitionSet) super.removeTarget((Class<?>) cls);
    }

    @Override // androidx.transition.Transition
    public /* synthetic */ Transition removeTarget(String str) {
        for (int i = 0; i < this.IsEnabledMessageCompanion.size(); i++) {
            this.IsEnabledMessageCompanion.get(i).removeTarget(str);
        }
        return (TransitionSet) super.removeTarget(str);
    }

    public TransitionSet() {
        this.IsEnabledMessageCompanion = new ArrayList<>();
        this.FlutterError = true;
        this.ColorUtils = false;
        this.ColorUtilsCompanion = 0;
    }

    public TransitionSet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.IsEnabledMessageCompanion = new ArrayList<>();
        this.FlutterError = true;
        this.ColorUtils = false;
        this.ColorUtilsCompanion = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.ToggleMessage);
        ColorUtils(TypedArrayUtils.ColorUtilsCompanion(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionOrdering", 0, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final TransitionSet ColorUtils(int i) {
        if (i == 0) {
            this.FlutterError = true;
        } else {
            if (i != 1) {
                StringBuilder sb = new StringBuilder("Invalid parameter for TransitionSet ordering: ");
                sb.append(i);
                throw new AndroidRuntimeException(sb.toString());
            }
            this.FlutterError = false;
        }
        return this;
    }

    public final TransitionSet IsEnabledMessageCompanion(Transition transition) {
        this.IsEnabledMessageCompanion.add(transition);
        transition.mParent = this;
        if (this.mDuration >= 0) {
            transition.setDuration(this.mDuration);
        }
        if ((this.ColorUtilsCompanion & 1) != 0) {
            transition.setInterpolator(getInterpolator());
        }
        if ((this.ColorUtilsCompanion & 2) != 0) {
            transition.setPropagation(getPropagation());
        }
        if ((this.ColorUtilsCompanion & 4) != 0) {
            transition.setPathMotion(getPathMotion());
        }
        if ((this.ColorUtilsCompanion & 8) != 0) {
            transition.setEpicenterCallback(getEpicenterCallback());
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final TransitionSet setDuration(long j) {
        ArrayList<Transition> arrayList;
        super.setDuration(j);
        if (this.mDuration >= 0 && (arrayList = this.IsEnabledMessageCompanion) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.IsEnabledMessageCompanion.get(i).setDuration(j);
            }
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: FlutterError */
    public final TransitionSet setInterpolator(TimeInterpolator timeInterpolator) {
        this.ColorUtilsCompanion |= 1;
        ArrayList<Transition> arrayList = this.IsEnabledMessageCompanion;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.IsEnabledMessageCompanion.get(i).setInterpolator(timeInterpolator);
            }
        }
        return (TransitionSet) super.setInterpolator(timeInterpolator);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    public final TransitionSet addTarget(View view) {
        for (int i = 0; i < this.IsEnabledMessageCompanion.size(); i++) {
            this.IsEnabledMessageCompanion.get(i).addTarget(view);
        }
        return (TransitionSet) super.addTarget(view);
    }

    @Override // androidx.transition.Transition
    public Transition excludeTarget(View view, boolean z) {
        for (int i = 0; i < this.IsEnabledMessageCompanion.size(); i++) {
            this.IsEnabledMessageCompanion.get(i).excludeTarget(view, z);
        }
        return super.excludeTarget(view, z);
    }

    @Override // androidx.transition.Transition
    public Transition excludeTarget(String str, boolean z) {
        for (int i = 0; i < this.IsEnabledMessageCompanion.size(); i++) {
            this.IsEnabledMessageCompanion.get(i).excludeTarget(str, z);
        }
        return super.excludeTarget(str, z);
    }

    @Override // androidx.transition.Transition
    public Transition excludeTarget(int i, boolean z) {
        for (int i2 = 0; i2 < this.IsEnabledMessageCompanion.size(); i2++) {
            this.IsEnabledMessageCompanion.get(i2).excludeTarget(i, z);
        }
        return super.excludeTarget(i, z);
    }

    @Override // androidx.transition.Transition
    public Transition excludeTarget(Class<?> cls, boolean z) {
        for (int i = 0; i < this.IsEnabledMessageCompanion.size(); i++) {
            this.IsEnabledMessageCompanion.get(i).excludeTarget(cls, z);
        }
        return super.excludeTarget(cls, z);
    }

    @Override // androidx.transition.Transition
    public void setPathMotion(PathMotion pathMotion) {
        super.setPathMotion(pathMotion);
        this.ColorUtilsCompanion |= 4;
        if (this.IsEnabledMessageCompanion != null) {
            for (int i = 0; i < this.IsEnabledMessageCompanion.size(); i++) {
                this.IsEnabledMessageCompanion.get(i).setPathMotion(pathMotion);
            }
        }
    }

    static class TransitionSetListener extends TransitionListenerAdapter {
        TransitionSet ColorUtils;

        TransitionSetListener(TransitionSet transitionSet) {
            this.ColorUtils = transitionSet;
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            if (this.ColorUtils.ColorUtils) {
                return;
            }
            this.ColorUtils.start();
            this.ColorUtils.ColorUtils = true;
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            TransitionSet transitionSet = this.ColorUtils;
            transitionSet.IsEnabledMessage--;
            if (this.ColorUtils.IsEnabledMessage == 0) {
                this.ColorUtils.ColorUtils = false;
                this.ColorUtils.end();
            }
            transition.removeListener(this);
        }
    }

    @Override // androidx.transition.Transition
    protected void createAnimators(ViewGroup viewGroup, TransitionValuesMaps transitionValuesMaps, TransitionValuesMaps transitionValuesMaps2, ArrayList<TransitionValues> arrayList, ArrayList<TransitionValues> arrayList2) {
        long startDelay = getStartDelay();
        int size = this.IsEnabledMessageCompanion.size();
        for (int i = 0; i < size; i++) {
            Transition transition = this.IsEnabledMessageCompanion.get(i);
            if (startDelay > 0 && (this.FlutterError || i == 0)) {
                long startDelay2 = transition.getStartDelay();
                if (startDelay2 > 0) {
                    transition.setStartDelay(startDelay2 + startDelay);
                } else {
                    transition.setStartDelay(startDelay);
                }
            }
            transition.createAnimators(viewGroup, transitionValuesMaps, transitionValuesMaps2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.Transition
    protected void runAnimators() {
        if (this.IsEnabledMessageCompanion.isEmpty()) {
            start();
            end();
            return;
        }
        TransitionSetListener transitionSetListener = new TransitionSetListener(this);
        Iterator<Transition> it = this.IsEnabledMessageCompanion.iterator();
        while (it.hasNext()) {
            it.next().addListener(transitionSetListener);
        }
        this.IsEnabledMessage = this.IsEnabledMessageCompanion.size();
        if (!this.FlutterError) {
            for (int i = 1; i < this.IsEnabledMessageCompanion.size(); i++) {
                this.IsEnabledMessageCompanion.get(i - 1).addListener(new TransitionListenerAdapter() { // from class: androidx.transition.TransitionSet.1
                    final /* synthetic */ Transition ColorUtilsCompanion;

                    AnonymousClass1(Transition transition) {
                        transition = transition;
                    }

                    @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                    public void onTransitionEnd(Transition transition) {
                        transition.runAnimators();
                        transition.removeListener(this);
                    }
                });
            }
            Transition transition = this.IsEnabledMessageCompanion.get(0);
            if (transition != null) {
                transition.runAnimators();
                return;
            }
            return;
        }
        Iterator<Transition> it2 = this.IsEnabledMessageCompanion.iterator();
        while (it2.hasNext()) {
            it2.next().runAnimators();
        }
    }

    /* JADX INFO: renamed from: androidx.transition.TransitionSet$1 */
    class AnonymousClass1 extends TransitionListenerAdapter {
        final /* synthetic */ Transition ColorUtilsCompanion;

        AnonymousClass1(Transition transition) {
            transition = transition;
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.runAnimators();
            transition.removeListener(this);
        }
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(TransitionValues transitionValues) {
        if (isValidTarget(transitionValues.ColorUtils)) {
            for (Transition transition : this.IsEnabledMessageCompanion) {
                if (transition.isValidTarget(transitionValues.ColorUtils)) {
                    transition.captureStartValues(transitionValues);
                    transitionValues.FlutterError.add(transition);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(TransitionValues transitionValues) {
        if (isValidTarget(transitionValues.ColorUtils)) {
            for (Transition transition : this.IsEnabledMessageCompanion) {
                if (transition.isValidTarget(transitionValues.ColorUtils)) {
                    transition.captureEndValues(transitionValues);
                    transitionValues.FlutterError.add(transition);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    void capturePropagationValues(TransitionValues transitionValues) {
        super.capturePropagationValues(transitionValues);
        int size = this.IsEnabledMessageCompanion.size();
        for (int i = 0; i < size; i++) {
            this.IsEnabledMessageCompanion.get(i).capturePropagationValues(transitionValues);
        }
    }

    @Override // androidx.transition.Transition
    public void pause(View view) {
        super.pause(view);
        int size = this.IsEnabledMessageCompanion.size();
        for (int i = 0; i < size; i++) {
            this.IsEnabledMessageCompanion.get(i).pause(view);
        }
    }

    @Override // androidx.transition.Transition
    public void resume(View view) {
        super.resume(view);
        int size = this.IsEnabledMessageCompanion.size();
        for (int i = 0; i < size; i++) {
            this.IsEnabledMessageCompanion.get(i).resume(view);
        }
    }

    @Override // androidx.transition.Transition
    protected void cancel() {
        super.cancel();
        int size = this.IsEnabledMessageCompanion.size();
        for (int i = 0; i < size; i++) {
            this.IsEnabledMessageCompanion.get(i).cancel();
        }
    }

    @Override // androidx.transition.Transition
    void forceToEnd(ViewGroup viewGroup) {
        super.forceToEnd(viewGroup);
        int size = this.IsEnabledMessageCompanion.size();
        for (int i = 0; i < size; i++) {
            this.IsEnabledMessageCompanion.get(i).forceToEnd(viewGroup);
        }
    }

    @Override // androidx.transition.Transition
    void setCanRemoveViews(boolean z) {
        super.setCanRemoveViews(z);
        int size = this.IsEnabledMessageCompanion.size();
        for (int i = 0; i < size; i++) {
            this.IsEnabledMessageCompanion.get(i).setCanRemoveViews(z);
        }
    }

    @Override // androidx.transition.Transition
    public void setPropagation(TransitionPropagation transitionPropagation) {
        super.setPropagation(transitionPropagation);
        this.ColorUtilsCompanion |= 2;
        int size = this.IsEnabledMessageCompanion.size();
        for (int i = 0; i < size; i++) {
            this.IsEnabledMessageCompanion.get(i).setPropagation(transitionPropagation);
        }
    }

    @Override // androidx.transition.Transition
    public void setEpicenterCallback(Transition.EpicenterCallback epicenterCallback) {
        super.setEpicenterCallback(epicenterCallback);
        this.ColorUtilsCompanion |= 8;
        int size = this.IsEnabledMessageCompanion.size();
        for (int i = 0; i < size; i++) {
            this.IsEnabledMessageCompanion.get(i).setEpicenterCallback(epicenterCallback);
        }
    }

    @Override // androidx.transition.Transition
    String toString(String str) {
        String string = super.toString(str);
        for (int i = 0; i < this.IsEnabledMessageCompanion.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append(Global.NEWLINE);
            Transition transition = this.IsEnabledMessageCompanion.get(i);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append("  ");
            sb.append(transition.toString(sb2.toString()));
            string = sb.toString();
        }
        return string;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: clone */
    public Transition mo21clone() {
        TransitionSet transitionSet = (TransitionSet) super.mo21clone();
        transitionSet.IsEnabledMessageCompanion = new ArrayList<>();
        int size = this.IsEnabledMessageCompanion.size();
        for (int i = 0; i < size; i++) {
            Transition transitionMo21clone = this.IsEnabledMessageCompanion.get(i).mo21clone();
            transitionSet.IsEnabledMessageCompanion.add(transitionMo21clone);
            transitionMo21clone.mParent = transitionSet;
        }
        return transitionSet;
    }

    @Override // androidx.transition.Transition
    public /* bridge */ /* synthetic */ Transition addListener(Transition.TransitionListener transitionListener) {
        return (TransitionSet) super.addListener(transitionListener);
    }

    @Override // androidx.transition.Transition
    public /* bridge */ /* synthetic */ Transition removeListener(Transition.TransitionListener transitionListener) {
        return (TransitionSet) super.removeListener(transitionListener);
    }

    @Override // androidx.transition.Transition
    public /* bridge */ /* synthetic */ Transition setStartDelay(long j) {
        return (TransitionSet) super.setStartDelay(j);
    }
}
