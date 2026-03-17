package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Helper;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.R;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class ConstraintHelper extends View {
    protected int[] ArtificialStackFrames;
    private HashMap<Integer, String> FlutterError;
    protected Context ICustomTabsCallbackDefault;
    private View[] IsEnabledMessageCompanion;
    protected int ToggleMessage;
    protected String WakelockPlusApiCodec;
    protected boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    protected Helper WakelockPlusApiCompanionExternalSyntheticLambda1;
    protected String WakelockPlusApiCompanioncodec2;

    public void ColorUtils(ConstraintLayout constraintLayout) {
    }

    public void IsEnabledMessage(ConstraintWidget constraintWidget, boolean z) {
    }

    public void IsEnabledMessageCompanion() {
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    public ConstraintHelper(Context context) {
        super(context);
        this.ArtificialStackFrames = new int[32];
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
        this.IsEnabledMessageCompanion = null;
        this.FlutterError = new HashMap<>();
        this.ICustomTabsCallbackDefault = context;
        ColorUtilsCompanion((AttributeSet) null);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ArtificialStackFrames = new int[32];
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
        this.IsEnabledMessageCompanion = null;
        this.FlutterError = new HashMap<>();
        this.ICustomTabsCallbackDefault = context;
        ColorUtilsCompanion(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ArtificialStackFrames = new int[32];
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
        this.IsEnabledMessageCompanion = null;
        this.FlutterError = new HashMap<>();
        this.ICustomTabsCallbackDefault = context;
        ColorUtilsCompanion(attributeSet);
    }

    public void ColorUtilsCompanion(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.CoroutineDebuggingKt);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ITrustedWebActivityCallback) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.WakelockPlusApiCodec = string;
                    ColorUtilsCompanion(string);
                } else if (index == R.styleable.IPostMessageServiceStub) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.WakelockPlusApiCompanioncodec2 = string2;
                    IsEnabledMessageCompanion(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.WakelockPlusApiCodec;
        if (str != null) {
            ColorUtilsCompanion(str);
        }
        String str2 = this.WakelockPlusApiCompanioncodec2;
        if (str2 != null) {
            IsEnabledMessageCompanion(str2);
        }
    }

    public final int[] ColorUtilsCompanion() {
        return Arrays.copyOf(this.ArtificialStackFrames, this.ToggleMessage);
    }

    public void setReferencedIds(int[] iArr) {
        this.WakelockPlusApiCodec = null;
        this.ToggleMessage = 0;
        for (int i : iArr) {
            FlutterError(i);
        }
    }

    private void FlutterError(int i) {
        if (i == getId()) {
            return;
        }
        int i2 = this.ToggleMessage;
        int[] iArr = this.ArtificialStackFrames;
        if (i2 + 1 > iArr.length) {
            this.ArtificialStackFrames = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.ArtificialStackFrames;
        int i3 = this.ToggleMessage;
        iArr2[i3] = i;
        this.ToggleMessage = i3 + 1;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            super.onMeasure(i, i2);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public final void FlutterError() {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ((ConstraintLayout.LayoutParams) layoutParams).MediaBrowserCompatCustomActionResultReceiver = (ConstraintWidget) this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
    }

    private void IsEnabledMessage(String str) {
        if (str == null || str.length() == 0 || this.ICustomTabsCallbackDefault == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int iFlutterError = FlutterError(strTrim);
        if (iFlutterError != 0) {
            this.FlutterError.put(Integer.valueOf(iFlutterError), strTrim);
            FlutterError(iFlutterError);
        }
    }

    private void ColorUtils(String str) {
        if (str == null || str.length() == 0 || this.ICustomTabsCallbackDefault == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && strTrim.equals(((ConstraintLayout.LayoutParams) layoutParams).WakelockPlusApiCompanion) && childAt.getId() != -1) {
                FlutterError(childAt.getId());
            }
        }
    }

    private int FlutterError(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iFlutterError = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object designInformation = constraintLayout.getDesignInformation(0, str);
            if (designInformation instanceof Integer) {
                iFlutterError = ((Integer) designInformation).intValue();
            }
        }
        if (iFlutterError == 0 && constraintLayout != null) {
            iFlutterError = FlutterError(constraintLayout, str);
        }
        if (iFlutterError == 0) {
            try {
                iFlutterError = R.id.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return iFlutterError == 0 ? this.ICustomTabsCallbackDefault.getResources().getIdentifier(str, "id", this.ICustomTabsCallbackDefault.getPackageName()) : iFlutterError;
    }

    private int FlutterError(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.ICustomTabsCallbackDefault.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = null;
                }
                if (str.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    private void ColorUtilsCompanion(String str) {
        this.WakelockPlusApiCodec = str;
        if (str == null) {
            return;
        }
        int i = 0;
        this.ToggleMessage = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                IsEnabledMessage(str.substring(i));
                return;
            } else {
                IsEnabledMessage(str.substring(i, iIndexOf));
                i = iIndexOf + 1;
            }
        }
    }

    private void IsEnabledMessageCompanion(String str) {
        this.WakelockPlusApiCompanioncodec2 = str;
        if (str == null) {
            return;
        }
        int i = 0;
        this.ToggleMessage = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                ColorUtils(str.substring(i));
                return;
            } else {
                ColorUtils(str.substring(i, iIndexOf));
                i = iIndexOf + 1;
            }
        }
    }

    protected final void ColorUtils() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) parent;
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i = 0; i < this.ToggleMessage; i++) {
            View viewById = constraintLayout.getViewById(this.ArtificialStackFrames[i]);
            if (viewById != null) {
                viewById.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                }
            }
        }
    }

    public final void IsEnabledMessage(ConstraintLayout constraintLayout) {
        String str;
        int iFlutterError;
        if (isInEditMode()) {
            ColorUtilsCompanion(this.WakelockPlusApiCodec);
        }
        Helper helper = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (helper == null) {
            return;
        }
        helper.ToggleMessageCompanion();
        for (int i = 0; i < this.ToggleMessage; i++) {
            int i2 = this.ArtificialStackFrames[i];
            View viewById = constraintLayout.getViewById(i2);
            if (viewById == null && (iFlutterError = FlutterError(constraintLayout, (str = this.FlutterError.get(Integer.valueOf(i2))))) != 0) {
                this.ArtificialStackFrames[i] = iFlutterError;
                this.FlutterError.put(Integer.valueOf(iFlutterError), str);
                viewById = constraintLayout.getViewById(iFlutterError);
            }
            if (viewById != null) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(constraintLayout.getViewWidget(viewById));
            }
        }
        Helper helper2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        ConstraintWidgetContainer constraintWidgetContainer = constraintLayout.mLayoutWidget;
        helper2.ToggleMessage();
    }

    public final void ColorUtilsCompanion(Helper helper, SparseArray<ConstraintWidget> sparseArray) {
        helper.ToggleMessageCompanion();
        for (int i = 0; i < this.ToggleMessage; i++) {
            helper.FlutterError(sparseArray.get(this.ArtificialStackFrames[i]));
        }
    }

    protected final View[] ColorUtilsCompanion(ConstraintLayout constraintLayout) {
        View[] viewArr = this.IsEnabledMessageCompanion;
        if (viewArr == null || viewArr.length != this.ToggleMessage) {
            this.IsEnabledMessageCompanion = new View[this.ToggleMessage];
        }
        for (int i = 0; i < this.ToggleMessage; i++) {
            this.IsEnabledMessageCompanion[i] = constraintLayout.getViewById(this.ArtificialStackFrames[i]);
        }
        return this.IsEnabledMessageCompanion;
    }

    public void ColorUtilsCompanion(ConstraintSet.Constraint constraint, HelperWidget helperWidget, ConstraintLayout.LayoutParams layoutParams, SparseArray<ConstraintWidget> sparseArray) {
        if (constraint.IsEnabledMessage.ITrustedWebActivityCallbackStub != null) {
            setReferencedIds(constraint.IsEnabledMessage.ITrustedWebActivityCallbackStub);
        } else if (constraint.IsEnabledMessage.ITrustedWebActivityServiceDefault != null && constraint.IsEnabledMessage.ITrustedWebActivityServiceDefault.length() > 0) {
            ConstraintSet.Layout layout = constraint.IsEnabledMessage;
            String[] strArrSplit = constraint.IsEnabledMessage.ITrustedWebActivityServiceDefault.split(",");
            getContext();
            int[] iArrCopyOf = new int[strArrSplit.length];
            int i = 0;
            for (String str : strArrSplit) {
                int iFlutterError = FlutterError(str.trim());
                if (iFlutterError != 0) {
                    iArrCopyOf[i] = iFlutterError;
                    i++;
                }
            }
            if (i != strArrSplit.length) {
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i);
            }
            layout.ITrustedWebActivityCallbackStub = iArrCopyOf;
        }
        helperWidget.MediaDescriptionCompat = 0;
        Arrays.fill(helperWidget.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26, (Object) null);
        if (constraint.IsEnabledMessage.ITrustedWebActivityCallbackStub != null) {
            for (int i2 = 0; i2 < constraint.IsEnabledMessage.ITrustedWebActivityCallbackStub.length; i2++) {
                ConstraintWidget constraintWidget = sparseArray.get(constraint.IsEnabledMessage.ITrustedWebActivityCallbackStub[i2]);
                if (constraintWidget != null) {
                    helperWidget.FlutterError(constraintWidget);
                }
            }
        }
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        super.setTag(i, obj);
        if (obj == null && this.WakelockPlusApiCodec == null) {
            FlutterError(i);
        }
    }
}
