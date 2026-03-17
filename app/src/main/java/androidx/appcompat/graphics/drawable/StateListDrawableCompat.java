package androidx.appcompat.graphics.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.appcompat.graphics.drawable.DrawableContainerCompat;
import androidx.appcompat.resources.Compatibility;
import androidx.appcompat.resources.R;
import androidx.appcompat.widget.ResourceManagerInternal;
import androidx.core.content.res.TypedArrayUtils;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes2.dex */
public class StateListDrawableCompat extends DrawableContainerCompat {
    private StateListState ColorUtils;
    private boolean FlutterError;

    @Override // androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    public StateListDrawableCompat() {
        this(null, null);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        int iIsEnabledMessage = this.ColorUtils.IsEnabledMessage(iArr);
        if (iIsEnabledMessage < 0) {
            iIsEnabledMessage = this.ColorUtils.IsEnabledMessage(StateSet.WILD_CARD);
        }
        return FlutterError(iIsEnabledMessage) || zOnStateChange;
    }

    public void ColorUtils(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray typedArrayColorUtils = TypedArrayUtils.ColorUtils(resources, theme, attributeSet, R.styleable._CREATION);
        setVisible(typedArrayColorUtils.getBoolean(R.styleable.ICustomTabsService, true), true);
        ColorUtilsCompanion(typedArrayColorUtils);
        ColorUtils(resources);
        typedArrayColorUtils.recycle();
        IsEnabledMessage(context, resources, xmlPullParser, attributeSet, theme);
        onStateChange(getState());
    }

    private void ColorUtilsCompanion(TypedArray typedArray) {
        StateListState stateListState = this.ColorUtils;
        stateListState.IsEnabledMessageCompanion |= Compatibility.Api21Impl.FlutterError(typedArray);
        stateListState.ITrustedWebActivityCallback = typedArray.getBoolean(R.styleable.ICustomTabsCallbackStub, stateListState.ITrustedWebActivityCallback);
        stateListState._CREATION = typedArray.getBoolean(R.styleable._BOUNDARY, stateListState._CREATION);
        stateListState.ICustomTabsServiceDefault = typedArray.getInt(R.styleable.ICustomTabsCallbackStubProxy, stateListState.ICustomTabsServiceDefault);
        stateListState.ICustomTabsCallbackStubProxy = typedArray.getInt(R.styleable.ICustomTabsServiceDefault, stateListState.ICustomTabsCallbackStubProxy);
        stateListState.ICustomTabsCallback = typedArray.getBoolean(R.styleable.ICustomTabsCallback, stateListState.ICustomTabsCallback);
    }

    private void IsEnabledMessage(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        StateListState stateListState = this.ColorUtils;
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next2 = xmlPullParser.next();
            if (next2 == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next2 == 3) {
                return;
            }
            if (next2 == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayColorUtils = TypedArrayUtils.ColorUtils(resources, theme, attributeSet, R.styleable.CoroutineDebuggingKt);
                int resourceId = typedArrayColorUtils.getResourceId(R.styleable.ICustomTabsCallbackDefault, -1);
                Drawable drawableIsEnabledMessageCompanion = resourceId > 0 ? ResourceManagerInternal.ColorUtils().IsEnabledMessageCompanion(context, resourceId) : null;
                typedArrayColorUtils.recycle();
                int[] iArrColorUtilsCompanion = ColorUtilsCompanion(attributeSet);
                if (drawableIsEnabledMessageCompanion == null) {
                    do {
                        next = xmlPullParser.next();
                    } while (next == 4);
                    if (next != 2) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(xmlPullParser.getPositionDescription());
                        sb.append(": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
                        throw new XmlPullParserException(sb.toString());
                    }
                    drawableIsEnabledMessageCompanion = Compatibility.Api21Impl.FlutterError(resources, xmlPullParser, attributeSet, theme);
                }
                stateListState.IsEnabledMessage(iArrColorUtilsCompanion, drawableIsEnabledMessageCompanion);
            }
        }
    }

    int[] ColorUtilsCompanion(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i = 0;
        for (int i2 = 0; i2 < attributeCount; i2++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i2);
            if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i] = attributeNameResource;
                i++;
            }
        }
        return StateSet.trimStateSet(iArr, i);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.FlutterError && super.mutate() == this) {
            this.ColorUtils.IsEnabledMessageCompanion();
            this.FlutterError = true;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.graphics.drawable.DrawableContainerCompat
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    public StateListState IsEnabledMessage() {
        return new StateListState(this.ColorUtils, this, null);
    }

    static class StateListState extends DrawableContainerCompat.DrawableContainerState {
        int[][] ITrustedWebActivityCallbackDefault;

        StateListState(StateListState stateListState, StateListDrawableCompat stateListDrawableCompat, Resources resources) {
            super(stateListState, stateListDrawableCompat, resources);
            if (stateListState != null) {
                this.ITrustedWebActivityCallbackDefault = stateListState.ITrustedWebActivityCallbackDefault;
            } else {
                this.ITrustedWebActivityCallbackDefault = new int[ColorUtilsCompanion()][];
            }
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableContainerCompat.DrawableContainerState
        void IsEnabledMessageCompanion() {
            int[][] iArr = this.ITrustedWebActivityCallbackDefault;
            int[][] iArr2 = new int[iArr.length][];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[] iArr3 = this.ITrustedWebActivityCallbackDefault[length];
                iArr2[length] = iArr3 != null ? (int[]) iArr3.clone() : null;
            }
            this.ITrustedWebActivityCallbackDefault = iArr2;
        }

        int IsEnabledMessage(int[] iArr, Drawable drawable) {
            int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(drawable);
            this.ITrustedWebActivityCallbackDefault[iIsEnabledMessageCompanion] = iArr;
            return iIsEnabledMessageCompanion;
        }

        int IsEnabledMessage(int[] iArr) {
            int[][] iArr2 = this.ITrustedWebActivityCallbackDefault;
            int iColorUtils = ColorUtils();
            for (int i = 0; i < iColorUtils; i++) {
                if (StateSet.stateSetMatches(iArr2[i], iArr)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new StateListDrawableCompat(this, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new StateListDrawableCompat(this, resources);
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableContainerCompat.DrawableContainerState
        public void IsEnabledMessage(int i, int i2) {
            super.IsEnabledMessage(i, i2);
            int[][] iArr = new int[i2][];
            System.arraycopy(this.ITrustedWebActivityCallbackDefault, 0, iArr, 0, i);
            this.ITrustedWebActivityCallbackDefault = iArr;
        }
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainerCompat
    void IsEnabledMessage(DrawableContainerCompat.DrawableContainerState drawableContainerState) {
        super.IsEnabledMessage(drawableContainerState);
        if (drawableContainerState instanceof StateListState) {
            this.ColorUtils = (StateListState) drawableContainerState;
        }
    }

    StateListDrawableCompat(StateListState stateListState, Resources resources) {
        IsEnabledMessage(new StateListState(stateListState, this, resources));
        onStateChange(getState());
    }

    StateListDrawableCompat(StateListState stateListState) {
        if (stateListState != null) {
            IsEnabledMessage(stateListState);
        }
    }
}
